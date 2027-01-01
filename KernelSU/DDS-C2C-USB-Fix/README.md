# DDS C2C USB Fix

简体中文 · [English](README_EN.md)

修复 RG DDS 使用双 Type-C（C2C）数据线连接不支持 USB-PD 的电脑主板 C 口时只能充电、无法自动建立 MTP / ADB 连接（甚至触发 Windows 端口重置失败 Code 43）的问题。插纯充电头时会自动恢复低功耗状态，不影响 OTG 与 A2C 连接。

[v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip.sha256)

## 解决什么问题

RG DDS 通过 C2C 线连接不支持 USB-PD 的台式机主板 Type-C 口时，虽然 Type-C 已识别出 `port0-partner` 且角色为 `sink / device`，但底层的 `/sys/class/usb_role/a600000.ssusb-role-switch/role` 会卡在 `none`，DWC3 控制器未唤醒，导致电脑无法识别 MTP / ADB，部分主板上还会让 SuperSpeed 端口超时报 Code 43（`USB\RESET_FAILURE`）。

本模块在检测到该异常状态约 1 秒后自动切换 `usb_role` 为 `device`，使掌机迅速以 USB 3.2（`super-speed-plus`）完成枚举；如果 3.5 秒内无主机响应（例如接入纯 Type-C 充电头或充电宝），会自动写回 `none` 让 DWC3 回到低功耗休眠。

## 安装与使用

1. 在 ANBERNIC RG DDS 的 KernelSU Next 模块页安装上方 ZIP，重启掌机。
2. 直接使用 C2C 数据线连接电脑主板 Type-C 口，约 1–2 秒即可自动识别文件传输与有线 ADB。
3. 点击模块的「操作」按钮可查看后台运行状态、当前 Type-C 角色与 UDC 速率，若当前正卡在 `none` 也会立即手动探测一次。
4. 也可运行 `adb shell su -c "cat /data/adb/modules/dds_c2c_usb_fix/status.txt"` 查看最近一次状态记录。
5. 如需恢复原状，在 KernelSU Next 停用或卸载模块并重启。

## 适用范围与特性

- 仅针对 `ro.product.model = RG DDS` 生效，不修改系统分区，不修改电脑端驱动，可与 **DDS USB Guard** 正常共存。
- 未插线时仅使用 shell 内置判断每秒轮询一次，无子进程创建；已正常建立的 A2C、带 PD 电脑或 OTG 外设连接不会被干预。
- 直接跳过 `[DCP]` 与 `[PD_PPS]` 充电头；对无数据能力的纯 Type-C 充电头单次插拔最多探测一次并自动恢复 `none`。

从源码打包时，将 `module/` 内的五个文件直接放在 ZIP 根目录，保留 LF 换行。
