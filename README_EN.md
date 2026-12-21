# RG DDS Modules

[简体中文](README.md) · English

Themes, color controls and a power menu for the **ANBERNIC RG DDS**. Install any module independently.

| Module | Framework | Target | Download |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.4.1 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.4.1/DDS-Themes-v1.4.1.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.1.2 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.1.2/DDS-Color-v1.1.2.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.4 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.4/DDS-Power-v1.3.4.zip) |

Use the APK or module ZIP in [Releases](https://github.com/bestoko/RG-DDS-Modules/releases). Each release includes SHA-256 checksums. GitHub’s automatic source archives are for developers.

## DDS-Themes

`io.github.bestoko.dds.themes`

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

KernelSU ID `dds_color`

Use the landscape, color patches and grayscale ramp on top while adjusting RGB gain and saturation below. **Both displays share one profile.** Judge the result on the handheld because screenshots do not capture the physical color correction.

<p>
  <img src="assets/color-preview.png" width="54%" alt="Reference image">
  <img src="assets/color-controls.png" width="43%" alt="RGB and saturation controls">
</p>

1. Install the ZIP in KernelSU and reboot. The installer checks the device and firmware V1.6.27.
2. Open the module WebUI. The first launch installs a companion without a launcher icon (`io.github.bestoko.dds.color`). Use Local for single-screen controls.
3. Adjustments apply immediately, save automatically and return at boot. The EN / 中文 switch and reference image selection persist too. Undo session restores the values from when you opened the panel. Move up/down, adjust left/right and press A to select. Press B twice to exit or X then A to confirm.
4. Before disabling, use Reset to overwrite the profile with RGB 255/255/255 and 100% saturation. The uninstall script attempts to restore defaults and remove the profile and auto-installed companion.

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

## Related project

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) adjusts motion compensation separately on each panel. See its repository for requirements, footage and downloads.

[Build from source](BUILD.md#english) · [Report an issue](https://github.com/bestoko/RG-DDS-Modules/issues)
