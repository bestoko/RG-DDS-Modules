# DDS-Focus v1.0

[简体中文](README.md) · English

[DDS-Focus-v1.0.apk](https://github.com/bestoko/RG-DDS-Modules/releases/download/dds-focus-v1.0/DDS-Focus-v1.0.apk) · `io.github.bestoko.dds.focus`

After you touch and close the lower-screen quick menu, the D-pad and confirm button can control the launcher behind the game. DDS-Focus returns gamepad input to the upper screen when the same apps are still open.

Install the APK, enable **DDS-Focus** in LSPosed or Vector, select only **RGCubeCS** (`com.anbernic.control`), then reboot. No configuration is needed.

If the lower screen already had focus, it keeps it. The module skips restoration when locked, asleep, or when the foreground task ID or top component on either screen changes. It cannot detect an intentional focus change within the same task. To revert, disable the module and reboot.

Tested on ANBERNIC RG DDS with RGCubeCS 1.0.41_261211 and SeedlessDS 1.1.9 using simulated gamepad input. Other versions are untested.

Follow [BUILD.md](../../BUILD.md) and run `./build.ps1 Focus` from the repository root. Check logs with `adb logcat -s DDS-Focus`.
