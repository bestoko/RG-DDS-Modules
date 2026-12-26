# Build one module from the repository root with PowerShell 7.
param([Parameter(Mandatory)][ValidateSet("Themes","Focus","AzaharCN","Power","Color")]$Module)
$ErrorActionPreference="Stop"
$PSNativeCommandUseErrorActionPreference=$true
$sdk=$env:ANDROID_HOME
if (!$sdk) {throw "Set ANDROID_HOME to the Android SDK directory"}
$tools=Join-Path $sdk 'build-tools/35.0.0'
$android=Join-Path $sdk 'platforms/android-36/android.jar'
$project=if ($Module -in 'Themes','Focus') {"LSPosed/DDS-$Module"} elseif ($Module -eq 'AzaharCN') {'LSPosed/AzaharCN'} else {"KernelSU/DDS-$Module"}
Push-Location (Join-Path $PSScriptRoot $project)
try {
    $work=Join-Path 'out' ([guid]::NewGuid().ToString('N'))
    New-Item -ItemType Directory -Force "$work/classes" | Out-Null
    $src='Menu.java'
    $dest='module/menu.apk'
    $manifest='AndroidManifest.xml'
    $api=31
    $cp=$android
    $dexArgs=@()
    $resources=@()
    if ($Module -in 'Themes','Focus','AzaharCN') {
        $src='Patch.java'
        $dest="DDS-$Module.apk"
        if ($Module -eq 'AzaharCN') {
            python generate.py "$work/Words.java"
            $src=@('Patch.java', "$work/Words.java")
            $dest='AzaharCN.apk'
        }
        $resources=@('-S','res','-A','assets')
        $api=30
        $jar='out/api-82.jar'
        if (!(Test-Path $jar)) {
            Invoke-WebRequest 'https://api.xposed.info/de/robv/android/xposed/api/82/api-82.jar' -OutFile $jar
        }
        if ((Get-FileHash $jar).Hash -ne 'F48C635F1C7469FDEC0E00AD2EA0B7A6B2F5B55065784A35B7CA3A84615E8E25') {throw 'Unexpected Xposed API jar'}
        $cp+=";$jar"
        $dexArgs=@('--classpath',$jar)
    } elseif ($Module -eq 'Color') {
        $src='panel/Panel.java'
        $manifest='panel/AndroidManifest.xml'
        $dest='module/panel.apk'
        $resources=@('-A','module/webroot')
    }
    javac -encoding UTF-8 --release 11 -cp $cp -d "$work/classes" $src
    jar cf "$work/classes.jar" -C "$work/classes" io
    & "$tools/d8.bat" --min-api $api --lib $android @dexArgs --output $work "$work/classes.jar"
    & "$tools/aapt.exe" package -f -M $manifest @resources -I $android -F "$work/base.apk"
    Push-Location $work
    try { & "$tools/aapt.exe" add base.apk classes.dex } finally { Pop-Location }
    & "$tools/zipalign.exe" -f 4 "$work/base.apk" "$work/aligned.apk"
    $key=$env:DDS_KEYSTORE
    if (!$key) {throw 'Set DDS_KEYSTORE to your own keystore path'}
    $passArgs=@()
    if ($env:DDS_STORE_PASS) { $passArgs=@("--ks-pass","env:DDS_STORE_PASS") }
    & "$tools/apksigner.bat" sign --ks $key @passArgs --out $dest "$work/aligned.apk"
    & "$tools/apksigner.bat" verify $dest
    if ($Module -eq 'Color') {python pack.py}
    if ($Module -eq 'Power') {
        if (!(Test-Path out/libc.so)) {adb pull /apex/com.android.runtime/lib64/bionic/libc.so out/libc.so}
        wsl -- sh native.sh
        Compress-Archive -Path module/keys,module/menu.apk,module/*.sh,module/module.prop,module/webroot -DestinationPath DDS-Power-v1.3.4.zip -Force
    }
} finally { Pop-Location }
