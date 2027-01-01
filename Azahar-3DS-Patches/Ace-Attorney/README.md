# 逆转裁判 123 合集、4、5、6 · 3DS 高清文字补丁

[English](#english) · [SHA-256 校验值](SHA256SUMS.txt)

在 RG DDS 的 Azahar Plus 上测试，适用于下表对应的 3DS 汉化版。每作可单独安装，不需要 Root。补丁只包含替换纹理和加载配置，保留原版人物立绘和场景背景。

| 游戏 | Title ID | 下载 ZIP |
| --- | --- | --- |
| 逆转裁判 123 成步堂精选集 | `0004000000108800` | [AA123-HD-Text.zip](https://raw.githubusercontent.com/bestoko/RG-DDS-Modules/main/Azahar-3DS-Patches/Ace-Attorney/AA123-HD-Text.zip) · 73.7 MiB · v1.1.0 |
| 逆转裁判 4 | `00040000001B9E00` | [AA4-HD-Text.zip](https://raw.githubusercontent.com/bestoko/RG-DDS-Modules/main/Azahar-3DS-Patches/Ace-Attorney/AA4-HD-Text.zip) · 2.8 MiB |
| 逆转裁判 5 | `00040000000BAA00` | [AA5-HD-Text.zip](https://raw.githubusercontent.com/bestoko/RG-DDS-Modules/main/Azahar-3DS-Patches/Ace-Attorney/AA5-HD-Text.zip) · 19.3 MiB |
| 逆转裁判 6 | `0004000000166A00` | [AA6-HD-Text.zip](https://raw.githubusercontent.com/bestoko/RG-DDS-Modules/main/Azahar-3DS-Patches/Ace-Attorney/AA6-HD-Text.zip) · 23.6 MiB |

## 逆转裁判 123 合集、4、5、6 · RG DDS 实机对比

Azahar Plus，3 倍内部分辨率。每组仅切换自定义纹理，点击图片可查看原始 PNG。

| 游戏 | 关闭补丁 · Before | 开启补丁 · After |
| --- | --- | --- |
| **123 合集**<br>上屏对白 | [![AA123 · off](screenshots/AA123-off.png)](screenshots/AA123-off.png) | [![AA123 · on](screenshots/AA123-on.png)](screenshots/AA123-on.png) |
| **123 合集**<br>证物说明 | [![AA123-record · off](screenshots/AA123-record-off.png)](screenshots/AA123-record-off.png) | [![AA123-record · on](screenshots/AA123-record-on.png)](screenshots/AA123-record-on.png) |
| **4**<br>上屏对白 | [![AA4 · off](screenshots/AA4-off.png)](screenshots/AA4-off.png) | [![AA4 · on](screenshots/AA4-on.png)](screenshots/AA4-on.png) |
| **5**<br>上屏对白 | [![AA5 · off](screenshots/AA5-off.png)](screenshots/AA5-off.png) | [![AA5 · on](screenshots/AA5-on.png)](screenshots/AA5-on.png) |
| **6**<br>下屏设置 | [![AA6 · off](screenshots/AA6-off.png)](screenshots/AA6-off.png) | [![AA6 · on](screenshots/AA6-on.png)](screenshots/AA6-on.png) |

## 安装与还原

1. 退出游戏，下载对应的 ZIP 并解压。如果模拟器用户目录下已有同一 Title ID 的纹理包，先把旧文件夹移到别处备份。
2. 将解压出的 `load` 文件夹合并到 Azahar Plus 当前使用的用户目录。保留其他游戏的文件。以《逆转裁判 4》为例，安装后应能找到 `Azahar_User_Folder/load/textures/00040000001B9E00/pack.json`。
3. 在模拟器图形设置中开启「使用自定义纹理」（Use Custom Textures），重新启动游戏。RG DDS 实测使用 3 倍内部分辨率。
4. 如需还原，退出游戏，将对应 Title ID 的文件夹移出 `load/textures`，再放回之前的备份。

## 覆盖范围

**123 合集 v1.1.0** 适配 3DS 中文汉化版，三作共用一个压缩包。新版重绘了下屏的证物和人物档案，包括 386 张名称图、493 张说明图以及 14 张标题与按钮贴图。保留原版头像、证物图和背景。文字由字形识别后重新排版，可能有个别错字。已在第一作第一话抽查律师徽章、解剖记录及绫里千寻的人物档案，尚未逐章核对。

[查看人物档案实机原图](screenshots/AA123-profile.png)

从旧版升级时，先退出游戏，备份对应的 Title ID 文件夹，再按上方步骤安装新版。

补丁处理了对白、标点、人名、菜单、存档界面，以及人物资料和证物说明使用的字库。《5》《6》部分字形和按钮沿用原图放大，以保留字形和排版。已抽查菜单和剧情对白，尚未逐章核验。过场视频及背景中直接绘制的文字保留原样。

如果未生效，先检查目录是否多套了一层，再核对 Title ID。同一游戏的不同汉化版本可能使用不同的纹理，即使 ID 一致也可能只加载部分补丁。

## English

The Trilogy ZIP covers the first three games in the Chinese 3DS compilation. Dialogue glyphs and selected UI labels were redrawn. Version 1.1.0 redraws the lower-screen profile and evidence labels, names and descriptions. Text recognition may introduce occasional errors. Device checks covered the first case of the first game. [View a profile screenshot](screenshots/AA123-profile.png).

Download the ZIP for your game from the table above. These custom textures were tested with Chinese fan translations on RG DDS using Azahar Plus. They improve dialogue, punctuation, names, menus, save screens and fonts used for profiles and evidence. Character art and backgrounds stay unchanged. Testing covered selected scenes and menus. Other translation builds may use different texture hashes.

Close the game and back up any existing texture folder for its Title ID. Extract the ZIP and merge `load` into your Azahar user directory. Check that `load/textures/<Title ID>/pack.json` exists. Enable **Use Custom Textures** and restart the game. We tested at 3× internal resolution. To uninstall, move the matching Title ID folder out of `load/textures` and restore your backup.
