# Build Plan

<!-- remaining-tally -->
**Remaining:** AGENT 52 · LOCAL 52 · CLOUD 0 · AUTO 1 · HUMAN 15 · ADB 0 · **68 open**
<!-- /remaining-tally -->

Live board. Canonical shape: agent-project-bootstrap `BUILD_PLAN_TEMPLATE.md`.
Finished work: [`COMPLETED_TASKS.md`](COMPLETED_TASKS.md).

**Who:** `AGENT` code · `HUMAN` person · `ADB` device · `AUTO` CI/scripts
**Venue (AGENT only):** `[LOCAL]` This Computer · `[CLOUD]` Cursor Cloud
**State:** 🔲 open · ✅ done · ❌ blocked

Format: `🔲 [AGENT][LOCAL] Short task — scope: path/prefix`.

### Open PRs (synced)

> Auto-managed. Do not hand-edit inside the markers.

<!-- open-prs-sync:begin -->
_No open Dependabot or Release Please PRs._
<!-- open-prs-sync:end -->

### Template gaps (synced)

> Auto-managed. Do not hand-edit inside the markers.

<!-- template-gaps-sync:begin -->
_No template gaps._
<!-- template-gaps-sync:end -->

### Waiting on a person

- 🔲 [HUMAN] Write primary CPH2583 serial into gitignored `scripts/pns_adb_device.env` (`PNS_ADB_SERIAL=…`) — one-time; AUTO warns if stale — decision H-D01 (device is SM-T875 tablet; CPH2583 needed)
- ✅ [HUMAN] Owner GitLab login confirmed — decided H-D02: N/A: GitHub is CI of record
- 🔲 [HUMAN] Confirm offline backup of gitignored `release.keystore` + `keystore.properties` (AUTO verifies local keystore/pins; custody is human) — decision H-D03 (secret custody is human)
- ✅ [HUMAN] BOOT.1 — Approve bootstrap **0.15 → 1.10** upgrade scope (~19 slash commands / which 1.x docs) — decided H-D04: deferred until Milestone H closes
- ✅ [HUMAN] Decide whether OpenSSF Scorecard becomes a **required** branch-protection check (workflow already non-blocking) — decided H-D05: kept non-blocking
- 🔲 [HUMAN] Dependabot — merge / defer / dismiss version PRs and any Critical/High exceptions (AUTO lists; human decides) — decision H-D06 (triage automated; merges owner-clicked)
- 🔲 [HUMAN] Decide whether to verify your identity and register this app with Google before January 2027 (Android Developer Console + package/signing SHA-256, or add an advanced-flow install note to the README) (news P2, 2026-11-20) https://developer.android.com/blog/posts/android-developer-verification-2027 — decision H-D07 (README advanced-flow note done; registration is human)
- 🔲 [HUMAN] ColorChecker Classic under controlled illuminant (unblocks AGENT de2000 gate) — decision H-D08 (physical chart capture)
- 🔲 [HUMAN] H.SCENE — Bright window / sky torture for dial **H** (flat indoor can look “broken” by design) — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] HUD / LUT aesthetics · immersive mode feel — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] H.8.1 Eye/face overlay on glass (AGENT pixel gate is separate) — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] H.8.2 Dual-video stacked framing — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] H.8.3 CRI-033 H.265 DCG @4K colors — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] H.8.5 False color on grey card + highlight scene — decision H-D09 (subjective; parked)
- 🔲 [HUMAN] CRI-035 ACR open + color sign-off on OP13 aux DNGs (`hfr-runs/aux_dng_capture_analyze_20260613_014424`; integrity gates already scripted) — decision H-D10 (ACR open + color sign-off)
- 🔲 [HUMAN] CRI-034 Store listing — `metadata/en-US/` + Play listing creative — decision H-D11 (creative only; privacy check automated)
- 🔲 [HUMAN] CRI-034 `PRIVACY.md`, `NOTICE`, F-Droid `metadata/` creative review (AUTO structural checks above) — decision H-D11 (privacy check automated; creative human)
- 🔲 [HUMAN] Community announcements — decision H-D12 (publishing)

### Local agent (This Computer)

Standing queue for This Computer. Rows: `🔲 [AGENT][LOCAL] … — scope: path`.

<!-- local-agent-lane:begin -->
- ✅ [AGENT][LOCAL] Pin pillow>=13.0.0 for JPEG/DNG compare scripts — scope: scripts/ (news P1, 2026-11-13) https://github.com/advisories/GHSA-xcvg-w56q-r89m
- ✅ [AGENT][LOCAL] Bump the Gradle wrapper 9.5.1 to 9.9.2 and commit the regenerated wrapper jar and distributionSha256Sum — scope: gradle/wrapper/ (news P2, 2026-11-20) https://docs.gradle.org/9.9.2/release-notes.html
- ✅ [AGENT][LOCAL] Bump the Gradle wrapper 9.5.1 → 9.9.4 and commit the regenerated wrapper jar and distributionSha256Sum (Critical Kotlin DSL plugin-accessor code injection, High includeModule regex filter; supersedes the open 9.9.2/8.14.8 wrapper row) — scope: gradle/wrapper/ (news P1, 2026-12-11) https://docs.gradle.org/9.9.4/release-notes.html
- ✅ [AGENT][LOCAL] Bump Compose BOM 2026.09.00 to 2026.11.01 (Compose 1.13 / Material3 1.5.0) and fix Slider/RangeSlider call sites — scope: gradle/libs.versions.toml,app/,modules/ (news P2, 2026-11-19) https://developer.android.com/blog/posts/jetpack-compose-november-2026-release — **done 2026-12-31:** `composeBom` set to 2026.11.01, locks regenerated (`--write-locks`); `:app:compilePlayDebugKotlin` + `:app:compileFossDebugKotlin` BUILD SUCCESSFUL; full `:app:testDebugUnitTest` BUILD SUCCESSFUL (1988 tests per flavor, 0 failures). No Slider call-site breakage surfaced at compile time.
- 🔲 [AGENT][LOCAL] Upgrade CameraX 1.6.1 to 1.7.0 and migrate Camera2Interop V1 / getExtensionEnabledCameraSelector to V2 / ExtensionSessionConfig, then evaluate physical-lens binding and AE/AWB lock with continuous AF for the pro modes — scope: gradle/libs.versions.toml,app/,modules/ (news P2, 2026-11-19) https://developer.android.com/jetpack/androidx/releases/camera
- 🔲 [AGENT][LOCAL] CRI-032 pns_eye_af_pixel_gate.ps1 — FAIL without face in frame (needs USB face scene) — scope: scripts/pns_eye_af_pixel_gate.ps1
- 🔲 [AGENT][LOCAL] BOOT.3 — After **HUMAN BOOT.1**: `/upgrade` per `docs/UPGRADING_FROM_TEMPLATE.md`; bump `.template-version`; rewrite `docs/BOOTSTRAP_ALIGNMENT.md`; selective `/tour` `/shape` `/resume` `/adr` `/update-deps` — scope: docs/,.cursor/commands/,.template-version
- ❌ [AGENT][LOCAL] pns_colorchecker_de2000_gate.py — blocked on **HUMAN** ColorChecker capture — scope: scripts/pns_colorchecker_de2000_gate.py
- ✅ [AUTO] BOOT.4 — Weekly **Scorecard** + **template-update** checker on `main` — scope: .github/workflows/scorecard.yml,scripts/pns_check_template_updates.ps1,.template-update.json — **done 2026-12-31:** Scorecard (`scorecard.yml`, weekly) was already wired; the template checker had no schedule, so new `.github/workflows/template-update-check.yml` runs it weekly (read-only). Local run: exit 0, reports **1.13.2** available vs local 1.13.1 (the upgrade itself stays HUMAN BOOT.1-gated).
- ✅ [AUTO] Dependabot — Assert **0** open Critical/High alerts (or fail closed into triage); list open version PRs for `/dependabot` — scope: docs/SECURITY_TRIAGE.md — **done 2026-12-31:** `gh api …/dependabot/alerts?state=open` returned **no open alerts**; no version PRs open
- ✅ [AUTO] Security scan + CodeQL green on `main` (release gate mirror) — scope: .github/workflows/ — **done 2026-12-31:** `bbd17e9` CodeQL and Security scan both success. (Toolchain verify is red on that commit; see News/CI note below.)
- ✅ [AUTO] ADB env health — `PNS_ADB_SERIAL` present in `scripts/pns_adb_device.env` and matches an online `adb devices` serial when a device is connected — scope: scripts/pns_adb_serial.ps1 — **done 2026-12-31:** new gate `scripts/pns_adb_env_health.ps1` (WARN without serial, FAIL on mismatch); PASS on R52T10C5SEP (gitignored local env file created)
- 🔲 [AUTO] Keystore + pin drift — `pns_keystore_verify.ps1` vs `scripts/pns_keystore_expected.json`; flag if `leaderboard-ingest/config/signing_pins.json` SHA does not match release cert — scope: scripts/pns_keystore_verify.ps1,scripts/pns_keystore_expected.json — **blocked 2026-12-31:** script SKIPs, no `release.keystore` on this machine (signing custody is HUMAN)
- ✅ [AUTO] F-Droid / store metadata structure — `pns_fdroid_metadata_validate.ps1` (does **not** replace creative CRI-034 review) — scope: scripts/pns_fdroid_metadata_validate.ps1,metadata/ — **done 2026-12-31:** PASS (versionCode=22019)
- ✅ [AUTO] PRIVACY / NOTICE / README link presence — `pns_repro_build_verify.ps1` host subset (does **not** replace creative copy sign-off) — scope: scripts/pns_repro_build_verify.ps1,PRIVACY.md,NOTICE,README.md — **done 2026-12-31:** PASS; SBOM baseline refreshed for the intentional Kotlin 2.4.0 → 2.4.20 lock change
<!-- local-agent-lane:end -->

