# Human-item decision gate (host, no device).
# Checks that docs/HUMAN_DECISIONS.md and BUILD_PLAN.md agree:
#   1. every open [HUMAN] row in BUILD_PLAN.md cites an H-Dnn ID,
#   2. every cited ID exists in the register,
#   3. every automation path named in the register exists in the repo.
# Exit 0 = PASS, 1 = FAIL.
$ErrorActionPreference = "Stop"
$repoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $repoRoot

$register = Get-Content "docs/HUMAN_DECISIONS.md" -Raw
$plan = Get-Content "BUILD_PLAN.md" -Raw
$failures = @()

$registerIds = [regex]::Matches($register, '(?m)^\| (H-D\d{2}) \|') | ForEach-Object { $_.Groups[1].Value } | Sort-Object -Unique

# 1 + 2: open HUMAN rows in BUILD_PLAN must reference a register ID that exists
$openHuman = [regex]::Matches($plan, '(?m)^- 🔲 .{0,4}\[HUMAN\].*$') | ForEach-Object { $_.Value }
foreach ($row in $openHuman) {
    $ids = [regex]::Matches($row, 'H-D\d{2}') | ForEach-Object { $_.Value }
    if ($ids.Count -eq 0) { $failures += "BUILD_PLAN open HUMAN row has no H-Dnn decision ID: $($row.Substring(0, [Math]::Min(90, $row.Length)))" }
    foreach ($id in $ids) {
        if ($registerIds -notcontains $id) { $failures += "BUILD_PLAN cites $id which is not in docs/HUMAN_DECISIONS.md" }
    }
}

# 3: automation paths named in the register must exist (skip 'none' and placeholders)
$pathTokens = [regex]::Matches($register, '`((?:scripts|docs|app|\.github)/[^`\s]+)`') | ForEach-Object { $_.Groups[1].Value } | Sort-Object -Unique
foreach ($p in $pathTokens) {
    if (-not (Test-Path -LiteralPath (Join-Path $repoRoot $p))) { $failures += "register names a missing path: $p" }
}

if ($failures.Count -gt 0) {
    Write-Output "HUMAN DECISION GATE: FAIL ($($failures.Count) issue(s))"
    $failures | ForEach-Object { Write-Output "  $_" }
    exit 1
}
Write-Output "HUMAN DECISION GATE: PASS ($($registerIds.Count) decisions, $($openHuman.Count) open HUMAN row(s) all linked, $($pathTokens.Count) automation path(s) present)"
exit 0
