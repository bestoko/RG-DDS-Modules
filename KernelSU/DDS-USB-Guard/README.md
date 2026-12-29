# DDS USB Guard

简体中文 · [English](README_EN.md)

RG DDS 连接电脑后，如果 USB 2.0 标准数据口已完成配置，掌机输入限流仍停在 100 mA，模块会尝试调至 500 mA。保留有线 ADB，游戏时仍可能掉电。

[v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip.sha256)

## 安装与使用

1. 在 ANBERNIC RG DDS 的 KernelSU Next 模块页安装上方 ZIP，重启掌机。
2. 用数据线连接电脑，模块会自动检测。运行 `adb shell su -c "cat /data/adb/modules/dds_usb_guard/status.txt"` 查看最近一次处理状态。运行 `adb shell cat /sys/class/power_supply/usb/input_current_limit` 查看实时限流值，单位为 µA。
3. 可选的熄屏计时器默认关闭。点击模块的「操作」按钮启动一次性 15 分钟倒计时，再点一次取消。到时若 Azahar Plus 仍在前台，即使正在操作也会熄屏。
4. 如需恢复原状，在 KernelSU Next 停用或卸载模块并重启。

## 适用范围与实测

仅处理设备路径与测试机一致、已完成配置的 USB 2.0 High-Speed 标准数据口（SDP）连接。模块会检查电压、温度、电池状态和电流上限，不申请 PD，不修改电脑端口，不对其他连接类型强制提流。若保护条件触发，待状态恢复正常后可重新插拔数据线。

在《逆转裁判5》同一对白场景中，启用前测量 60 秒，启用后测量 180 秒。USB 平均输入从 70 mA 升至 447 mA，电池平均净放电从 1,281 mA 降至 767 mA。实际效果受线材、电脑接口和游戏负载影响。

从源码打包时，将 `module/` 内的四个文件直接放在 ZIP 根目录，保留 LF 换行。
