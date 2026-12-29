[ "$(getprop ro.product.model)" = "RG DDS" ] || abort "RG DDS only"
set_perm "$MODPATH/service.sh" 0 0 0755
set_perm "$MODPATH/action.sh" 0 0 0755
