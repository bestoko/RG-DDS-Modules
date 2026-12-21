#!/system/bin/sh
D=/data/adb/dds_color
P=io.github.bestoko.dds.color
umask 077
set -f
case "$1" in
prefs) cat "$D/ui" 2>/dev/null || echo "zh 0"; exit;;
ui)
 case "$2:$3" in zh:0|zh:1|en:0|en:1) ;; *) exit 2;; esac
 mkdir -p "$D" && echo "$2 $3" > "$D/ui.$$" && mv -f "$D/ui.$$" "$D/ui" || exit 1
 exit;;
read) head -c 1024 /data/user/0/$P/files/event 2>/dev/null; exit 0;;
back)
 dumpsys window displays | grep 'mCurrentFocus=' | grep -Fq 'com.rifsxd.ksunext/com.rifsxd.ksunext.ui.webui.WebUIActivity' || exit 1
 input -d 0 keyevent KEYCODE_BACK
 exit;;
close) am force-stop "$P"; exit;;
esac
[ "$(getprop ro.product.model)" = 'RG DDS' ] && [ "$(getprop ro.build.display.id)" = V1.6.27 ] || exit 2
mkdir -p "$D" || exit 3
op=$1
shift
if [ "$op" = restore ]; then
  if [ -f "$D/profile" ]; then set -- $(cat "$D/profile"); else set -- 255 255 255 100; fi
fi
if [ "$op" = panel ]; then token=$1; shift; fi
[ $# = 4 ] || exit 4
for n in "$@"; do
 case "$n" in ''|*[!0-9]*|0?*|????*) exit 4;; esac
 [ "$n" -le 255 ] || exit 4
done
[ "$4" -le 100 ] && { [ "$1" -ge 64 ] || [ "$2" -ge 64 ] || [ "$3" -ge 64 ]; } || exit 4
case "$op" in
panel)
 if ! dumpsys package "$P" | grep -q 'versionCode=112 '; then
   apk="${0%/*}/panel.apk"
   cat "$apk" | pm install -r -S "$(wc -c < "$apk")" || exit 5
   touch "$D/installed"
 fi
 lang=zh; chart=0; if [ -f "$D/ui" ]; then read -r lang chart < "$D/ui"; fi
 am start -W --es lang "$lang" --es chart "$chart" --display 2 -n "$P/.Panel" --es token "$token" --es rgb "$1,$2,$3,$4" | grep 'Status: ok' || exit 6
 exit 0;;
apply|restore|save) ;;
*) exit 4;;
esac
rgb=$(( ($1 << 16) + ($2 << 8) + $3 - 16777216 ))
service call color_display 26 i32 "$rgb" | grep -q '00000000 00000001' || exit 7
cmd color_display set-saturation "$4" || exit 8
if [ "$op" = save ]; then
 echo "$*" > "$D/tmp.$$" && mv -f "$D/tmp.$$" "$D/profile" || exit 9
fi
echo "$*"