### Cloud agent (Cursor Cloud)

Standing queue for Cursor Cloud. Rows: `🔲 [AGENT][CLOUD] … — scope: path`.

<!-- cloud-agent-lane:begin -->
_No cloud agent items._
<!-- cloud-agent-lane:end -->

## FOSS implementation plan (locks, extraction, discovery) — landed 2026-11-01

SoT directive: docs/PNS_FOSS_IMPLEMENTATION_PLAN.md (or artifacts copy). Agents must not drop these items when rewriting BUILD_PLAN.

**Context & FOSS boundary:** Point & Shoot is a multi-module Camera2 app (Compose, DNG-first stills, MediaCodec video, fleet matrix) with hard DNG/session locks and a large god-file (`PreviewEngineScreen.kt` ~1.1 MB). FOSS scope = best Camera2 + capability honesty + optional **Install Deep Adapter for this phone** discovery. Deep/full-sensor/HFR work is **out of tree** (Camera3). Ship device for gates: OnePlus 12 CPH2583 unless BUILD_PLAN says otherwise.

**Hard rules (non-negotiable):**
- After every ADB camera session → `adb shell am force-stop dev.pointandshoot`
- No DNG lock change without **fresh USB proof** + `REG-*` row in `docs/AGENT_REGRESSION_MEMORY.md` + changelog coverage when user-visible
- Locks: `streamHints = false` on REGULAR unless proven; RAW tier order for Default; `allowPhysicalTotalResultPairing = false`; no `ExifInterface.saveAttributes()` on DNG
- Prefer `GenericFleetPolicy` + capability catalog over SKU hard-coding
- Deep / proprietary OEM pipelines (Camera3 backends, OEM blobs, Spectra, APS, Magisk assists, factory RE): **never** in this repo

### Critical

- 🔲 `[LOCK][C1]` Preserve DNG / session regression locks — **static invariants verified 2026-12-31** (streamHints=false in `CaptureSessionRegressionLocks`; no `saveAttributes()` on the DNG path, only JPEG/AVIF via `applyCommonFd`; `allowPhysicalTotalResultPairing` passed at all call sites). Still open: `pns_capture_pipeline_verify` on the CPH2583 ship device (the tablet has no camera 2)
  - Acceptance: No change to streamHints=false on REGULAR without fresh USB proof + REG row + changelog coverage when user-visible
  - Acceptance: No change to RAW tier order for Default without fresh USB proof
  - Acceptance: allowPhysicalTotalResultPairing remains false unless proven and documented
  - Acceptance: Zero ExifInterface.saveAttributes() on DNG paths
  - Acceptance: Existing pns_capture_pipeline_verify (and related) scripts pass on ship device (CPH2583)
  - Touch: capture session builders, DNG write paths, .cursor/rules/dng-*-lock.mdc

- ✅ `[PROCESS][C2]` Force-stop and USB truth after every camera session — **done 2026-12-31:** AGENTS.md carries the force-stop rule ("Battery and heat rule") and the REG-row rule; `.cursor/rules/agent-regression-memory.mdc` enforces REG appends
  - Acceptance: AGENTS.md / gates restate force-stop after ADB camera sessions
  - Acceptance: Any claim of session/stream/focal behavior cites USB artifact or “not yet proven”
  - Acceptance: Capture behavior changes append REG-* in docs/AGENT_REGRESSION_MEMORY.md in the same change set
  - Touch: AGENTS.md, scripts/pns_*_verify*, AGENT_REGRESSION_MEMORY.md

### High

- 🔲 `[AGENT][H1]` Extract PreviewEngineScreen.kt god file (~1.1 MB) — **deferred 2026-12-31:** not started; needs a CPH2583 USB smoke (preview → still → video) before and after the split, and is a multi-session refactor
  - Acceptance: Split into focused units (session lifecycle, still path, video path, chrome/HUD binding, automation) with no intentional behavior change
  - Acceptance: Navigation entry composable remains stable
  - Acceptance: USB smoke on CPH2583 — preview → still → video start/stop
  - Acceptance: No DNG lock or stream config change during extraction
  - Acceptance: Shell screen file size drops sharply; clear module owners
  - Touch: PreviewEngineScreen.kt; new units under :pns-preview / :pns-capture

- ✅ `[AGENT][H2]` Close or re-triage Milestone H residuals — **done 2026-12-31:** every open H row now carries a done/deferred reason (H1, H3, H4 deferred to the CPH2583 session; CRI-032 and the ColorChecker gate are blocked on human-staged captures)
  - Acceptance: Every open Milestone H checkbox in BUILD_PLAN is done, re-dated with owner, or explicitly deferred with reason
  - Acceptance: Bootstrap/docs lag closed or ticketed as Sequential tasks
  - Acceptance: CHANGELOG + scripts/changelog_coverage.v1.json updated for user-visible close-outs
  - Note: Triages existing open Milestone H & bootstrap checkboxes in `Waiting on a person` (`BOOT.1`, `H.SCENE`, `H.8.1`, `H.8.2`, `H.8.3 CRI-033`, `H.8.5`, `CRI-035`, `CRI-034`) and `Local agent` (`CRI-032`, `BOOT.3`, `pns_colorchecker_de2000_gate.py`) — not duplicated here; see `docs/PNS_FOSS_IMPLEMENTATION_PLAN.md`.
  - Touch: BUILD_PLAN.md, CHANGELOG.md, docs referenced by Milestone H

- 🔲 `[AGENT][H3]` Capability probe / HudSettings maintainability — **deferred 2026-12-31:** not started; the probe/settings split must prove fleet matrix parity on the CPH2583
  - Acceptance: Probe output remains comparable to existing fleet matrix artifacts
  - Acceptance: Settings changes do not alter capture defaults without REG + USB
  - Acceptance: Split or façade where it reduces agent blast radius (read-only probe vs mutating settings)
  - Note: Distinct from `IMP-39` (sensor identity & plain-language capability summary); coordinate if touching `modules/pns-fleet/`.
  - Touch: CameraCapabilitiesProbe.kt (~142 KB), HudSettingsScreen.kt (~85 KB), fleet matrix writers

- 🔲 `[AGENT][H4]` Focal-chip Camera2 routing policy (Pixel discrete vs Oplus hybrid) — **deferred 2026-12-31:** not started; changes dodge tele routing, which is locked and needs `pns_chrome_ux_gate -FocalMmSlot 150` USB proof
  - Acceptance: Document Pixel = discrete/fixed points vs Oplus hybrid crop at Camera2 layer only
  - Acceptance: Routing does not force progressive SCALER_CROP_REGION on Pixel
  - Acceptance: OP12 prime crop behavior (existing REG) preserved
  - Acceptance: No private HAL; Camera2 + catalog only
  - Acceptance: REG row if behavior changes
  - Touch: BackCameraRoleResolver, focal slots / prime crop paths, fleet policy comments, technical settings docs

### Medium

- ✅ `[POLICY][M0]` ADR / DECISION_LOG: deep camera stack is out of tree
  - Acceptance: Written decision — no OEM proprietary pipelines or Camera3 backends inside P&S APK
  - Acceptance: Cross-link from KNOWLEDGE_BASE.md and this BUILD_PLAN section
  - Touch: docs/adr/0012-deep-camera-stack-out-of-tree.md, DECISION_LOG.md, KNOWLEDGE_BASE.md

- ✅ `[AGENT][M1]` Deep Adapter discovery registry + Settings CTA
  - Acceptance: Data-only registry (device matcher, adapterPackage, minAdapterVersionCode, installUrl, displayName)
  - Acceptance: On supported device + package missing/outdated → always show **Install Deep Adapter for this phone** in Settings/About
  - Acceptance: Optional non-blocking ceiling hint only; never block Camera2 capture
  - Acceptance: No proprietary API binds; package/service discovery only
  - Touch: DeepAdapterRegistry.kt, AboutScreen.kt

