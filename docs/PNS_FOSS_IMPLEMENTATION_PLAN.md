# Point & Shoot — Agent Directive: Land FOSS Plan into BUILD_PLAN.md

**Audience:** Cursor agents in `edwardlthompson/point-and-shoot`  
**Status:** Directive — 2026-11-01 (landed into `BUILD_PLAN.md`)  
**Primary action:** Read this entire file, then **write every work item into `BUILD_PLAN.md`** so the Sequential lane is the single source of truth. Do not treat this file as a substitute for BUILD_PLAN.

**Companion (out of this repo):** Camera3 / Deep Adapter — full-res sensor + HFR beyond Camera2. FOSS only discovers it.

---

## Agent instructions (do this first)

1. Open `BUILD_PLAN.md`.
2. Add a new top-level section (or extend the current Sequential open lane) titled exactly:

   ```markdown
   ## FOSS implementation plan (locks, extraction, discovery) — landed 2026-11-01
   ```

3. Copy **every** checkbox block from §3–§6 below into that section, preserving labels (`[LOCK]`, `[AGENT]`, `[POLICY]`, `[DOCS]`, `[PROCESS]`).
4. For each item, if an equivalent checkbox already exists in BUILD_PLAN, **merge** (do not duplicate): keep the stricter acceptance criteria and link back to this directive in a one-line note.
5. Ensure Critical items appear **above** High/Medium in BUILD_PLAN order.
6. Add a short “SoT” line under the new section header:

   ```markdown
   SoT directive: docs/PNS_FOSS_IMPLEMENTATION_PLAN.md (or artifacts copy). Agents must not drop these items when rewriting BUILD_PLAN.
   ```

7. Index this plan from `KNOWLEDGE_BASE.md` if not already indexed.
8. Do **not** implement Camera3 backends, OEM blobs, Spectra, or factory RE in this repository.
9. After editing BUILD_PLAN, stop and report: list of sections added + any merges with existing checkboxes.

Work execution happens only via BUILD_PLAN Sequential tasks after this land step.

---

## 1. Executive context (for BUILD_PLAN preamble — optional short blurb)

Point & Shoot is a multi-module Camera2 app (Compose, DNG-first stills, MediaCodec video, fleet matrix) with hard DNG/session locks and a large god-file (`PreviewEngineScreen.kt` ~1.1 MB). FOSS scope = best Camera2 + capability honesty + optional **Install Deep Adapter for this phone** discovery. Deep/full-sensor/HFR work is **out of tree** (Camera3). Ship device for gates: OnePlus 12 CPH2583 unless BUILD_PLAN says otherwise.

---

## 2. Hard rules to restate in BUILD_PLAN / AGENTS if missing

Agents must ensure BUILD_PLAN or AGENTS still encodes:

- After every ADB camera session → `adb shell am force-stop dev.pointandshoot`
- No DNG lock change without **fresh USB proof** + `REG-*` row in `docs/AGENT_REGRESSION_MEMORY.md` + changelog coverage when user-visible
- Locks: `streamHints = false` on REGULAR unless proven; RAW tier order for Default; `allowPhysicalTotalResultPairing = false`; no `ExifInterface.saveAttributes()` on DNG
- Prefer `GenericFleetPolicy` + capability catalog over SKU hard-coding
- Deep / proprietary OEM pipelines: **never** in this repo

---

## 3. CRITICAL — paste into BUILD_PLAN first

```markdown
### Critical

- 🔲 `[LOCK][C1]` Preserve DNG / session regression locks
  - Acceptance: No change to streamHints=false on REGULAR without fresh USB proof + REG row + changelog coverage when user-visible
  - Acceptance: No change to RAW tier order for Default without fresh USB proof
  - Acceptance: allowPhysicalTotalResultPairing remains false unless proven and documented
  - Acceptance: Zero ExifInterface.saveAttributes() on DNG paths
  - Acceptance: Existing pns_capture_pipeline_verify (and related) scripts pass on ship device (CPH2583)
  - Touch: capture session builders, DNG write paths, .cursor/rules/dng-*-lock.mdc

- 🔲 `[PROCESS][C2]` Force-stop and USB truth after every camera session
  - Acceptance: AGENTS.md / gates restate force-stop after ADB camera sessions
  - Acceptance: Any claim of session/stream/focal behavior cites USB artifact or “not yet proven”
  - Acceptance: Capture behavior changes append REG-* in docs/AGENT_REGRESSION_MEMORY.md in the same change set
  - Touch: AGENTS.md, scripts/pns_*_verify*, AGENT_REGRESSION_MEMORY.md
```

