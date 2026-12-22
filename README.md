# RG DDS Modules

简体中文 · [English](README_EN.md)

为 **ANBERNIC RG DDS** 制作的双屏主题、调色工具、电源菜单和开机动画。各模块均可单独安装。

| 模块 | 框架 | 适配范围 | 安装包 |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.2/DDS-Themes-v1.4.2.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.3.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |
| [DDS 3DS Boot](KernelSU/DDS-3DSBoot/README.md) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) |

从 [Releases](https://github.com/bestoko/RG-DDS-Modules/releases) 下载上表中的 APK 或 ZIP。GitHub 自动生成的 Source code 压缩包不能直接安装。每个版本附带 SHA-256 校验文件。

## DDS-Themes

`io.github.bestoko.dds.themes`

**[v1.4.2](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-themes-v1.4.2)** 修复从下屏打开掌机设置并退出后，启动器背景音乐偶尔消失的问题。退出时会自动播放一秒静音音频，无需重新插拔 USB。

从下屏打开 **掌机设置 → 显示 → 主题设置**。三列按钮可直接切换双屏主题，重启后保留选择。

以下均为 RG DDS 实机截图，由 [DDS Shot](https://github.com/bestoko/DDS-Shot) 使用冰川白外壳合成。点击图片查看 2048 × 2160 原图。

| 星空 · Starfield | 终末地 |
| :---: | :---: |
| [![星空 · Starfield](assets/themes/starfield.png)](assets/themes/starfield.png) | [![终末地](assets/themes/endfield.png)](assets/themes/endfield.png) |

| 女神异闻录 3 Reload · P3R | 女神异闻录 5 皇家版 · P5R |
| :---: | :---: |
| [![女神异闻录 3 Reload · P3R](assets/themes/p3r.png)](assets/themes/p3r.png) | [![女神异闻录 5 皇家版 · P5R](assets/themes/p5r.png)](assets/themes/p5r.png) |

| 明日方舟 | 赛博朋克 |
| :---: | :---: |
| [![明日方舟](assets/themes/arknights.png)](assets/themes/arknights.png) | [![赛博朋克](assets/themes/cyberpunk.png)](assets/themes/cyberpunk.png) |

| 原厂明亮 | 原厂暗黑 |
| :---: | :---: |
| [![原厂明亮](assets/themes/light.png)](assets/themes/light.png) | [![原厂暗黑](assets/themes/dark.png)](assets/themes/dark.png) |

1. 安装 APK，在 LSPosed 或 Vector 中启用 **DDS-Themes**。
2. 作用域只选 **RGCubeCS**（`com.anbernic.control`），然后重启掌机。
3. 若想恢复原来的跟随系统功能，请停用模块并重启。

## DDS-Color

下载 [DDS-Color v1.3.1](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) · [安装与使用说明](KernelSU/DDS-Color/README.md)

**上屏看效果，下屏调参数。** 两屏共用一套配置。先试 **sRGB ＋ 自然 ＋ 强冷 ＋ 100%**。如果白色偏蓝，改用轻冷或中性。按 Y 打开帮助，调色时仍可看到参考图。点上屏图片可进入或退出全屏。

| 双屏实时预览 | 边看帮助边调色 |
| --- | --- |
| [![DDS-Color 双屏控制](assets/color-zh.png)](assets/color-zh.png) | [![帮助侧栏和实时预览](assets/color-help-zh.png)](assets/color-help-zh.png) |

画面由 [DDS Shot](https://github.com/bestoko/DDS-Shot) 在 RG DDS 上拍摄，使用冰川白外壳。截图展示操作界面，实际色彩请看掌机。

**实机研究 · V1.6.27 / SDR**

- 在这台机器上，系统鲜艳模式的饱和度增益为 **1.5 倍**，自然模式为 **1.0 倍**。下屏的饱和度滑块独立调节。设为 100% 会保留当前模式的效果。
- 两块屏的高通 QDCM 色彩配置文件均包含 P3、sRGB、Native 和 HDR。我们核对了系统合成器和高通驱动，切换 P3 与 sRGB 时，两屏的硬件色域查找表都会改变。模块无需改写厂商文件。
- 两种色域的 Gamma 查找表相同。v1.3.1 未提供 Gamma 调节，也未用色度计验证面板的实际 Gamma。

## DDS-Power

`io.github.bestoko.dds.power` · KernelSU ID `dds_power`

在 KernelSU 中安装 ZIP 后重启。主用户解锁、开盖且双屏点亮时，长按电源键 **0.5 秒**。上屏说明各项操作，下屏用方向键或摇杆选择，A 确认，B 返回。合盖时拦截电源键，避免误唤醒。

<p>
  <img src="assets/power-help.png" width="54%" alt="上屏操作说明">
  <img src="assets/power-menu.png" width="43%" alt="下屏电源菜单">
</p>

- 默认选中休眠，选择后立即执行。关机和重启会进入确认页，默认选中确认。在模块 WebUI 可选 15、30 或 45 秒后关闭，默认 45 秒，选择后自动保存。
- 菜单和 WebUI 跟随系统语言，中文系统显示中文，其他语言显示英文。WebUI 可安全预览双屏菜单，不执行电源操作。主菜单或 WebUI 双按 B 或按 X 退出，子页面按 B 返回。
- 模块会独占电源键，组合键行为可能变化。请先停用其他接管电源键的功能。停用本模块并重启可恢复系统行为。
- 高级重启目标取决于固件。**EDL 可能导致持续黑屏并需要专用工具恢复。** 已验证菜单预览与按键导航，未逐项实测关机、休眠和高级重启。

## DDS 3DS Boot

[下载 DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · [安装与卸载](KernelSU/DDS-3DSBoot/README.md)

上屏的 3DS 标志随红色波纹入场，下屏的 Nintendo 标志淡入后保持静止。两屏画面均等比放大 3 倍，无裁切。

| 上屏 · 1200 × 720 | 下屏 · 960 × 720 |
| :---: | :---: |
| ![上屏](assets/3dsboot/top.png) | ![下屏](assets/3dsboot/bottom.png) |

> **为什么开机时仍会看到 ANBERNIC？**
> 通电后的首屏由 UEFI 绘制，此时 Android 和 KernelSU 尚未启动。模块只能覆盖 Android 开机动画。**直接替换 UEFI 分区内的 Logo 可能导致固件校验失败，设备无法启动。** 安装本模块无需刷写 UEFI。

## 相关项目

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) 可独立调节上下屏的拖影补偿。安装条件、实拍对比和下载见独立仓库。

[从源码构建](BUILD.md) · [反馈问题](https://github.com/bestoko/RG-DDS-Modules/issues)
