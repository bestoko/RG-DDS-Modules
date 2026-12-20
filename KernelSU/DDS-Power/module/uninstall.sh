if [ -f "${0%/*}/menu.apk" ]; then
 pkg=io.github.bestoko.dds.power
 path=$(pm path --user 0 "$pkg" | head -1)
 cmp -s "${0%/*}/menu.apk" "${path#package:}" && pm uninstall "$pkg"
fi