---

## 4. HIGH — paste into BUILD_PLAN next

```markdown
### High

- 🔲 `[AGENT][H1]` Extract PreviewEngineScreen.kt god file (~1.1 MB)
  - Acceptance: Split into focused units (session lifecycle, still path, video path, chrome/HUD binding, automation) with no intentional behavior change
  - Acceptance: Navigation entry composable remains stable
  - Acceptance: USB smoke on CPH2583 — preview → still → video start/stop
  - Acceptance: No DNG lock or stream config change during extraction
  - Acceptance: Shell screen file size drops sharply; clear module owners
  - Touch: PreviewEngineScreen.kt; new units under :pns-preview / :pns-capture

- 🔲 `[AGENT][H2]` Close or re-triage Milestone H residuals
  - Acceptance: Every open Milestone H checkbox in BUILD_PLAN is done, re-dated with owner, or explicitly deferred with reason
  - Acceptance: Bootstrap/docs lag closed or ticketed as Sequential tasks
  - Acceptance: CHANGELOG + scripts/changelog_coverage.v1.json updated for user-visible close-outs
  - Touch: BUILD_PLAN.md, CHANGELOG.md, docs referenced by Milestone H

- 🔲 `[AGENT][H3]` Capability probe / HudSettings maintainability
  - Acceptance: Probe output remains comparable to existing fleet matrix artifacts
  - Acceptance: Settings changes do not alter capture defaults without REG + USB
  - Acceptance: Split or façade where it reduces agent blast radius (read-only probe vs mutating settings)
  - Touch: CameraCapabilitiesProbe.kt (~142 KB), HudSettingsScreen.kt (~85 KB), fleet matrix writers

- 🔲 `[AGENT][H4]` Focal-chip Camera2 routing policy (Pixel discrete vs Oplus hybrid)
  - Acceptance: Document Pixel = discrete/fixed points vs Oplus hybrid crop at Camera2 layer only
  - Acceptance: Routing does not force progressive SCALER_CROP_REGION on Pixel
  - Acceptance: OP12 prime crop behavior (existing REG) preserved
  - Acceptance: No private HAL; Camera2 + catalog only
  - Acceptance: REG row if behavior changes
  - Touch: BackCameraRoleResolver, focal slots / prime crop paths, fleet policy comments, technical settings docs
```

---

## 5. MEDIUM — paste into BUILD_PLAN

```markdown
### Medium

- 🔲 `[POLICY][M0]` ADR / DECISION_LOG: deep camera stack is out of tree
  - Acceptance: Written decision — no OEM proprietary pipelines or Camera3 backends inside P&S APK
  - Acceptance: Cross-link from KNOWLEDGE_BASE.md and this BUILD_PLAN section
  - Touch: docs/adr/ or DECISION_LOG.md, KNOWLEDGE_BASE.md

- 🔲 `[AGENT][M1]` Deep Adapter discovery registry + Settings CTA
  - Acceptance: Data-only registry (device matcher, adapterPackage, minAdapterVersionCode, installUrl, displayName)
  - Acceptance: On supported device + package missing/outdated → always show **Install Deep Adapter for this phone** in Settings/About
  - Acceptance: Optional non-blocking ceiling hint only; never block Camera2 capture
  - Acceptance: No proprietary API binds; package/service discovery only
  - Touch: deep_adapter_registry, DeepAdapterDiscovery, Settings/About

- 🔲 `[AGENT][M2]` CaptureBackend boundary + Camera2Backend + DeepBackendBridge stub
  - Acceptance: CaptureBackend interface; in-tree implementation is Camera2Backend only
  - Acceptance: DeepBackendBridge detects optional adapter service, version-checks, no-ops if absent
  - Acceptance: No compile-time dependency on Camera3 artifacts
  - Touch: :pns-capture (or equivalent) backend package

- 🔲 `[DOCS][M3]` Docs / knowledge hygiene for this plan
  - Acceptance: This directive indexed from KNOWLEDGE_BASE.md
  - Acceptance: README short blurb — optional free Deep Adapter companion; not required for FOSS use
  - Touch: KNOWLEDGE_BASE.md, README.md

- 🔲 `[AGENT][M4]` Fleet generic policy discipline
  - Acceptance: Prefer GenericFleetPolicy + capability catalog
  - Acceptance: Device-specific Camera2 behavior goes through catalog/policy plugin pattern
  - Acceptance: No OP13 Spectra/private-tag enablement framed as FOSS-only SKU hacks
  - Touch: fleet policy modules, capability evaluators
```

