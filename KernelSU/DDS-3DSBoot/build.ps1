$ErrorActionPreference='Stop'
Push-Location $PSScriptRoot
try {
  $lib=Join-Path $env:ANDROID_HOME 'platforms/android-36/android.jar'
  $d8=Join-Path $env:ANDROID_HOME 'build-tools/35.0.0/d8.bat'
  New-Item -ItemType Directory -Force out | Out-Null
  javac --release 11 -cp $lib -d out Probe.java
  if($LASTEXITCODE){throw 'javac failed'}
  & $d8 --lib $lib --min-api 34 --output out/probe.jar out/Probe.class
  if($LASTEXITCODE){throw 'd8 failed'}
  python pack.py
  if($LASTEXITCODE){throw 'pack failed'}
} finally { Pop-Location }