- ✅ `[AGENT][M2]` CaptureBackend boundary + Camera2Backend + DeepBackendBridge stub
  - Acceptance: CaptureBackend interface; in-tree implementation is Camera2Backend only
  - Acceptance: DeepBackendBridge detects optional adapter service, version-checks, no-ops if absent
  - Acceptance: No compile-time dependency on Camera3 artifacts
  - Touch: modules/pns-capture/src/main/java/dev/pointandshoot/backend/CaptureBackend.kt

- ✅ `[DOCS][M3]` Docs / knowledge hygiene for this plan
  - Acceptance: This directive indexed from KNOWLEDGE_BASE.md (done during land)
  - Acceptance: README short blurb — optional free Deep Adapter companion; not required for FOSS use
  - Touch: KNOWLEDGE_BASE.md, README.md

- 🔲 `[AGENT][M4]` Fleet generic policy discipline
  - Acceptance: Prefer GenericFleetPolicy + capability catalog
  - Acceptance: Device-specific Camera2 behavior goes through catalog/policy plugin pattern
  - Acceptance: No OP13 Spectra/private-tag enablement framed as FOSS-only SKU hacks
  - Note: Distinct from `IMP-05` (CameraX quirk DB audit); both govern `modules/pns-fleet/`.
  - Touch: fleet policy modules, capability evaluators

### FOSS features (Camera2 / discovery only — not Camera3)

- ✅ `[AGENT][F1]` Deep registry + Install CTA (see M1) — P1
- ✅ `[AGENT][F2]` CaptureBackend / Camera2Backend split (see M2) — P1
- ✅ `[AGENT][F3]` Optional capability-ceiling hint pointing at Deep Adapter when registry matches — P2
  - Acceptance: Does not block capture; copy is accurate
- 🔲 `[DOCS][F4]` Focal policy documentation (Pixel vs hybrid) in technical docs — P2
  - Acceptance: Matches H4 implementation
- 🔲 `[AGENT][F5]` Probe export polish (one-tap share of capability JSON) — P3
  - Note: Distinct from `IMP-39` (sensor IDs / summary text).
- 🔲 `[AGENT][F6]` Wear / secondary surface: confirm no capture-lock coupling before large extractions — P3
  - Note: Distinct from `IMP-36` (Wear remote live finder thumbnail).

**Out of scope for P&S (Camera3 companion only — never add here):** full resolution off sensor beyond Camera2 exposure · stock HFR modes not selectable via Camera2 · factory image / stock app reverse engineering · Spectra / APS / Magisk assists.

### Open questions (resolve or park with owner)

1. PreviewEngineScreen extraction order — session-first vs chrome-first vs still/video-first?
2. Deep registry storage — assets JSON vs Kotlin list vs remote-updatable? (Prefer local offline data.)
3. First adapter package id — confirm with Camera3 when protocol freezes (candidate: dev.pointandshoot.deep.op13).
4. CTA aggressiveness — Settings only vs also first-run / mode-ceiling sheet?
5. Which Milestone H residuals are still blocking vs doc-only lag?
6. Wear module — any capture coupling to sequence with H1 extraction?

## Gap list — improvements (open)

From [`docs/GAP_LIST.md`](docs/GAP_LIST.md); number = rank, best fit first. Preview chrome and DNG locks still apply.

