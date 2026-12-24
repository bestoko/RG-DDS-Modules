# DDS-PowerGuard v1.0

`io.github.bestoko.dds.powerguard`

[下载 APK 和 SHA-256 校验文件](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-powerguard-v1.0)

通过下拉快捷磁贴一键忽略**亮屏状态下短按电源键息屏**，防止侧躺游玩时误触机身右侧电源键导致突然息屏中断游戏。支持中英文界面，已通过 **ANBERNIC RG DDS（Android 16）** 真机验证。

## 功能特点

- **快捷磁贴一键开关**：游玩前下拉点亮 **电源防误触** 磁贴，游玩结束后再次点击即可恢复默认行为；App 内也可直接查看模块激活状态与本次开机拦截次数。
- **仅忽略亮屏短按**：在 `PhoneWindowManager` / `PowerManagerService` 睡眠入口处仅拦截 `GO_TO_SLEEP_REASON_POWER_BUTTON`，零闪屏、不中断游戏。
- **保留长按电源菜单**：不拦截原始按键与长按手势，可与 **DDS-Power** 等长按电源菜单模块共存并正常呼出。
- **合盖息屏不受影响**：霍尔开关走独立事件路径（`GO_TO_SLEEP_REASON_LID_SWITCH`），合盖仍正常息屏。
- **息屏按电源键正常亮屏**：息屏状态下短按电源键走唤醒路径，正常亮屏且不卡键。
- **零后台常驻 · 重启自动复位**：不依赖后台常驻服务，设备重启后自动恢复为关闭状态，防止忘记关闭。

## 安装与使用

1. 安装 **DDS-PowerGuard-v1.0.apk**。
2. 在 **LSPosed** 或 **Vector** 中启用 **DDS-PowerGuard**，作用域**仅勾选系统框架（`android`）**，然后重启设备。
3. 重启后打开 **DDS-PowerGuard** 确认状态为 **防误触已关闭**（模块已激活），点击 **添加到下拉磁贴**（或手动下拉通知栏编辑面板，将 **电源防误触** 磁贴拖入快捷面板）。
4. 玩游戏前下拉点亮 **电源防误触** 磁贴即可忽略亮屏短按；打完游戏再次点击磁贴恢复。

## 从源码构建

在本目录（`LSPosed/DDS-PowerGuard`）下使用 Gradle 9.x / Android Studio 与 Android SDK（`compileSdk 37` / `targetSdk 36`）构建：

```bash
gradle :app:assembleRelease
```

输出 APK 位于 `app/build/outputs/apk/release/app-release.apk`。

---

## English

[Download APK and SHA-256 checksum](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-powerguard-v1.0)

Adds a Quick Settings tile that ignores accidental **short-press Power sleep while the screen is on**, preventing unexpected screen-offs when holding or lying on your side with the **ANBERNIC RG DDS (Android 16)**.

### Features

- **One-tap Quick Settings tile**: Toggle **PowerGuard** on before gaming and off afterward. The companion app shows live hook status, blocked press counter, and a one-tap button to add the tile (Android 13+).
- **Short-press sleep only**: Hooks only power-button sleep (`GO_TO_SLEEP_REASON_POWER_BUTTON`) inside `PhoneWindowManager` / `PowerManagerService` — zero flicker, zero game interruption.
- **Keeps long-press power menu**: Raw key dispatch and long-press gestures are untouched, so **DDS-Power** and other long-press power menus continue working normally.
- **Lid-close sleep untouched**: Hall-sensor lid sleep (`GO_TO_SLEEP_REASON_LID_SWITCH`) works as normal.
- **Wake via Power untouched**: Pressing Power while the screen is off wakes the device normally without stuck keys.
- **Zero background service & reboot reset**: No persistent app process; resets to Off automatically on every reboot.

### Installation and usage

1. Install **DDS-PowerGuard-v1.0.apk**.
2. Enable **DDS-PowerGuard** in **LSPosed** or **Vector**, select only **System Framework (`android`)**, and reboot.
3. Open **DDS-PowerGuard** to verify the hook is active, then tap **Add Quick Settings Tile** (or drag the **PowerGuard** tile into your Quick Settings panel manually).
4. Tap the **PowerGuard** tile before playing to ignore short-press Power sleep, and tap it again when finished.

### Build from source

Build from `LSPosed/DDS-PowerGuard` using Gradle 9.x / Android Studio and Android SDK (`compileSdk 37` / `targetSdk 36`):

```bash
gradle :app:assembleRelease
```
