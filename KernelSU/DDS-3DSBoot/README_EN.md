# DDS 3DS Boot

[简体中文](README.md) · English

[Download DDS-3DSBoot-v1.0.zip](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-3dsboot-v1.0/DDS-3DSBoot-v1.0.zip) · Toko · `dds_anmboot`

The 3DS logo appears on the top screen as red waves sweep past it. The Nintendo logo fades in on the bottom screen and stays in place. Both images scale by 3× to fill their screens without cropping.

| Top · 1200 × 720 | Bottom · 960 × 720 |
| :---: | :---: |
| ![Top](../../assets/3dsboot/top.png) | ![Bottom](../../assets/3dsboot/bottom.png) |

<details><summary>Top screen during the entrance animation</summary>

![Top screen during the entrance animation](../../assets/3dsboot/intro.png)

</details>

> **Why the ANBERNIC logo still appears**
> UEFI draws the first logo before Android and KernelSU start. DDS 3DS Boot covers only the Android boot animation. **Replacing the logo directly in the signed UEFI firmware can prevent the device from booting.** Do not flash UEFI for this module.

## Installation guide

Tested on RG DDS V1.6.27 with KernelSU Next. Other model or firmware identifiers are skipped.

1. Install **DDS-3DSBoot-v1.0.zip** in KernelSU Manager and reboot.
2. To restore the stock animation, disable or remove DDS 3DS Boot and reboot.

The stock animation keeps running underneath. The overlay exits on Android’s boot animation exit signal and has a 16-second timeout. If startup does not complete normally, the module stays disabled. Reinstall to retry.

## Build

With Android SDK 36, Build Tools 35.0.0, JDK 17+ and Python 3, set ANDROID_HOME and run `./build.ps1` → `out/DDS-3DSBoot-v1.0.zip`
