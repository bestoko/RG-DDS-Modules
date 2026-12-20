#!/system/bin/sh
cd "${0%/*}" || exit 1
until [ "$(getprop sys.boot_completed)" = 1 ]; do sleep 3; done
sleep 4
[ -f /data/adb/dds_color/profile ] && sh color.sh restore
