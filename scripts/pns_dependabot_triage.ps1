# Dependabot triage (read-only). Replaces the HUMAN "merge / defer / dismiss" pass with a
# deterministic recommendation per open PR. It never merges, closes, or comments.
#
# Rules (see docs/HUMAN_DECISIONS.md, decision H-D06):
#   MERGE_CANDIDATE  all required checks SUCCESS, semver patch/minor, not a GitHub Actions major
#   REVIEW_MAJOR     major version bump (any ecosystem) or GitHub Actions major: a human reads the changelog
#   FIX_OR_DEFER     any check FAILURE / ERROR / TIMED_OUT
#   WAIT             checks still pending, or version not parseable
#
# Usage: .\scripts\pns_dependabot_triage.ps1 [-OutDir hfr-runs]
param(
    [string]$OutDir = "hfr-runs"
)

$ErrorActionPreference = "Stop"
$repoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $repoRoot

$prJson = gh pr list --state open --author "app/dependabot" --limit 100 `
    --json number,title,headRefName,isDraft,statusCheckRollup,url 2>$null
if ($LASTEXITCODE -ne 0) { throw "gh pr list failed (is gh authenticated?)" }
$prs = @($prJson | ConvertFrom-Json)

function Get-BumpLevel([string]$title) {
    # Titles look like: "chore(deps): Bump X from 1.2.3 to 2.0.0 in the group"
    # Group PRs with several updates have no single from/to pair; they are treated as WAIT unless
    # every grouped line is visible (not the case in titles), so they fall to WAIT.
    if ($title -notmatch 'from (\d+(?:\.\d+)*) to (\d+(?:\.\d+)*)') { return "unknown" }
    $a = $Matches[1].Split('.') | ForEach-Object { [int]$_ }
    $b = $Matches[2].Split('.') | ForEach-Object { [int]$_ }
    if ($b[0] -ne $a[0]) { return "major" }
    $aMinor = if ($a.Count -gt 1) { $a[1] } else { 0 }
    $bMinor = if ($b.Count -gt 1) { $b[1] } else { 0 }
    if ($bMinor -ne $aMinor) { return "minor" }
    return "patch"
}

function Get-CheckState($rollup) {
    $items = @($rollup)
    if ($items.Count -eq 0) { return "pending" }
    $conclusions = foreach ($c in $items) {
        if ($c.conclusion) { $c.conclusion } elseif ($c.state) { $c.state } else { "PENDING" }
    }
    if ($conclusions | Where-Object { $_ -in @("FAILURE", "ERROR", "TIMED_OUT", "CANCELLED", "ACTION_REQUIRED", "FAILED") }) { return "red" }
    if ($conclusions | Where-Object { $_ -in @("PENDING", "QUEUED", "IN_PROGRESS", "WAITING", "EXPECTED", "") }) { return "pending" }
    return "green"
}

$rows = foreach ($pr in $prs) {
    $level = Get-BumpLevel $pr.title
    $checks = Get-CheckState $pr.statusCheckRollup
    $isActions = $pr.title -match 'github_actions|actions/|/actions'
    $rec = if ($checks -eq "red") { "FIX_OR_DEFER" }
           elseif ($checks -eq "pending") { "WAIT" }
           elseif ($level -eq "major" -or ($isActions -and $level -eq "major")) { "REVIEW_MAJOR" }
           elseif ($level -in @("patch", "minor") -and -not $pr.isDraft) { "MERGE_CANDIDATE" }
           else { "WAIT" }
    [pscustomobject]@{
        Number = $pr.number; Level = $level; Checks = $checks; Recommendation = $rec
        Title = ($pr.title -replace '\|', '/'); Url = $pr.url
    }
}

$stamp = Get-Date -Format "yyyyMMdd_HHmmss"
$outPath = Join-Path $repoRoot (Join-Path $OutDir "dependabot_triage_$stamp.md")
New-Item -ItemType Directory -Force -Path (Split-Path $outPath) | Out-Null

$lines = @()
$lines += "# Dependabot triage ($stamp)"
$lines += ""
$lines += "Open Dependabot PRs: $($rows.Count). Read-only recommendation; nothing merged or closed."
$lines += ""
$lines += "Note: a red toolchain-verify on an old Dependabot branch can be a stale base (e.g. the pre-PR #72 broken doc link). Rebase the PR (`@dependabot rebase`) and re-check before treating it as a code failure."
$lines += ""
$lines += "| PR | Recommendation | Bump | Checks | Title |"
$lines += "|----|----------------|------|--------|-------|"
foreach ($r in ($rows | Sort-Object Recommendation, Number)) {
    $lines += "| [#$($r.Number)]($($r.Url)) | $($r.Recommendation) | $($r.Level) | $($r.Checks) | $($r.Title) |"
}
$lines | Set-Content -Path $outPath -Encoding utf8

$summary = $rows | Group-Object Recommendation | ForEach-Object { "$($_.Name)=$($_.Count)" }
Write-Output "DEPENDABOT TRIAGE: $($rows.Count) open -> $($summary -join ', ')"
Write-Output "Report: $outPath"
