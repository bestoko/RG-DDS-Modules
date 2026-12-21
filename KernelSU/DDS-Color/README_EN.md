# DDS-Color v1.3.1

[简体中文](README.md) · English · [Download and checksum](https://github.com/bestoko/RG-DDS-Modules/releases/tag/dds-color-v1.3.1)

For **ANBERNIC RG DDS V1.6.27 and KernelSU Next**. Both built-in displays share one profile. Tested in SDR. No Shizuku or separate color app is required.

## Install or upgrade

1. Download `DDS-Color-v1.3.1.zip`. You can verify it against `SHA256SUMS.txt` on the release page. Leave the ZIP intact.
2. Install the ZIP from Modules in KernelSU Next, including for upgrades. Reboot and open DDS-Color. Its module ID is `dds_color`.
3. The WebUI installs or updates the lower-screen companion `io.github.bestoko.dds.color` on first launch. It has no launcher icon. If the panel is missing, tap Reconnect or use Local on the upper screen.

[![DDS-Color captured with DDS Shot](../../assets/color-en.png)](../../assets/color-en.png)

## Start with the gray ramp

Select **sRGB, Natural, Neutral and 100%**. Tap Gray to inspect whites and grays. If they look yellow, try Cool, Cooler and then Icy. Switch back to Scene to check the sky and skin-tone patches. Change one setting at a time.

| Control | Effect |
| --- | --- |
| Gamut | Display P3 covers a wider range. Try sRGB for ordinary SDR games. The module checks both outputs when switching. |
| Mode | Natural turns off the system boost. Vivid enables a 1.5× saturation boost. System restores the Android mode in use before the override. |
| White point | Cool through Icy progressively reduce red and green. Icy uses 204/224/255, Soft uses 189/210/244 and Warm uses 255/235/211. Presets preserve saturation. |
| RGB | Lower a channel to reduce a tint. This can dim the image. Tap ± to move one step. At least one channel stays at 64 or higher to avoid a black screen. |
| Saturation | 100% preserves the selected mode. Lower values soften colors. Try 0% for grayscale or start at 100% with Natural. |

## Preview, gamepad and profiles

- Press Y or tap Help to toggle tips alongside the live preview. Tap the image to enter or leave full view. EN / 中文 switches languages.
- Move with Up and Down, adjust with Left and Right, and select with A. Press B twice within two seconds to exit both screens, or press X and confirm with A or cancel with B.
- Adjustments save automatically. Save also writes the current values. Settings return at boot and when you reopen the WebUI. Language and preview choices persist separately. Undo session restores the color settings from when you opened the WebUI.
- Reset overwrites the profile with Display P3, System, Neutral and 100%. Use Reset before disabling the module. Uninstall attempts to restore defaults and remove saved settings and the companion installed by the module.

[![Live preview and help](../../assets/color-help-en.png)](../../assets/color-help-en.png)

## What we tested

The two panel profiles matching `/vendor/etc/display/qdcm_calib_data_nv3051f_*panel_2lane.json` on V1.6.27 contain P3, sRGB, Native and HDR. When switching from P3 to sRGB, SurfaceFlinger changed from mode 9 to 7 and the Qualcomm driver from gamut 12 to 1 on both panels. The gamma tables stayed the same. Icy is a preference and does not guarantee D65 or gamma 2.2. [DDS Shot](https://github.com/bestoko/DDS-Shot) captured the interface. Judge the actual colors on the device.
