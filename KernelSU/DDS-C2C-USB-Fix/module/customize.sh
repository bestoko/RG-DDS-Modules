[ "$(getprop ro.product.model)" = "RG DDS" ] || abort "RG DDS only"
[ -e "/sys/class/usb_role/a600000.ssusb-role-switch/role" ] || abort "USB role switch node not found"
[ -d "/sys/class/typec/port0" ] || abort "Type-C port0 not found"
set_perm "$MODPATH/service.sh" 0 0 0755
set_perm "$MODPATH/action.sh" 0 0 0755
set_perm "$MODPATH/uninstall.sh" 0 0 0755