---

## 6. FOSS features (in-scope only) — paste into BUILD_PLAN

```markdown
### FOSS features (Camera2 / discovery only — not Camera3)

- 🔲 `[AGENT][F1]` Deep registry + Install CTA (see M1) — P1
- 🔲 `[AGENT][F2]` CaptureBackend / Camera2Backend split (see M2) — P1
- 🔲 `[AGENT][F3]` Optional capability-ceiling hint pointing at Deep Adapter when registry matches — P2
  - Acceptance: Does not block capture; copy is accurate
- 🔲 `[DOCS][F4]` Focal policy documentation (Pixel vs hybrid) in technical docs — P2
  - Acceptance: Matches H4 implementation
- 🔲 `[AGENT][F5]` Probe export polish (one-tap share of capability JSON) — P3
- 🔲 `[AGENT][F6]` Wear / secondary surface: confirm no capture-lock coupling before large extractions — P3
```

**Explicitly do not add as P&S implementation tasks** (Camera3 only):

- Full resolution off the sensor beyond Camera2 exposure  
- Stock HFR modes not selectable via Camera2  
- Factory image / stock app reverse engineering  
- Spectra / APS / Magisk assists  

---

## 7. Suggested touch map (reference for agents executing BUILD_PLAN tasks)

| Area | Paths (indicative) |
|------|---------------------|
| God-file extraction | `PreviewEngineScreen.kt` → session / still / video / chrome / automation under `:pns-preview`, `:pns-capture` |
| DNG / session locks | Capture session builders, DNG writers; `.cursor/rules/dng-*-lock.mdc` |
| Probes | `CameraCapabilitiesProbe.kt`, `SessionMatrixProbeCore`, fleet matrix scripts |
| Settings / CTA | `HudSettingsScreen.kt`, About/Settings |
| Focal | `BackCameraRoleResolver`, focal slot / prime crop |
| Fleet | `GenericFleetPolicy`, capability catalog evaluators |
| Discovery | `deep_adapter_registry`, `DeepAdapterDiscovery`, `DeepBackendBridge` stub |
| Docs / gates | `BUILD_PLAN.md`, `AGENTS.md`, `AGENT_REGRESSION_MEMORY.md`, `KNOWLEDGE_BASE.md`, `CHANGELOG.md`, `scripts/pns_*_verify*` |

---

## 8. Open questions — paste into BUILD_PLAN as a short subsection

```markdown
### Open questions (resolve or park with owner)

1. PreviewEngineScreen extraction order — session-first vs chrome-first vs still/video-first?
2. Deep registry storage — assets JSON vs Kotlin list vs remote-updatable? (Prefer local offline data.)
3. First adapter package id — confirm with Camera3 when protocol freezes (candidate: dev.pointandshoot.deep.op13).
4. CTA aggressiveness — Settings only vs also first-run / mode-ceiling sheet?
5. Which Milestone H residuals are still blocking vs doc-only lag?
6. Wear module — any capture coupling to sequence with H1 extraction?
```

---

## 9. Definition of done for *this* directive

This directive is complete when:

- [x] All Critical / High / Medium / Features / Open questions checkboxes from §3–§6 and §8 exist in `BUILD_PLAN.md` (merged, not lost)
- [x] Critical block is ordered above High/Medium
- [x] SoT line points at this file
- [x] `KNOWLEDGE_BASE.md` indexes this plan
- [x] Agent reports what was added vs merged

Implementation of individual checkboxes is **separate** Sequential work after the land.

---

## Document control

| Field | Value |
|-------|-------|
| Created | 2026-10-30 |
| Redesigned | 2026-11-01 — agent must land all items into BUILD_PLAN.md |
| Owner | Maintainer + P&S agents |
| Sibling | CAMERA3_DEEP_ADAPTER_AGENT_BRIEF.md |
| Amnesia rule | If BUILD_PLAN is rewritten, re-read this directive and restore any dropped FOSS plan checkboxes |
