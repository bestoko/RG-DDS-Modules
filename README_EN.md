# RG DDS Modules

[简体中文](README.md) · English

> [!IMPORTANT]
> **All KernelSU and LSPosed modules in this repository require root access.** To root your RG DDS, follow the [RG-DDS-Root guide](https://github.com/bestoko/RG-DDS-Root).

Themes, gamepad focus recovery, power-key accidental press guard, color controls, Google Play compatibility, a power menu, a dual-screen boot animation and Simplified Chinese translations for Azahar for the **ANBERNIC RG DDS**. Install any module independently.

| Module | Framework | Target | Download |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.2/DDS-Themes-v1.4.2.apk) |
| [DDS-PowerGuard](LSPosed/DDS-PowerGuard) | LSPosed | RG DDS · Android 16 · System Framework (`android`) | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-powerguard-v1.0/DDS-PowerGuard-v1.0.apk) |
| [DDS-Focus](LSPosed/DDS-Focus/README_EN.md) | LSPosed | RGCubeCS 1.0.41_261211 | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-focus-v1.0/DDS-Focus-v1.0.apk) |
| [AzaharCN](LSPosed/AzaharCN) | LSPosed | AzaharPlus · Azahar RF | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/azaharcn-v1.0/AzaharCN-v1.0.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.3.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |
| [DDS-PlayDS](KernelSU/DDS-PlayDS/README_EN.md) | KernelSU | RG DDS · Android 16 · KernelSU Next | [v2.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip) |
| [DDS USB Guard](KernelSU/DDS-USB-Guard/README_EN.md) | KernelSU | RG DDS · KernelSU Next · USB 2.0 SDP | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) |
| [DDS C2C USB Fix](KernelSU/DDS-C2C-USB-Fix/README_EN.md) | KernelSU | RG DDS · KernelSU Next · Non-PD USB-C hosts | [v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) |
| [DDS 3DS Boot](KernelSU/DDS-3DSBoot/README_EN.md) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) |
| [Azahar 3DS Patches](Azahar-3DS-Patches) | Azahar Plus | Ace Attorney Trilogy & 4–6 · HD Chinese text | [Downloads and setup](Azahar-3DS-Patches/Ace-Attorney#english) |
| [DDS-Eden-Duo-Companions](DDS-Eden-Duo-Companions) | Eden Duo | 15 Switch games · Simplified Chinese, 4:3 fixes and text sharpening | [Browse files](DDS-Eden-Duo-Companions) |

Download APKs and module ZIPs from [Releases](https://github.com/bestoko/RG-DDS-Modules/releases). Each release includes SHA-256 checksums. Download the Ace Attorney HD text packs from the game folder linked above. GitHub’s automatic source archives cannot be installed directly.

## DDS-Themes

`io.github.bestoko.dds.themes`

**[v1.4.2](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-themes-v1.4.2)** Fixed an issue where launcher music could go silent after opening Handheld settings from the lower screen and exiting. The module now plays one second of silent audio on exit to restore playback without reconnecting USB.

Open **Handheld settings → Display → Theme** from the lower screen. The three-column picker applies the selected theme to both displays and remembers it after a restart.

Captured on an RG DDS using [DDS Shot](https://github.com/bestoko/DDS-Shot) with the Glacier White frame. Select an image for the full 2048 × 2160 capture.

| Starfield | Endfield |
| :---: | :---: |
| [![Starfield](assets/themes/starfield.png)](assets/themes/starfield.png) | [![Endfield](assets/themes/endfield.png)](assets/themes/endfield.png) |

| P3R | P5R |
| :---: | :---: |
| [![P3R](assets/themes/p3r.png)](assets/themes/p3r.png) | [![P5R](assets/themes/p5r.png)](assets/themes/p5r.png) |

| Arknights | Cyberpunk |
| :---: | :---: |
| [![Arknights](assets/themes/arknights.png)](assets/themes/arknights.png) | [![Cyberpunk](assets/themes/cyberpunk.png)](assets/themes/cyberpunk.png) |

| Stock Light | Stock Dark |
| :---: | :---: |
| [![Stock Light](assets/themes/light.png)](assets/themes/light.png) | [![Stock Dark](assets/themes/dark.png)](assets/themes/dark.png) |

1. Install the APK and enable **DDS-Themes** in LSPosed or Vector.
2. Select only **RGCubeCS** (`com.anbernic.control`) and reboot.
3. Disable the module and reboot to restore the original System option.

## DDS-PowerGuard

`io.github.bestoko.dds.powerguard` · [Installation and usage](LSPosed/DDS-PowerGuard/README.md#english)

Adds a Quick Settings tile that ignores accidental **short-press Power sleep while the screen is on**, preventing unintended screen-offs while playing on your side. Verified on **RG DDS (Android 16)**.

- **Short-press sleep only, long-press menu preserved**: Intercepts only power-button sleep requests without grabbing raw key input or long-press gestures, so **DDS-Power** and other power menus continue working normally.
- **Lid sleep and wake unaffected**: Hall-sensor lid-close sleep and waking the screen via Power while asleep remain completely untouched.
- **Zero background process**: Communicates with `system_server` on demand via ordered broadcast, follows system language (English / Simplified Chinese), and resets to Off automatically after reboot.

1. Install [DDS-PowerGuard-v1.0.apk](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-powerguard-v1.0/DDS-PowerGuard-v1.0.apk) and enable **DDS-PowerGuard** in LSPosed or Vector.
2. Select only **System Framework** (`android`) and reboot.
3. Open **DDS-PowerGuard** to confirm the module is active, then tap **Add Quick Settings Tile** (or manually drag the **PowerGuard** tile into Quick Settings).
4. Toggle the tile on before playing and tap again afterward to restore stock behavior.

## DDS-Focus

`io.github.bestoko.dds.focus` · [Installation and usage](LSPosed/DDS-Focus/README_EN.md)

After you touch and close the lower-screen quick menu, the D-pad and confirm button can control the launcher behind the game and even open another app. DDS-Focus returns input to the upper-screen game if the foreground tasks on both screens are unchanged.

Install the APK, enable **DDS-Focus** in LSPosed or Vector, select only **RGCubeCS** (`com.anbernic.control`), then reboot. No configuration is needed.

## DDS-Color

[Download DDS-Color v1.3.1](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) · [Installation and controls](KernelSU/DDS-Color/README_EN.md)

**Preview on top and adjust below.** Both screens share one profile. Try **sRGB + Natural + Icy + 100%**. If whites look too blue, try Cool or Neutral. Press Y to read tips while adjusting. Tap the upper image to enter or leave full view.

| Live preview | Help alongside the preview |
| --- | --- |
| [![DDS-Color controls](assets/color-en.png)](assets/color-en.png) | [![Help with live preview](assets/color-help-en.png)](assets/color-help-en.png) |

Captured on an RG DDS with [DDS Shot](https://github.com/bestoko/DDS-Shot) and its Glacier White frame. Screenshots show the interface. Judge the colors on the handheld.

**Findings on V1.6.27 in SDR**

- On our unit, Vivid sets the system saturation multiplier to **1.5×** and Natural sets it to **1.0×**. The separate saturation slider leaves the selected mode unchanged at 100%.
- Qualcomm QDCM profiles for both panels include P3, sRGB, Native and HDR. We checked SurfaceFlinger and the Qualcomm driver. Switching between Display P3 and sRGB changed the hardware gamut tables on both displays. The module leaves the vendor files intact.
- Both gamuts used identical gamma tables. v1.3.1 has no gamma control. We have not measured the panels’ actual gamma with a colorimeter.

## DDS-Power

`io.github.bestoko.dds.power` · KernelSU ID `dds_power`

Install the ZIP in KernelSU and reboot. With the main user unlocked, lid open and both screens on, hold Power for **0.5 seconds**. Read the descriptions above and navigate below with the D-pad or sticks. A selects and B goes back. The module blocks power-key presses while the lid is closed.

<p>
  <img src="assets/power-help.png" width="54%" alt="Power action descriptions">
  <img src="assets/power-menu.png" width="43%" alt="Power menu">
</p>

- Sleep is selected initially and takes effect immediately. Shutdown and restart open a confirmation screen with Confirm selected. Set the timeout to 15, 30 or 45 seconds in the WebUI. The default is 45 seconds and changes save automatically.
- Both the menu and WebUI use Chinese for Chinese system locales and English otherwise. Preview the dual-screen menu from the WebUI without triggering power actions. Press B twice or X to exit the main menu or WebUI. B goes back on subpages.
- The module takes exclusive control of the power key. Button combinations may behave differently. Disable other power-key handlers first. Disable this module and reboot to restore stock behavior.
- Advanced reboot targets depend on the firmware. **EDL may leave the screen black and require special recovery tools.** Menu previews and navigation were tested. Sleep, shutdown and advanced reboot targets were not individually verified.

## DDS-PlayDS

`dds_playds` · [v2.0](KernelSU/DDS-PlayDS/README_EN.md)

Adds the gamepad declaration and keeps the location and camera declarations to improve Google Play compatibility on RG DDS. These declarations affect all apps. They do not provide a working camera or GPS. Apps that require physical hardware may still fail.

**Tested on RG DDS** — After installing the module and rebooting, we used a Google account enrolled in both beta programs to download and install the early access versions of [WatermelonDS](https://github.com/SapphireRhodonite/WatermelonDS) and [SeedlessDS](https://github.com/SapphireRhodonite/SeedlessDS) from the Google Play Store.

## DDS USB Guard

[v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) · [Installation guide](KernelSU/DDS-USB-Guard/README_EN.md)

On RG DDS, tries to restore a 500 mA input limit when a configured USB 2.0 standard data connection stays at 100 mA. Keeps wired ADB available. The battery can still drain during gameplay.

## DDS C2C USB Fix

[v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) · [Installation guide](KernelSU/DDS-C2C-USB-Fix/README_EN.md)

Fixes RG DDS charging-only / no MTP or ADB (and Windows Code 43 port reset failure) when connected via a USB-C to USB-C (C2C) cable to a non-PD desktop motherboard Type-C port. Automatically switches stuck `usb_role=none` to `device` for USB 3.2 enumeration and reverts to low-power mode on wall chargers without affecting A2C or OTG.

## DDS 3DS Boot

[Download DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · [Installation guide](KernelSU/DDS-3DSBoot/README_EN.md)

The 3DS logo appears on the top screen as red waves sweep past it. The Nintendo logo fades in on the bottom screen and stays in place. Both images scale by 3× to fill their screens without cropping.

| Top · 1200 × 720 | Bottom · 960 × 720 |
| :---: | :---: |
| ![Top](assets/3dsboot/top.png) | ![Bottom](assets/3dsboot/bottom.png) |

> **Why the ANBERNIC logo still appears**
> UEFI draws the first logo before Android and KernelSU start. DDS 3DS Boot covers only the Android boot animation. **Replacing the logo directly in the signed UEFI firmware can prevent the device from booting.** Do not flash UEFI for this module.

## Ace Attorney Trilogy & 4–6 · RG DDS screenshots

Azahar Plus at 3× internal resolution. Only custom textures were toggled. Click an image for the original PNG.

| Game | Patch off | Patch on |
| --- | --- | --- |
| **Trilogy**<br>Dialogue | [![AA123 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-off.png) | [![AA123 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-on.png) |
| **Trilogy**<br>Evidence | [![AA123-record · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-off.png) | [![AA123-record · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA123-record-on.png) |
| **4**<br>Dialogue | [![AA4 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-off.png) | [![AA4 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA4-on.png) |
| **5**<br>Dialogue | [![AA5 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-off.png) | [![AA5 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA5-on.png) |
| **6**<br>Settings | [![AA6 · off](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-off.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-off.png) | [![AA6 · on](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-on.png)](Azahar-3DS-Patches/Ace-Attorney/screenshots/AA6-on.png) |

## DDS-Eden-Duo-Companions

These 12 folders cover **15 Switch games** for **Eden Duo** (`dev.igawa6.edenduo`) on RG DDS. They include Simplified Chinese translations and 4:3 fixes for lower-screen companion packs, plus Chinese text sharpening and display presets for the `1200 × 720` upper screen. Each folder includes `SHA256SUMS.txt`.

| Game | Title ID | Supported versions | Folder | Companion pack and rendering fixes | Text enhancement |
| --- | --- | --- | --- | --- | --- |
| The Legend of Zelda: Breath of the Wild | `01007EF00011E000` | v1.9.0 / v1.6.0 + DLC | [Breath-of-the-Wild](DDS-Eden-Duo-Companions/Breath-of-the-Wild) | Adds 219 Chinese UI and status strings and 16 DLC shrine names. Fixes 35 quest names. The per-game config fixes white water and excessive bloom with `gpu_accuracy=1`, `use_reactive_flushing` and `fix_bloom_effects`. | `DDS_TextSharpen_BOTW.fx` · CAS for fine Chinese strokes |
| The Legend of Zelda: Tears of the Kingdom | `0100F2C0115B6000` | v1.4.3 | [Tears-of-the-Kingdom](DDS-Eden-Duo-Companions/Tears-of-the-Kingdom) | Translates 45 French gear and food effects, fixes 38 fish IDs shown as raw text and adds 15 missing aliases including the prologue Master Sword and Champion’s Leathers. | `DDS_TextSharpen_TOTK.fx` · CAS tuned for thin cyan text |
| Diablo III: Eternal Collection | `01001B300B9BE000` | v2.7.7 / v2.7.6 | [Diablo-III](DDS-Eden-Duo-Companions/Diablo-III) | Fixes Simplified Chinese AOC DLC mounting (`CPKs/zhCN → aoc:ztCN`, `|zhCN → |ztCN`) to load official Simplified Chinese item, affix, skill, quest and area tables directly, and adds 552 official Chinese UI, slot, stat and difficulty strings. | `DDS_TextSharpen_D3.fx` · Brightens dark panels while preserving color and sharpening strokes |
| Mario Kart 8 Deluxe | `0100152000022000` | v4.0.1 / v4.0.0 / v3.0.3 | [Mario-Kart-8-Deluxe](DDS-Eden-Duo-Companions/Mario-Kart-8-Deluxe) | Rebuilds the `1240 × 1080` layout at `1440 × 1080` (4:3), translates 62 UI strings, changes `USen` to `CNzh` in the `.so` and adds a paged Chinese font with 65,487 glyphs. | `DDS_TextSharpen_MK8.fx` · Sharpens bright UI elements |
| The Legend of Zelda: Link’s Awakening | `01006BB00C6F0000` | v1.0.1 / v1.0.0 | [Links-Awakening](DDS-Eden-Duo-Companions/Links-Awakening) | Fixes an incorrect English fallback for `CN/CNch` MSBT files. Adds Chinese text for 54 Koholint Island locations and dungeons (2,369 entries) and four page headings. The `load/` folder includes `No-DOF-Blur` to remove tilt-shift blur. | `DDS_TextSharpen_LA.fx` · CAS for fine Chinese strokes |
| The Legend of Zelda: Echoes of Wisdom | `01008CF01BAAC000` | v1.1.0 | [Echoes-of-Wisdom](DDS-Eden-Duo-Companions/Echoes-of-Wisdom) | The original pack supports official Simplified Chinese and 4:3. Text enhancement only. | `DDS_TextSharpen_EOW.fx` · CAS for fine Chinese strokes |
| The Binding of Isaac: Afterbirth+ | `010021C000B6A000` | v1.7.9b | [Binding-of-Isaac](DDS-Eden-Duo-Companions/Binding-of-Isaac) | The original `.zh.2` pack supports Simplified Chinese and 4:3. Text enhancement only. | `DDS_TextSharpen_Isaac.fx` · CAS with a brightness boost for dark menus |
| Kirby’s Return to Dream Land Deluxe | `01006B601380E000` | v1.0.0 | [Kirby-Return-to-Dream-Land-Deluxe](DDS-Eden-Duo-Companions/Kirby-Return-to-Dream-Land-Deluxe) | The original pack supports Simplified Chinese and 4:3. Text enhancement only. | `DDS_TextSharpen_Kirby.fx` · Sharpens bright UI elements |
| Pokémon Brilliant Diamond / Shining Pearl | `0100000011D90000`<br>`010018E011D92000` | v1.3.0 | [Pokemon-BDSP](DDS-Eden-Duo-Companions/Pokemon-BDSP) | Both original packs support Simplified and Traditional Chinese and 4:3. Text enhancement only for both versions. | `DDS_TextSharpen_BDSP.fx` · CAS for fine Chinese strokes |
| Pokémon Sword / Shield | `0100ABF008968000`<br>`01008DB008C2C000` | v1.3.2 | [Pokemon-Sword-Shield](DDS-Eden-Duo-Companions/Pokemon-Sword-Shield) | Translates 15 English page headings into Simplified Chinese across both versions. | `DDS_TextSharpen_SwSh.fx` · CAS for fine Chinese strokes |
| Pokémon Scarlet / Violet | `0100A3D008C5C000`<br>`01008F6008C5E000` | v3.0.1 / v3.0.0 | [Pokemon-Scarlet-Violet](DDS-Eden-Duo-Companions/Pokemon-Scarlet-Violet) | Both original packs support Simplified Chinese and 4:3. Text enhancement only for both versions. | `DDS_TextSharpen_SV.fx` · CAS for fine Chinese strokes |
| Pokémon Legends: Z-A | `0100F43008C44000` | v2.0.2 | [Pokemon-Legends-ZA](DDS-Eden-Duo-Companions/Pokemon-Legends-ZA) | Replaces 18 French page headings with official Simplified Chinese terms. Enable the **v2.0.2** game update. | `DDS_TextSharpen_ZA.fx` · CAS for fine Chinese strokes |

**Installation and usage**

1. **Install the lower-screen companion pack** if the folder includes a `*.dsmod.zip`. Remove or replace any existing pack for that game, then import and enable the ZIP in Eden Duo. For text-only folders, skip to step 2.
2. **Install the text enhancement**: Copy and merge `post_shaders/`, `post_presets/`, and `config/custom/` from the game folder into `/sdcard/Android/data/dev.igawa6.edenduo/files/` on the RG DDS. The presets use Bicubic scaling with SMAA disabled.
3. **Manual setup (optional)**: To keep your existing per-game `.ini`, copy only `post_shaders/` and `post_presets/`, then long-press the game in Eden Duo → **Per-Game Settings → Graphics**, set Scaling Filter to **Bicubic**, Anti-Aliasing to **None**, and enable the matching `DDS_TextSharpen_*` post-processing preset.
4. **Tuning**: Adjust `TextSharpness`, `StrokeContrast` / `StrokeBoldness`, and `TextLift` directly in Eden Duo's post-processing menu, or disable the post shader to revert.

> Each per-game `.ini` overrides global `NearestNeighbor` scaling and `SMAA` so `1280 × 720 → 1200 × 720` scaling does not drop pixel columns or smear thin CJK strokes. For Diablo III, the companion mounts the official Simplified Chinese language pack DLC (`01001B300B9BF00B`) automatically via `aoc:`, so please make sure the Simplified Chinese DLC is installed/bundled with the game.

## Related project

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) adjusts motion compensation separately on each panel. See its repository for requirements, footage and downloads.

[Build from source](BUILD.md#english) · [Report an issue](https://github.com/bestoko/RG-DDS-Modules/issues)
