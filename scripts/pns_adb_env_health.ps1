# AUTO gate (BUILD_PLAN): PNS_ADB_SERIAL in scripts/pns_adb_device.env must match an online adb serial
# when a device is connected. Exit 0 = PASS / WARN / SKIP; exit 1 = FAIL (configured serial not online).
#   .\scripts\pns_adb_env_health.ps1

$ErrorActionPreference = "Stop"
. (Join-Path $PSScriptRoot "pns_adb_serial.ps1")

$adb = (Get-Command adb -ErrorAction SilentlyContinue)
if (-not $adb) {
    Write-Host "ADB ENV HEALTH: SKIP (adb not on PATH; run pns_resolve_adb.ps1 -PrependToPath)"
    exit 0
}

$online = @()
foreach ($line in (& adb devices 2>$null)) {
    if ($line -match '^(\S+)\s+device$') { $online += $Matches[1] }
}

if ($online.Count -eq 0) {
    Write-Host "ADB ENV HEALTH: SKIP (no device online)"
    exit 0
}

$configured = Read-PnsAdbSerialFromEnvFile -ScriptRoot $PSScriptRoot
if ([string]::IsNullOrWhiteSpace($configured)) {
    Write-Host "ADB ENV HEALTH: WARN (scripts/pns_adb_device.env has no PNS_ADB_SERIAL; online: $($online -join ', '))"
    exit 0
}

if ($online -contains $configured) {
    Write-Host "ADB ENV HEALTH: PASS (PNS_ADB_SERIAL=$configured is online)"
    exit 0
}

Write-Host "ADB ENV HEALTH: FAIL (PNS_ADB_SERIAL=$configured not in online devices: $($online -join ', '))"
exit 1
