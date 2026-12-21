#!/system/bin/sh
cd "${0%/*}" || exit 1
D=/data/adb/dds_power
timeout=45
if [ -f "$D/settings" ]; then
 read -r t < "$D/settings"
 case "$t" in 15|30|45) timeout=$t;; esac
fi
case "$1" in
 remote)
  am start --user 0 --display 2 -n 'io.github.bestoko.dds.power/.Menu$Remote' --es nonce "$2"
  exit $?;;
 read) head -c 1024 /data/user/0/io.github.bestoko.dds.power/files/remote 2>/dev/null; exit 0;;
 back)
  dumpsys window displays | grep 'mCurrentFocus=' | grep -q 'com.rifsxd.ksunext/.*WebUIActivity' || exit 1
  input -d 0 keyevent BACK
  exit;;
 get) echo "$timeout"; exit;;
 set)
  case "$2" in 15|30|45) ;; *) exit 2;; esac
  umask 077
  mkdir -p "$D" && echo "$2" > "$D/new.$$" && mv -f "$D/new.$$" "$D/settings" || exit 1
  exit;;
 preview)
  [ ! -f disable ] && [ ! -f remove ] || exit 1
  am start --user 0 --display 0 -n io.github.bestoko.dds.power/.Menu --ez preview true --ei timeout "$timeout"
  exit $?;;
esac
pkg=io.github.bestoko.dds.power
file=/data/user/0/$pkg/files/choice
same_apk(){
 path=$(pm path --user 0 "$pkg" | head -1)
 [ -n "$path" ] && cmp -s menu.apk "${path#package:}"
}
if [ "$1" != menu ] && [ "$1" != short ]; then
 exec </dev/null >/dev/null 2>&1
 until [ "$(getprop sys.boot_completed)" = 1 ]; do sleep 2; done
 if ! same_apk; then
  pm install -r --user 0 -S "$(stat -c %s menu.apk)" < menu.apk || exit 1
  same_apk || exit 1
 fi
 chmod 755 keys || exit 1
 exec ./keys
fi
if [ "$1" = short ]; then echo short; exit; fi
fallback(){
 if [ "$2" = preview ]; then echo fallback; else input keyevent --longpress 26; fi
}
open_menu(){
 [ ! -f disable ] && [ ! -f remove ] && same_apk || { fallback "$@"; return; }
 if dumpsys window policy | grep 'showing=true' >/dev/null ||
    [ "$(am get-current-user)" != 0 ] ||
    ! dumpsys display | grep 'DisplayDeviceInfo{"HDMI' | grep 'state ON' >/dev/null; then
  fallback "$@"; return
 fi
 key=$(cat /proc/sys/kernel/random/uuid)
 [ -n "$key" ] || return

 am start --user 0 --display 0 -n "$pkg/.Menu" --es session "$key" --ei timeout "$timeout" || { fallback "$@"; return; }
 i=0
 while [ "$i" -lt 230 ]; do
  sleep 0.2
  i=$((i+1))
  [ -f "$file" ] || continue
  read -r nonce action < "$file" || continue
  [ "$nonce" = "$key" ] || continue
  [ ! -f disable ] && [ ! -f remove ] && same_apk || return
  if [ "$2" = preview ]; then echo "preview $action"; return; fi
  case "$action" in
   0) input keyevent 223 ;;
   1) svc power shutdown ;;
   2) svc power reboot ;;
   4) svc power reboot recovery ;;
   5) svc power reboot bootloader ;;
   6) svc power reboot fastboot ;;
   7) svc power reboot edl ;;
  esac
  return
 done
}
open_menu "$@"
