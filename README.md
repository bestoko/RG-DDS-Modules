# RG DDS Modules

简体中文 · [English](README_EN.md)

> [!IMPORTANT]
> 本仓库的 **KernelSU 和 LSPosed 模块均需要 Root 权限**。如需为 RG DDS 获取 Root 权限，请参考 [RG-DDS-Root 教程](https://github.com/bestoko/RG-DDS-Root)。

为 **ANBERNIC RG DDS** 制作的双屏主题、手柄焦点恢复、电源防误触、调色工具、Google Play 兼容性、电源菜单、开机动画和 Azahar 简中补全模块。各模块均可单独安装。

| 模块 | 框架 | 适配范围 | 安装包 |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.2/DDS-Themes-v1.4.2.apk) |
| [DDS-PowerGuard](LSPosed/DDS-PowerGuard) | LSPosed | RG DDS · Android 16 · 系统框架 (`android`) | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-powerguard-v1.0/DDS-PowerGuard-v1.0.apk) |
| [DDS-Focus](LSPosed/DDS-Focus/README.md) | LSPosed | RGCubeCS 1.0.41_261211 | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-focus-v1.0/DDS-Focus-v1.0.apk) |
| [Azahar 简中补全](LSPosed/AzaharCN) | LSPosed | AzaharPlus · Azahar RF | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/azaharcn-v1.0/AzaharCN-v1.0.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.3.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |
| [DDS-PlayDS](KernelSU/DDS-PlayDS/README.md) | KernelSU | RG DDS · Android 16 · KernelSU Next | [v2.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip) |
| [DDS USB Guard](KernelSU/DDS-USB-Guard/README.md) | KernelSU | RG DDS · KernelSU Next · USB 2.0 SDP | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) |
| [DDS C2C USB Fix](KernelSU/DDS-C2C-USB-Fix/README.md) | KernelSU | RG DDS · KernelSU Next · 无 PD 的 USB-C 主机 | [v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) |
| [DDS 3DS Boot](KernelSU/DDS-3DSBoot/README.md) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) |
| [Azahar 3DS 游戏补丁](Azahar-3DS-Patches) | Azahar Plus | 逆转裁判 123 合集、4、5、6 · 高清文字 | [分作下载与安装](Azahar-3DS-Patches/Ace-Attorney) |
| [DDS-Eden-Duo-Companions](DDS-Eden-Duo-Companions) | Eden Duo | 15 款 Switch 游戏（伴侣包简中/4:3 修复 + 文本锐化） | [目录下载](DDS-Eden-Duo-Companions) |

