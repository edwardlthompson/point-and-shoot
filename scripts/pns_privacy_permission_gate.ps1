# Privacy-copy drift gate (host, no device). Every runtime permission declared in the app manifest
# must be described in PRIVACY.md. Store/creative wording stays a human sign-off (CRI-034); this only
# catches a permission that ships without any disclosure.
#
# Decision H-D11 in docs/HUMAN_DECISIONS.md. Exit 0 = PASS, 1 = FAIL.
$ErrorActionPreference = "Stop"
$repoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $repoRoot

$manifest = Get-Content "app/src/main/AndroidManifest.xml" -Raw
$privacy = Get-Content "PRIVACY.md" -Raw

# permission short name -> disclosure token(s) that must appear in PRIVACY.md (case-insensitive; any one matches)
$required = [ordered]@{
    "CAMERA"                   = @("camera")
    "RECORD_AUDIO"             = @("microphone", "audio")
    "ACCESS_FINE_LOCATION"     = @("location")
    "ACCESS_COARSE_LOCATION"   = @("location")
    "INTERNET"                 = @("INTERNET", "network")
    "ACCESS_NETWORK_STATE"     = @("ACCESS_NETWORK_STATE", "network")
    "CHANGE_NETWORK_STATE"     = @("CHANGE_NETWORK_STATE", "network")
    "VIBRATE"                  = @("VIBRATE", "haptic")
    "ACCESS_NOTIFICATION_POLICY" = @("ACCESS_NOTIFICATION_POLICY", "Do Not Disturb")
    "NEARBY_WIFI_DEVICES"      = @("NEARBY_WIFI_DEVICES", "LAN")
    "BLUETOOTH_CONNECT"        = @("bluetooth")
    "BLUETOOTH_ADVERTISE"      = @("bluetooth")
    "BLUETOOTH_SCAN"           = @("bluetooth")
    "BLUETOOTH"                = @("bluetooth")
    "BLUETOOTH_ADMIN"          = @("bluetooth")
    "REQUEST_INSTALL_PACKAGES" = @("REQUEST_INSTALL_PACKAGES", "install")
    "READ_EXTERNAL_STORAGE"    = @("READ/WRITE_EXTERNAL_STORAGE", "READ_EXTERNAL_STORAGE", "storage")
    "WRITE_EXTERNAL_STORAGE"   = @("READ/WRITE_EXTERNAL_STORAGE", "WRITE_EXTERNAL_STORAGE", "storage")
}

$declared = [regex]::Matches($manifest, 'android\.permission\.([A-Z_]+)') | ForEach-Object { $_.Groups[1].Value } | Sort-Object -Unique
$failures = @()
$checked = 0
foreach ($perm in $declared) {
    if (-not $required.Contains($perm)) { continue }   # custom/unknown permissions are reviewed by hand
    $checked++
    $tokens = $required[$perm]
    $hit = $false
    foreach ($t in $tokens) { if ($privacy -match [regex]::Escape($t)) { $hit = $true; break } }
    if (-not $hit) { $failures += "$perm (none of: $($tokens -join ', '))" }
}

$unmapped = $declared | Where-Object { -not $required.Contains($_) }
if ($unmapped) { Write-Output "NOTE: permissions with no disclosure rule (add to this gate if user-visible): $($unmapped -join ', ')" }

if ($failures.Count -gt 0) {
    Write-Output "PRIVACY PERMISSION GATE: FAIL ($($failures.Count) undisclosed)"
    $failures | ForEach-Object { Write-Output "  missing disclosure: $_" }
    exit 1
}
Write-Output "PRIVACY PERMISSION GATE: PASS ($checked mapped permission(s) disclosed in PRIVACY.md)"
exit 0
