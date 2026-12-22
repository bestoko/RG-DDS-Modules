#!/system/bin/sh
D=${0%/*}
cd "$D" || exit 1
[ "$(getprop ro.product.model)" = "RG DDS" ] || exit 0
[ "$(getprop ro.build.display.id)" = V1.6.27 ] || exit 0
[ ! -e pending ] || exit 0
touch disable pending || exit 1
exec >anmboot.log 2>&1
( for n in $(seq 1 45); do [ "$(getprop sys.boot_completed)" = 1 ] && break; sleep 1; done; /system/bin/sh "$D/rearm.sh" ) &
for i in $(seq 1 60); do
  [ "$(getprop sys.boot_completed)" = 1 ] && exit 0
  if [ "$(getprop init.svc.bootanim)" = running ]; then break; fi
  sleep 0.1
done

[ "$(getprop init.svc.bootanim)" = running ] || exit 0
if [ -f capture ]; then
 (
 for i in $(seq 1 130); do
   if grep -q 'posted=30' anmboot.log; then
     for phase in first later; do
       [ "$(getprop init.svc.bootanim)" = running ] || break
       cat /proc/uptime /sys/class/backlight/panel*/brightness
       /system/bin/timeout 2 screencap -ap "$D/$phase.png"
       cat /proc/uptime
       [ "$phase" = first ] && sleep 3
     done
     break
   fi
   sleep 0.1
 done
 ) &
fi
CLASSPATH="$D/probe.jar" /system/bin/timeout -s KILL 16 /system/bin/app_process /system/bin Probe
echo "process status=$? (137 expected after released)"






