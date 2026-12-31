# Point & Shoot — Inspiration File

> **Purpose:** Exhaustive, numbered catalog of **152 applications, open-source repositories, hardware camera systems, libraries, protocols, and UX/UI references** that resemble Point & Shoot or carry features, ergonomics, pipelines, or security patterns worth stealing, benchmarking, or tracking.
>
> **Uses:** (1) Building a **Gap List** for `BUILD_PLAN.md`, (2) **Feature & UX/UI R&D**, and (3) **Upstream & Security Update Tracking**.
>
> **Callout syntax:** Every entry has a stable ID (`INSP-001` … `INSP-152`) so you can reference any item directly (e.g., *"Promote INSP-001 and INSP-119 to BUILD_PLAN"*).

---

## License Hygiene (Point & Shoot is Apache-2.0)

| Badge | License class | Rule for Point & Shoot |
|-------|---------------|------------------------|
| **CODE-OK** | Apache-2.0 / MIT / BSD / Public Domain | Architecture, algorithms, and code patterns may be adapted with proper `NOTICE` / `LICENSES.md` attribution. |
| **IDEA-ONLY** | GPL / LGPL / AGPL | **Idea, UX, and architecture reference ONLY. Copy NO code.** |
| **UX-ONLY** | Proprietary / Commercial / Hardware | **UX, workflow, and feature inspiration ONLY.** |
| **WATCH** | Upstream SDK / Spec / Security Feed | Track releases, CVEs, breaking API changes, and OEM quirk databases. |

---

## Top 20 High-Impact Steals (Quick-Pick Gap List)

Fast shortlist pulled from the 152 entries below — highest leverage for Point & Shoot:

1. **Native TinyDNG writer + lossless-JPEG DNG compression** — eliminates `DngCreator` aux-camera tag workarounds and shrinks RAW size ~40–50% (`INSP-001`, `INSP-066`, `INSP-067`).
2. **RAW-referenced ETTR, zebras & false color** — meter and clip-warn off real sensor RAW levels instead of processed YUV preview (`INSP-001`, `INSP-059`, `INSP-084`).
3. **Gyroflow `.gcsv` / MP4 IMU sidecar logging** — record `SENSOR_TIMESTAMP`-synced gyro data alongside video for zero-compromise post stabilization (`INSP-119`, `INSP-120`).
4. **EL Zone System (stop-based false color)** — show −6 to +6 stops from middle grey instead of IRE percentages (`INSP-058`).
5. **Ricoh Snap Focus** — instant preset manual focus distances (1 m, 1.5 m, 2 m, 2.5 m, 5 m, ∞) for zero-latency street shooting (`INSP-046`).
6. **Leica / Fuji OVF bright-line crop frame** — show the wider lens scene dimmed outside the 35/50/85/150 mm crop lines so subjects entering frame are visible (`INSP-047`, `INSP-048`).
7. **OM System Live Composite & Live GND** — watch light trails build live without blowing highlights; draggable computational graduated ND horizon (`INSP-050`).
8. **Nikon Starlight View & Red Night-Vision UI** — boosted low-light finder gain + monochrome red chrome for astrophotography / dark-adapted eyes (`INSP-053`).
9. **Gallery Eye-Sharpness Face Zoom Strip** — auto-crop every detected face into a quick-cull strip to spot closed eyes/soft focus in 1 second (`INSP-085`, `INSP-084`).
10. **Gallery True RAW Histogram & 1:1 Focus-Peaking Review** — inspect sensor clipping and sharpness directly on saved DNGs (`INSP-084`).
11. **Dual-Gain Safety Audio Track** — record a −12 dB backup audio channel alongside main track so sudden loud peaks never clip (`INSP-115`).
12. **C2PA Content Credentials (Hardware Keystore)** — optional cryptographic provenance signing for photojournalism / authenticity (`INSP-015`, `INSP-048`, `INSP-133`).
13. **CameraX Device Quirks DB Mining** — regularly audit Google's `camera-camera2/internal/compat/quirk` for OEM Camera2 bug fixes across the fleet (`INSP-126`).
14. **Pre-Capture / Continuous Ring-Buffer Stills & Video** — capture frames from 0.5–1 s *before* shutter press (`INSP-050`, `INSP-052`, `INSP-121`).
15. **Onion-Skin Reference Overlay** — semi-transparent previous photo overlaid on finder for exact match-cuts, timelapses, and before/after shots (`INSP-058`).
16. **QR-Shareable Look / Recipe Cards** — export/import LUT + dial + grain + crop recipes as scannable QR codes (`INSP-047`, `INSP-093`, `INSP-146`).
17. **XPan 65:24 Panoramic Frame & Anamorphic Desqueeze** — dedicated 65:24 crop lines + 1.33x/1.55x/1.8x live preview desqueeze (`INSP-026`, `INSP-029`, `INSP-051`).
18. **Focus Trap & Gyro Anti-Shake Auto-Shutter** — fire automatically when subject enters focus plane or when phone gyro settles (`INSP-025`, `INSP-037`, `INSP-059`).
19. **A-B Rack Focus & Smooth Zoom Ramp** — programmable focus pull between two saved diopter marks for video (`INSP-020`).
20. **Mechanical Haptic Click-Wheel Detents** — `VibrationEffect.Composition` ticks on ISO/SS/focal/horizon-level lock (`INSP-031`, `INSP-038`, `INSP-149`).

---

## Category 1: FOSS Android Camera Apps & Reference Repos (`INSP-001` – `INSP-016`)

