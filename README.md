# RG DDS Modules

简体中文 · [English](README_EN.md)

为 **ANBERNIC RG DDS** 制作的双屏主题、调色工具和电源菜单。三个模块可以单独安装。

| 模块 | 框架 | 适配范围 | 安装包 |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.3.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.3.2/DDS-Themes-v1.3.2.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.1.1/DDS-Color-v1.1.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.3 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.3/DDS-Power-v1.3.3.zip) |

从 [Releases](https://github.com/bestoko/RG-DDS-Modules/releases) 下载上表中的 APK 或 ZIP。GitHub 自动生成的 Source code 压缩包不能直接安装。每个版本附带 SHA-256 校验文件。

## 旧版迁移

本次统一 Android 包名并启用新的签名密钥。两个 KernelSU 模块 ID 保持不变。

| Module | Old Android package | New Android package | KernelSU ID |
| --- | --- | --- | --- |
| DDS-Themes 1.3.2 | `io.github.bestoko.ddsthemes` | `io.github.bestoko.dds.themes` | — |
| DDS-Color 1.1.1 | `io.toko.ddscolor` | `io.github.bestoko.dds.color` | `dds_color` |
| DDS-Power 1.3.3 | `io.github.bestoko.ddspower` | `io.github.bestoko.dds.power` | `dds_power` |

1. **Themes**：停用旧模块，安装新 APK，只启用新条目并重新勾选 RGCubeCS。重启并验证主题后，卸载旧 APK。
2. **Color 和 Power**：在 KernelSU 内直接覆盖安装对应 ZIP，再重启。请勿先卸载 Color，否则会删除调色存档。Power 开机会安装新菜单，Color 需要打开一次 WebUI 安装新控制器。
3. 确认双屏正常后，通过系统应用管理或 ADB 仅卸载表中的旧配套应用，保留 KernelSU 模块。

## DDS-Themes

在下屏打开 **掌机设置 → 显示 → 主题设置**。选择「原厂明亮」「原厂暗黑」或「赛博朋克」后，两块屏幕一起刷新。第三档替代原来的「系统」，使用黑黄青配色、网格背景和纯色控件。

<p>
  <img src="assets/themes-display.png" width="54%" alt="上屏主题选择与亮度">
  <img src="assets/themes-panel.png" width="43%" alt="下屏性能控制中心">
</p>

<details>
<summary>风扇曲线与快捷设置</summary>

<p>
  <img src="assets/themes-fan.png" width="54%" alt="风扇曲线">
  <img src="assets/themes-quick.png" width="43%" alt="快捷设置">
</p>

</details>

1. 安装 APK，在 LSPosed 或 Vector 中启用 **DDS-Themes**。
2. 作用域只选 **RGCubeCS**（`com.anbernic.control`），然后重启掌机。旧版 DDS Material 用户请先停用旧模块。
3. 若想恢复原来的跟随系统功能，请停用模块并重启。


## DDS-Color

用上屏的风景、色块和灰阶作参考，在下屏调节 RGB 增益与饱和度。**两屏共用一组参数**。截图能展示控制界面，实际颜色请看掌机屏幕。

<p>
  <img src="assets/color-preview.png" width="54%" alt="上屏调色参考图">
  <img src="assets/color-controls.png" width="43%" alt="下屏 RGB 和饱和度">
</p>

1. 在 KernelSU 中安装 ZIP 并重启。安装脚本会检查机型和固件 V1.6.27。
2. 打开模块 WebUI。首次打开会安装无桌面图标的下屏控制器 `io.github.bestoko.dds.color`。下屏不可用时选「本屏调节」。
3. 调节立即生效。点「保存配置」覆盖唯一存档，开机自动载入。下屏按两次 B 退出。
4. 停用前建议点「恢复默认」，这会将存档覆盖为 RGB 255/255/255、饱和度 100%。卸载脚本会尝试恢复默认并移除存档和自动安装的控制器。

## DDS-Power

在 KernelSU 中安装 ZIP 后重启。主用户解锁、开盖且双屏点亮时，长按电源键 **0.5 秒**。上屏说明各项操作，下屏用方向键或摇杆选择，A 确认，B 返回。合盖时拦截电源键，避免误唤醒。

<p>
  <img src="assets/power-help.png" width="54%" alt="上屏操作说明">
  <img src="assets/power-menu.png" width="43%" alt="下屏电源菜单">
</p>

- 默认选中休眠，选择后立即执行。关机和重启会进入确认页，默认选中确认。菜单在 45 秒后关闭。
- 模块会独占电源键，组合键行为可能变化。请先停用 DDS Power 2.0 或其他接管电源键的功能，包括 RG DDS ++ 的合盖保护。停用本模块并重启可恢复系统行为。
- 高级重启目标取决于固件。**EDL 可能导致持续黑屏并需要专用工具恢复。** 已验证菜单预览与按键导航，未逐项实测关机、休眠和高级重启。

## 相关项目

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) 可独立调节上下屏的拖影补偿。安装条件、实拍对比和下载见独立仓库。

[从源码构建](BUILD.md) · [反馈问题](https://github.com/bestoko/RG-DDS-Modules/issues)
