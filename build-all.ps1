$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $MyInvocation.MyCommand.Path

Write-Host "== Building Rust native library =="
Push-Location (Join-Path $root "rust-core")
cargo build --release
Pop-Location

$mc = Join-Path $env:APPDATA ".minecraft"
$nativeDir = Join-Path $mc "config\punchy"
New-Item -ItemType Directory -Force -Path $nativeDir | Out-Null
Copy-Item (Join-Path $root "rust-core\target\release\punchy_core.dll") (Join-Path $nativeDir "punchy_core.dll") -Force

Write-Host "== Building Fabric JAR =="
Push-Location (Join-Path $root "fabric-bridge")
gradle build
Pop-Location

Write-Host "Build finished. JAR: fabric-bridge\build\libs\punchy-animation-1.0.0.jar"
