# Azahar 简中补全 v1.0

[下载 APK 和 SHA-256 校验文件](https://github.com/bestoko/RG-DDS-Modules/releases/tag/azaharcn-v1.0)

补全游戏中按返回键打开的侧栏及其子菜单，涵盖副屏管理、多人联机、组合键、画面放大等。另含模组、手柄映射、更新和权限提示等译文。仅修改模拟器界面，不翻译游戏内容。

| 应用 | LSPosed 作用域 | 核对资源的版本 |
| --- | --- | --- |
| AzaharPlus | `io.github.lime3ds.android` | `cf9068844-vanilla` |
| Azahar RF | `io.github.rfandango.azahar` | `333d9c782-vanilla` |

1. 在 Android 11 或更高版本上安装 APK，在 LSPosed 或 Vector 中启用 **Azahar 简中补全**。
2. 仅勾选上表中已安装的目标应用，将模拟器界面语言设为简体中文。
3. 保存游戏进度，完全退出并重新打开模拟器。进入游戏后按返回键，检查“副屏管理”和“多人联机”等菜单项。

已核对上述安装包的资源和格式参数，尚未真机启用验证。其他版本可能有未覆盖的文字。停用模块后重启模拟器即可恢复原界面。

维护译文时编辑 [zh.tsv](zh.tsv)，每行用一个制表符分隔资源名和译文，保留原文中的格式参数。按[构建说明](../../BUILD.md)在仓库根目录运行 `./build.ps1 AzaharCN`。

## English

[Download APK and SHA-256 checksum](https://github.com/bestoko/RG-DDS-Modules/releases/tag/azaharcn-v1.0)

Adds Simplified Chinese translations to the in-game drawer, secondary display controls, multiplayer, mods and settings. Game content is unchanged.

Install on Android 11 or later, enable the module in LSPosed or Vector and select the installed packages listed above. Set the emulator language to Simplified Chinese. Save your game and restart the emulator. Press Back during gameplay to check the drawer.

Resource names and format arguments were checked against the builds listed above. On-device behavior remains unverified. See [build instructions](../../BUILD.md).
