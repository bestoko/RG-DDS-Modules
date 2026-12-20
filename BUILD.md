# 从源码构建 / Build from source

[English](#english)

使用 Windows、PowerShell 7、JDK 17 或更新版本、Android SDK Platform 36 和 Build Tools 35.0.0。设置 `ANDROID_HOME` 和 `DDS_KEYSTORE`（自己的单密钥签名库绝对路径）。默认交互输入密码，自动构建可传入环境变量 `DDS_STORE_PASS`。请勿把签名文件或密码提交到仓库。

在仓库根目录运行对应命令。自编译 APK 与发布版签名不一致时，需先卸载旧应用或配套控制器。先停用相关模块并备份设置。

| 命令 / Command | 额外依赖 / Additional requirements | 输出 / Output |
| --- | --- | --- |
| `./build.ps1 Themes` | Xposed API 82 (automatic download with SHA-256 check) | `LSPosed/DDS-Themes/DDS-Themes.apk` |
| `./build.ps1 Color` | Python 3 | `KernelSU/DDS-Color/DDS-Color-v1.1.1.zip` |
| `./build.ps1 Power` | ADB, RG DDS, WSL with clang and lld | `KernelSU/DDS-Power/DDS-Power-v1.3.3.zip` |

Power 首次构建会通过 ADB 从已授权的 RG DDS 读取系统 libc.so 供链接使用。默认 WSL 发行版需安装 clang 和 lld。1.3.2 发布包沿用原签名，菜单 APK 里多一个未引用的旧类 Menu$1，干净构建不会生成该类。构建产物与发布包的校验值可能不同。

## English

Use Windows, PowerShell 7, JDK 17 or newer, Android SDK Platform 36 and Build Tools 35.0.0. Set `ANDROID_HOME` to the SDK directory and `DDS_KEYSTORE` to the absolute path of your own single-key keystore. Enter the password when prompted or use `DDS_STORE_PASS` for automation. Keep keys and passwords out of Git.

Run the corresponding command in the table from the repository root. If your certificate differs, disable the module and back up settings before uninstalling the previous app or companion.

The first Power build pulls the system libc.so from an authorized RG DDS via ADB for linking. Install clang and lld in your default WSL distribution. The original signed 1.3.2 menu APK contains an unreferenced Menu$1 class omitted by clean builds. Locally built packages can have different checksums.


## Naming / 命名规划

Reserved for DDS-PlusPlus（预留，尚未发布） · `io.github.bestoko.dds.plusplus` · `dds_plusplus`
