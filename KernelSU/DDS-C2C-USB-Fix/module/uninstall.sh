#!/system/bin/sh
MODDIR="${0%/*}"
if [ -f "$MODDIR/service.pid" ]; then
  pid="$(cat "$MODDIR/service.pid" 2>/dev/null)"
  [ -n "$pid" ] && kill "$pid" 2>/dev/null
  rm -f "$MODDIR/service.pid"
fi
