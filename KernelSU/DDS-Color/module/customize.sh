[ "$(getprop ro.product.model)" = "RG DDS" ] && [ "$(getprop ro.build.display.id)" = V1.6.27 ] || abort "Requires RG DDS V1.6.27"
set_perm_recursive "$MODPATH" 0 0 0755 0644
set_perm "$MODPATH/service.sh" 0 0 0755
ui_print "下屏控制器将在首次打开 WebUI 时安装"