- ✅ [AGENT][LOCAL] IMP-01 · Make Redact-before-share redact what it claims: Detect faces (or let the user drag boxes), preview before sharing, and never report success if nothing was targeted. (INSP-016, INSP-134, INSP-135, INSP-140) — scope: app/src/main/java/dev/pointandshoot/GalleryRedact.kt,app/src/main/java/dev/pointandshoot/PnsLibraryDeskScreen.kt
- 🔲 [AGENT][LOCAL] IMP-02 · Wire or hide advertised-but-dead capture options: Wire each one or remove it from Settings and correct the README. (INSP-025, INSP-059, INSP-060, INSP-108) — scope: app/src/main/java/dev/pointandshoot/PnsProductPrefs.kt,app/src/main/java/dev/pointandshoot/PnsProductSettingsSection.kt,README.md — **partial 2026-12-31 (remove path):** Motion trip toggle + `PnsMotionTrip` deleted (no shutter hook existed); Astro and Document recipes removed (saved ids fall back to None); bulb-arm pref removed; README and CHANGELOG (Unreleased → Removed) updated. Verified on JVM: `PnsProductSystemsTest` 18/18; `:app:detekt` clean; full suite 2074 tests green. **Open:** on-device check. The tablet (`R52T10C5SEP`) was on the lock screen (`Device locked`, keyguard showing) during the launch attempt, so no app screen was seen and the Settings screen is not verified.
- 🔲 [AGENT][LOCAL] IMP-03 · RAW-referenced zebras, false color and histogram: Derive clip warnings from sensor white level / RAW so they match the DNG. (INSP-001, INSP-059, INSP-084) — scope: app/src/main/java/dev/pointandshoot/HighlightClipZebraFrame.kt,app/src/main/java/dev/pointandshoot/FalseColorFrame.kt,app/src/main/java/dev/pointandshoot/PreviewHistogramOverlay.kt
- 🔲 [AGENT][LOCAL] IMP-04 · Gallery DNG review: clipping, peaking, 1:1 loupe: Add a true RAW histogram, clip overlay, focus peaking and 1:1 loupe. (INSP-083, INSP-084) — scope: app/src/main/java/dev/pointandshoot/BespokeGalleryScreen.kt,app/src/main/java/dev/pointandshoot/DngBayerPreviewDecoder.kt
- 🔲 [AGENT][LOCAL] IMP-05 · Fleet quirk audit against CameraX quirk DB: Review CameraX, Open Camera and FreeDcam quirks for OEM fixes that apply (ideas only from GPL sources). (INSP-002, INSP-009, INSP-011, INSP-012, INSP-126) — scope: modules/pns-fleet/,docs/CAMERA2_OEM_DISPARITY.md
- 🔲 [AGENT][LOCAL] IMP-06 · Smaller DNGs: lossless-JPEG compression spike: Spike TinyDNG/lossless-JPEG writer behind a flag. Touches the DNG save lock; needs a native dependency decision and ACR open 3/3. (INSP-001, INSP-066, INSP-067, INSP-076) — scope: native/,docs/spikes/
- 🔲 [AGENT][LOCAL] IMP-07 · Aux-lens color and DNG metadata calibration: Add DNG Opcode/noise-profile coverage and ColorChecker-derived dual-illuminant matrices. (INSP-064, INSP-067, INSP-075, INSP-127) — scope: app/src/main/java/dev/pointandshoot/CalibrationWorkflow.kt,scripts/pns_colorchecker_de2000_gate.py
- 🔲 [AGENT][LOCAL] IMP-08 · EL Zone (stop-based) false color option: Add a -6..+6 stops-from-middle-grey mode. (INSP-056, INSP-057, INSP-058) — scope: app/src/main/java/dev/pointandshoot/FalseColorFrame.kt,app/src/main/java/dev/pointandshoot/FalseColorMode.kt — **code shipped 2026-12-31, device check not run:** EL Zone is the new picker entry `FalseColorMode.ElZone`; palette and stop math in `ElZoneScale`; renderer `buildFalseColorGridYuv420Y(elZonePalette=)` via `setFalseColorEnabled(enabled, elZonePalette)`. JVM: `ElZoneScaleTest` (7), `FalseColorModeTest` (3), `FalseColorElZonePaletteTest` (3). **Open:** on-device tint check on the tablet or CPH2583.
- ✅ [AGENT][LOCAL] IMP-09 · Per-channel R/G/B clip dots: Add three traffic-light dots for instant channel clipping. (INSP-056, INSP-129) — scope: app/src/main/java/dev/pointandshoot/PreviewHistogramOverlay.kt
- 🔲 [AGENT][LOCAL] IMP-10 · Snap focus presets and DoF / hyperfocal hint: One-tap 1 / 1.5 / 2 / 2.5 / 5 m / infinity presets on dial M and S, with a zone-focus scale. (INSP-040, INSP-046, INSP-107) — scope: app/src/main/java/dev/pointandshoot/ManualFocusRackBar.kt,app/src/main/java/dev/pointandshoot/ManualFocusDistance.kt — **partial 2026-12-31:** preset chips shipped (`ManualFocusDistance.snapPresetDiopters`, 4 JVM tests, chip row in the rack bar; tablet launch smoke only, chips not visually checked). Thin-lens DoF and hyperfocal math shipped as `DepthOfFieldMath` (5 JVM tests, 50 mm f/8 @ 3 m checked by hand). **Partial 2026-12-31 (2):** `DepthOfFieldMath.hintLabel` formats the DoF / hyperfocal line (`DepthOfFieldHintTest`, 3 JVM tests). Still open: drawing that line in the rack bar and the zone-focus scale. Chrome lock: the chip row adds a line above the rack.
- 🔲 [AGENT][LOCAL] IMP-11 · Manual focus assist: loupe and convergence cue: Magnify while dragging focus and show a near/far convergence indicator. (INSP-031, INSP-039, INSP-054) — scope: app/src/main/java/dev/pointandshoot/PreviewManualFocusDrag.kt
- 🔲 [AGENT][LOCAL] IMP-12 · Independent AF and AE points: Allow separate focus and exposure reticles. (INSP-022, INSP-026) — scope: app/src/main/java/dev/pointandshoot/TapToShootHandler.kt,app/src/main/java/dev/pointandshoot/PreviewEngineScreen.kt
- 🔲 [AGENT][LOCAL] IMP-13 · Level: add pitch and a level-lock haptic: Add pitch and a tick when level. (INSP-037, INSP-148, INSP-152) — scope: app/src/main/java/dev/pointandshoot/HorizonLevelOverlay.kt — **partial 2026-12-31:** level-lock tick shipped in code: `LevelLockTracker` (enter ±1.5°, exit ±2.5°, JVM 5 tests) fires `CaptureHaptics.fireLevelLockTick()` from `HorizonLevelOverlay`. **Partial 2026-12-31 (2):** pitch math shipped as `pitchTiltDegFromGravity` in `HorizonLevelOverlay.kt` (`PitchTiltTest`, 4 JVM tests; 0° upright, ±90° flat). **Open:** pitch readout and lock on the overlay; haptic not felt on device.
- 🔲 [AGENT][LOCAL] IMP-14 · Haptic detents on ISO, shutter and focal picks: Click-wheel ticks via VibrationEffect.Composition. (INSP-031, INSP-038, INSP-149) — scope: app/src/main/java/dev/pointandshoot/CaptureHaptics.kt
- 🔲 [AGENT][LOCAL] IMP-15 · Quick-tap shutter option (fire on touch-down): Optional touch-down capture for lower perceived lag. (INSP-028) — scope: app/src/main/java/dev/pointandshoot/PreviewEngineScreen.kt
- 🔲 [AGENT][LOCAL] IMP-16 · Hardware grip and remote-key mapping: User mapping for half-press, zoom lever and dial on Bluetooth grips. (INSP-040, INSP-105) — scope: app/src/main/java/dev/pointandshoot/PnsHardwareShutterRouter.kt
- 🔲 [AGENT][LOCAL] IMP-17 · Crop guides: 65:24 and simultaneous frame markers: Add XPan 65:24 and two frames at once (16:9 + 9:16). (INSP-029, INSP-049, INSP-051) — scope: app/src/main/java/dev/pointandshoot/CompositionGuideSettings.kt,app/src/main/java/dev/pointandshoot/CompositionGuideOverlay.kt — **partial 2026-12-31:** `CropGuideAspect.R65_24` shipped (2 JVM tests). `DUAL_16_9_9_16` shipped in code (`CropGuideGeometry`, appended last; 4 JVM tests), with the overlay drawing both frames. **Open:** on-device overlay draw check.
- 🔲 [AGENT][LOCAL] IMP-18 · Bright-line frame view for focal crops: Optional view showing the dimmed surround outside the crop lines. Respect chrome and GLES aspect locks. (INSP-047, INSP-048, INSP-055) — scope: app/src/main/java/dev/pointandshoot/PreviewEngineScreen.kt,app/src/main/java/dev/pointandshoot/SensorCropGeometry.kt
- 🔲 [AGENT][LOCAL] IMP-19 · Focus-axis bracketing in BKT: Add focus bracketing using that helper. (INSP-002, INSP-011, INSP-103) — scope: app/src/main/java/dev/pointandshoot/BracketScheduler.kt,app/src/main/java/dev/pointandshoot/PnsFocusStack.kt
- 🔲 [AGENT][LOCAL] IMP-20 · Save current setup as a recipe (MR slots): User-saved slots capturing dial, LUT, WB, crop and format. (INSP-018, INSP-027, INSP-035, INSP-047) — scope: app/src/main/java/dev/pointandshoot/WorkflowPresets.kt,app/src/main/java/dev/pointandshoot/ProPictureProfile.kt
- 🔲 [AGENT][LOCAL] IMP-21 · Share recipes by QR: Encode a recipe as a QR card and import by scanning. (INSP-021, INSP-047, INSP-093, INSP-146) — scope: app/src/main/java/dev/pointandshoot/SettingsExportBundle.kt,app/src/main/java/dev/pointandshoot/QrScanResultActions.kt
- 🔲 [AGENT][LOCAL] IMP-22 · Faster culling: instant previews and one-tap flags: Put stars and reject on the viewer and use embedded previews for DNG. (INSP-083, INSP-091) — scope: app/src/main/java/dev/pointandshoot/BespokeGalleryScreen.kt,app/src/main/java/dev/pointandshoot/GalleryLibrary.kt
- 🔲 [AGENT][LOCAL] IMP-23 · Saved filters and filter chips: Filter chips and saved searches (for example DNG + 5 stars + 73 mm). (INSP-079, INSP-082, INSP-095) — scope: app/src/main/java/dev/pointandshoot/BespokeGalleryScreen.kt,app/src/main/java/dev/pointandshoot/GalleryLibrary.kt — **partial 2026-12-31:** `GalleryFilterSpec` (rating floor, rejected toggle, required keywords, collection, hero-only; encode/decode for saved searches; `GalleryFilterSpecTest`, 9 JVM tests green). **Partial 2026-12-31 (2):** filter chips shipped in the Library desk (`LibraryFilterBar`: 3+ / 5 stars, Hero, Hide rejected, DNG / JPEG / Video); saved searches persist in `GallerySavedSearches` (max 12); format facet from file name and media kind (`GalleryFilterFacets`, 7 JVM tests, saved-search codec 9 JVM tests with `GalleryFilterSpecTest` 9/9 still green). **Open:** focal-length (73 mm) facet, since frames do not store focal length; and an on-device check of the bar (the tablet was on the lock screen this session, so the desk was not seen).
- 🔲 [AGENT][LOCAL] IMP-24 · Compare: synced zoom and hold-to-compare: Lock zoom/pan across both and add press-to-swap. (INSP-086, INSP-109) — scope: app/src/main/java/dev/pointandshoot/GalleryComparePane.kt
- 🔲 [AGENT][LOCAL] IMP-25 · Night-Scape merge quality: Tile alignment with robust (Wiener-style) merge; better ghost rejection. (INSP-003, INSP-010, INSP-044, INSP-061, INSP-062) — scope: app/src/main/java/dev/pointandshoot/NightScapeCapture.kt
- 🔲 [AGENT][LOCAL] IMP-26 · HDR still tone mapping (AgX / Sigmoid): Natural highlight roll-off and desaturation. (INSP-063, INSP-072, INSP-132) — scope: app/src/main/java/dev/pointandshoot/PreviewEngineScreen.kt,app/src/main/java/dev/pointandshoot/HdrCurves.kt — **partial 2026-12-31:** `HdrCurves.agxLikeTonemap` (own log2 + logistic derivation, not the Blender LUT) and `HdrCurves.sigmoidTonemap` shipped (`ToneMapCurvesTest`, 6 JVM tests: endpoints, range, monotonic, roll-off). **Open:** apply the curve in the HDR still path and add a picker entry; needs a USB HDR still on the CPH2583.
- 🔲 [AGENT][LOCAL] IMP-27 · LUT quality: tetrahedral interpolation and .clf: Tetrahedral sampling and .clf import; fast live LUT toggle. (INSP-008, INSP-019, INSP-071, INSP-131) — scope: app/src/main/java/dev/pointandshoot/Lut3D.kt,app/src/main/java/dev/pointandshoot/LutImportValidator.kt,app/src/main/java/dev/pointandshoot/lut shaders — **partial 2026-12-31:** `LutPipeline.applyTetrahedralInto` shipped (`LutTetrahedralTest`, 5 JVM tests: identity, affine exactness, corner agreement with trilinear, clamping, offset). **Partial 2026-12-31 (2):** `.clf` import shipped (`LutClfParser`, 16 JVM tests in `LutClfParserTest`: blue-fastest order, bit-depth scaling, single-LUT3D rule, DOCTYPE refusal). Also fixed: `.3dl` and `.spi3d` imports were saved as `.cube` with their original bytes, so they could not load back (`LutImportValidator.storageBytes`). **Open:** tetrahedral selectable in the live GLES path (trilinear remains the default there), and the fast live LUT toggle.
- 🔲 [AGENT][LOCAL] IMP-28 · Anamorphic live desqueeze and more ratios: Desqueeze the finder (1.33 / 1.55 / 1.8x). Touches the GLES aspect lock. (INSP-019, INSP-026) — scope: app/src/main/java/dev/pointandshoot/AnamorphicVideoMetadata.kt,app/src/main/java/dev/pointandshoot/LutCameraPreviewRenderer.kt
- 🔲 [AGENT][LOCAL] IMP-29 · Waveform scope: Add a true waveform for video. (INSP-019, INSP-049, INSP-058) — scope: app/src/main/java/dev/pointandshoot/PreviewHistogramOverlay.kt
- 🔲 [AGENT][LOCAL] IMP-30 · Audio safety track (-12 dB): Dual-gain backup channel or second track. (INSP-115) — scope: app/src/main/java/dev/pointandshoot/MediaCodecVideoRecorder.kt,app/src/main/java/dev/pointandshoot/AudioEffects.kt
- 🔲 [AGENT][LOCAL] IMP-31 · Headphone monitoring and peak hold: Low-latency monitor output with peak-hold markers. (INSP-019, INSP-114, INSP-115) — scope: app/src/main/java/dev/pointandshoot/AudioLevelMeter.kt,app/src/main/java/dev/pointandshoot/PpmAudioMeter.kt
- 🔲 [AGENT][LOCAL] IMP-32 · Verify .mcraw opens in third-party decoders: Host gate that decodes our .mcraw with motioncam-decoder (MIT). (INSP-017, INSP-078) — scope: scripts/pns_raw_video_verify.ps1
- 🔲 [AGENT][LOCAL] IMP-33 · Intervalometer: shutter and WB ramp, deflicker: Ramp shutter and WB for sunrise/sunset runs. (INSP-030, INSP-060, INSP-103) — scope: app/src/main/java/dev/pointandshoot/IntervalometerRamp.kt — **partial 2026-12-31:** pure math shipped in `IntervalometerRamp`: `kelvinStep` (WB ramp), `deflickerScale` (±25% clamp, ignores black/NaN frames), `deflickerShutterNs` (sensor-range clamp); JVM `IntervalometerRampTest` (10 tests, green with `:app:testPlayDebugUnitTest`). **Open:** wire WB and deflicker into the intervalometer loop in `PreviewEngineScreen.kt` (next to the ISO `rampTick` call) and add the settings toggles; that needs a USB intervalometer run on the CPH2583 and a `PNS_TECHNICAL_SETTINGS.md` entry when the settings land.
- 🔲 [AGENT][LOCAL] IMP-34 · Tether page: live view, tap focus, exposure: One LAN page with live view, tap-to-focus and exposure controls. (INSP-097, INSP-103, INSP-104, INSP-109) — scope: app/src/main/java/dev/pointandshoot/TetheredCaptureServer.kt,app/src/main/java/dev/pointandshoot/PnsMjpegStreamServer.kt
- 🔲 [AGENT][LOCAL] IMP-35 · Webcam mode controls and tally: Expose exposure/WB/LUT and a tally indicator where the pipeline allows. (INSP-096, INSP-097, INSP-098, INSP-101) — scope: app/src/main/java/dev/pointandshoot/PnsWebcamControls.kt
- 🔲 [AGENT][LOCAL] IMP-36 · Wear remote live finder thumbnail: Low-rate preview on the watch. (INSP-102) — scope: wear/,app/src/main/java/dev/pointandshoot/PnsWearBleServer.kt
- 🔲 [AGENT][LOCAL] IMP-37 · Immich / WebDAV: retry queue and RAW+JPEG stacking: Queued retries, stack pairs, track Immich API changes. (INSP-080, INSP-089, INSP-090, INSP-092, INSP-094) — scope: app/src/main/java/dev/pointandshoot/GalleryPublish.kt
- 🔲 [AGENT][LOCAL] IMP-38 · Battery watts and thermal telemetry in power overlay: Show live current/wattage and zone temperatures. (INSP-124) — scope: app/src/main/java/dev/pointandshoot/PreviewPowerThermalOverlay.kt — **partial 2026-12-31:** `PreviewBatteryWatts` (µA × mV → W, sign-agnostic, null on implausible input; `PreviewBatteryWattsTest`, 6 JVM tests green). Wired into `PreviewPowerThermalMonitor.Snapshot.drawWatts`, the ThermalChip battery line, and the `PNS.PowerThermal` log (`drawW=`). **Open:** on-device check that the HAL reports current (some OEMs return MIN_VALUE, which now shows as “—”), and zone temperatures.
- 🔲 [AGENT][LOCAL] IMP-39 · Sensor identity and clearer capability report: Add sensor chip IDs and a plain-language summary. (INSP-123, INSP-124) — scope: modules/pns-fleet/
- 🔲 [AGENT][LOCAL] IMP-40 · FOSS face landmarks for Eye AF: Evaluate MediaPipe (Apache-2.0); new dependency, size impact. (INSP-129) — scope: app/src/foss/

