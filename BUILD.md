# 从源码构建 / Build from source

[English](#english)

DDS 3DS Boot 使用独立构建脚本，无需 APK 签名密钥。[构建说明](KernelSU/DDS-3DSBoot/README.md#构建) · [Standalone build, no APK signing key required](KernelSU/DDS-3DSBoot/README_EN.md#build)

DDS-PowerGuard 为独立 Gradle 工程，在 `LSPosed/DDS-PowerGuard` 目录运行 `gradle :app:assembleRelease` 即可构建。[构建说明](LSPosed/DDS-PowerGuard/README.md#从源码构建) · [Build instructions](LSPosed/DDS-PowerGuard/README.md#build-from-source)

使用 Windows、PowerShell 7、JDK 17 或更新版本、Android SDK Platform 36 和 Build Tools 35.0.0。设置 `ANDROID_HOME` 和 `DDS_KEYSTORE`（自己的单密钥签名库绝对路径）。默认交互输入密码，自动构建可传入环境变量 `DDS_STORE_PASS`。请勿把签名文件或密码提交到仓库。

在仓库根目录运行对应命令。自编译 APK 使用你自己的签名，无法直接覆盖签名不同的应用。

| 命令 / Command | 额外依赖 / Additional requirements | 输出 / Output |
| --- | --- | --- |
| `./build.ps1 Themes` | Xposed API 82 (automatic download with SHA-256 check) | `LSPosed/DDS-Themes/DDS-Themes.apk` |
| `./build.ps1 Focus` | Xposed API 82 (automatic download with SHA-256 check) | `LSPosed/DDS-Focus/DDS-Focus.apk` |
| `./build.ps1 AzaharCN` | Python 3, Xposed API 82 (automatic download with SHA-256 check) | `LSPosed/AzaharCN/AzaharCN.apk` |
| `./build.ps1 Color` | Python 3 | `KernelSU/DDS-Color/DDS-Color-v1.3.1.zip` |
| `./build.ps1 Power` | ADB, RG DDS, WSL with clang and lld | `KernelSU/DDS-Power/DDS-Power-v1.3.4.zip` |

Power 首次构建会通过 ADB 从已授权的 RG DDS 读取系统 libc.so 供链接使用。默认 WSL 发行版需安装 clang 和 lld。构建产物与发布包的校验值可能不同。

## English

Use Windows, PowerShell 7, JDK 17 or newer, Android SDK Platform 36 and Build Tools 35.0.0. Set `ANDROID_HOME` to the SDK directory and `DDS_KEYSTORE` to the absolute path of your own single-key keystore. Enter the password when prompted or use `DDS_STORE_PASS` for automation. Keep keys and passwords out of Git.

Run the corresponding command in the table from the repository root. A locally signed APK cannot replace an app signed with a different certificate.

The first Power build pulls the system libc.so from an authorized RG DDS via ADB for linking. Install clang and lld in your default WSL distribution. Locally built packages can have different checksums.

## DDS-PlayDS

使用 Python 3 打包，无需 Android SDK。 / Build with Python 3. No Android SDK required.

```sh
python KernelSU/DDS-PlayDS/pack.py
```

输出目录 / Output directory — `KernelSU/DDS-PlayDS/out/`
