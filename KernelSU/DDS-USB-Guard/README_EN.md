# DDS USB Guard

[简体中文](README.md) · English

On RG DDS, restores a 500 mA input limit when a configured USB 2.0 standard data connection stays at 100 mA. Keeps wired ADB available. The battery can still drain during gameplay.

[v1.0 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-usb-guard-v1.0/DDS-USB-Guard-v1.0.zip.sha256)

## Install and use

1. On ANBERNIC RG DDS with KernelSU Next, install the release ZIP under Modules and reboot.
2. Connect to a PC with a USB data cable. The service checks the connection automatically. To inspect its last action, run `adb shell su -c "cat /data/adb/modules/dds_usb_guard/status.txt"`. Check the live limit with `adb shell cat /sys/class/power_supply/usb/input_current_limit` (µA).
3. Optional: tap Action to start a one-shot 15-minute sleep timer. Tap again to cancel. At expiry it puts the device to sleep if Azahar Plus is in front, even during active play. Off by default.
4. Disable or remove the module in KernelSU Next and reboot to return to stock behavior.

## Scope and test

Only targets configured High-Speed SDP connections on the tested RG DDS device paths. It checks voltage, temperature, battery status and current limits. It does not request PD, change the host port, or force higher current on other connection types. If a guard condition stops adjustment, unplug and reconnect after conditions normalize.

In one Ace Attorney 5 dialogue scene, USB input averaged 70 mA before (60 s) and 447 mA after (180 s). Mean net battery discharge fell from 1,281 to 767 mA. Results depend on the cable, host and workload.

To package from source, zip the four files inside `module/` directly at the archive root with LF line endings.
