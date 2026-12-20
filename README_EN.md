# RG DDS Modules

[简体中文](README.md) · English

Themes, color controls and a power menu for the **ANBERNIC RG DDS**. Install any module independently.

| Module | Framework | Target | Download |
| --- | --- | --- | --- |
| [DDS-Themes](LSPosed/DDS-Themes) | LSPosed | RGCubeCS 1.0.41_261211 · versionCode 41 | [v1.3.2 APK](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-themes-v1.3.2/DDS-Themes-v1.3.2.apk) |
| [DDS-Color](KernelSU/DDS-Color) | KernelSU | RG DDS V1.6.27 · KernelSU Next | [v1.1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-color-v1.1.1/DDS-Color-v1.1.1.zip) |
| [DDS-Power](KernelSU/DDS-Power) | KernelSU | RG DDS · Android 16 · arm64 | [v1.3.3 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-power-v1.3.3/DDS-Power-v1.3.3.zip) |

Use the APK or module ZIP in [Releases](https://github.com/bestoko/RG-DDS-Modules/releases). Each release includes SHA-256 checksums. GitHub’s automatic source archives are for developers.

## Upgrade from the original packages

These versions use a new signing key and new Android package names. Keep both KernelSU module IDs unchanged.

| Module | Old Android package | New Android package | KernelSU ID |
| --- | --- | --- | --- |
| DDS-Themes 1.3.2 | `io.github.bestoko.ddsthemes` | `io.github.bestoko.dds.themes` | — |
| DDS-Color 1.1.1 | `io.toko.ddscolor` | `io.github.bestoko.dds.color` | `dds_color` |
| DDS-Power 1.3.3 | `io.github.bestoko.ddspower` | `io.github.bestoko.dds.power` | `dds_power` |

1. **Themes** — Disable the old module, install the new APK, enable only the new entry and select RGCubeCS. Reboot, verify the theme, then uninstall the old APK.
2. **Color and Power** — Install each ZIP over its existing module in KernelSU and reboot. Do not uninstall Color first, as that deletes the saved profile. Power installs its new menu at boot. Open Color WebUI once to install its new controller.
3. Verify both screens, then remove only the old companion packages listed above via Android app settings or ADB. Do not remove the KernelSU modules.

## DDS-Themes

Open **Handheld settings → Display → Theme** from the lower screen. Both screens refresh when you select stock light, stock dark or Cyberpunk. Cyberpunk replaces the former System option with a black, yellow and cyan palette, a circuit grid and solid controls.

<p>
  <img src="assets/themes-display.png" width="54%" alt="Theme picker and brightness">
  <img src="assets/themes-panel.png" width="43%" alt="Performance dashboard">
</p>

<details>
<summary>Fan curve and quick settings</summary>

<p>
  <img src="assets/themes-fan.png" width="54%" alt="Fan curve">
  <img src="assets/themes-quick.png" width="43%" alt="Quick settings">
</p>

</details>

1. Install the APK and enable **DDS-Themes** in LSPosed or Vector.
2. Select only **RGCubeCS** (`com.anbernic.control`) and reboot. Disable DDS Material first if you have the older module.
3. Disable the module and reboot to restore the original System option.


## DDS-Color

Use the landscape, color patches and grayscale ramp on top while adjusting RGB gain and saturation below. **Both displays share one profile.** Judge the result on the handheld because screenshots do not capture the physical color correction.

<p>
  <img src="assets/color-preview.png" width="54%" alt="Reference image">
  <img src="assets/color-controls.png" width="43%" alt="RGB and saturation controls">
</p>

1. Install the ZIP in KernelSU and reboot. The installer checks the device and firmware V1.6.27.
2. Open the module WebUI. The first launch installs a companion without a launcher icon (`io.github.bestoko.dds.color`). Use 本屏调节 for single-screen controls.
3. Changes apply immediately. 保存配置 overwrites the single profile and restores it at boot. Press B twice on the lower screen to exit.
4. Before disabling, use 恢复默认 to overwrite the profile with RGB 255/255/255 and 100% saturation. The uninstall script attempts to restore defaults and remove the profile and auto-installed companion.

## DDS-Power

Install the ZIP in KernelSU and reboot. With the main user unlocked, lid open and both screens on, hold Power for **0.5 seconds**. Read the descriptions above and navigate below with the D-pad or sticks. A selects and B goes back. The module blocks power-key presses while the lid is closed.

<p>
  <img src="assets/power-help.png" width="54%" alt="Power action descriptions">
  <img src="assets/power-menu.png" width="43%" alt="Power menu">
</p>

- Sleep is selected initially and takes effect immediately. Shutdown and restart open a confirmation screen with Confirm selected. The menu closes after 45 seconds.
- The module takes exclusive control of the power key. Button combinations may behave differently. Disable other handlers first, including DDS Power 2.0 and the RG DDS ++ lid guard. Disable this module and reboot to restore stock behavior.
- Advanced reboot targets depend on the firmware. **EDL may leave the screen black and require special recovery tools.** Menu previews and navigation were tested. Sleep, shutdown and advanced reboot targets were not individually verified.

## Related project

[DDS Overdrive](https://github.com/bestoko/rg-dds-overdrive-ksu) adjusts motion compensation separately on each panel. See its repository for requirements, footage and downloads.

[Build from source](BUILD.md#english) · [Report an issue](https://github.com/bestoko/RG-DDS-Modules/issues)
