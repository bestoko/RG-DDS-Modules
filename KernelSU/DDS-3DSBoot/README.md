# DDS 3DS Boot

简体中文 · [English](README_EN.md)

[下载 DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · Toko · `dds_anmboot`

上屏的 3DS 标志随红色波纹入场，下屏的 Nintendo 标志淡入后保持静止。两屏画面均等比放大 3 倍，无裁切。

| 上屏 · 1200 × 720 | 下屏 · 960 × 720 |
| :---: | :---: |
| ![上屏](../../assets/3dsboot/top.png) | ![下屏](../../assets/3dsboot/bottom.png) |

<details><summary>上屏入场实机截图</summary>

![上屏入场实机截图](../../assets/3dsboot/intro.png)

</details>

> **为什么开机时仍会看到 ANBERNIC？**
> 通电后的首屏由 UEFI 绘制，此时 Android 和 KernelSU 尚未启动。模块只能覆盖 Android 开机动画。**直接替换 UEFI 分区内的 Logo 可能导致固件校验失败，设备无法启动。** 安装本模块无需刷写 UEFI。

## 安装与卸载

适用于 RG DDS V1.6.27，已在 KernelSU Next 上验证。机型或固件版本不匹配时跳过运行。

1. 在 KernelSU 管理器中安装 **DDS-3DSBoot-v1.0.zip**，然后重启。
2. 如需恢复原厂动画，禁用或卸载 DDS 3DS Boot 后重启。

原厂动画在后台继续播放。模块收到系统退出信号后关闭，最长运行 16 秒。若动画或系统未正常完成启动，模块将保持禁用，可重新安装再试。

## 构建

准备 Android SDK 36、Build Tools 35.0.0、JDK 17+ 和 Python 3，设置 ANDROID_HOME，在模块目录运行 `./build.ps1` → `out/DDS-3DSBoot-v1.0.zip`
