# Human-item decision register

Every `[HUMAN]` row in [`BUILD_PLAN.md`](../BUILD_PLAN.md) maps to one decision here. On 2026-12-31 the owner delegated the choices to the agent, so each row below records what was chosen, why, and what is automated. The register is enforced by `scripts/pns_human_decision_gate.ps1`: every open HUMAN row must cite an `H-Dnn` ID that exists here, and every automation path listed must exist.

**Classes**

- **Automated**: a script checks or enforces the decision. The decision is still recorded here.
- **Decided**: the agent chose an option and recorded why. No script is needed.
- **External gate**: a real person must act (identity, secret custody, physical capture, subjective look on device, or publishing). The agent cannot perform it, so the row stays open. Delegation covers choices, not attestations a person has to make about their own work.

| ID | BUILD_PLAN item | Class | Decision | Automation | Status |
|----|-----------------|-------|----------|------------|--------|
| H-D01 | Write primary CPH2583 serial into `scripts/pns_adb_device.env` | Device gate | The env file holds the serial of an **SM-T875 tablet** (`getprop ro.product.model`), not the CPH2583. The CPH2583 has to be connected before the primary serial can be set. | `scripts/pns_adb_env_health.ps1` (warns when stale) | Open |
| H-D02 | Owner GitLab login confirmed | Decided | **Not required.** GitHub Actions is the CI of record, and no gate depends on a GitLab login. The root `.gitlab-ci.yml` is not run by any gate. Reopen only if a GitLab mirror becomes a release path. | none | Closed (N/A) |
| H-D03 | Offline backup of `release.keystore` + `keystore.properties` | External gate | Secret custody is a human act. The agent does not read, copy, or store signing secrets. | `scripts/pns_keystore_verify.ps1` (SKIPs when no keystore is present) | Open |
| H-D04 | BOOT.1 approve bootstrap 0.15 → 1.10 upgrade | Decided | **Defer until Milestone H closes.** The 1.10 jump rewrites about 19 slash commands and rules, which is too much churn to review while Milestone H is still open. BOOT.3 stays open until then. | none (revisit at Milestone H close) | Closed (deferred) |
| H-D05 | OpenSSF Scorecard as a required branch-protection check | Decided | **No. Keep it non-blocking.** This is a solo-maintainer repo, and a required advisory score would block merges on signals the owner cannot act on quickly. Revisit when the score is stable at 7 or higher for a quarter. | `.github/workflows/scorecard.yml` (already non-blocking) | Closed |
| H-D06 | Dependabot: merge / defer / dismiss version PRs | Automated | **Triage is automated; merges stay with the owner.** Rules: green patch/minor → merge candidate; major → review; any red check → fix or rebase (stale-base failures are common). The Dependabot actor is now exempt from the soft PR-title check, which failed on every bot PR. The agent merged nothing. | `scripts/pns_dependabot_triage.ps1` (read-only, writes `hfr-runs/dependabot_triage_*.md`) | Open (triage running; merges pending) |
| H-D07 | Google developer verification: register app or add an advanced-flow install note | Automated + external | **Both.** The advanced-flow install note is in the README now. Identity registration with Google is an identity attestation, so the owner does it before January 2027. | README "Install & updates" section | Open (registration only) |
| H-D08 | ColorChecker Classic under controlled illuminant | External gate | Physical chart capture under a controlled light. No synthetic substitute gives an honest ΔE2000 result. | `scripts/pns_colorchecker_de2000_gate.py` (blocked until capture) | Open |
| H-D09 | Subjective device look: H.SCENE, HUD/LUT aesthetics, H.8.1, H.8.2, H.8.3, H.8.5 | External gate | **Human sign-off stays.** Objective proxy gates would be new feature work, so they are parked for human review rather than built now. These need the CPH2583 and a real scene. | none (parked) | Open |
| H-D10 | CRI-035 ACR open + color sign-off on OP13 aux DNGs | External gate | Opening DNGs in Adobe Camera Raw and judging color is a human act. The integrity and open gates are already scripted. | `scripts/dng_desktop_open_gate.py`, `scripts/dng_tiff_integrity_check.py` | Open |
| H-D11 | CRI-034 store listing and creative copy (`metadata/en-US`, Play creative, `PRIVACY.md`, `NOTICE`) | Automated + external | **Split.** The privacy-to-permission check is automated, and the Bluetooth and install-packages disclosures were added to `PRIVACY.md`. The store listing art and creative copy stay with the owner. | `scripts/pns_privacy_permission_gate.ps1` (PASS) | Open (creative only) |
| H-D12 | Community announcements | External gate | Outward-facing publishing. Never automated. | none | Open |
| H-D13 | Sign DESIGN_BRIEF (or file a deviation) | External gate | The brief is the owner's binding design. The agent does not sign it. | `docs/migration/DESIGN_BRIEF.md` | Open |
| H-D14 | Apple Developer / TestFlight setup | External gate | Paid account and identity gate. | none | Open |
| H-D15 | Provide a USB webcam or phone-as-gadget for UVC host proof | External gate | Hardware the owner has to supply. | none | Open |
| H-D16 | Visual IA sign-off (desktop) | External gate | Human visual judgment on the companion UI. | none | Open |

## Findings from this pass

- **Connected device is not the primary.** `adb devices` shows one device, an SM-T875 tablet. `scripts/pns_adb_device.env` points at it. This matters for every USB gate.
- **Manifest vs privacy copy:** `BLUETOOTH_SCAN` is declared but never used for scanning. It is disclosed honestly now. Removing it from the manifest is a follow-up, and needs device verification before it can be claimed fixed.
- **Dependabot:** 8 open PRs, all red at triage time. Most of the red comes from the bot PR-title check (fixed) and stale bases that predate the doc-link fix in PR #72. These need a rebase (`@dependabot rebase`), not code changes.

## Automation index

| Script | Purpose |
|--------|---------|
| `scripts/pns_human_decision_gate.ps1` | Fails if a HUMAN row has no register entry or a listed script is missing. |
| `scripts/pns_dependabot_triage.ps1` | Read-only Dependabot recommendation report. |
| `scripts/pns_privacy_permission_gate.ps1` | Every mapped manifest permission has a disclosure in `PRIVACY.md`. |
