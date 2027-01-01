#!/system/bin/sh
MODDIR="${0%/*}"
PORT="/sys/class/typec/port0"
PARTNER="/sys/class/typec/port0-partner"
ROLE="/sys/class/usb_role/a600000.ssusb-role-switch/role"
UDC_STATE="/sys/class/udc/a600000.dwc3/state"
UDC_SPEED="/sys/class/udc/a600000.dwc3/current_speed"
USB_TYPE="/sys/class/power_supply/usb/usb_type"

echo "=== DDS C2C USB Fix v1.1 ==="
if [ -f "$MODDIR/service.pid" ]; then
  pid="$(cat "$MODDIR/service.pid" 2>/dev/null)"
  if [ -n "$pid" ] && [ -d "/proc/$pid" ]; then
    echo "Service : running (PID $pid)"
  else
    echo "Service : not running"
  fi
else
  echo "Service : not running"
fi
[ -f "$MODDIR/status.txt" ] && echo "Status  : $(cat "$MODDIR/status.txt")"
echo "Partner : $( [ -e "$PARTNER" ] && echo present || echo absent )"
echo "Roles   : data=$(cat "$PORT/data_role" 2>/dev/null) | power=$(cat "$PORT/power_role" 2>/dev/null) | opmode=$(cat "$PORT/power_operation_mode" 2>/dev/null)"
echo "USBType : $(cat "$USB_TYPE" 2>/dev/null)"
echo "USB Role: $(cat "$ROLE" 2>/dev/null)"
echo "UDC     : state=$(cat "$UDC_STATE" 2>/dev/null) | speed=$(cat "$UDC_SPEED" 2>/dev/null)"

# One-shot manual probe if currently stuck
if [ -e "$PARTNER" ] && [ "$(cat "$ROLE" 2>/dev/null)" = "none" ]; then
  case "$(cat "$PORT/data_role" 2>/dev/null)" in
    *"[device]"*)
      echo ""
      echo "Detected stuck role=none, triggering manual probe..."
      echo device > "$ROLE" 2>/dev/null
      sleep 2
      st="$(cat "$UDC_STATE" 2>/dev/null)"
      sp="$(cat "$UDC_SPEED" 2>/dev/null)"
      echo "After probe: role=$(cat "$ROLE" 2>/dev/null), state=$st, speed=$sp"
      if [ "$st" = "not attached" ]; then
        echo none > "$ROLE" 2>/dev/null
        echo "No USB host responded -> restored role=none."
      fi
      ;;
  esac
fi
