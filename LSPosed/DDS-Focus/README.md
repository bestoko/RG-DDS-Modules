# DDS-Focus v1.0

简体中文 · [English](README_EN.md)

[DDS-Focus-v1.0.apk](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-focus-v1.0/DDS-Focus-v1.0.apk) · `io.github.bestoko.dds.focus`

在下屏触摸并关闭安伯尼克快捷菜单后，方向键和确认键有时会操作游戏背后的桌面，甚至误开其他应用。DDS-Focus 会在两屏前台任务未变时，将手柄输入还给上屏游戏。

安装 APK，在 LSPosed 或 Vector 中启用 **DDS-Focus**，作用域只勾选 **RGCubeCS**（`com.anbernic.control`），重启掌机即可，无需设置。

原本就在操作下屏时，焦点留在下屏。锁屏、息屏或任一屏幕的前台任务 ID、顶层组件发生变化时，跳过恢复。模块无法识别同一任务内的主动焦点切换。停用模块并重启即可回退。

已在 ANBERNIC RG DDS 上使用模拟手柄输入验证，测试组合为 RGCubeCS 1.0.41_261211 和 SeedlessDS 1.1.9。其他版本尚未测试。

按照 [BUILD.md](../../BUILD.md) 配置环境，在仓库根目录运行 `./build.ps1 Focus`。可用 `adb logcat -s DDS-Focus` 查看日志。
