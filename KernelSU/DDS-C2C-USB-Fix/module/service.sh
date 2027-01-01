#!/system/bin/sh
# DDS C2C USB Fix - background watcher for RG DDS
# Auto-recovers stuck usb_role=none when connected via USB-C to a non-PD host.

[ "$(getprop ro.product.model)" = "RG DDS" ] || exit 0

MODDIR="${0%/*}"
cd "$MODDIR" || exit 1

PORT="/sys/class/typec/port0"
PARTNER="/sys/class/typec/port0-partner"
ROLE="/sys/class/usb_role/a600000.ssusb-role-switch/role"
UDC_STATE="/sys/class/udc/a600000.dwc3/state"
UDC_SPEED="/sys/class/udc/a600000.dwc3/current_speed"
USB_ONLINE="/sys/class/power_supply/usb/online"
USB_TYPE="/sys/class/power_supply/usb/usb_type"
STATUS_FILE="$MODDIR/status.txt"
PID_FILE="$MODDIR/service.pid"

readval() {
  local v=""
  [ -r "$1" ] && read -r v < "$1" 2>/dev/null
  printf '%s' "$v"
}

last_status=""
set_status() {
  [ "$last_status" = "$1" ] && return
  last_status="$1"
  printf '%s %s\n' "$(date +%T)" "$1" > "$STATUS_FILE"
}

# Prevent duplicate instances
if [ -f "$PID_FILE" ]; then
  old_pid="$(readval "$PID_FILE")"
  if [ -n "$old_pid" ] && [ "$old_pid" != "$$" ] && [ -d "/proc/$old_pid" ]; then
    exit 0
  fi
fi
printf '%s\n' "$$" > "$PID_FILE"

forced=0
cleanup() {
  if [ "$forced" = "1" ] && [ "$(readval "$UDC_STATE")" = "not attached" ] && [ "$(readval "$ROLE")" = "device" ]; then
    echo none > "$ROLE" 2>/dev/null
  fi
  rm -f "$PID_FILE"
}
trap 'cleanup' EXIT
trap 'exit 0' TERM INT HUP

# Wait for boot completion
boot_wait=0
while [ "$(getprop sys.boot_completed)" != "1" ] && [ "$boot_wait" -lt 120 ]; do
  sleep 1
  boot_wait=$((boot_wait + 1))
done

[ -w "$ROLE" ] || { set_status "error: role node not writable"; exit 1; }

probed=0
stuck_ticks=0
set_status "running"

while [ ! -e "$MODDIR/disable" ] && [ ! -e "$MODDIR/remove" ]; do
  if [ ! -e "$PARTNER" ]; then
    if [ "$forced" = "1" ]; then
      if [ "$(readval "$ROLE")" = "device" ] && [ "$(readval "$UDC_STATE")" = "not attached" ]; then
        echo none > "$ROLE" 2>/dev/null
      fi
      forced=0
    fi
    probed=0
    stuck_ticks=0
    set_status "unplugged"
    sleep 1
    continue
  fi

  cur_role="$(readval "$ROLE")"
  ustate="$(readval "$UDC_STATE")"

  # Already active (native connection, OTG host, or already recovered)
  if [ "$cur_role" != "none" ]; then
    probed=1
    stuck_ticks=0
    if [ "$forced" = "1" ]; then
      set_status "active(fixed): role=$cur_role state=$ustate speed=$(readval "$UDC_SPEED")"
    else
      set_status "active(native): role=$cur_role state=$ustate speed=$(readval "$UDC_SPEED")"
    fi
    sleep 2
    continue
  fi

  # Already probed during this plug-in session (e.g. wall charger)
  if [ "$probed" = "1" ]; then
    sleep 2
    continue
  fi

  # Match stuck non-PD host signature:
  # partner present + data_role=[device] + power_role=[sink] + online=1 + role=none + not attached
  online="$(readval "$USB_ONLINE")"
  drole="$(readval "$PORT/data_role")"
  prole="$(readval "$PORT/power_role")"
  utype="$(readval "$USB_TYPE")"

  if [ "$online" != "1" ] || [ "$ustate" != "not attached" ]; then
    stuck_ticks=0
    sleep 0.5
    continue
  fi

  case "$drole" in
    *"[device]"*) ;;
    *) stuck_ticks=0; sleep 1; continue ;;
  esac

  case "$prole" in
    *"[sink]"*) ;;
    *) stuck_ticks=0; sleep 1; continue ;;
  esac

  # Skip standard DCP / PD_PPS wall chargers immediately
  case "$utype" in
    *"[DCP]"*|*"[PD_PPS]"*)
      probed=1
      stuck_ticks=0
      set_status "skipped charger ($utype)"
      sleep 2
      continue
      ;;
  esac

  # Debounce (~1s) so native A2C/PD connections settle first,
  # while still recovering well before host SuperSpeed port reset timeout.
  stuck_ticks=$((stuck_ticks + 1))
  if [ "$stuck_ticks" -lt 2 ]; then
    sleep 0.5
    continue
  fi

  # Final re-check before probing
  if [ ! -e "$PARTNER" ] || [ "$(readval "$ROLE")" != "none" ]; then
    stuck_ticks=0
    continue
  fi

  set_status "probing device role..."
  if ! echo device > "$ROLE" 2>/dev/null; then
    probed=1
    stuck_ticks=0
    set_status "write device failed"
    sleep 2
    continue
  fi

  # Wait up to 3.5s for USB host enumeration
  attached=0
  i=0
  while [ "$i" -lt 7 ]; do
    [ -e "$PARTNER" ] || break
    ustate="$(readval "$UDC_STATE")"
    case "$ustate" in
      configured|addressed|default)
        attached=1
        break
        ;;
    esac
    sleep 0.5
    i=$((i + 1))
  done

  if [ "$attached" = "1" ]; then
    probed=1
    forced=1
    stuck_ticks=0
    set_status "fixed: state=$ustate speed=$(readval "$UDC_SPEED")"
  else
    # No USB host responded -> charger/power bank -> revert to none (DWC3 LPM)
    if [ "$(readval "$ROLE")" = "device" ]; then
      echo none > "$ROLE" 2>/dev/null
    fi
    probed=1
    forced=0
    stuck_ticks=0
    set_status "no host (charger) -> restored none"
  fi
  sleep 2
done