## Gap list — new features (parked for human review; first 10 promoted 2026-12-31 by the owner)

Not open work. Rows promoted to 🔲 on 2026-12-31 are the owner's top-10 picks; the rest stay ⏸ until promoted.

- 🔲 [AGENT][LOCAL] NEW-01 · User exposure compensation (EV) control (INSP-024, INSP-151) — No user EV dial found; only Highlight mode drives it. — **partial 2026-12-31:** `EvDialMath` (index ↔ stops, clamping, label; `EvDialMathTest` 3 JVM tests). **Wired 2026-12-31:** Settings −/+ (`user_ev_index`) → `applyUserEvCompensation` in the Auto/H preview request (see PNS_TECHNICAL_SETTINGS §3.8). Build and 2106 JVM tests green; Detekt clean. **Device verified 2026-12-31 (OnePlus `8bf09993`, CPH2655, debug build of `feat/ev-dial-wiring`):** `user_ev_index=-9` (−3 EV) → `PNS.UserEv userEvApplied index=-9 compIndex=-18 step=0.1667 range=[-18,18]`. HUD ISO 2722→621 and shutter 1/60→1/120; preview mean luma 62.3→24.8 (`hfr-runs/user_ev_verify_20261231_195516_8bf09993/`). **Tablet (`R52T10C5SEP`, SM-T875) only partly verified:** the request is applied and clamped (`compIndex=-20`, range ±20), but HUD ISO stays ~240 with shutter pinned at 1/50 at both 0 and −3 EV, even after a 30 s settle (`hfr-runs/user_ev_verify_*_R52T10C5SEP*`). Cause not isolated (HAL / ISO floor suspected). **Open:** tablet-side root cause; does not block the phone result.
- ⏸ NEW-02 · Auto-ETTR exposure program (INSP-001, INSP-059) — Depends on IMP-03.
- 🔲 [AGENT][LOCAL] NEW-03 · Gyro sidecar (.gcsv / camm) logging for Gyroflow (INSP-119, INSP-120) — **partial 2026-12-31:** `GyroCsvWriter` writes the documented Gyroflow `.gcsv` layout (tscale/gscale/ascale, `t,gx,gy,gz,ax,ay,az`; `GyroCsvWriterTest` 3 JVM tests). **Open:** gyro sample source, recording hook, and checking the file loads in Gyroflow (orientation XYZ unverified).
- ⏸ NEW-04 · Ultra HDR gain-map JPEG stills (INSP-070) — Catalog row exists but marked not applicable.
- 🔲 [AGENT][LOCAL] NEW-05 · Onion-skin reference overlay (INSP-058, INSP-109) — **partial 2026-12-31:** `OnionSkinMath` (opacity steps, blend; `OnionSkinMathTest` 4 JVM tests). **Open:** reference-frame capture and overlay drawing.
- 🔲 [AGENT][LOCAL] NEW-06 · Video pre-record buffer (INSP-050, INSP-052, INSP-121) — Stills already have a pre-capture ring. — **partial 2026-12-31:** `PreRecordRing` (time-bounded ring; `PreRecordRingTest` 3 JVM tests). **Open:** feed it encoder frames and flush on record start.
- ⏸ NEW-07 · Steady-shutter (gyro) and focus trap (INSP-025, INSP-037, INSP-059)
- 🔲 [AGENT][LOCAL] NEW-08 · Smooth zoom: pinch and volume-rocker ramp (INSP-020) — Also in the 2026-12-31 News Bot row. — **partial 2026-12-31:** `ZoomRamp` (ease-out ramp, volume steps, pinch target; `ZoomRampTest` 5 JVM tests). **Open:** pinch and volume-key wiring and GLES zoom contract check.
- 🔲 [AGENT][LOCAL] NEW-09 · Spot meter with EV100 and zone readout (INSP-125) — **partial 2026-12-31:** `SpotMeterMath` (EV100 from luminance and ISO, zone readout, `SpotMeterMathTest` 8 JVM tests green). **Open:** metering source (spot ROI from the preview or AE region), on-screen readout, PNS_TECHNICAL_SETTINGS entry, and a USB check.
- 🔲 [AGENT][LOCAL] NEW-10 · Handheld long exposure and light trails (INSP-033, INSP-039)
- ⏸ NEW-11 · Live Composite / Live ND / Live GND (INSP-028, INSP-050)
- ⏸ NEW-12 · Red night-vision UI and boosted low-light finder (INSP-053) — Changes locked chrome; needs your design OK.
- ⏸ NEW-13 · Eye-sharpness face strip for culling (INSP-085, INSP-128)
- 🔲 [AGENT][LOCAL] NEW-14 · Non-destructive edits with XMP sidecar (INSP-086, INSP-087, INSP-111)
- ⏸ NEW-15 · RAW develop queue (DNG to finished JPEG) (INSP-001, INSP-003, INSP-063)
- ⏸ NEW-16 · C2PA Content Credentials (INSP-015, INSP-048, INSP-133) — Adds a native dependency.
- ⏸ NEW-17 · Cinema slate: Reel / Scene / Take and good-take flag (INSP-023, INSP-111, INSP-116)
- ⏸ NEW-18 · LTC / BLE timecode sync (INSP-116)
- ⏸ NEW-19 · Lens distortion and CA correction (INSP-073) — LGPL source: ideas only.
- ⏸ NEW-20 · Multi-frame RAW super-resolution (INSP-001, INSP-034, INSP-044)
- ⏸ NEW-21 · Director's viewfinder (simulate other crops and lenses) (INSP-055)
- ⏸ NEW-22 · External SSD / SD recording target (INSP-041)
- ⏸ NEW-23 · External UVC camera input (phone as monitor) (INSP-110)
- ⏸ NEW-24 · Open-gate and dual-aspect simultaneous record (INSP-049)
- ⏸ NEW-25 · Audio / haptic framing guidance for eyes-free shooting (INSP-150)
- 🔲 [AGENT][LOCAL] NEW-26 · Fast shot from screen-off (volume double press) (INSP-029) — Lock-screen launch already works.
- 🔲 [AGENT][LOCAL] NEW-27 · Sun / golden hour and NPF star-trail calculator (INSP-107) — **partial 2026-12-31:** `GoldenHourNpfMath` (solar altitude, golden and blue-hour phase, NPF limit, `GoldenHourNpfMathTest` 6 JVM tests green). **Open:** location and time source, and the on-screen panel.
- ⏸ NEW-28 · Sound and distance shutter triggers (INSP-108)
- ⏸ NEW-29 · Voice / whistle shutter (INSP-002)
- ⏸ NEW-30 · Hold-shutter slide to video lock (INSP-152)
- ⏸ NEW-31 · Encrypted vault and panic wipe (INSP-014, INSP-088) — A vault copy exists; it is not encrypted.
- ⏸ NEW-32 · Accrescent distribution channel (INSP-139)
- ⏸ NEW-33 · Gallery map view (INSP-079)
- ⏸ NEW-34 · SRT / WHIP live streaming (INSP-099, INSP-100, INSP-106)
- ⏸ NEW-35 · Multi-phone synchronized recording (INSP-041)
- ⏸ NEW-36 · Film grain, halation, date stamp and borders (INSP-021, INSP-036, INSP-042, INSP-093, INSP-152) — Cuts against honest-hardware positioning.
- ⏸ NEW-37 · Half-frame / diptych / film-roll mode (INSP-042)
- ⏸ NEW-38 · On-device gallery search (faces, text) (INSP-081, INSP-088, INSP-090)
- ⏸ NEW-39 · Subject or motion auto-capture AI (INSP-010, INSP-053)
- ⏸ NEW-40 · Panorama stitching (INSP-010, INSP-128) — Prior spike was NO-GO (docs/spikes/PANORAMA_SPIKE.md).
- ⏸ NEW-41 · Post-capture depth bokeh (INSP-045)
- ⏸ NEW-42 · Crowd / object removal (INSP-010, INSP-033, INSP-034)

