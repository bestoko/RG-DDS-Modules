#!/system/bin/sh
sh "${0%/*}/color.sh" apply 255 255 255 100
[ ! -f /data/adb/dds_color/installed ] || pm uninstall io.toko.ddscolor
rm -f /data/adb/dds_color/profile /data/adb/dds_color/installed
rmdir /data/adb/dds_color
