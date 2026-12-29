#!/system/bin/sh
[ "$(getprop ro.product.model)" = "RG DDS" ] || exit 1
m=$(dirname "$0")
cd "$m" || exit 1
u=/sys/class/power_supply/usb
b=/sys/class/power_supply/battery
g=/config/usb_gadget/g1
d=/sys/class/udc/a600000.dwc3
icl=$u/input_current_limit
readval(){ local v; read -r v < "$1" && echo "$v"; }
state(){ [ "$last" = "$1" ] && return; last="$1"; echo "$(date +%T) $1" > status.txt; }
sdp(){
 [ "$(readval "$u/online")" = 1 ] || return 1
 case "$(readval "$u/usb_type")" in *"[SDP]"*) return 0;; *) return 1;; esac
}
allowed(){
 [ "$(readval "$d/state")" = configured ] &&
 [ "$(readval "$d/current_speed")" = high-speed ] &&
 [ "$(readval "$g/UDC")" = a600000.dwc3 ] &&
 [ "$(readval "$g/configs/b.1/MaxPower")" -ge 500 ] &&
 [ "$(readval "$u/current_max")" -ge 500000 ] &&
 [ "$(readval "$b/health")" = Good ] &&
 [ "$(readval "$b/charge_control_limit")" = 0 ] &&
 [ "$(readval "$b/status")" = Charging ] &&
 [ "$(readval "$b/temp")" -ge 100 ] &&
 [ "$(readval "$b/temp")" -lt 400 ] &&
 [ "$(readval "$u/temp")" -lt 430 ] &&
 [ "$(readval "$u/voltage_now")" -ge 4750000 ] &&
 [ "$(readval "$u/voltage_now")" -le 5250000 ]
}
active=0; lock=0; stable=0
release(){
 if [ "$active" = 1 ] && sdp && [ "$(readval "$icl")" = 500000 ]; then
  echo 100000 > "$icl" || return 1
 fi
 active=0
 state "stock"
}
trap 'release' EXIT
trap 'exit' TERM INT HUP
# A timer is valid for this boot only.
timer(){
 [ -f timer ] || return
 read -r boot end < timer || return
 if [ "$boot" != "$(readval /proc/sys/kernel/random/boot_id)" ] || ! sdp; then rm -f timer; return; fi
 now=$(readval /proc/uptime); [ "${now%%.*}" -ge "$end" ] || return
 rm -f timer
 if dumpsys window | grep -q 'mCurrentFocus=.*io.github.lime3ds.android/'; then
  input keyevent 223
 fi
}
state waiting
while [ ! -e disable ] && [ ! -e remove ]; do
 timer
 if ! sdp; then
  active=0; lock=0; stable=0; state "other power source"; sleep 10; continue
 fi
 if [ "$lock" = 1 ]; then sleep 5; continue; fi
 if ! allowed; then
  stable=0
  if [ "$active" = 1 ]; then release && lock=1; fi
 elif [ "$active" = 1 ]; then
  if [ "$(readval "$icl")" != 500000 ]; then active=0; lock=1; state "driver override"; fi
 elif [ "$(readval "$icl")" = 100000 ]; then
  stable=$((stable+1))
  if [ "$stable" -ge 2 ] && sdp && allowed && [ "$(readval "$icl")" = 100000 ]; then
   if echo 500000 > "$icl"; then active=1; state "SDP 500mA"; else lock=1; state "write failed"; fi
  fi
 else stable=0
 fi
 sleep 3
done