从 [Releases](https://github.com/bestoko/RG-DDS-Modules/releases) 下载上表中的 APK 或模块 ZIP。逆转裁判高清文字补丁请从表中对应目录下载。GitHub 自动生成的 Source code 压缩包不能直接安装。每个版本附带 SHA-256 校验文件。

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

## DDS-PowerGuard

`io.github.bestoko.dds.powerguard` · [安装与使用说明](LSPosed/DDS-PowerGuard/README.md)

通过下拉快捷磁贴一键忽略**亮屏短按电源键息屏**，防止侧躺游玩时误触机身右侧电源键导致突然息屏。已通过 **RG DDS（Android 16）** 真机验证。

- **只拦亮屏短按，保留长按菜单**：仅拦截短按电源键触发的息屏请求，不接管原始按键与长按手势，可与 **DDS-Power** 电源菜单模块正常共存。
- **不影响合盖与亮屏**：合盖息屏（霍尔开关）与息屏状态下按电源键亮屏均保持原生行为，不会卡键。
- **零后台常驻**：通过系统有序广播与 `system_server` 实时通信，支持中英文界面，重启后自动复位为关闭状态。

1. 安装 [DDS-PowerGuard-v1.0.apk](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-powerguard-v1.0/DDS-PowerGuard-v1.0.apk)，在 LSPosed 或 Vector 中启用 **DDS-PowerGuard**。
2. 作用域只选 **系统框架**（`android`），然后重启掌机。
3. 打开 **DDS-PowerGuard** 确认模块已激活，点击 **添加到下拉磁贴**（或从下拉编辑栏手动拖入 **电源防误触** 磁贴）。
4. 游玩前下拉点亮磁贴即可忽略亮屏短按，游玩后再次点击磁贴恢复。

## DDS-Focus

`io.github.bestoko.dds.focus` · [安装与使用说明](LSPosed/DDS-Focus/README.md)

在下屏触摸并关闭安伯尼克快捷菜单后，方向键和确认键有时会操作游戏背后的桌面，甚至误开其他应用。DDS-Focus 会在两屏前台任务未变时，将手柄输入还给上屏游戏。

安装 APK，在 LSPosed 或 Vector 中启用 **DDS-Focus**，作用域只勾选 **RGCubeCS**（`com.anbernic.control`），重启掌机即可，无需设置。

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

## DDS-PlayDS

`dds_playds` · [v2.0](KernelSU/DDS-PlayDS/README.md)

新增手柄声明，保留定位和摄像头声明，改善 Google Play 对 RG DDS 的兼容性判断。声明对所有应用生效，无法提供真实摄像头或 GPS。依赖这些硬件的应用仍可能无法运行。

**RG DDS 实测**：安装模块并重启后，已加入对应测试计划的账号可通过 Google Play 商店正常下载并安装 [WatermelonDS](https://github.com/SapphireRhodonite/WatermelonDS) 和 [SeedlessDS](https://github.com/SapphireRhodonite/SeedlessDS) 的抢先体验版。

## DDS USB Guard

[v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) · [安装说明](KernelSU/DDS-USB-Guard/README.md)

RG DDS 连接电脑后，如果 USB 2.0 标准数据口已完成配置，掌机输入限流仍停在 100 mA，模块会尝试调至 500 mA。保留有线 ADB，游戏时仍可能掉电。

## DDS C2C USB Fix

[v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) · [安装说明](KernelSU/DDS-C2C-USB-Fix/README.md)

修复 RG DDS 使用双 Type-C（C2C）数据线连接不支持 USB-PD 的电脑主板 C 口时只能充电、无法自动建立 MTP / ADB 连接（甚至触发 Windows 端口重置失败 Code 43）的问题。检测到角色卡在 `none` 后自动切换为 `device` 恢复 USB 3.2 连接；插纯充电头时会自动恢复低功耗状态，不影响 A2C 与 OTG。

## DDS 3DS Boot

[下载 DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · [安装与卸载](KernelSU/DDS-3DSBoot/README.md)

上屏的 3DS 标志随红色波纹入场，下屏的 Nintendo 标志淡入后保持静止。两屏画面均等比放大 3 倍，无裁切。

| 上屏 · 1200 × 720 | 下屏 · 960 × 720 |
| :---: | :---: |
| ![上屏](assets/3dsboot/top.png) | ![下屏](assets/3dsboot/bottom.png) |

> **为什么开机时仍会看到 ANBERNIC？**
> 通电后的首屏由 UEFI 绘制，此时 Android 和 KernelSU 尚未启动。模块只能覆盖 Android 开机动画。**直接替换 UEFI 分区内的 Logo 可能导致固件校验失败，设备无法启动。** 安装本模块无需刷写 UEFI。

## 逆转裁判 123 合集、4、5、6 · RG DDS 实机对比

Azahar Plus，3 倍内部分辨率。每组仅切换自定义纹理，点击图片可查看原始 PNG。

| 游戏 | 关闭补丁 · Before | 开启补丁 · After |
| --- | --- | --- |
| **123 合集**<br>上屏对白 | [![AA123 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-off.png) | [![AA123 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-on.png) |
| **123 合集**<br>证物说明 | [![AA123-record · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-off.png) | [![AA123-record · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-on.png) |
| **4**<br>上屏对白 | [![AA4 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-off.png) | [![AA4 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-on.png) |
| **5**<br>上屏对白 | [![AA5 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-off.png) | [![AA5 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-on.png) |
| **6**<br>下屏设置 | [![AA6 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-off.png) | [![AA6 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-on.png) |

## DDS-Eden-Duo-Companions

为 **RG DDS** 上运行 **Eden Duo**（`dev.igawa6.edenduo`）整理的 **15 款 Switch 游戏** 下屏伴侣包简中/4:3 比例修复成品，以及针对上屏 `1200 × 720` 小屏优化的中文文本锐化与显示增强配置。每个游戏目录均附带 `SHA256SUMS.txt` 校验文件。

| 游戏 | Title ID | 适配版本 | 目录 | 伴侣包汉化 / 比例 / 渲染修复 | 文本显示增强 |
| --- | --- | --- | --- | --- | --- |
| 塞尔达传说：旷野之息 | `01007EF00011E000` | v1.9.0 / v1.6.0 + DLC | [Breath-of-the-Wild](DDS-Eden-Duo-Companions/Breath-of-the-Wild) | 补全 219 处 UI/状态与 16 座 DLC 神庙简中、修复 35 个英文任务名；独立配置修复白水与泛光过曝（`gpu_accuracy=1` + `use_reactive_flushing` + `fix_bloom_effects`） | `DDS_TextSharpen_BOTW.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 塞尔达传说：王国之泪 | `0100F2C0115B6000` | v1.4.3 | [Tears-of-the-Kingdom](DDS-Eden-Duo-Companions/Tears-of-the-Kingdom) | 汉化 45 项法语装备/料理效果、修复 38 处鱼类裸 ID、补全序章大师之剑与新式英杰服等 15 个缺失 ID 别名 | `DDS_TextSharpen_TOTK.fx`（Bicubic + 关闭 SMAA + 青色细体微调 CAS） |
| 暗黑破坏神 III：永恒珍藏版 | `01001B300B9BE000` | v2.7.7 / v2.7.6 | [Diablo-III](DDS-Eden-Duo-Companions/Diablo-III) | 修复简中 AOC DLC 挂载（`CPKs/zhCN → aoc:ztCN`、`|zhCN → |ztCN`），直读官方简中装备/词缀/技能/任务/地名库，并补全 552 条 UI/属性/部位/难度词条 | `DDS_TextSharpen_D3.fx`（Bicubic + 关闭 SMAA + 全彩暗底保色提亮与笔画强化） |
| 马力欧卡丁车 8 豪华版 | `0100152000022000` | v4.0.1 / v4.0.0 / v3.0.3 | [Mario-Kart-8-Deluxe](DDS-Eden-Duo-Companions/Mario-Kart-8-Deluxe) | 原 `1240 × 1080` 重构为 4:3 `1440 × 1080`；补全 62 处英文 UI、`.so` `USen→CNzh`、补齐 65,487 字形分页中文字库 | `DDS_TextSharpen_MK8.fx`（Bicubic + 关闭 SMAA + 亮色 UI 锐化） |
| 塞尔达传说：织梦岛 | `01006BB00C6F0000` | v1.0.1 / v1.0.0 | [Links-Awakening](DDS-Eden-Duo-Companions/Links-Awakening) | 修复 `CN/CNch` MSBT 误判回退英文的 Bug，补全 54 个可湖霖岛地名/迷宫（2,369 条）与 4 个页标题简中；附带 `No-DOF-Blur` 去移轴模糊补丁（`load/` 目录） | `DDS_TextSharpen_LA.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 塞尔达传说：智慧的再现 | `01008CF01BAAC000` | v1.1.0 | [Echoes-of-Wisdom](DDS-Eden-Duo-Companions/Echoes-of-Wisdom) | 原伴侣包已原生支持官方简中与 4:3（本目录仅提供文本增强配置） | `DDS_TextSharpen_EOW.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 以撒的结合：胎衣+ | `010021C000B6A000` | v1.7.9b | [Binding-of-Isaac](DDS-Eden-Duo-Companions/Binding-of-Isaac) | 原伴侣包（`.zh.2`）已完整简中与 4:3（本目录仅提供文本增强配置） | `DDS_TextSharpen_Isaac.fx`（Bicubic + 关闭 SMAA + 暗色界面提亮 CAS） |
| 星之卡比 Wii 豪华版 | `01006B601380E000` | v1.0.0 | [Kirby-Return-to-Dream-Land-Deluxe](DDS-Eden-Duo-Companions/Kirby-Return-to-Dream-Land-Deluxe) | 原伴侣包已完整简中与 4:3（本目录仅提供文本增强配置） | `DDS_TextSharpen_Kirby.fx`（Bicubic + 关闭 SMAA + 亮色 UI 锐化） |
| 宝可梦 晶灿钻石 / 明亮珍珠 | `0100000011D90000`<br>`010018E011D92000` | v1.3.0 | [Pokemon-BDSP](DDS-Eden-Duo-Companions/Pokemon-BDSP) | 原双版本伴侣包已内置简繁中文与 4:3（本目录提供双版本文本增强配置） | `DDS_TextSharpen_BDSP.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 宝可梦 剑 / 盾 | `0100ABF008968000`<br>`01008DB008C2C000` | v1.3.2 | [Pokemon-Sword-Shield](DDS-Eden-Duo-Companions/Pokemon-Sword-Shield) | 补全双版本伴侣包 15 个英文页面标题为简中 | `DDS_TextSharpen_SwSh.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 宝可梦 朱 / 紫 | `0100A3D008C5C000`<br>`01008F6008C5E000` | v3.0.1 / v3.0.0 | [Pokemon-Scarlet-Violet](DDS-Eden-Duo-Companions/Pokemon-Scarlet-Violet) | 原双版本伴侣包已内置简中与 4:3（本目录提供双版本文本增强配置） | `DDS_TextSharpen_SV.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |
| 宝可梦传说 Z-A | `0100F43008C44000` | v2.0.2 | [Pokemon-Legends-ZA](DDS-Eden-Duo-Companions/Pokemon-Legends-ZA) | 补全 18 个法语页面标题为官方简中术语（需启用游戏 **v2.0.2** 更新） | `DDS_TextSharpen_ZA.fx`（Bicubic + 关闭 SMAA + 汉字微对比度 CAS） |

**安装与使用说明**

1. **安装下屏伴侣包**：仅提供文本增强配置的目录请跳至第 2 步。下载对应游戏目录中的 `*.dsmod.zip`，在 Eden Duo 中导入并启用该伴侣包（如先前已安装同款原版伴侣包，请先移除或覆盖）。
2. **安装文本显示增强**：将对应游戏目录下的 `post_shaders/`、`post_presets/` 与 `config/custom/` 复制合并到设备的 `/sdcard/Android/data/dev.igawa6.edenduo/files/` 目录中。
3. **手动配置（可选）**：若不想覆盖已有的单游戏 `.ini` 配置，只需复制 `post_shaders/` 和 `post_presets/`，然后在 Eden Duo 中长按对应游戏 → **独立设置 → 图形**，将缩放滤镜设为 **Bicubic**、抗锯齿设为 **无（None）**，并在后处理着色器中启用对应的 `DDS_TextSharpen_*` 预设。
4. **参数微调**：可在 Eden Duo 的后处理着色器菜单中直接拖动滑块调节 `TextSharpness`、`StrokeContrast` / `StrokeBoldness`、`TextLift` 等参数；停用后处理着色器即可恢复原样。

> 独立配置默认关闭全局的 `NearestNeighbor` 缩放与 `SMAA` 抗锯齿，以避免 `1280 × 720 → 1200 × 720` 横向缩放抽列造成汉字断笔和细笔画发虚。暗黑破坏神 III 伴侣包通过 `aoc:` 自动挂载官方简体中文语言包 DLC（`01001B300B9BF00B`），请确保游戏已安装/整合简中语言包 DLC。

## 相关项目

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) 可独立调节上下屏的拖影补偿。安装条件、实拍对比和下载见独立仓库。

[从源码构建](BUILD.md) · [反馈问题](https://github.com/bestoko/RG-DDS-Modules/issues)
