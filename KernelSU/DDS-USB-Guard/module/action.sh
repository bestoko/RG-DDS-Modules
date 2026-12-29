#!/system/bin/sh
cd "$(dirname "$0")" || exit 1
if [ -f timer ]; then
 rm -f timer
 echo "Sleep timer cancelled."
else
 grep -Fq '[SDP]' /sys/class/power_supply/usb/usb_type || { echo "Connect PC USB first."; exit 1; }
 read -r now rest < /proc/uptime
 echo "$(cat /proc/sys/kernel/random/boot_id) $((${now%%.*}+900))" > timer
 echo "One shot: sleep in 15 minutes if Azahar is still foreground, even during play. Tap Action again to cancel."
fi
