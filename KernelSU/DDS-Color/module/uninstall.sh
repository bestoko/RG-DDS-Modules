#!/system/bin/sh
sh "${0%/*}/color.sh" apply 255 255 255 100 2 0 || exit 1
[ ! -f /data/adb/dds_color/installed ] || pm uninstall io.github.bestoko.dds.color
rm -f /data/adb/dds_color/gamut /data/adb/dds_color/tone /data/adb/dds_color/ui /data/adb/dds_color/profile /data/adb/dds_color/installed
rmdir /data/adb/dds_color
