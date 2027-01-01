# DDS C2C USB Fix

[简体中文](README.md) · English

Fixes an issue on RG DDS where connecting via a USB-C to USB-C (C2C) cable to a non-PD desktop motherboard Type-C port only charges without enumerating MTP/ADB (and may trigger Windows Port Reset Failed / Code 43). Automatically reverts to low-power mode on wall chargers and leaves A2C and OTG connections untouched.

[v1.1 ZIP](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip) · [SHA-256](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-c2c-usb-fix-v1.1/DDS-C2C-USB-Fix-v1.1.zip.sha256)

## What it fixes

When RG DDS is plugged into a non-PD desktop Type-C port using a C2C cable, Type-C detects `port0-partner` as `sink / device`, yet `/sys/class/usb_role/a600000.ssusb-role-switch/role` stays stuck at `none` and DWC3 remains in low-power mode. As a result, the PC never sees MTP/ADB and some hosts eventually fail SuperSpeed port reset with Code 43 (`USB\RESET_FAILURE`).

After a ~1 s debounce in this stuck state, the module switches `usb_role` to `device` so enumeration completes cleanly at USB 3.2 (`super-speed-plus`). If no USB host responds within 3.5 s (such as a dumb Type-C wall charger or power bank), it immediately restores `none` so DWC3 returns to low-power mode.

## Install and use

1. On ANBERNIC RG DDS with KernelSU Next, install the release ZIP under Modules and reboot.
2. Connect directly to a PC Type-C port with a C2C data cable. MTP and wired ADB should enumerate automatically within ~1–2 s.
3. Tap **Action** on the module card to inspect the background service, Type-C roles, and UDC link speed (and trigger an immediate one-shot probe if currently stuck at `none`).
4. You can also check the last recorded state via `adb shell su -c "cat /data/adb/modules/dds_c2c_usb_fix/status.txt"`.
5. Disable or remove the module in KernelSU Next and reboot to return to stock behavior.

## Scope and behavior

- Targets `ro.product.model = RG DDS` only. Does not modify system partitions or host drivers, and coexists cleanly with **DDS USB Guard**.
- Uses shell builtins with zero subprocess forks while unplugged. Native A2C, PD host, and OTG host connections are left untouched.
- Immediately skips `[DCP]` and `[PD_PPS]` chargers; probes non-PD Type-C chargers at most once per plug-in and reverts to `none`.

To package from source, zip the five files inside `module/` directly at the archive root with LF line endings.
