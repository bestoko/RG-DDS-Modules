#!/system/bin/sh
cd "${0%/*}" || exit 1
[ -f pending ] || exit 0
for i in $(seq 1 30); do
 if [ "$(getprop sys.boot_completed)" = 1 ] && grep -q '^done [1-9]' anmboot.log && grep -q '^released' anmboot.log; then
   rm -f pending disable capture
   echo rearmed >>anmboot.log
   exit 0
 fi
 sleep 0.2
done
