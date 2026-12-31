# Point & Shoot — Gap List (2026-12-31)

Gaps between the app (0.14.2) and [`INSPIRATION.md`](../INSPIRATION.md). Each list is ordered from best fit to least congruent, so the number is the rank.
Current-state notes come from reading code, settings docs and the changelog on 2026-12-31. They are not device-verified.
License badges in the inspiration file still apply: GPL/AGPL sources are ideas only.

## Status (2026-12-31)

Status mirrors the **Gap list — improvements** section of [`BUILD_PLAN.md`](../BUILD_PLAN.md), which is the live board. Counts as of this update: **2 done** (IMP-01, IMP-09), **9 partial** (code shipped, device or follow-up still open), **29 open**. All 42 NEW rows are parked as ⏸ in BUILD_PLAN until a human promotes them.

**2026-12-31 promotion (owner's top-10 picks):** NEW-01, 03, 05, 06, 08, 09, 10, 14, 26, 27 are now 🔲 open in BUILD_PLAN. NEW-09 and NEW-27 have their pure math shipped (`SpotMeterMath`, `GoldenHourNpfMath`; 14 JVM tests green). The other eight are still open with no code. Nothing here is device-verified.

- **Done:** IMP-01, IMP-09.
- **Partial:** IMP-02, IMP-10, IMP-13, IMP-17, IMP-23, IMP-26, IMP-27, IMP-33, IMP-38 (see each row in BUILD_PLAN for the remaining step).
- **Open:** the remaining 29, including IMP-08, whose code shipped but still needs an on-device tint check.

## Improvements to existing features (40)

### IMP-01 · Make Redact-before-share redact what it claims — ✅ done
- **Today:** Button passes an empty box list, so a fixed upper-right rectangle is painted on every photo; no face detection.
- **Gap:** Detect faces (or let the user drag boxes), preview before sharing, and never report success if nothing was targeted.
- **Inspiration:** INSP-016, INSP-134, INSP-135, INSP-140

### IMP-02 · Wire or hide advertised-but-dead capture options — 🟡 partial
- **Today:** Motion trip and bulb have helpers/prefs with no UI or capture wiring; Astro and Document recipes are selectable but change nothing. README and CHANGELOG advertise motion trip.
- **Gap:** Wire each one or remove it from Settings and correct the README.
- **Inspiration:** INSP-025, INSP-059, INSP-060, INSP-108

### IMP-03 · RAW-referenced zebras, false color and histogram — 🔲 open
- **Today:** All three read the processed YUV preview.
- **Gap:** Derive clip warnings from sensor white level / RAW so they match the DNG.
- **Inspiration:** INSP-001, INSP-059, INSP-084

### IMP-04 · Gallery DNG review: clipping, peaking, 1:1 loupe — 🔲 open
- **Today:** Pinch zoom (8x) and compare exist; no histogram, clip blinkies or peaking on saved files.
- **Gap:** Add a true RAW histogram, clip overlay, focus peaking and 1:1 loupe.
- **Inspiration:** INSP-083, INSP-084

### IMP-05 · Fleet quirk audit against CameraX quirk DB — 🔲 open
- **Today:** Own fleet matrix and policy plugins.
- **Gap:** Review CameraX, Open Camera and FreeDcam quirks for OEM fixes that apply (ideas only from GPL sources).
- **Inspiration:** INSP-002, INSP-009, INSP-011, INSP-012, INSP-126

### IMP-06 · Smaller DNGs: lossless-JPEG compression spike — 🔲 open
- **Today:** DngCreator writes uncompressed DNG.
- **Gap:** Spike TinyDNG/lossless-JPEG writer behind a flag. Touches the DNG save lock; needs a native dependency decision and ACR open 3/3.
- **Inspiration:** INSP-001, INSP-066, INSP-067, INSP-076

### IMP-07 · Aux-lens color and DNG metadata calibration — 🔲 open
- **Today:** Aux color cast investigation; de2000 gate blocked on a ColorChecker shot (HUMAN).
- **Gap:** Add DNG Opcode/noise-profile coverage and ColorChecker-derived dual-illuminant matrices.
- **Inspiration:** INSP-064, INSP-067, INSP-075, INSP-127

### IMP-08 · EL Zone (stop-based) false color option — 🔲 open
- **Today:** IRE-band false color.
- **Gap:** Add a -6..+6 stops-from-middle-grey mode.
- **Inspiration:** INSP-056, INSP-057, INSP-058

### IMP-09 · Per-channel R/G/B clip dots — ✅ done
- **Today:** RGB histogram overlay.
- **Gap:** Add three traffic-light dots for instant channel clipping.
- **Inspiration:** INSP-056, INSP-129

### IMP-10 · Snap focus presets and DoF / hyperfocal hint — 🟡 partial
- **Today:** Manual focus drag and rack waypoints; hyperfocal is computed but not surfaced on the finder. DoF / hyperfocal hint text is formatted (`DepthOfFieldMath.hintLabel`, JVM-tested) but not drawn yet; preset chips shipped.
- **Gap:** One-tap 1 / 1.5 / 2 / 2.5 / 5 m / infinity presets on dial M and S, with a zone-focus scale.
- **Inspiration:** INSP-040, INSP-046, INSP-107

### IMP-11 · Manual focus assist: loupe and convergence cue — 🔲 open
- **Today:** Focus peaking.
- **Gap:** Magnify while dragging focus and show a near/far convergence indicator.
- **Inspiration:** INSP-031, INSP-039, INSP-054

### IMP-12 · Independent AF and AE points — 🔲 open
- **Today:** Tap to focus/meter moves both together.
- **Gap:** Allow separate focus and exposure reticles.
- **Inspiration:** INSP-022, INSP-026

### IMP-13 · Level: add pitch and a level-lock haptic — 🟡 partial
- **Today:** Roll-only horizon. Pitch angle math exists (`pitchTiltDegFromGravity`, JVM-tested) and the level-lock tick is wired; no pitch readout yet.
- **Gap:** Add pitch and a tick when level.
- **Inspiration:** INSP-037, INSP-148, INSP-152

### IMP-14 · Haptic detents on ISO, shutter and focal picks — 🔲 open
- **Today:** Shutter haptic only.
- **Gap:** Click-wheel ticks via VibrationEffect.Composition.
- **Inspiration:** INSP-031, INSP-038, INSP-149

### IMP-15 · Quick-tap shutter option (fire on touch-down) — 🔲 open
- **Today:** Capture fires on release.
- **Gap:** Optional touch-down capture for lower perceived lag.
- **Inspiration:** INSP-028

### IMP-16 · Hardware grip and remote-key mapping — 🔲 open
- **Today:** Camera key, volume and fleet extra keys route to shutter.
- **Gap:** User mapping for half-press, zoom lever and dial on Bluetooth grips.
- **Inspiration:** INSP-040, INSP-105

### IMP-17 · Crop guides: 65:24 and simultaneous frame markers — 🟡 partial
- **Today:** Single crop guide from 1:1 to 9:16 and 2.39:1.
- **Gap:** Add XPan 65:24 and two frames at once (16:9 + 9:16).
- **Inspiration:** INSP-029, INSP-049, INSP-051

### IMP-18 · Bright-line frame view for focal crops — 🔲 open
- **Today:** Digital focal crops fill the finder.
- **Gap:** Optional view showing the dimmed surround outside the crop lines. Respect chrome and GLES aspect locks.
- **Inspiration:** INSP-047, INSP-048, INSP-055

### IMP-19 · Focus-axis bracketing in BKT — 🔲 open
- **Today:** BKT brackets exposure only; PnsFocusStack computes distances but nothing calls it.
- **Gap:** Add focus bracketing using that helper.
- **Inspiration:** INSP-002, INSP-011, INSP-103

### IMP-20 · Save current setup as a recipe (MR slots) — 🔲 open
- **Today:** Fixed picture profiles and workflow presets.
- **Gap:** User-saved slots capturing dial, LUT, WB, crop and format.
- **Inspiration:** INSP-018, INSP-027, INSP-035, INSP-047

### IMP-21 · Share recipes by QR — 🔲 open
- **Today:** Settings JSON export/import and a QR scanner already exist.
- **Gap:** Encode a recipe as a QR card and import by scanning.
- **Inspiration:** INSP-021, INSP-047, INSP-093, INSP-146

### IMP-22 · Faster culling: instant previews and one-tap flags — 🔲 open
- **Today:** Rating, reject and hero live in the Library desk.
- **Gap:** Put stars and reject on the viewer and use embedded previews for DNG.
- **Inspiration:** INSP-083, INSP-091

### IMP-23 · Saved filters and filter chips — 🟡 partial
- **Today:** Ratings, keywords and collections exist; nothing filters by them.
- **Gap:** Filter chips and saved searches (for example DNG + 5 stars + 73 mm).
- **Inspiration:** INSP-079, INSP-082, INSP-095

### IMP-24 · Compare: synced zoom and hold-to-compare — 🔲 open
- **Today:** Side-by-side compare pane.
- **Gap:** Lock zoom/pan across both and add press-to-swap.
- **Inspiration:** INSP-086, INSP-109

### IMP-25 · Night-Scape merge quality — 🔲 open
- **Today:** Block-align then average.
- **Gap:** Tile alignment with robust (Wiener-style) merge; better ghost rejection.
- **Inspiration:** INSP-003, INSP-010, INSP-044, INSP-061, INSP-062

### IMP-26 · HDR still tone mapping (AgX / Sigmoid) — 🟡 partial
- **Today:** HDR still mode exists. AgX-style and sigmoid tone curves exist in `HdrCurves` (JVM-tested) but are not applied to the still path yet.
- **Gap:** Natural highlight roll-off and desaturation.
- **Inspiration:** INSP-063, INSP-072, INSP-132

### IMP-27 · LUT quality: tetrahedral interpolation and .clf — 🟡 partial
- **Today:** Trilinear .cube LUTs.
- **Gap:** Tetrahedral sampling and .clf import; fast live LUT toggle.
- **Inspiration:** INSP-008, INSP-019, INSP-071, INSP-131

### IMP-28 · Anamorphic live desqueeze and more ratios — 🔲 open
- **Today:** Writes sample-aspect metadata only.
- **Gap:** Desqueeze the finder (1.33 / 1.55 / 1.8x). Touches the GLES aspect lock.
- **Inspiration:** INSP-019, INSP-026

### IMP-29 · Waveform scope — 🔲 open
- **Today:** Luma histogram only.
- **Gap:** Add a true waveform for video.
- **Inspiration:** INSP-019, INSP-049, INSP-058

### IMP-30 · Audio safety track (-12 dB) — 🔲 open
- **Today:** Stereo only; multi-track logged as unsupported.
- **Gap:** Dual-gain backup channel or second track.
- **Inspiration:** INSP-115

### IMP-31 · Headphone monitoring and peak hold — 🔲 open
- **Today:** PPM meters; no monitoring.
- **Gap:** Low-latency monitor output with peak-hold markers.
- **Inspiration:** INSP-019, INSP-114, INSP-115

### IMP-32 · Verify .mcraw opens in third-party decoders — 🔲 open
- **Today:** Gate checks the header and frame count.
- **Gap:** Host gate that decodes our .mcraw with motioncam-decoder (MIT).
- **Inspiration:** INSP-017, INSP-078

### IMP-33 · Intervalometer: shutter and WB ramp, deflicker — 🟡 partial
- **Today:** ISO ramp only. WB ramp and deflicker math exist in `IntervalometerRamp` (JVM-tested) but are not wired into the capture loop yet.
- **Gap:** Wire WB ramp and deflicker into the intervalometer loop; add settings toggles; verify on USB.
- **Inspiration:** INSP-030, INSP-060, INSP-103

### IMP-34 · Tether page: live view, tap focus, exposure — 🔲 open
- **Today:** HTTP capture/status and MJPEG are separate endpoints.
- **Gap:** One LAN page with live view, tap-to-focus and exposure controls.
- **Inspiration:** INSP-097, INSP-103, INSP-104, INSP-109

### IMP-35 · Webcam mode controls and tally — 🔲 open
- **Today:** USB webcam via OS UVC; MJPEG/HDMI out.
- **Gap:** Expose exposure/WB/LUT and a tally indicator where the pipeline allows.
- **Inspiration:** INSP-096, INSP-097, INSP-098, INSP-101

### IMP-36 · Wear remote live finder thumbnail — 🔲 open
- **Today:** Remote and timer, no picture.
- **Gap:** Low-rate preview on the watch.
- **Inspiration:** INSP-102

### IMP-37 · Immich / WebDAV: retry queue and RAW+JPEG stacking — 🔲 open
- **Today:** Manual publish of up to 12 files.
- **Gap:** Queued retries, stack pairs, track Immich API changes.
- **Inspiration:** INSP-080, INSP-089, INSP-090, INSP-092, INSP-094

### IMP-38 · Battery watts and thermal telemetry in power overlay — 🟡 partial
- **Today:** Thermal chip and drain estimate.
- **Gap:** Show live current/wattage and zone temperatures.
- **Inspiration:** INSP-124

### IMP-39 · Sensor identity and clearer capability report — 🔲 open
- **Today:** Capability matrix and hub.
- **Gap:** Add sensor chip IDs and a plain-language summary.
- **Inspiration:** INSP-123, INSP-124

### IMP-40 · FOSS face landmarks for Eye AF — 🔲 open
- **Today:** foss flavor uses HAL faces plus android.media.FaceDetector.
- **Gap:** Evaluate MediaPipe (Apache-2.0); new dependency, size impact.
- **Inspiration:** INSP-129

## New features (42) — parked for human review

| ID | Feature | Inspiration | Note |
|----|---------|-------------|------|
| NEW-01 | User exposure compensation (EV) control | INSP-024, INSP-151 | No user EV dial found; only Highlight mode drives it. |
| NEW-02 | Auto-ETTR exposure program | INSP-001, INSP-059 | Depends on IMP-03. |
| NEW-03 | Gyro sidecar (.gcsv / camm) logging for Gyroflow | INSP-119, INSP-120 |  |
| NEW-04 | Ultra HDR gain-map JPEG stills | INSP-070 | Catalog row exists but marked not applicable. |
| NEW-05 | Onion-skin reference overlay | INSP-058, INSP-109 |  |
| NEW-06 | Video pre-record buffer | INSP-050, INSP-052, INSP-121 | Stills already have a pre-capture ring. |
| NEW-07 | Steady-shutter (gyro) and focus trap | INSP-025, INSP-037, INSP-059 |  |
| NEW-08 | Smooth zoom: pinch and volume-rocker ramp | INSP-020 | Also in the 2026-12-31 News Bot row. |
| NEW-09 | Spot meter with EV100 and zone readout | INSP-125 |  |
| NEW-10 | Handheld long exposure and light trails | INSP-033, INSP-039 |  |
| NEW-11 | Live Composite / Live ND / Live GND | INSP-028, INSP-050 |  |
| NEW-12 | Red night-vision UI and boosted low-light finder | INSP-053 | Changes locked chrome; needs your design OK. |
| NEW-13 | Eye-sharpness face strip for culling | INSP-085, INSP-128 |  |
| NEW-14 | Non-destructive edits with XMP sidecar | INSP-086, INSP-087, INSP-111 |  |
| NEW-15 | RAW develop queue (DNG to finished JPEG) | INSP-001, INSP-003, INSP-063 |  |
| NEW-16 | C2PA Content Credentials | INSP-015, INSP-048, INSP-133 | Adds a native dependency. |
| NEW-17 | Cinema slate: Reel / Scene / Take and good-take flag | INSP-023, INSP-111, INSP-116 |  |
| NEW-18 | LTC / BLE timecode sync | INSP-116 |  |
| NEW-19 | Lens distortion and CA correction | INSP-073 | LGPL source: ideas only. |
| NEW-20 | Multi-frame RAW super-resolution | INSP-001, INSP-034, INSP-044 |  |
| NEW-21 | Director's viewfinder (simulate other crops and lenses) | INSP-055 |  |
| NEW-22 | External SSD / SD recording target | INSP-041 |  |
| NEW-23 | External UVC camera input (phone as monitor) | INSP-110 |  |
| NEW-24 | Open-gate and dual-aspect simultaneous record | INSP-049 |  |
| NEW-25 | Audio / haptic framing guidance for eyes-free shooting | INSP-150 |  |
| NEW-26 | Fast shot from screen-off (volume double press) | INSP-029 | Lock-screen launch already works. |
| NEW-27 | Sun / golden hour and NPF star-trail calculator | INSP-107 |  |
| NEW-28 | Sound and distance shutter triggers | INSP-108 |  |
| NEW-29 | Voice / whistle shutter | INSP-002 |  |
| NEW-30 | Hold-shutter slide to video lock | INSP-152 |  |
| NEW-31 | Encrypted vault and panic wipe | INSP-014, INSP-088 | A vault copy exists; it is not encrypted. |
| NEW-32 | Accrescent distribution channel | INSP-139 |  |
| NEW-33 | Gallery map view | INSP-079 |  |
| NEW-34 | SRT / WHIP live streaming | INSP-099, INSP-100, INSP-106 |  |
| NEW-35 | Multi-phone synchronized recording | INSP-041 |  |
| NEW-36 | Film grain, halation, date stamp and borders | INSP-021, INSP-036, INSP-042, INSP-093, INSP-152 | Cuts against honest-hardware positioning. |
| NEW-37 | Half-frame / diptych / film-roll mode | INSP-042 |  |
| NEW-38 | On-device gallery search (faces, text) | INSP-081, INSP-088, INSP-090 |  |
| NEW-39 | Subject or motion auto-capture AI | INSP-010, INSP-053 |  |
| NEW-40 | Panorama stitching | INSP-010, INSP-128 | Prior spike was NO-GO (docs/spikes/PANORAMA_SPIKE.md). |
| NEW-41 | Post-capture depth bokeh | INSP-045 |  |
| NEW-42 | Crowd / object removal | INSP-010, INSP-033, INSP-034 |  |

## Inspiration entries with no gap

- **Already covered by shipped features:** INSP-004, INSP-006, INSP-032, INSP-043, INSP-074, INSP-122, INSP-130, INSP-136, INSP-137, INSP-145, INSP-147
- **Benchmark or code reference, no distinct gap:** INSP-005, INSP-007, INSP-013, INSP-077, INSP-112, INSP-113, INSP-117, INSP-118
- **Watch only (security, releases, policy):** INSP-065, INSP-068, INSP-069, INSP-138, INSP-141, INSP-142, INSP-143, INSP-144
