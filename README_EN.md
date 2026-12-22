# RG DDS Modules

[简体中文](README.md) · English

Themes, color controls, a power menu and a dual-screen boot animation for the **ANBERNIC RG DDS**. Install any module independently.

| Module | Framework | Target | Download |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.2/DDS-Themes-v1.4.2.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.3.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.3.1/DDS-Color-v1.3.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |
| [DDS 3DS Boot](KernelSU/DDS-3DSBoot/README_EN.md) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) |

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

## DDS 3DS Boot

[Download DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · [Installation guide](KernelSU/DDS-3DSBoot/README_EN.md)

The 3DS logo appears on the top screen as red waves sweep past it. The Nintendo logo fades in on the bottom screen and stays in place. Both images scale by 3× to fill their screens without cropping.

| Top · 1200 × 720 | Bottom · 960 × 720 |
| :---: | :---: |
| ![Top](assets/3dsboot/top.png) | ![Bottom](assets/3dsboot/bottom.png) |

> **Why the ANBERNIC logo still appears**
> UEFI draws the first logo before Android and KernelSU start. DDS 3DS Boot covers only the Android boot animation. **Replacing the logo directly in the signed UEFI firmware can prevent the device from booting.** Do not flash UEFI for this module.

## Related project

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) adjusts motion compensation separately on each panel. See its repository for requirements, footage and downloads.

[Build from source](BUILD.md#english) · [Report an issue](https://github.com/bestoko/RG-DDS-Modules/issues)
