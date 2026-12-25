[ "$(getprop ro.product.model)" = "RG DDS" ] || abort "仅支持 RG DDS / RG DDS only"
dir="$MODPATH/system/etc/permissions"
mkdir -p "$dir" || abort "Cannot create permissions directory"
config=/data/adb/dds_playds.conf
feature() {
  for item in "$@"; do
    echo "  <feature name=\"android.hardware.$item\" />"
  done
}
{
  echo '<permissions>'
  feature gamepad location location.network
  if ! grep -qx 'camera=0' "$config" 2>/dev/null; then
    feature camera.any camera camera.autofocus
    if grep -qx 'front=1' "$config" 2>/dev/null; then feature camera.front; fi
  fi
  if grep -qx 'gps=1' "$config" 2>/dev/null; then feature location.gps; fi
  echo '</permissions>'
} > "$dir/dds_playds.xml" || abort "Cannot write feature XML"
set_perm_recursive "$MODPATH" 0 0 0755 0644
ui_print "重启后生效 / Reboot to apply"