| ID | App / Repo | License Gate | What to Steal / Watch For | P&S Tag |
|----|------------|--------------|---------------------------|---------|
| **INSP-001** | **RawLens** ([github.com/matthew777777/RawLens](https://github.com/matthew777777/RawLens)) | `IDEA-ONLY` (GPL-3.0) | Scene-referred RAW pipeline, RAW-referenced ETTR/zebras/false color, native TinyDNG v3 writer, lossless-JPEG DNG compression, Vulkan pre-demosaic Bayer DCT denoiser, LK-R highlight reconstruction, Sigmoid/AgX DNG develop queue, fast MFSR night-burst merge. | `Gap` `Watch` |
| **INSP-002** | **Open Camera** ([sourceforge.net/p/opencamera](https://sourceforge.net/p/opencamera/code/)) | `IDEA-ONLY` (GPL-3.0) | Battle-tested Camera2 pro workhorse: focus/exposure bracketing, wait-for-focus-lock, DRO, NR burst, voice/whistle shutter, flat/log video profiles, SAF custom storage, huge OEM Camera2 quirk list. | `Benchmark` `Watch` |
| **INSP-003** | **PhotonCamera** ([github.com/eszdman/PhotonCamera](https://github.com/eszdman/PhotonCamera)) | `IDEA-ONLY` (GPL-3.0) | Camera2 + GLES/Vulkan/C++ computational HDR+ burst align & merge, per-device noise models & calibration JSONs, astro stacking, built-in LUT pipeline. | `Benchmark` `Upgrade` |
| **INSP-004** | **GrapheneOS Camera** ([github.com/GrapheneOS/Camera](https://github.com/GrapheneOS/Camera)) | `CODE-OK` (MIT) | Privacy-first CameraX app: hardened lockscreen capture, `REMOVE_EXIF` scrubbing, clean `IS_PENDING` MediaStore discipline, QR scanning, minimal permissions. | `Benchmark` `Security` |
| **INSP-005** | **LineageOS Aperture** ([github.com/LineageOS/android_packages_apps_Aperture](https://github.com/LineageOS/android_packages_apps_Aperture)) | `CODE-OK` (Apache-2.0) | Clean OEM-replacement CameraX app: smooth lens switcher, QR overlay, video quality/FPS selector, extension probing, clean Material 3 UX. | `Benchmark` `UX/UI` |
| **INSP-006** | **Fossify Camera** ([github.com/FossifyOrg/Camera](https://github.com/FossifyOrg/Camera)) | `IDEA-ONLY` (GPL-3.0) | Fast-launch minimalist UX, Material You theming, clean external camera intent handling, zero-bloat settings hierarchy. | `UX/UI` |
| **INSP-007** | **Google `android/camera-samples`** ([github.com/android/camera-samples](https://github.com/android/camera-samples)) | `CODE-OK` (Apache-2.0) | Official Camera2Basic, Camera2Video, Camera2SlowMotion, Camera2Extensions, CameraXBasic, CameraXVideo, CameraX-MLKit, UltraHDR & 10-bit HDR reference implementations. | `Watch` `Code` |
| **INSP-008** | **Rawr** ([github.com/adityawarmanfw/rawr](https://github.com/adityawarmanfw/rawr)) | `CODE-OK` (MIT) | Kotlin + Jetpack Compose Camera2 RAW/DNG capture with custom GPU DNG renderer and real-time film simulations. | `Code` `UX/UI` |
| **INSP-009** | **FreeDCam** ([github.com/KillerInk/FreeDcam](https://github.com/KillerInk/FreeDcam)) | `IDEA-ONLY` (GPL-3.0) | Deep Qualcomm/MediaTek/Exynos vendor key discovery, raw Bayer dumping, custom DNG color matrix profiles, tone curves, hardware quirk tables. | `Upgrade` `Fleet` |
| **INSP-010** | **Almalence OpenCamera** ([github.com/almalence/OpenCamera](https://github.com/almalence/OpenCamera)) | `IDEA-ONLY` (GPL-3.0) | Multi-shot computational modes: Best Shot, Object Removal, Action Sequence, Pre-Shot ring buffer, Night, HDR, Panorama. | `Gap` `Benchmark` |
| **INSP-011** | **HedgeCam 2** (Open Camera fork, Play/SourceForge) | `IDEA-ONLY` (GPL-3.0) | Granular noise-reduction/edge-mode per-capture overrides, custom color matrices, focus-bracketing refinements, rapid-access HUD toggles. | `Upgrade` |
| **INSP-012** | **AOSP Camera2** ([android.googlesource.com/platform/packages/apps/Camera2](https://android.googlesource.com/platform/packages/apps/Camera2)) | `CODE-OK` (Apache-2.0) | Reference AOSP Camera2 state machine, sensor/display rotation math, ZSL ring-buffer patterns. | `Code` |
| **INSP-013** | **OpenMotionFX / Cine Camera2 Forks** (GitHub FOSS) | `IDEA-ONLY` (FOSS) | Direct `RAW_SENSOR` → GLES3 C++ preview pipelines, constant frame rate (CFR) video locks, pro cinema scopes. | `Upgrade` |
| **INSP-014** | **Tella** ([github.com/Horizontal-org/Tella-Android](https://github.com/Horizontal-org/Tella-Android)) | `CODE-OK` (MIT) | Encrypted camera + gallery vault, panic-wipe trigger, tamper-evident file hashing, offline-first security UX. | `Security` `Gap` |
| **INSP-015** | **ProofMode** ([github.com/guardianproject/proofmode-android](https://github.com/guardianproject/proofmode-android)) | `IDEA-ONLY` (GPL-3.0) | Cryptographic photo/video provenance: C2PA Content Credentials, OpenPGP signing, sensor/time/location attestation bundles. | `Security` `Gap` |
| **INSP-016** | **ObscuraCam** ([github.com/guardianproject/ObscuraCam](https://github.com/guardianproject/ObscuraCam)) | `IDEA-ONLY` (GPL-3.0) | On-device face/object redaction, pixelation, crowd-blurring, and metadata scrubbing before sharing (upgrades P&S redact-before-share). | `Security` `Upgrade` |

---

## Category 2: Commercial & Pro Android Camera Apps (`INSP-017` – `INSP-030`)

| ID | App / Source | License Gate | What to Steal / Watch For | P&S Tag |
|----|--------------|--------------|---------------------------|---------|
| **INSP-017** | **MotionCam Pro** (Android) | `UX-ONLY` | Gold standard for Android RAW video (`.mcraw`), DirectLog 10-bit HEVC/ProRes/CinemaDNG, real-time GPU RAW-to-Log, DCG/dual-ISO probing, lossless burst DNG, LUT baking. | `Benchmark` `Gap` |
| **INSP-018** | **ProShot** (Rise Up Games) | `UX-ONLY` | Primary DNG color reference on Android; physical-style P/M/C1/C2 dial UX, Light Painting (bulb/water/star trails), timelapse, custom aspect ratios, one-handed ergonomics. | `Benchmark` `UX/UI` |
| **INSP-019** | **Blackmagic Camera** (Android & iOS) | `UX-ONLY` | Pro cinema HUD: timecode, 180° shutter angle, false color, zebras, focus peaking, frame guides, audio meters, Tentacle Sync, LUTs, anamorphic desqueeze, proxy cloud sync. | `UX/UI` `Gap` |
| **INSP-020** | **mcpro24fps** (Android) | `UX-ONLY` | Exhaustive Android video control: custom GPU log curves, 10-bit HDR, A-B rack focus pull, smooth zoom ramp, hardware gimbal controls (DJI/Zhiyun), audio gain/monitoring, GOP/CBR/VBR. | `Gap` `Upgrade` |
| **INSP-021** | **Modded GCam (BSG / Shamim / LMC8.4 / BigKaka AGC)** | `UX-ONLY` | LibPatcher per-lens sharpness/luma/chroma tuning, custom AWB models, shareable XML/AGC profiles, Astro mode, Motion Photos, Leica/Hasselblad EXIF watermark frames. | `Upgrade` `Gap` |
| **INSP-022** | **FiLMiC Pro & Firstlight** | `UX-ONLY` | Independent split AF + AE reticles, live analytics overlays (clipping/false color/peaking), tactile arc sliders for focus/exposure/zoom, Firstlight film grain & vignette. | `UX/UI` |
| **INSP-023** | **Protake** (Android & iOS) | `UX-ONLY` | Auto/Pro dual UI toggle, cinema look emulations (ALEXA/RED/Sony), frame-drop counter, cinema clip naming (Reel/Scene/Take), focus peaking + zebras. | `UX/UI` `Upgrade` |
| **INSP-024** | **Camera FV-5 & Cinema FV-5** | `UX-ONLY` | Classic DSLR viewfinder readout, program shift, bracketing UI, long-exposure bulb mode with live countdown, RGB histogram + spirit level. | `UX/UI` |
| **INSP-025** | **ProCam X / Manual Camera DSLR** | `UX-ONLY` | Anti-shake gyro-triggered shutter (waits until phone is steady to fire), clean manual slider overlays, burst cadence presets. | `Gap` |
| **INSP-026** | **Moment Pro Camera** | `UX-ONLY` | Anamorphic lens desqueeze (1.33x / 1.55x / 1.8x), external clip-on lens profile selector, split focus/exposure reticles, slow-shutter motion blur. | `Gap` `UX/UI` |
| **INSP-027** | **Sony Photography Pro / Cinema Pro / Video Pro** (Xperia OEM) | `UX-ONLY` | Authentic Alpha/Venice UI: Memory Recall (MR) slots, real-time Eye-AF box, 2-stage hardware shutter behavior, 21:9 project folders, Look profiles (Venice CS). | `UX/UI` `Gap` |
| **INSP-028** | **Samsung Expert RAW & Camera Assistant** (OEM) | `UX-ONLY` | Multi-frame 16-bit linear DNG, Astrophoto sky-constellation overlay, **Virtual ND filter**, **Quick-Tap Shutter** (capture on touch-down, not release), disable auto-lens-switching toggle. | `Gap` `UX/UI` |
| **INSP-029** | **Xiaomi Leica / Vivo ZEISS / Oppo Hasselblad** (OEM) | `UX-ONLY` | **XPan 65:24 panoramic mode**, Master Lens focal presets (35/50/75/90 mm), **Fastshot / Street Snap** (volume double-click from screen-off → instant hyperfocal shot), EXIF border frames. | `Gap` `UX/UI` |
| **INSP-030** | **Lapse It / Framelapse / Intervalometer Pro** | `UX-ONLY` | Holy-grail sunset/sunrise timelapse ramping (exposure + ISO + WB), motion-blur shutter drag, deflicker preview. | `Upgrade` |

---

## Category 3: iOS Pro Camera & Cinema UX/UI Goldmines (`INSP-031` – `INSP-045`)

| ID | App | License Gate | What to Steal / Watch For | P&S Tag |
|----|-----|--------------|---------------------------|---------|
| **INSP-031** | **Halide Mark II / Mark III** (Lux Optics) | `UX-ONLY` | **Process Zero** (zero-AI pure single-frame RAW + natural JPG), haptic focus/exposure dials, **Depth Peaking & Focus Loupe**, Technical Readout mode, one-handed Reachability gesture. | `UX/UI` `Benchmark` |
| **INSP-032** | **Kino** (Lux Optics) | `UX-ONLY` | **Instant Grade** (creator LUTs baked at capture), **AutoMotion** (automatic 180° shutter rule with exposure guidance), ultra-clean minimal cinema finder. | `UX/UI` `Gap` |
| **INSP-033** | **Spectre** (Lux Optics) | `UX-ONLY` | Handheld AI-stabilized long exposure (3–30 s), light trails mode, crowd removal, video export of the exposure buildup. | `Gap` |
| **INSP-034** | **Adobe Project Indigo** | `UX-ONLY` | Multi-frame computational pure RAW (natural filmic roll-off, zero over-sharpening), reflection removal, Lightroom-native DNG output. | `Benchmark` `Gap` |
| **INSP-035** | **No Fusion** | `UX-ONLY` | Bypasses aggressive OEM sharpening/HDR while staying fast; customizable latitude/sharpness recipes, live LUT baking, watermark frames. | `UX/UI` `Upgrade` |
| **INSP-036** | **Mood.camera** | `UX-ONLY` | Analog film emulation (Portra, Cinestill, Tri-X, Gold) with **no live filter preview** (shoot-first intentionality), halation/grain/bloom recipe builder. | `UX/UI` `Gap` |
| **INSP-037** | **ProCamera** (Cocologics) | `UX-ONLY` | 3D tiltmeter (pitch + roll), gyro Anti-Shake auto-release, grey-card custom WB calibration, private Lightbox vault. | `UX/UI` `Gap` |
| **INSP-038** | **Obscura 4** (Ben McCarthy) | `UX-ONLY` | Legendary **haptic rotary control wheel**, thumb-first bottom-heavy ergonomics, crisp typography, deep photo metadata inspector. | `UX/UI` |
| **INSP-039** | **Reeflex Pro Camera & ReeXpose** | `UX-ONLY` | Handheld slow shutter / light trails / motion blur, clean focus peaking, street-oriented manual controls. | `Gap` |
| **INSP-040** | **Fjorden Camera** | `UX-ONLY` | Physical Bluetooth grip ergonomics (2-stage shutter, zoom lever, custom dial), film-style zone-focusing scale, Pocket-Leica HUD. | `UX/UI` |
| **INSP-041** | **Final Cut Camera** (Apple) | `UX-ONLY` | Multi-cam Live Multicam sync (up to 4 devices), overexposure zebras, audio level meters, external USB-C SSD direct recording, orientation lock. | `Gap` `UX/UI` |
| **INSP-042** | **Dazz Cam / OldRoll / Liit / Varlens** | `UX-ONLY` | Half-frame diptychs, analog date stamps, tactile shutter/film-advance haptics & audio, optional 36-exposure film roll counter mode. | `UX/UI` `Gap` |
| **INSP-043** | **Zerocam** | `UX-ONLY` | Radical minimalism: one button, zero AI/sharpening, pure sensor-to-natural-JPEG pipeline. | `UX/UI` |
| **INSP-044** | **Camac** | `UX-ONLY` | Multi-frame 16-bit RAW super-resolution & Bayer stacking on mobile with Lightroom-ready DNG output. | `Gap` |
| **INSP-045** | **Focos / Focos Live** | `UX-ONLY` | Post-capture depth-map aperture simulation, vintage lens bokeh shape emulation (Helios swirl, anamorphic oval, Noctilux). | `Gap` |

---

## Category 4: Dedicated Hardware Cameras & Physical UI/UX References (`INSP-046` – `INSP-060`)

| ID | Hardware / Firmware | License Gate | What to Steal / Watch For | P&S Tag |
|----|---------------------|--------------|---------------------------|---------|
| **INSP-046** | **Ricoh GR III / IIIx** | `UX-ONLY` | **Snap Focus** (instant preset focus distance: 1 / 1.5 / 2 / 2.5 / 5 m / ∞), **Highlight-Weighted Metering** (H-mode ancestor), Positive Film & Hi-Contrast B&W recipes, instant 28/35/50 mm crop toggle. | `Gap` `UX/UI` |
| **INSP-047** | **Fujifilm X100VI / X-T5 / GFX** | `UX-ONLY` | **Film Simulation Recipes** (LUT + Grain + WB Shift R/B grid + Highlight/Shadow curve), Q-menu 4×4 grid, **OVF/EVF bright-line sports finder** showing area outside crop. | `Gap` `UX/UI` |
| **INSP-048** | **Leica Q3 / M11 / SL3** | `UX-ONLY` | Minimalist status screen, **digital frame-line crop** (28/35/50/75/90 mm with visible surround), Leica Looks, hardware **C2PA Content Credentials**, M11M monochrome-only purity. | `UX/UI` `Gap` |
| **INSP-049** | **Panasonic Lumix S9 / S5IIX / GH7** | `UX-ONLY` | **Real-Time LUT** button (dual LUT stacking with opacity sliders), Open Gate 3:2 video, in-finder Waveform & Vectorscope, **multi-aspect Frame Markers** (16:9 + 9:16 simultaneously). | `Gap` `UX/UI` |
| **INSP-050** | **OM System / Olympus OM-1 / PEN-F** | `UX-ONLY` | **Live Composite** (watch light trails build live without blowing highlights), **Live ND** (computational ND2–ND128), **Live GND** (draggable graduated ND horizon), **Pro Capture** pre-shutter buffer. | `Gap` |
| **INSP-051** | **Hasselblad X2D 100C / 907X** | `UX-ONLY` | **HNCS** natural color science, minimalist Scandinavian touch UI (huge legible typography, zero clutter), XPan 65:24 crop. | `UX/UI` |
| **INSP-052** | **Sony Alpha (A7RV / A9III / FX3)** | `UX-ONLY` | Pre-Capture buffer, Shutter Angle display, **Focus Map** (color-coded near/in-focus/far depth overlay), My Menu favorites, Custom Recall Hold. | `Gap` `UX/UI` |
| **INSP-053** | **Nikon Zf / Z8 / Z9** | `UX-ONLY` | **Starlight View** (boosted live-view gain in pitch dark) + **Red Night-Vision UI** (preserves dark-adapted eyes), Auto Capture (motion/distance/subject trigger). | `Gap` `UX/UI` |
| **INSP-054** | **Canon EOS R5 II / R6 II** | `UX-ONLY` | **Dual Pixel Focus Guide** (3-triangle visual convergence indicator for manual focus), Pre-Continuous Shooting, clean false color. | `UX/UI` |
| **INSP-055** | **Sigma fp / fp L** | `UX-ONLY` | **CINE / STILL switch** changing entire HUD vocabulary (ISO/SS vs EI/Shutter Angle/TC), **Director's Viewfinder** mode (simulate ARRI/RED/Panavision sensor crops & lenses). | `UX/UI` `Gap` |
| **INSP-056** | **RED DSMC3 / Komodo / V-Raptor UI** | `UX-ONLY` | **Traffic-light clipping dots** (R/G/B channel clip indicators), **GIO Scope** (16-stop zone exposure map), zero-clutter status bar outside the active image frame. | `UX/UI` `Gap` |
| **INSP-057** | **ARRI Alexa 35 / Mini LF UI** | `UX-ONLY` | Gold-standard False Color IRE scale, out-of-frame status overlay, programmable User Buttons, Look Files (ALF-4), high-contrast monochrome-with-accent typography. | `UX/UI` |
| **INSP-058** | **SmallHD PageOS / Atomos AtomOS** | `UX-ONLY` | Swipeable **tool pages** (Clean / Exposure / Focus), **EL Zone System** (stop-based false color −6 to +6 stops from middle grey), **Onion-Skin** previous-frame overlay. | `Gap` `UX/UI` |
| **INSP-059** | **Magic Lantern** ([magiclantern.fm](https://www.magiclantern.fm/)) | `IDEA-ONLY` (GPL-2.0) | **Auto-ETTR**, **RAW Histogram & Zebras**, **Dual ISO**, **Focus Trap** (auto-fire when subject enters focus plane), Motion Detect, Bulb Ramping, Cropmarks. | `Gap` |
| **INSP-060** | **CHDK** ([chdk.fandom.com](https://chdk.fandom.com/)) | `IDEA-ONLY` (GPL-2.0) | Scriptable camera automation (Lua), motion detection, intervalometer, HDR/focus bracketing, customizable OSD. | `Gap` |

---

## Category 5: Computational Photography, RAW/DNG, Demosaic & Color Science (`INSP-061` – `INSP-078`)

| ID | Repo / Spec | License Gate | What to Steal / Watch For | P&S Tag |
|----|-------------|--------------|---------------------------|---------|
| **INSP-061** | **Google HDR+ (`timothybrooks/hdr-plus`)** ([github.com/timothybrooks/hdr-plus](https://github.com/timothybrooks/hdr-plus)) | `CODE-OK` (MIT/Research) | Canonical burst alignment (tile-based L1/L2 + DFT merge), Wiener temporal denoising, local tone mapping, white balance. | `Upgrade` |
| **INSP-062** | **BurstPhoto** ([github.com/martin-marek/hdr-plus-swift](https://github.com/martin-marek/hdr-plus-swift)) | `IDEA-ONLY` (GPL-3.0) | Modern open-source burst-RAW align & merge (tile + Fourier + exposure fusion) producing clean 16-bit DNGs; direct algorithmic reference for NightScape / HDR. | `Upgrade` `Gap` |
| **INSP-063** | **darktable** ([github.com/darktable-org/darktable](https://github.com/darktable-org/darktable)) | `IDEA-ONLY` (GPL-3.0) | Scene-referred pipeline (**Filmic RGB**, **Sigmoid**, **AgX**), Highlight Reconstruction (inpaint opposed / guided laplacians), CAT16 color calibration, RCD/AMaZE demosaic, noise profiles DB. | `Upgrade` `Watch` |
| **INSP-064** | **RawTherapee & ART** ([github.com/Beep6581/RawTherapee](https://github.com/Beep6581/RawTherapee)) | `IDEA-ONLY` (GPL-3.0) | DCP dual-illuminant color matrices, Capture Sharpening, Wavelet denoise, **HaldCLUT Film Simulation** library. | `Upgrade` |
| **INSP-065** | **LibRaw** ([github.com/LibRaw/LibRaw](https://github.com/LibRaw/LibRaw)) | `IDEA-ONLY` (LGPL-2.1/CDDL) | Industry-standard RAW decoder: camera black/white levels, color matrices, makernotes, Bayer pattern DB. Also track CVEs for host DNG tools. | `Watch` `Security` |
| **INSP-066** | **TinyDNG (`syoyo/tinydng`)** ([github.com/syoyo/tinydng](https://github.com/syoyo/tinydng)) | `CODE-OK` (MIT) | Lightweight single-header C++ DNG/TIFF reader and **writer**. Prime candidate for a native DNG writer that eliminates `DngCreator` aux-lens workarounds. | `Gap` `Code` |
| **INSP-067** | **Adobe DNG SDK & DNG Spec 1.7** ([helpx.adobe.com/camera-raw/digital-negative.html](https://helpx.adobe.com/camera-raw/digital-negative.html)) | `WATCH` (Open Spec) | Authoritative DNG tags: OpcodeList (GainMap, FixBadPixels, WarpRectilinear), Lossless JPEG / JPEG XL DNG compression, Linear DNG, ProfileGainTableMap. | `Watch` `Code` |
| **INSP-068** | **libjxl** ([github.com/libjxl/libjxl](https://github.com/libjxl/libjxl)) | `CODE-OK` (BSD-3-Clause) | Reference JPEG XL encoder/decoder; lossless JPEG transcoding, 16-bit HDR, DNG JXL compression. Track security updates. | `Watch` `Security` |
| **INSP-069** | **libavif** ([github.com/AOMediaCodec/libavif](https://github.com/AOMediaCodec/libavif)) | `CODE-OK` (BSD-2-Clause) | Reference AVIF encoder/decoder (10/12-bit, HDR, gain maps). Track security updates. | `Watch` `Security` |
| **INSP-070** | **libultrahdr** ([github.com/google/libultrahdr](https://github.com/google/libultrahdr)) | `CODE-OK` (Apache-2.0) | Official Google Ultra HDR (ISO 21496-1 gain map) JPEG encoder/decoder for HDR stills on Android. | `Gap` `Code` |
| **INSP-071** | **OpenColorIO** ([github.com/AcademySoftwareFoundation/OpenColorIO](https://github.com/AcademySoftwareFoundation/OpenColorIO)) | `CODE-OK` (BSD-3-Clause) | Film/VFX color management: tetrahedral 3D LUT interpolation, ACES, `.cube`/`.clf` parsing, GLSL/Vulkan shader generation. | `Upgrade` `Code` |
| **INSP-072** | **AgX / Blender AgX & ACES** ([github.com/sobotka/AgX](https://github.com/sobotka/AgX)) | `CODE-OK` (MIT/BSD) | Perceptual tone mapping with natural highlight desaturation (eliminates neon-clipped skies and skin tones). | `Upgrade` |
| **INSP-073** | **Lensfun** ([github.com/lensfun/lensfun](https://github.com/lensfun/lensfun)) | `IDEA-ONLY` (LGPL-3.0) | Open lens distortion, chromatic aberration, and vignetting correction math & database. | `Gap` |
| **INSP-074** | **ExifTool** ([github.com/exiftool/exiftool](https://github.com/exiftool/exiftool)) | `IDEA-ONLY` (Artistic/GPL) | Definitive EXIF/TIFF/DNG/MP4 tag reference & host validation tool for DNG integrity gates. | `Watch` |
| **INSP-075** | **exiv2** ([github.com/Exiv2/exiv2](https://github.com/Exiv2/exiv2)) | `IDEA-ONLY` (GPL-2.0) | C++ EXIF/IPTC/XMP/TIFF library; reference for safe IFD/XMP structure and recurring TIFF parser CVE patterns. | `Security` `Watch` |
| **INSP-076** | **dnglab** ([github.com/dnglab/dnglab](https://github.com/dnglab/dnglab)) | `IDEA-ONLY` (LGPL-2.1) | Modern Rust RAW-to-DNG converter, lossless JPEG DNG compression, clean structural DNG validation. | `Benchmark` |
| **INSP-077** | **dcraw / rawler** ([github.com/dnglab/dnglab](https://github.com/dnglab/dnglab)) | `CODE-OK` / `IDEA-ONLY` | Compact reference implementations of Bayer demosaic, black-level subtraction, WB, and color-matrix transforms. | `Code` |
| **INSP-078** | **MotionCam Decoder / `mcraw` Tools** ([github.com/mirsadm/motioncam-decoder](https://github.com/mirsadm/motioncam-decoder)) | `CODE-OK` (MIT) | Open decoders and tooling for `.mcraw` RAW video containers — direct interoperability reference for P&S RAW video! | `Watch` `Code` |

---

## Category 6: Gallery, Culling, DAM, Editing & Self-Hosted Sync (`INSP-079` – `INSP-095`)

| ID | App / Repo | License Gate | What to Steal / Watch For | P&S Tag |
|----|------------|--------------|---------------------------|---------|
| **INSP-079** | **Aves Gallery** ([github.com/deckerst/aves](https://github.com/deckerst/aves)) | `CODE-OK` (BSD-3-Clause) | Best FOSS Android gallery: EXIF/XMP/GeoTIFF/Motion Photo/RAW inspector, map clustering, filter chips, vault, fast large-library scrolling. | `UX/UI` `Upgrade` |
| **INSP-080** | **Immich** ([github.com/immich-app/immich](https://github.com/immich-app/immich)) | `IDEA-ONLY` (AGPL-3.0) | Self-hosted photo/video DAM: smart search, stack grouping, album sync, timeline scrubbing. Track Immich API changes for P&S sync! | `Watch` `Upgrade` |
| **INSP-081** | **Photon Gallery** ([github.com/Bn5prS/Photon_Gallery](https://github.com/Bn5prS/Photon_Gallery)) | `IDEA-ONLY` (FOSS) | Material 3 offline Android gallery with deep EXIF sheet, Ultra HDR rendering, local on-device ML face/text search. | `UX/UI` `Gap` |
| **INSP-082** | **Fossify Gallery** ([github.com/FossifyOrg/Gallery](https://github.com/FossifyOrg/Gallery)) | `IDEA-ONLY` (GPL-3.0) | Fast offline folder gallery, hidden folders, quick crop/rotate/filter editor, recycle bin. | `UX/UI` |
| **INSP-083** | **Photo Mechanic** (Camera Bits) | `UX-ONLY` | Gold standard pro **culling speed**: instant embedded-JPEG preview for RAWs, 1-tap color classes/star ratings, IPTC stationery pads, Contact Sheet flow. | `UX/UI` `Upgrade` |
| **INSP-084** | **FastRawViewer** (LibRaw LLC) | `UX-ONLY` | **True RAW histogram**, sensor-level over/under-exposure blinkies, **focus-peaking sharpness overlay in gallery review**, 1:1 pixel loupe, side-by-side compare. | `Gap` `UX/UI` |
| **INSP-085** | **Narrative Select / Aftershoot** | `UX-ONLY` | **Eye-sharpness face zoom strip** — auto-crops every face in a group shot so you verify eyes open & sharp focus in 1 second during culling. | `Gap` |
| **INSP-086** | **Lightroom Mobile / Capture One Mobile / Photomator** | `UX-ONLY` | Non-destructive XMP sidecar edits, hold-to-compare before/after, HSL/curve/split-tone sliders, DNG profile matching. | `UX/UI` `Gap` |
| **INSP-087** | **Snapseed** (Google) | `UX-ONLY` | Gesture-first vertical/horizontal swipe editing (up/down picks tool, left/right dials value — no tiny sliders!), non-destructive Edit Stack. | `UX/UI` |
| **INSP-088** | **Ente Photos** ([github.com/ente-io/ente](https://github.com/ente-io/ente)) | `IDEA-ONLY` (AGPL-3.0) | End-to-end encrypted cloud backup, zero-knowledge albums, on-device ML search, clean cross-platform sync patterns. | `Security` `Gap` |
| **INSP-089** | **Nextcloud Memories** ([github.com/pulsejet/memories](https://github.com/pulsejet/memories)) | `IDEA-ONLY` (AGPL-3.0) | High-performance WebDAV/Nextcloud gallery, timeline virtualization, map view, EXIF indexing (pairs with P&S WebDAV). | `Watch` `Upgrade` |
| **INSP-090** | **PhotoPrism** ([github.com/photoprism/photoprism](https://github.com/photoprism/photoprism)) | `IDEA-ONLY` (AGPL-3.0) | Self-hosted AI photo library, RAW+JPEG stacking, WebDAV ingest, duplicate detection, Live Photo pairing. | `Upgrade` |
| **INSP-091** | **digiKam** ([github.com/KDE/digikam](https://github.com/KDE/digikam)) | `IDEA-ONLY` (GPL-2.0) | XMP sidecar standards, hierarchical keywords, color labels, pick flags (Reject/Pending/Accepted), blur/similarity detection. | `Upgrade` |
| **INSP-092** | **Syncthing** ([github.com/syncthing/syncthing](https://github.com/syncthing/syncthing)) | `IDEA-ONLY` (MPL-2.0) | Serverless P2P LAN/WAN folder sync — inspiration for zero-config P&S LAN roll / desktop auto-ingest. | `Gap` |
| **INSP-093** | **Darkroom / RNI Films / VSCO / Dehancer** | `UX-ONLY` | Luminance-dependent film grain, halation, EXIF-imprinted film borders, QR-code recipe sharing. | `UX/UI` `Gap` |
| **INSP-094** | **Mylio Photos** | `UX-ONLY` | Local-first multi-device sync (phone ↔ NAS ↔ laptop) with lightweight proxy cache vs full RAW vault. | `Gap` |
| **INSP-095** | **F-Stop Gallery** | `UX-ONLY` | Nested tags, **Smart Albums** (saved filter queries like *"DNG + 5-star + 73 mm"*), batch EXIF/IPTC editing. | `Gap` `UX/UI` |

---

## Category 7: Webcam, UVC, HDMI, Streaming, Tether & Remote Control (`INSP-096` – `INSP-110`)

| ID | App / Repo | License Gate | What to Steal / Watch For | P&S Tag |
|----|------------|--------------|---------------------------|---------|
| **INSP-096** | **AOSP DeviceAsWebcam** ([android.googlesource.com/platform/packages/services/DeviceAsWebcam](https://android.googlesource.com/platform/packages/services/DeviceAsWebcam)) | `CODE-OK` (Apache-2.0) | Official Android 14+ inbox USB UVC webcam service: UVC gadget negotiation, HQ mode, zoom/pan, power management. | `Watch` `Code` |
| **INSP-097** | **Camo Studio** (Reincubate) | `UX-ONLY` | Gold standard phone-as-webcam UX: manual exposure/WB/focus over USB/Wi-Fi, LUTs, framing presets, tally light, ultra-low latency. | `UX/UI` `Upgrade` |
| **INSP-098** | **DroidCam / Iriun Webcam** | `UX-ONLY` | Reliable ADB USB port-forward + Wi-Fi MJPEG/H.264 webcam transport, virtual mic routing, battery-saving screen-off mode. | `Upgrade` |
| **INSP-099** | **VDO.Ninja** ([github.com/steveseguin/vdo.ninja](https://github.com/steveseguin/vdo.ninja)) | `IDEA-ONLY` (GPL-3.0) | Zero-install WebRTC ultra-low-latency camera-to-OBS streaming directly over LAN/WAN. | `Gap` |
| **INSP-100** | **OBS Studio** ([github.com/obsproject/obs-studio](https://github.com/obsproject/obs-studio)) | `IDEA-ONLY` (GPL-2.0) | Clean-feed HDMI/MJPEG/WHIP/SRT ingest conventions, audio sync offset, tally status. | `Watch` |
| **INSP-101** | **Scrcpy** ([github.com/Genymobile/scrcpy](https://github.com/Genymobile/scrcpy)) | `CODE-OK` (Apache-2.0) | Android 12+ `--video-source=camera` direct ADB camera streaming & V4L2 sink; zero-root low-latency H.264/HEVC/AV1 over USB. | `Code` `Upgrade` |
| **INSP-102** | **CameraRemote (Wear OS)** ([github.com/WitherredAway/CameraRemote](https://github.com/WitherredAway/CameraRemote)) | `IDEA-ONLY` (FOSS) | Smartwatch remote shutter & live viewfinder with wrist/double-pinch gestures — upgrades P&S's Wear OS remote! | `Upgrade` `UX/UI` |
| **INSP-103** | **Cascable / qDslrDashboard** | `UX-ONLY` | Pro tethering UX: live view + touch-to-focus over Wi-Fi/USB, automated Holy Grail timelapse ramping, focus-stacking ramp, instant full-res proofing. | `UX/UI` `Gap` |
| **INSP-104** | **gPhoto2 / Entangle** ([github.com/gphoto/libgphoto2](https://github.com/gphoto/libgphoto2)) | `IDEA-ONLY` (LGPL-2.1) | PTP/IP & USB tethered shooting protocol standards, live-view + event-driven capture queue. | `Upgrade` |
| **INSP-105** | **Sony Creators' App / Canon Camera Connect / Leica FOTOS** | `UX-ONLY` | BLE wake-from-sleep, selective transfer of rated shots only, BLE GPS geotagging, wireless LUT push. | `UX/UI` |
| **INSP-106** | **NDI HX Camera / Larix Broadcaster** | `UX-ONLY` | SRT/RTMP/NDI low-latency broadcast streaming, full-frame tally border (red = live, green = preview), adaptive bitrate ladder. | `Gap` |
| **INSP-107** | **PhotoPills / Sun Surveyor / TPE** | `UX-ONLY` | **Golden/Blue hour & Sun/Moon azimuth**, **Hyperfocal & DoF calculator**, **NPF rule star-trail max shutter**, AR sky overlay. | `Gap` |
| **INSP-108** | **Triggertrap / Miops** | `UX-ONLY` | Sound trigger (clap/pop), vibration trigger, lightning trigger, **Distance-lapse** (shoot every X meters via GPS), star-trail calculator. | `Gap` |
| **INSP-109** | **Monitor+ / Accsoon See / HollyView** | `UX-ONLY` | Wireless director's monitor UX: pinch-to-zoom focus check, false color, onion skin, LUT overlay, simultaneous proxy recording. | `UX/UI` |
| **INSP-110** | **AndroidUSBCamera (`jiangdongguo/AndroidUSBCamera`)** ([github.com/jiangdongguo/AndroidUSBCamera](https://github.com/jiangdongguo/AndroidUSBCamera)) | `CODE-OK` (Apache-2.0) | External USB UVC camera *input* on Android (use phone as a monitor/recorder for an external HDMI-to-USB capture card or UVC camera!). | `Gap` `Code` |

---

## Category 8: Video Encoding, Cinema Tools, Audio & Timecode (`INSP-111` – `INSP-122`)

| ID | App / Repo | License Gate | What to Steal / Watch For | P&S Tag |
|----|------------|--------------|---------------------------|---------|
| **INSP-111** | **DaVinci Resolve / BRAW SDK** | `UX-ONLY` | Color pipeline standards (DaVinci Wide Gamut / Intermediate), `.cube` LUT conventions, cinema clip metadata (Reel/Scene/Take/Good Take flag). | `Watch` `Upgrade` |
| **INSP-112** | **FFmpeg** ([github.com/FFmpeg/FFmpeg](https://github.com/FFmpeg/FFmpeg)) | `IDEA-ONLY` (LGPL/GPL) | Reference for MP4/MOV muxing, HDR10 mastering metadata (`CLLI`/`MDCV`), HLG tags, QuickTime timecode tracks (`tmcd`), chapter atoms. | `Watch` `Code` |
| **INSP-113** | **AndroidX Media3** ([github.com/androidx/media](https://github.com/androidx/media)) | `CODE-OK` (Apache-2.0) | Official Transformer / Muxer / ExoPlayer stack for in-app trimming, frame extraction, LUT baking, HDR tone-mapping, and MP4 editing. | `Watch` `Code` |
| **INSP-114** | **Oboe** ([github.com/google/oboe](https://github.com/google/oboe)) | `CODE-OK` (Apache-2.0) | Low-latency C++ Android audio (AAudio / OpenSL ES) for pro mic monitoring, gain control, and zero-drift A/V sync. | `Code` `Upgrade` |
| **INSP-115** | **Field Recorder / RecForge II / USB Audio Recorder PRO** | `UX-ONLY` | USB-C audio interface support, pre-record buffer, high-pass wind filter, peak-hold dBFS meters, **dual-gain safety track (−12 dB backup channel)**, BWF/WAV metadata. | `Gap` `Upgrade` |
| **INSP-116** | **Tentacle Sync / Deity Sidus Audio** | `UX-ONLY` | **LTC (Linear Timecode) over audio jack** + **BLE timecode sync** across multiple cameras, built-in digital slate / clapperboard overlay. | `Gap` |
| **INSP-117** | **CinePi** ([github.com/cinepi/cinepi-raw](https://github.com/cinepi/cinepi-raw)) | `IDEA-ONLY` (GPL-3.0) | Open-source Raspberry Pi cinema camera: CinemaDNG recording, minimalist cinema HUD, hardware rotary dial ergonomics. | `UX/UI` |
| **INSP-118** | **OpenCine / Axiom (apertus°)** ([github.com/apertus-open-source-cinema](https://github.com/apertus-open-source-cinema)) | `IDEA-ONLY` (GPL-3.0) | Open-source digital cinema camera software: open color pipelines, RAW monitoring scopes, modular camera OS UX. | `UX/UI` |
| **INSP-119** | **Gyroflow** ([github.com/gyroflow/gyroflow](https://github.com/gyroflow/gyroflow)) | `IDEA-ONLY` (GPL-3.0) | **Open-source gyro-data video stabilization!** Recording synchronized IMU sidecar (`.gcsv` or MP4 `camm` track) lets users stabilize P&S video in post with zero OIS/EIS artifacts. | `Gap` |
| **INSP-120** | **SensorLogger / OpenCamera-Sensors** ([github.com/tszheichoi/awesome-sensor-logger](https://github.com/tszheichoi/awesome-sensor-logger)) | `CODE-OK` (MIT) | High-rate Android IMU (gyro + accel + OIS) logging synced to Camera2 `SENSOR_TIMESTAMP` — pairs directly with Gyroflow (`INSP-119`). | `Code` `Gap` |
| **INSP-121** | **Google Grafika** ([github.com/google/grafika](https://github.com/google/grafika)) | `CODE-OK` (Apache-2.0) | Classic OpenGL ES + SurfaceTexture + MediaCodec continuous-capture ring buffer ("save last 15 seconds" pre-record video!). | `Code` `Gap` |
| **INSP-122** | **Shutter Encoder** ([github.com/paulpacifico/shutter-encoder](https://github.com/paulpacifico/shutter-encoder)) | `IDEA-ONLY` (GPL-3.0) | Pro video utility UX: clear format presets, loudness normalization, LUT burn-in, proxy generation, codec transparency. | `UX/UI` |

---

## Category 9: Camera2 Diagnostics, Fleet Probing, Metering & Calibration (`INSP-123` – `INSP-132`)

| ID | App / Repo | License Gate | What to Steal / Watch For | P&S Tag |
|----|------------|--------------|---------------------------|---------|
| **INSP-123** | **Camera2 Probe / Camera2 API Probe** | `UX-ONLY` | Clean hardware-capability reporting UI (LEGACY / LIMITED / FULL / LEVEL_3, RAW, logical/physical IDs, stream maps). | `UX/UI` `Fleet` |
| **INSP-124** | **Device Info HW / DevCheck** | `UX-ONLY` | Sensor chip ID detection (IMX808 / LYT-808 / JN1 / OV64B), thermal zone readouts, real-time battery wattage/current telemetry. | `Upgrade` `Fleet` |
| **INSP-125** | **LightMeter / Lux / Lumu / Reveni Labs Spot Meter** | `UX-ONLY` | Dedicated incident/reflective meter UX, **Zone System (0–X)** placement preview, EV100 readout, film reciprocity failure calculator. | `Gap` `UX/UI` |
| **INSP-126** | **AndroidX CameraX Device Quirks DB** ([androidx/camera-camera2/internal/compat/quirk](https://cs.android.com/androidx/platform/frameworks/support/+/androidx-main:camera/camera-camera2/src/main/java/androidx/camera/camera2/internal/compat/quirk/)) | `CODE-OK` (Apache-2.0) | **Goldmine!** Hundreds of Google-verified OEM Camera2 bug workarounds (OnePlus, Samsung, Xiaomi, Pixel, Oppo, Vivo, Motorola). Audit regularly for fleet stability! | `Watch` `Fleet` `Code` |
| **INSP-127** | **ArgyllCMS / DisplayCAL / ColorChecker Calibration** | `IDEA-ONLY` (AGPL) | Generating custom `.dcp` / ColorMatrix1+2 profiles from 24-patch ColorChecker shots (direct path to calibrating aux-lens color casts). | `Upgrade` |
| **INSP-128** | **OpenCV** ([github.com/opencv/opencv](https://github.com/opencv/opencv)) | `CODE-OK` (Apache-2.0) | Homography alignment, Laplacian focus-sharpness scoring, panorama stitching, lens calibration, QR/ArUco detection. | `Code` |
| **INSP-129** | **MediaPipe** ([github.com/google-ai-edge/mediapipe](https://github.com/google-ai-edge/mediapipe)) | `CODE-OK` (Apache-2.0) | On-device FOSS face/eye landmarking, pose, and segmentation with zero Play Services (ideal for P&S `foss` flavor Eye-AF!). | `Code` `Upgrade` |
| **INSP-130** | **ZXing & BoofCV** ([github.com/zxing/zxing](https://github.com/zxing/zxing), [github.com/lessthanoptimal/BoofCV](https://github.com/lessthanoptimal/BoofCV)) | `CODE-OK` (Apache-2.0) | Pure-JVM/Kotlin barcode/QR scanning and computer vision without proprietary ML Kit blobs. | `Watch` `Code` |
| **INSP-131** | **Android-GPUImage** ([github.com/cats-oss/android-gpuimage](https://github.com/cats-oss/android-gpuimage)) | `CODE-OK` (Apache-2.0) | Classic GLES2/3 camera shader patterns: 3D LUTs, Sobel edge/focus peaking, histogram, false color, film grain. | `Code` |
| **INSP-132** | **Google Filament** ([github.com/google/filament](https://github.com/google/filament)) | `CODE-OK` (Apache-2.0) | Clean Android GLES3/Vulkan surface management, color-grading LUT shaders, and modern tone mapping (`AgX`, `ACES`, `PBR Neutral`). | `Code` `Upgrade` |

---

## Category 10: Privacy, Provenance, Metadata Security & FOSS Distribution (`INSP-133` – `INSP-144`)

| ID | App / Repo / Feed | License Gate | What to Steal / Watch For | P&S Tag |
|----|-------------------|--------------|---------------------------|---------|
| **INSP-133** | **C2PA Android SDK & Example** ([github.com/contentauth/c2pa-android](https://github.com/contentauth/c2pa-android)) | `CODE-OK` (Apache-2.0/MIT) | Official Kotlin bindings over `c2pa-rs` with Android Keystore / StrongBox hardware-backed Content Credentials signing. | `Gap` `Security` `Code` |
| **INSP-134** | **Scrambled Exif** ([gitlab.com/juanitobananas/scrambled-exif](https://gitlab.com/juanitobananas/scrambled-exif)) | `IDEA-ONLY` (GPL-3.0) | Clean Android share-sheet EXIF stripper; zero-mutation "share scrubbed copy" UX. | `Security` `UX/UI` |
| **INSP-135** | **ImagePipe** ([codeberg.org/kaffeemitkoffein/ImagePipe](https://codeberg.org/kaffeemitkoffein/ImagePipe)) | `IDEA-ONLY` (GPL-3.0) | Share-intent image resize + compress + metadata-strip pipeline. | `Security` `UX/UI` |
| **INSP-136** | **ExifGone & Delete Metadata EXIF** ([github.com/Unibilens/ExifGone](https://github.com/Unibilens/ExifGone)) | `IDEA-ONLY` (FOSS) | Modern Kotlin Android metadata-cleaning utilities. | `Security` |
| **INSP-137** | **Obtainium** ([github.com/ImranR98/Obtainium](https://github.com/ImranR98/Obtainium)) | `IDEA-ONLY` (GPL-3.0) | Direct GitHub Releases updater; track deep-link (`obtainium://`), release APK naming, and signature checks. | `Watch` |
| **INSP-138** | **F-Droid (`fdroiddata` / `fdroidserver`)** ([gitlab.com/fdroid/fdroiddata](https://gitlab.com/fdroid/fdroiddata)) | `WATCH` (AGPL/GPL) | Reproducible builds, FOSS flavor hygiene (zero Play Services/proprietary blobs), Fastlane metadata compliance. | `Watch` `Security` |
| **INSP-139** | **Accrescent** ([github.com/accrescent/accrescent](https://github.com/accrescent/accrescent)) | `CODE-OK` (Apache-2.0) | Security-focused Android app store (verified reproducible builds, hardened signing, minimal permissions) — potential extra distribution channel! | `Watch` `Security` |
| **INSP-140** | **Signal Android** ([github.com/signalapp/Signal-Android](https://github.com/signalapp/Signal-Android)) | `IDEA-ONLY` (AGPL-3.0) | In-app automatic face-blur tool, secure encrypted media storage, zero-leak temp file handling. | `Security` `UX/UI` |
| **INSP-141** | **Android Security Bulletins (AOSP Media/Camera)** ([source.android.com/docs/security/bulletin](https://source.android.com/docs/security/bulletin)) | `WATCH` | Monthly CVEs in `MediaCodec`, `libstagefright`, `libjpeg-turbo`, `libpng`, `libtiff`, `ExifInterface`, and Camera HAL. | `Security` `Watch` |
| **INSP-142** | **AndroidX CameraX & Compose Releases** ([developer.android.com/jetpack/androidx/releases/camera](https://developer.android.com/jetpack/androidx/releases/camera)) | `WATCH` | Track `Camera2Interop V2`, physical camera binding, AE/AWB lock with continuous AF, Material 3 breaking changes. | `Watch` |
| **INSP-143** | **Android Developer Verification Policy (2027)** ([developer.android.com/developer-verification](https://developer.android.com/developer-verification/guides/open-source-app-registration)) | `WATCH` | Track sideloading / GitHub Release / F-Droid signing-key registration rules rolling out in 2027. | `Watch` `Security` |
| **INSP-144** | **Pixls.us / Discuss.pixls.us** ([discuss.pixls.us](https://discuss.pixls.us/)) | `WATCH` | Premier FOSS photography R&D community (RawLens, darktable, RawTherapee, color science, DNG compatibility threads). | `Watch` |

---

## Category 11: UX/UI Systems, Accessibility, Haptics & Micro-Interactions (`INSP-145` – `INSP-152`)

| ID | Reference | License Gate | What to Steal / Watch For | P&S Tag |
|----|-----------|--------------|---------------------------|---------|
| **INSP-145** | **Teenage Engineering (OP-1 / TP-7 / CM-15)** | `UX-ONLY` | Monochrome + safety-orange (`#FF5C00` — P&S's exact accent!) tactile instrumentation UI, crisp grid typography, playful-yet-precise parameter gauges. | `UX/UI` |
| **INSP-146** | **Nothing OS Camera & Glyph Interface** | `UX-ONLY` | Dot-matrix technical typography, **QR-shareable Camera Presets (LUT + settings)**, hardware-honest chrome, back-LED tally/fill ideas. | `UX/UI` `Gap` |
| **INSP-147** | **Braun / Dieter Rams Industrial Design** | `UX-ONLY` | Functional color semantics (white = read, orange = shutter/action, amber/green = lock/alert), zero decorative chrome, immediate affordance. | `UX/UI` |
| **INSP-148** | **Aviation EFIS / Garmin G1000 HUD** | `UX-ONLY` | Sunlight-readable pitch/roll horizon & exposure tapes, one-tap declutter mode, unambiguous caution/warning states. | `UX/UI` |
| **INSP-149** | **Android Compose Haptics (`VibrationEffect.Composition`)** | `CODE-OK` (Apache-2.0) | Mechanical click-wheel detents for ISO, shutter speed, focal-length steps, and horizon-level snap! | `UX/UI` `Code` |
| **INSP-150** | **Seeing AI / TalkBack Camera Guidance** | `UX-ONLY` | Audio/haptic framing guidance (face count, horizon level beep, focus-lock chime) for accessibility & eyes-free shooting. | `UX/UI` `Gap` |
| **INSP-151** | **Google Pixel Camera (Stock UX)** | `UX-ONLY` | **Dual Exposure Sliders** (separate Brightness + Shadows on tap), Guided Frame, Astro timelapse, quick-settings drawer ergonomics. | `UX/UI` |
| **INSP-152** | **Apple iOS Camera (Stock UX)** | `UX-ONLY` | **Photographic Styles 2D Tone × Color Pad** (live look tuning), QuickTake (hold shutter → slide to video lock), clean horizontal level tick. | `UX/UI` `Gap` |

---

## Security & Upstream Watchlist (Recurring Check Cadence)

The News Bot daily sweep (07:00) reads this table: weekly rows plus `INSP-141`/`INSP-142` every run, monthly rows on the 1st, quarterly rows on 1 Jan/Apr/Jul/Oct. Improvements become News Bot to-dos; new features are parked in `BUILD_PLAN.md` for human review. Current gaps: [`docs/GAP_LIST.md`](docs/GAP_LIST.md).

Use this shortlist alongside `docs/NEWS_INBOX.md` and `docs/SECURITY_TRIAGE.md` for ongoing security and feature tracking:

| Cadence | Targets | What to Check |
|---------|---------|---------------|
| **Weekly** | `INSP-001` (RawLens), `INSP-002` (Open Camera), `INSP-004` (GrapheneOS), `INSP-005` (Aperture), `INSP-080` (Immich) | New Camera2/RAW techniques, DNG writer updates, privacy/EXIF fixes, Immich sync API changes |
| **Monthly** | `INSP-141` (AOSP Security Bulletin), `INSP-142` (AndroidX CameraX/Compose), `INSP-065`/`INSP-068`/`INSP-069`/`INSP-075` (LibRaw/libjxl/libavif/exiv2), `INSP-126` (CameraX Quirks DB) | Image/codec/TIFF parser CVEs, Gradle/Kotlin/Pillow CVEs, new OEM Camera2 quirk workarounds |
| **Quarterly** | `INSP-017` (MotionCam), `INSP-019` (Blackmagic), `INSP-031` (Halide), `INSP-032` (Kino), `INSP-034` (Project Indigo), `INSP-138`/`INSP-143` (F-Droid / Android Verification) | Major UX shifts, new RAW/HDR/video standards, distribution & signing policy changes |
