# DDS-PlayDS v2.0

[简体中文](README.md) · [English](README_EN.md) · [v2.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-playds-v2.0/DDS-PlayDS-v2.0.zip.sha256)

Adds the gamepad declaration and keeps the location and camera declarations to improve Google Play compatibility on RG DDS. These declarations affect all apps. They do not provide a working camera or GPS. Apps that require physical hardware may still fail.

**Tested on RG DDS** — After installing the module and rebooting, we used a Google account enrolled in both beta programs to download and install the early access versions of [WatermelonDS](https://github.com/SapphireRhodonite/WatermelonDS) and [SeedlessDS](https://github.com/SapphireRhodonite/SeedlessDS) from the Google Play Store.

Install the ZIP in KernelSU Next and reboot. Install directly over v1 to upgrade. If Play still reports incompatibility, clear only the Play Store cache and reopen it. Disable or uninstall the module and reboot to revert the declarations.

Defaults include gamepad, location, network location, any camera, rear camera and autofocus. To customize, edit `/data/adb/dds_playds.conf` as root (UTF-8, LF, one setting per line), reinstall the ZIP and reboot.

- `camera=0` disables all camera declarations.
- `front=1` adds the front camera declaration when the camera group is enabled.
- `gps=1` adds the GPS declaration.

The last two options default to off. Remove the configuration file, reinstall and reboot to restore defaults. Uninstalling leaves your custom configuration in place.