## News Bot to-dos

- [x] Bump Kotlin 2.4.0 → 2.4.20 in `gradle/libs.versions.toml` (fixes CVE-2026-53914, unsafe deserialization in build cache metadata, CWE-502). — Label: [AGENT][LOCAL] · Priority: P1 · https://nvd.nist.gov/vuln/detail/CVE-2026-53914
- [x] Verify CameraX stable status. **Checked 2026-12-31:** the official CameraX release page lists **1.7.0 as stable (2026-11-18)** and 1.8.0-alpha01 as latest alpha; the inbox claim holds. The 1.6.1 → 1.7.0 dependency bump itself is not started. The 2026-12-11 inbox entry says 1.7.0 is stable, but the Jetpack release page lists 1.6.1 as stable and only 1.7.0-alpha01. Confirm before the open 1.6.1 → 1.7.0 row proceeds. — Label: [HUMAN] · Priority: P3 · https://developer.android.com/jetpack/androidx/releases/camerax
- [x] Check the Android 17 device-type API **(checked 2026-12-31: not adopted)** — the official Android 17 release notes list "Camera Device Type APIs" only under Beta 3, name no class or method, and do not confirm a stable ship; there is nothing stable to use yet, so the USB webcam detection path is unchanged. Re-check when stable notes publish. (built-in / external USB / virtual) against the stable release notes. If present, use it ahead of the USB webcam detection path. — Label: [AGENT][LOCAL] · Priority: P2 · https://android.gadgethacks.com/news/android-17-camera-features-in-every-app-how-vendor-extensions-work/
- [ ] Prototype fast live preview LUT toggling and smooth volume-rocker zoom curves (inspired by Blackmagic Camera `v3.6.1`'s fast LUT switcher and hardware rocker zoom), plus evaluate a lightweight local LAN status/shutter trigger endpoint for tripod shoots. — Label: [AGENT][LOCAL] · Priority: P3 · https://www.blackmagicdesign.com/

## Archive

Older sprints: [`COMPLETED_TASKS.md`](COMPLETED_TASKS.md).

## Preserved source board

Quoted so no prior task is lost. Prefer the lanes above; do not invent work.

<details>
<summary>Previous board</summary>

## Build plan (Point & Shoot)

**Purpose:** Active open work only. Shipped → **[BUILD_PLAN_COMPLETED.md](BUILD_PLAN_COMPLETED.md)** · stub **[COMPLETED_TASKS.md](COMPLETED_TASKS.md)**.

> **MIG.* / multiplatform (persistent):** Before starting or continuing any migration row, **re-read `docs/migration/*`** — [`INVENTORY.md`](docs/migration/INVENTORY.md), [`DESIGN_BRIEF.md`](docs/migration/DESIGN_BRIEF.md) (binding), [`TECH_DECISION.md`](docs/migration/TECH_DECISION.md), [`PARITY_CHECKLIST.md`](docs/migration/PARITY_CHECKLIST.md). Do **not** start Phase 4 implementation until Edward has the brief. Do **not** implement PARTIAL items. Do **not** silently drop inventory rows.

| SoT | Path |
|-----|------|
| Agent entry | `docs/START_HERE.md` · `docs/FOR_AGENTS.md` · `AGENTS.md` |
| Settings / locks | `docs/PNS_TECHNICAL_SETTINGS.md` · `docs/AGENT_REGRESSION_MEMORY.md` |
| Security cadence | `docs/SECURITY_TRIAGE.md` |
| Human backlog | `HUMAN_BACKLOG.md` |
| Multiplatform migration | [`docs/migration/`](docs/migration/) (Phases 0–3 docs; Phase 4 = MIG.* below) |

**Primary device:** OnePlus 12 **CPH2583** (`scripts/pns_adb_device.env`).

### Labels / status

`[AGENT]` · `[HUMAN]` · `[ADB]` · `[AUTO]` — 🔲 open · ✅ done · ❌ blocked

**Execute:** Sequential `[AGENT]` first → USB one serial (capture then chrome) → `force-stop` after. Never ✅ without gates (`AGENTS.md`).

**Active:** **BOOTSTRAP-1.x** (after HUMAN BOOT.1) · **Milestone H** · **Multiplatform migration (docs Phases 0–3 done; Phase 4 not started)**. Recent close: [LAUNCH + H-METER + IDEAS](BUILD_PLAN_COMPLETED.md#recent-archive-2026-10-22).

### Toolkit (short)

| Gate | Script |
|------|--------|
| Host + tests | `pns_verify_toolchain.ps1 -RunTests` |
| RAW / H / chrome | `pns_capture_pipeline_verify` · `pns_highlight_meter_verify` · `pns_chrome_ux_gate` |
| Keystore / F-Droid | `pns_keystore_verify.ps1` · `pns_fdroid_metadata_validate.ps1` |
| Pre-release / release | `pns_prerelease_gate.ps1` · `pns_github_release.ps1` |

Full index: **`AGENTS.md`**.

---

## Open — AGENT

### BOOTSTRAP-1.x (code after HUMAN scope)

Local pin **0.15.0** passes `pns_validate_bootstrap.ps1`. Catch-up vs upstream **v1.10.0**.

- ✅ BOOT.2 — Batch-count drift (**28** commands) — [archived](BUILD_PLAN_COMPLETED.md#sprint-bootstrap-1x--boot2-only-doc-drift)
- 🔲 `[AGENT]` BOOT.3 — After **HUMAN BOOT.1**: `/upgrade` per `docs/UPGRADING_FROM_TEMPLATE.md`; bump `.template-version`; rewrite `docs/BOOTSTRAP_ALIGNMENT.md`; selective `/tour` `/shape` `/resume` `/adr` `/update-deps`

### Milestone H — agent residuals

- 🔲 `[AGENT] CRI-032` `pns_eye_af_pixel_gate.ps1` — FAIL without face in frame (needs USB face scene) — **deferred 2026-12-31:** needs a human-staged face scene; the tablet has no camera 2
- ❌ `[AGENT]` `pns_colorchecker_de2000_gate.py` — blocked on **HUMAN** ColorChecker capture

### Deferred note

**DNG-FLEET-EXPOSURE P3** (OP13 residual shadow) deferred — `docs/DNG_FLEET_EXPOSURE_BISECT_MATRIX.md`.

---

## Open — AUTO

Script / CI / bot cadence. No human judgment required to *run*; escalate findings to HUMAN or AGENT.

### Cadence (weekly on `main`)

- ✅ `[AUTO]` BOOT.4 — Weekly **Scorecard** + **template-update** checker on `main` (`.github/workflows/scorecard.yml` · `.github/workflows/template-update-check.yml` · `pns_check_template_updates.ps1` / `.template-update.json`) — **done 2026-12-31** (see the standing-queue row)
- ✅ `[AUTO]` Dependabot — Assert **0** open Critical/High alerts (or fail closed into triage); list open version PRs for `/dependabot` (see `docs/SECURITY_TRIAGE.md`) — **done 2026-12-31:** 0 open alerts
- ✅ `[AUTO]` Security scan + CodeQL green on `main` (release gate mirror) — **done 2026-12-31:** green on `bbd17e9`

### Host verify (promote from former HUMAN-only checks)

- ✅ `[AUTO]` ADB env health — `PNS_ADB_SERIAL` present in `scripts/pns_adb_device.env` and matches an online `adb devices` serial when a device is connected (`pns_adb_serial.ps1` / gate warn) — **done 2026-12-31:** `scripts/pns_adb_env_health.ps1` PASS
- 🔲 `[AUTO]` Keystore + pin drift — `pns_keystore_verify.ps1` vs `scripts/pns_keystore_expected.json`; flag if `leaderboard-ingest/config/signing_pins.json` SHA does not match release cert — **blocked:** no local keystore (HUMAN custody); script SKIPs
- ✅ `[AUTO]` F-Droid / store metadata structure — `pns_fdroid_metadata_validate.ps1` (does **not** replace creative CRI-034 review) — **done 2026-12-31:** PASS
- ✅ `[AUTO]` PRIVACY / NOTICE / README link presence — `pns_repro_build_verify.ps1` host subset (does **not** replace creative copy sign-off) — **done 2026-12-31:** PASS

---

## Open — HUMAN

All human judgment in **one list**, top → bottom = setup → process → capture → look → publish.

### 1. Device & accounts

- 🔲 `[HUMAN]` Write primary CPH2583 serial into gitignored `scripts/pns_adb_device.env` (`PNS_ADB_SERIAL=…`) — one-time; AUTO warns if stale — decision H-D01 (device is SM-T875 tablet; CPH2583 needed)
- ✅ `[HUMAN]` Owner GitLab login confirmed — decided H-D02: N/A: GitHub is CI of record

### 2. Signing custody

- 🔲 `[HUMAN]` Confirm offline backup of gitignored `release.keystore` + `keystore.properties` (AUTO verifies local keystore/pins; custody is human) — decision H-D03 (secret custody is human)

### 3. Process decisions

- ✅ `[HUMAN]` BOOT.1 — Approve bootstrap **0.15 → 1.10** upgrade scope (~19 slash commands / which 1.x docs) — decided H-D04: deferred until Milestone H closes
- ✅ `[HUMAN]` Decide whether OpenSSF Scorecard becomes a **required** branch-protection check (workflow already non-blocking) — decided H-D05: kept non-blocking
- 🔲 `[HUMAN]` Dependabot — merge / defer / dismiss version PRs and any Critical/High exceptions (AUTO lists; human decides) — decision H-D06 (triage automated; merges owner-clicked)

### 4. Calibration capture

- 🔲 `[HUMAN]` ColorChecker Classic under controlled illuminant (unblocks AGENT de2000 gate) — decision H-D08 (physical chart capture)

### 5. Subjective device look (USB / glass)

- 🔲 `[HUMAN]` H.SCENE — Bright window / sky torture for dial **H** (flat indoor can look “broken” by design) — decision H-D09 (subjective; parked)
- 🔲 `[HUMAN]` HUD / LUT aesthetics · immersive mode feel — decision H-D09 (subjective; parked)
- 🔲 `[HUMAN] H.8.1` Eye/face overlay on glass (AGENT pixel gate is separate) — decision H-D09 (subjective; parked)
- 🔲 `[HUMAN] H.8.2` Dual-video stacked framing — decision H-D09 (subjective; parked)
- 🔲 `[HUMAN] H.8.3 CRI-033` H.265 DCG @4K colors — decision H-D09 (subjective; parked)
- 🔲 `[HUMAN] H.8.5` False color on grey card + highlight scene — decision H-D09 (subjective; parked)

### 6. Viewer / ACR sign-off

- 🔲 `[HUMAN] CRI-035` ACR open + color sign-off on OP13 aux DNGs (`hfr-runs/aux_dng_capture_analyze_20260613_014424`; integrity gates already scripted) — decision H-D10 (ACR open + color sign-off)

### 7. Store copy & community

- 🔲 `[HUMAN] CRI-034` Store listing — `metadata/en-US/` + Play listing creative — decision H-D11 (creative only; privacy check automated)
- 🔲 `[HUMAN] CRI-034` `PRIVACY.md`, `NOTICE`, F-Droid `metadata/` creative review (AUTO structural checks above) — decision H-D11 (privacy check automated; creative human)
- 🔲 `[HUMAN]` Community announcements — decision H-D12 (publishing)

**Milestone H gate:** this HUMAN list + `pns_prerelease_gate.ps1 -IncludeUsb` on CPH2583.

**CRI map:** 032 agent · 033/034/035 human above · 0–6 + H-RESTORE → [COMPLETED](BUILD_PLAN_COMPLETED.md#milestone-h--completed-sprints).

---

## Open — Multiplatform migration (Phases 0–3 docs done; Phase 4 code not started)

**Re-read:** `docs/migration/INVENTORY.md` · `DESIGN_BRIEF.md` · `TECH_DECISION.md` · `PARITY_CHECKLIST.md` at the start of every MIG sprint.

**Stack (TECH_DECISION):** KMP shared core + Compose Multiplatform for companion/library/settings + **native** shooting (Android Compose/Camera2, iOS SwiftUI/AVFoundation). Desktop = companion (Q1). iOS = full camera, adapted chrome (Q2, Q4). ProRAW OK (Q3). Folder `DCIM/PointAndShoot` (Q11). PARTIAL (do not build): motion trip, Astro/Document recipes, capture journal UI. Out of parity: watchOS, Planned catalog rows, dual-video PiP overlay, news-inbox, fleet debt ledger.

**Phase 4 starts only after Edward’s go.** Each row below is one coherent chunk. Never ✅ without the named gate. USB capture and chrome stay **sequential** on one Android serial (`AGENTS.md`).

### MIG.0 — Freeze, contracts, no feature work

Inventory: Q11–Q15, §1.7, §1.9, Decisions.

- 🔲 `[AGENT]` Confirm Android feature freeze snapshot (commit SHA + versionName) in this section when Phase 4 opens; point DCIM work at the separate `main` fix PR for `DCIM/PointAndShoot`
- ✅ `[AGENT]` Lock `SettingsExportBundle` schema as the cross-device preset (Q12) — host round-trip test fixture, no UI redesign — **done 2026-12-31:** golden envelope `app/src/test/resources/settings_export/pns_settings_export.v1.golden.json`; `SettingsExportBundleTest` checks `SCHEMA`/`SCHEMA_VERSION`, the five prefs groups against `buildJson`, and a JSON round-trip (4 JVM tests green). Contract lock only, no feature work.
- 🔲 `[HUMAN]` Sign DESIGN_BRIEF (or file a Deviation). Unblocks MIG.1+ — decision H-D13 (owner attestation)
- **Parity:** freeze = no new consumer Android features in MIG.* except the folder bug PR
- **Design fidelity:** n/a (docs/contract)
- **Gate:** `pns_local_dev_parallel.ps1` (Tier 0) on the migration branch; DESIGN_BRIEF Deviations table still empty

### MIG.1 — KMP shared core extraction

Inventory: §1.10 models, §1.9 settings keys, LUT math, naming, catalog *types* (not Planned rows).

- 🔲 `[AGENT]` Promote expect/actual-safe types from `:pns-core` to KMP `commonMain` (CommandDialMode, FocalMmSlot, ImagingProfile, export JSON, histogram/zebra *math*). **Do not** move Camera2 / `DngCreator` / `PreviewEngineScreen`
- **Parity:** JVM tests still pass; Android app still composes
- **Design fidelity:** no chrome change
- **Gate:** `pns_verify_toolchain.ps1 -RunTests`

### MIG.2 — iOS application skeleton + tokens + permissions

Inventory: C1, §1.11, §1.14, Q9.

- 🔲 `[AGENT]` iOS target (SwiftUI) with charcoal/`#FF5C00`/JetBrains Mono tokens, Info.plist Camera/Mic/Photos/Location/Local Network, welcome analogue
- 🔲 `[HUMAN]` Apple Developer / TestFlight setup when code exists — decision H-D14 (paid identity gate)
- **Parity:** C1 Fallback complete; no capture yet
- **Design fidelity:** tokens match brief; no light finder chrome
- **Gate:** iOS simulator launch + permission strings present; screenshot of empty chrome shell vs brief stack (bands may be placeholders)

### MIG.3 — iOS AVFoundation capture (stills + video + ProRAW)

Inventory: §1.5, C2, Q3, Q2.

- 🔲 `[AGENT]` Preview session, JPEG/HEIF, **ProRAW**, H.264/HEVC at advertised formats; hide RAW-video and Camera2 DNG
- 🔲 `[ADB]` Device capture of JPEG + ProRAW + a short movie; pull files
- **Parity:** PARITY_CHECKLIST §D still/video rows for iOS
- **Design fidelity:** n/a (pipeline)
- **Gate:** ProRAW opens in Photos; no crash on denied mic (video mute)

### MIG.4 — iOS shooting chrome (IA)

Inventory: §1.3–1.4, C2, D1–D23, Q4, preview style guide.

- 🔲 `[AGENT]` Eight-band stack: island/safe-area slot, 3:4 finder, readout (photo vs video chips), 7×3 flow (Settings r2c6, empty hidden slots), tray (center shutter, mode toggle left of dial)
- 🔲 `[ADB]` Device screenshots portrait + landscape vs DESIGN_BRIEF (flow, not pixels)
- **Parity:** C2, D1–D23 present or honestly omitted
- **Design fidelity:** J + K handheld list in PARITY_CHECKLIST
- **Gate:** side-by-side Android/iOS screenshots in `hfr-runs/`; HUMAN visual OK or Deviation

### MIG.5 — iOS controls, dial, overlays

Inventory: §1.4.4–1.4.6, §1.3.5 overlays, Q6, Q7.

- 🔲 `[AGENT]` Dial A/M/H/S/BKT/Macro/QR/Dual-if-available; Night/Bokeh Fallback or hide; MONO hide unless hardware; ISO/SS/WB/AF; Vision eye-AF; histogram/peaking/zebras/grids/horizon
- 🔲 `[ADB]` Exercise dial + overlay toggles on device
- **Parity:** PARITY_CHECKLIST §C and §E iOS column
- **Design fidelity:** overlays clipped to finder band; root-blue absent
- **Gate:** hide-unavailable behavior (`FleetUiVisibilityGate` equivalent); Vision overlay on a face scene

### MIG.6 — iOS gallery + library desk

Inventory: C3, C4, §1.6–1.8, Q11.

- 🔲 `[AGENT]` PhotoKit album `PointAndShoot`; gallery pager; library desk tabs; no journal UI (PARTIAL)
- **Parity:** §F iOS
- **Design fidelity:** 3:4 review tiles; charcoal/orange chrome language
- **Gate:** capture → appears in album; share/delete; DNG/ProRAW review of imported files

### MIG.7 — iOS settings, recipes, connectivity

Inventory: §1.9, D28–D29, Concert/Museum/Airplane, tether §1.13, Q12.

- 🔲 `[AGENT]` Settings search; HUD flags; Concert/Museum/Airplane; **not** Astro/Document/motion trip; SettingsExportBundle import/export; tether client to Android `:28765`/`:28770`
- **Parity:** §G, recipes except PARTIAL
- **Design fidelity:** settings style guide colors
- **Gate:** export JSON from Android imports on iOS (and reverse); airplane-safe suppresses donate prompt

### MIG.8 — Desktop companion shell (CMP)

Inventory: Q1, §1.18, TECH_DECISION desktop column.

- 🔲 `[AGENT]` Compose Multiplatform window: Tether / Library / Camera(UVC) / Presets / About — **not** 7×3 home
- **Parity:** PARITY_CHECKLIST K
- **Design fidelity:** charcoal/orange, not a phone frame
- **Gate:** host launch on Linux or Windows CI/agent; screenshot of nav

### MIG.9 — Desktop tether + MJPEG + UVC host

Inventory: §1.13 ports, Q1, Q8, TETHER_API.

- 🔲 `[AGENT]` Tether client `:28765` capture/flash/status; MJPEG `:28770` live view; UVC host picker + non-DNG record
- 🔲 `[ADB]` Phone running preview + desktop tether session (one serial; force-stop after)
- 🔲 `[HUMAN]` Provide a USB webcam or phone-as-gadget when UVC host is proven — decision H-D15 (hardware)
- **Parity:** §H UVC host Durable; gadget Omit; files not labeled DNG
- **Design fidelity:** live view is a pane, not the eight-band phone stack as home
- **Gate:** `POST /capture` produces a phone still; UVC clip plays in OS player

### MIG.10 — Desktop library + preset sync

Inventory: C4, Q12, §1.6.

- 🔲 `[AGENT]` Library desk on desktop; SettingsExportBundle round-trip with Android and iOS
- **Parity:** §F desktop, §G
- **Design fidelity:** desk tabs match C4 names
- **Gate:** import Android export; cull/rate a DNG from disk

### MIG.11 — Honesty gates (Omit / Fallback / PARTIAL) on all targets

Inventory: §1.19, DESIGN_BRIEF tables, Q7, Q10, Q16–Q18.

- 🔲 `[AGENT]` Single source of hide/Fallback labels consumed by iOS + desktop + Android chrome; PARTIAL items remain non-features everywhere; Planned catalog not on iOS/desktop
- **Parity:** no greyed-out theater; no journal/motion/Astro/Document shipping
- **Design fidelity:** empty 7×3 cells when hidden on handheld
- **Gate:** PARITY_CHECKLIST walkthrough; JVM tests for hide policy

### MIG.12 — Final parity sprint

Inventory: entire checklist.

- 🔲 `[AGENT]` Tick [`docs/migration/PARITY_CHECKLIST.md`](docs/migration/PARITY_CHECKLIST.md) end-to-end; file Deviations for anything waived
- 🔲 `[ADB]` Android: `pns_capture_pipeline_verify` **then** `pns_chrome_ux_gate` (not parallel) to prove freeze
- 🔲 `[ADB]` iOS device: still ProRAW + video + chrome screenshots
- 🔲 `[ADB]` Desktop: tether + UVC smoke
- 🔲 `[HUMAN]` Visual IA sign-off (not pixel-identical); distribution channels Q9 when cutting builds — decision H-D16 (human visual)
- **Parity:** every checklist row D/F/O/P or n/a
- **Design fidelity:** DESIGN_BRIEF match-the-brief statement
- **Gate:** this HUMAN list + filled Sign-off table in PARITY_CHECKLIST. **Then** (not before) consider ADR-0011 from TECH_DECISION

---

## Closed pointers (do not expand)

| Item | Archive |
|------|---------|
| LAUNCH-2026-10-22 | [COMPLETED](BUILD_PLAN_COMPLETED.md#sprint-launch-2026-10-22--cold-start--preview-safe-mode) |
| H-METER-2026-10-22 (agent) | [COMPLETED](BUILD_PLAN_COMPLETED.md#sprint-h-meter-2026-10-22--save-the-highlights-restore-agent-closed) |
| IDEAS-2026-08-21…m | [COMPLETED](BUILD_PLAN_COMPLETED.md#sprints-ideas-2026-08-21--ideas-2026-08-21m-agent-closed) |
| AUDIT / H-RESTORE / T / TM / M28 | [BUILD_PLAN_COMPLETED.md](BUILD_PLAN_COMPLETED.md) |

Parity intake: `pns_fleet_parity_sweep.ps1 -Mode Delta` · `docs/FLEET_PARITY_BUILD_PLAN_INTAKE.json`.

---

## Appendix — Grep

| Need | Pattern |
|------|---------|
| Open human | `^- 🔲 \[HUMAN\]` |
| Open agent | `^- 🔲 \[AGENT\]` |
| Open AUTO | `^- 🔲 \[AUTO\]` |
| Blocked | `^- ❌` |

---

## Document control

- **Version:** 2026-11-16 — Multiplatform migration Phases 0–3 docs; MIG.* Phase 4 not started. HUMAN consolidated + AUTO promotions remain.
- **Owner:** Maintainer closes Milestone H after HUMAN list + release sign-off.
