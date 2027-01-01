# RG DDS Modules

[简体中文](README.md) · English

Themes, gamepad focus recovery, power-key accidental press guard, color controls, Google Play compatibility, a power menu, a dual-screen boot animation and Simplified Chinese translations for Azahar for the **ANBERNIC RG DDS**. Install any module independently.

| Module | Framework | Target | Download |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.2/DDS-Themes-v1.4.2.apk) |
| [DDS-PowerGuard](LSPosed/DDS-PowerGuard) | LSPosed | RG DDS · Android 16 · System Framework (`android`) | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-powerguard-v1.0/DDS-PowerGuard-v1.0.apk) |
| [DDS-Focus](LSPosed\DDS-Focus/README_EN.md) | LSPosed | RGCubeCS 1.0.41_261211 | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-focus-v1.0/DDS-Focus-v1.0.apk) |
| [AzaharCN](LSPosed/AzaharCN) | LSPosed | AzaharPlus · Azahar RF | [v1.0 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/azaharcn-v1.0/AzaharCN-v1.0.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.3.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |
| [DDS-PlayDS](KernelSU\DDS-PlayDS/README_EN.md) | KernelSU | RG DDS · Android 16 · KernelSU Next | [v2.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip) |
| [DDS USB Guard](KernelSU/DDS-USB-Guard/README_EN.md) | KernelSU | RG DDS · KernelSU Next · USB 2.0 SDP | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) |
| [DDS C2C USB Fix](KernelSU/DDS-C2C-USB-Fix/README_EN.md) | KernelSU | RG DDS · KernelSU Next · Non-PD USB-C hosts | [v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) |
| [DDS 3DS Boot](KernelSU/DDS-3DSBoot/README_EN.md) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) |
| [Azahar 3DS Patches](Azahar-3DS-Patches) | Azahar Plus | Ace Attorney Trilogy & 4–6 · HD Chinese text | [Downloads and setup](Azahar-3DS-Patches/Ace-Attorney#english) |
| [DDS-Eden-Duo-Companions](DDS-Eden-Duo-Companions) | Eden Duo | BotW · TotK · Diablo III | [Browse files](DDS-Eden-Duo-Companions) |

Use the APK or module ZIP in [Releases](https://github.com/bestoko/RG-DDS-Modules/releases). Each release includes SHA-256 checksums. GitHub’s automatic source archives are for developers.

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

`io.github.bestoko.dds.focus` · [Installation and usage](LSPosed\DDS-Focus/README_EN.md)

After you touch and close the lower-screen quick menu, the D-pad and confirm button can control the launcher behind the game. DDS-Focus returns gamepad input to the upper screen when the same apps are still open.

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

`dds_playds` · [v2.0](KernelSU\DDS-PlayDS/README_EN.md)

Adds the gamepad declaration and keeps the location and camera declarations to improve Google Play compatibility on RG DDS. These declarations affect all apps. They do not provide a working camera or GPS. Apps that require physical hardware may still fail.

**Tested on RG DDS** — After installing the module and rebooting, we used a Google account enrolled in both beta programs to download and install the early access versions of [WatermelonDS](https://github.com/SapphireRhodonite/WatermelonDS) and [SeedlessDS](https://github.com/SapphireRhodonite/SeedlessDS) from the Google Play Store.

## DDS USB Guard

[v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) · [Installation guide](KernelSU/DDS-USB-Guard/README_EN.md)

On RG DDS, restores a 500 mA input limit when a configured USB 2.0 standard data connection stays at 100 mA. Keeps wired ADB available. The battery can still drain during gameplay.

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

Completed Simplified Chinese dual-screen companion packs and `1200 × 720` small-screen Chinese text enhancement shaders for **Eden Duo** (`dev.igawa6.edenduo`) on **ANBERNIC RG DDS**. Each game folder includes `SHA256SUMS.txt`.

| Game | Title ID | Target | Folder | Companion Localization | Text Enhancement |
| --- | --- | --- | --- | --- | --- |
| The Legend of Zelda: Breath of the Wild | `01007EF00011E000` | v1.9.0 / v1.6.0 + DLC | [Breath-of-the-Wild](DDS-Eden-Duo-Companions/Breath-of-the-Wild) | 219 missing UI/status strings & 16 DLC shrines localized, 35 quest names fixed | `DDS_TextSharpen_BOTW.fx` (Bicubic + AA off + CJK CAS micro-contrast) |
| The Legend of Zelda: Tears of the Kingdom | `0100F2C0115B6000` | v1.4.3 | [Tears-of-the-Kingdom](DDS-Eden-Duo-Companions/Tears-of-the-Kingdom) | 45 French effect strings localized, 38 raw fish IDs fixed, 15 prologue/variant actor aliases added (incl. Prologue Master Sword & Champion's Leathers) | `DDS_TextSharpen_TOTK.fx` (Bicubic + AA off + Zonai fine-stroke CAS) |
| Diablo III: Eternal Collection | `01001B300B9BE000` | v2.7.7 / v2.7.6 | [Diablo-III](DDS-Eden-Duo-Companions/Diablo-III) | 543 Simplified Chinese UI, slot, full 7-class stat, difficulty, act, and major area translations added; mistranslated Dexterity/Armor fixed | `DDS_TextSharpen_D3.fx` (Bicubic + AA off + all-color dark-panel lift & stroke reinforcement) |

**Installation and usage**

1. **Install the companion pack**: Download the `*.dsmod.zip` from the game folder and import/enable it in Eden Duo (remove or replace any previous pack for the same title first).
2. **Install the text enhancement**: Copy and merge `post_shaders/`, `post_presets/`, and `config/custom/` from the game folder into `/sdcard/Android/data/dev.igawa6.edenduo/files/` on the RG DDS.
3. **Manual setup (optional)**: To keep your existing per-game `.ini`, copy only `post_shaders/` and `post_presets/`, then long-press the game in Eden Duo → **Per-Game Settings → Graphics**, set Scaling Filter to **Bicubic**, Anti-Aliasing to **None**, and enable the matching `DDS_TextSharpen_*` post-processing preset.
4. **Tuning**: Adjust `TextSharpness`, `StrokeContrast` / `StrokeBoldness`, and `TextLift` directly in Eden Duo's post-processing menu, or disable the post shader to revert.

> Each per-game `.ini` overrides global `NearestNeighbor` scaling and `SMAA` so `1280 × 720 → 1200 × 720` scaling does not drop pixel columns or smear thin CJK strokes. For Diablo III, because the companion module mounts only the base + update RomFS (excluding the separate Chinese language DLC), randomly generated English loot/skill proper names remain in the base locale while UI labels, slots, stats, acts, difficulties, and major areas are localized.

## Related project

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) adjusts motion compensation separately on each panel. See its repository for requirements, footage and downloads.

[Build from source](BUILD.md#english) · [Report an issue](https://github.com/bestoko/RG-DDS-Modules/issues)
