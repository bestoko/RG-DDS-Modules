# DDS-PlayDS v2.0

[简体中文](README.md) · [English](README_EN.md) · [v2.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip.sha256)

新增手柄声明，保留定位和摄像头声明，改善 Google Play 对 RG DDS 的兼容性判断。声明对所有应用生效，无法提供真实摄像头或 GPS。依赖这些硬件的应用仍可能无法运行。

**RG DDS 实测**：安装模块并重启后，已加入对应测试计划的账号可通过 Google Play 商店正常下载并安装 [WatermelonDS](https://github.com/SapphireRhodonite/WatermelonDS) 和 [SeedlessDS](https://github.com/SapphireRhodonite/SeedlessDS) 的抢先体验版。

在 KernelSU Next 中安装 ZIP 并重启。v1 用户可直接覆盖升级。若商店仍显示不兼容，可仅清除 Google Play 商店缓存后重新打开。停用或卸载模块并重启即可撤销声明。

默认声明手柄、定位、网络定位、任意摄像头、后置摄像头和自动对焦。可用 root 编辑 `/data/adb/dds_playds.conf`（UTF-8、LF，每行一项），再重新安装 ZIP 并重启。

- `camera=0` 关闭整组摄像头声明。
- `front=1` 增加前置摄像头声明，仅在摄像头组开启时生效。
- `gps=1` 增加 GPS 声明。

后两项默认关闭。删除配置文件并重装、重启可恢复默认值。卸载不会删除自建配置。
