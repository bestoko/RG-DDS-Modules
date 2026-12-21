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
# UI values 0/1 select Android modes, 2 releases the override.
tone=2
[ ! -f "$D/tone" ] || read -r tone < "$D/tone"
case "$tone" in 0|1|2) ;; *) tone=2;; esac
saved=$tone
gamut=0
[ ! -f "$D/gamut" ] || read -r gamut < "$D/gamut"
case "$gamut" in 0|1) ;; *) gamut=0;; esac
previous=$gamut
op=$1
shift
if [ "$op" = restore ]; then
  if [ -f "$D/profile" ]; then set -- $(cat "$D/profile"); else set -- 255 255 255 100; fi
fi
if [ "$op" = panel ]; then token=$1; shift; fi
if [ $# = 6 ]; then
 case "$6" in 0|1) gamut=$6;; *) exit 4;; esac
 set -- "$1" "$2" "$3" "$4" "$5"
fi
if [ $# = 5 ]; then
 case "$5" in 0|1|2) tone=$5;; *) exit 4;; esac
 set -- "$1" "$2" "$3" "$4"
fi
[ $# = 4 ] || exit 4
for n in "$@"; do
 case "$n" in ''|*[!0-9]*|0?*|????*) exit 4;; esac
 [ "$n" -le 255 ] || exit 4
done
[ "$4" -le 100 ] && { [ "$1" -ge 64 ] || [ "$2" -ge 64 ] || [ "$3" -ge 64 ]; } || exit 4
case "$op" in
panel)
 if ! dumpsys package "$P" | grep -q 'versionCode=131 '; then
   apk="${0%/*}/panel.apk"
   cat "$apk" | pm install -r -S "$(wc -c < "$apk")" || exit 5
   touch "$D/installed"
 fi
 lang=zh; chart=0; if [ -f "$D/ui" ]; then read -r lang chart < "$D/ui"; fi
 am start -W --es gamut "$gamut" --es tone "$tone" --es lang "$lang" --es chart "$chart" --display 2 -n "$P/.Panel" --es token "$token" --es rgb "$1,$2,$3,$4" | grep 'Status: ok' || exit 6
 exit 0;;
apply|restore|save) ;;
*) exit 4;;
esac
set_mode(){
 settings put system display_color_mode "$1" || return 1
 case "$1" in 1) expected=1.5;; *) expected=1.0;; esac
 for delay in 0.15 0.2 0.35 0.5 0.8; do
  sleep "$delay"
  [ "$(getprop persist.sys.sf.color_saturation)" = "$expected" ] &&
   dumpsys color_display | grep -q "^Color mode: $1$" && return 0
 done
 return 1
}
# Retain the original setting across upgrades, including an interrupted switch.
original="$D/original"
apply_color(){
 rgb=$(( ($1 << 16) + ($2 << 8) + $3 - 16777216 ))
service call color_display 26 i32 "$rgb" | grep -q '00000000 00000001' || return 7
cmd color_display set-saturation "$4" || return 8
}
check_output(){
 dumpsys SurfaceFlinger | awk -v id="$1" -v gamut="$2" '
 /Current color mode: ColorMode::/ && index($0,"(" id ")") {n++}
 /Current Color Mode: gamut / && $5==gamut && /Dynamice_range SDR/ {h++}
 END{exit !(n==2 && h==2)}'
}
set_output(){
 native=$(getprop persist.sys.sf.native_mode)
 case "$native" in 0|2) ;; *) return 1;; esac
 service call SurfaceFlinger 1023 i32 "$native" i32 "$1" >/dev/null || return 1
 for delay in 0.25 0.5 1; do sleep "$delay";check_output "$1" "$2" && return 0;done
 return 1
}
select_output(){
 [ "$(getprop persist.sys.sf.color_mode)" = 9 ] || return 1
 if [ "$1" = 1 ]; then set_output 7 1; else set_output 9 12; fi
}
mode_changed=0
output_changed=0
rollback(){
 [ "$mode_changed" = 0 ] || set_mode "$before"
 if [ -f "$D/profile" ]; then
  read -r r g b sat < "$D/profile"
  apply_color "$r" "$g" "$b" "$sat"
 else
  apply_color "$@"
 fi
 [ "$output_changed" = 0 ] || select_output "$previous"
}
if [ "$tone" != 2 ] || [ -f "$original" ]; then
 if [ "$op" = restore ] || [ "$tone" != "$saved" ] || [ "$tone" = 2 ]; then
  before=$(settings get system display_color_mode)
  case "$before" in 0|1|3) ;; *) exit 10;; esac
  if [ ! -f "$original" ]; then
   echo "$before" > "$original.$$" && mv "$original.$$" "$original" || exit 9
  fi
  target=$tone
  [ "$tone" != 2 ] || read -r target < "$original"
  case "$target" in 0|1|3) ;; *) exit 10;; esac
  if [ "$before" != "$target" ]; then
   mode_changed=1
   trap 'rollback "$@"' EXIT
   set_mode "$target" || exit 10
  fi
 fi
fi
apply_color "$@" || exit $?
# Reassert on launch and mode changes. Never dump SurfaceFlinger for slider events.
if [ "$op" = restore ] || [ "$gamut" != "$previous" ] || [ "$tone" != "$saved" ]; then
 output_changed=1
 trap 'rollback "$@"' EXIT
 select_output "$gamut" || exit 11
fi
if [ "$op" = save ]; then
 echo "$*" > "$D/tmp.$$" && mv -f "$D/tmp.$$" "$D/profile" || exit 9
fi
if [ "$tone" != "$saved" ]; then
 echo "$tone" > "$D/tone.$$" && mv "$D/tone.$$" "$D/tone" || exit 9
fi
if [ "$gamut" != "$previous" ]; then
 echo "$gamut" > "$D/gamut.$$" && mv "$D/gamut.$$" "$D/gamut" || exit 9
fi
trap - EXIT
[ "$tone" != 2 ] || rm -f "$original"
echo "$* $tone $gamut"
