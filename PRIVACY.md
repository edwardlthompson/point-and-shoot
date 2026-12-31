# Privacy policy — Point & Shoot

**Application ID:** `dev.pointandshoot`  
**Last updated:** 2026-06-12  
**Contact:** open a GitHub issue at [edwardlthompson/point-and-shoot](https://github.com/edwardlthompson/point-and-shoot/issues) (see [`SECURITY.md`](SECURITY.md) for vulnerability reporting).

Point & Shoot is a **FOSS pro camera** app. We do **not** sell personal data. This document describes what the app can access, what leaves your device, and what stays local.

## Summary

| Topic | Behavior |
|-------|----------|
| Analytics / ads | **None.** No Firebase, no Play Services analytics, no ad SDKs. |
| Crash reporting | **None** built into the app. OS-level crash dialogs are controlled by your device vendor. |
| Account sign-in | **None** required to use the camera. |
| Cloud photo backup | **Opt-in only** (Settings → cloud backup folder via Storage Access Framework). |
| EXIF privacy strip | **Opt-in** (Settings → strip identifying EXIF from new still JPEG exports). |
| Public leaderboard | **Opt-in only** (Settings → connectivity). Submits capability summaries you explicitly approve. |
| LAN / WebDAV | **Opt-in only** when you configure endpoints in Settings. |
| Face / eye HUD | **On-device only.** foss (F-Droid): Camera2 `STATISTICS_FACES` + `android.media.FaceDetector`. play (GitHub/Obtainium): same Camera2 path plus ML Kit YUV fallback. Frames are not uploaded. |

## Data processed on your device

### Camera, microphone, and storage

The app captures photos and videos you trigger. Still RAW (DNG), JPEG, and in-app video files are written to **local storage** (typically `DCIM/PointAndShoot/` or paths you choose). Files previously saved under `DCIM/Point & Shoot/` remain on device and still appear in the in-app gallery. Audio is recorded only when you start video recording with audio enabled.

Optional **Strip EXIF privacy tags** (Settings) removes GPS, device make/model, software, and capture timestamps from **JPEG** still exports on the encode lane (`PNS.Reader`). DNG post-save metadata enrichment is skipped when strip is enabled; DNG files are never rewritten with `ExifInterface.saveAttributes()` (loadability lock).

### On-device face detection

Face / eye HUD is processed **on-device**. We do not operate a backend that receives preview frames.

- **foss (F-Droid):** Camera2 `STATISTICS_FACE_DETECT_MODE` / `STATISTICS_FACES` (primary) and AOSP `android.media.FaceDetector` on the YUV analysis stream when the HAL reports no faces. Smile-triggered still uses a mouth-band luma heuristic, not ML Kit classification.
- **play (GitHub / Obtainium):** the same Camera2 primary path, with **`com.google.mlkit:face-detection`** as the YUV fallback (and ML Kit smile classification). That library pulls Play Services / Firebase encoder transitives into the play APK only. The foss APK does not include them.

### Diagnostics and engineering probes

Engineering screens (probe hub, latency probes, fleet matrix export) can write **local files** under app-private storage or paths you pull via `adb` during development. These are not transmitted automatically.

### Android Auto Backup

When **Auto Backup** is enabled on your device, Android may back up **allow-listed SharedPreferences** only (HUD layout, welcome flow state, connectivity toggles, etc.). See [`app/src/main/res/xml/pns_backup_rules.xml`](app/src/main/res/xml/pns_backup_rules.xml). **DCIM captures, DNG files, and imported LUTs are not included** in that allow-list.

## Data that may leave your device (your choice)

### Public parity leaderboard (opt-in)

If you enable **Contribute to public leaderboard** in Settings, the app may POST a **device capability summary** (model, Camera2 feature flags, parity sweep results — not your photos) to the ingest URL configured by the project (see [`docs/leaderboard/README.md`](docs/leaderboard/README.md)). You can leave this disabled.

### LAN HTTP transfer, WebDAV, and connectivity probes

Optional features (Sprint IP.2) send data **only to endpoints you configure** (LAN tether, WebDAV upload, webhook URLs used in engineering probes). The app does not embed hard-coded third-party upload targets for your media.

### External links

About / Settings may open **GitHub**, **Venmo** (optional donation), or release notes in your **system browser**. Those sites have their own policies.

## Permissions

| Permission | Why |
|------------|-----|
| `CAMERA` | Preview and capture. |
| `RECORD_AUDIO` | Video recording with sound. |
| `READ/WRITE_EXTERNAL_STORAGE` (API ≤32 / ≤28) | Legacy MediaStore paths on older Android versions. |
| `ACCESS_FINE/COARSE_LOCATION` | Optional EXIF location tagging when you enable it in Settings. |
| `VIBRATE` | Short haptic tick after still capture (not on video start/stop). |
| `ACCESS_NOTIFICATION_POLICY` | Optional Do Not Disturb while recording when you grant policy access. |
| `INTERNET` / `ACCESS_NETWORK_STATE` | Opt-in leaderboard, LAN transfer, WebDAV, and probe HTTP clients. |
| `NEARBY_WIFI_DEVICES` | LAN tether / companion discovery when you use those features. |
| `BLUETOOTH_CONNECT` / `BLUETOOTH_ADVERTISE` | Optional **Wear OS remote**: the phone runs a Bluetooth LE server that your paired watch connects to. It starts only after you turn on the Wear remote in settings. Bluetooth is not used for location. |
| `BLUETOOTH_SCAN` / `BLUETOOTH` / `BLUETOOTH_ADMIN` | Declared for older Android versions and the Bluetooth stack. The app does **not** scan for nearby devices. |
| `REQUEST_INSTALL_PACKAGES` | Only for the in-app **update** install. Android asks you to allow installs from this app; the update APK is downloaded and checked against its published SHA-256; Android's package installer then asks you to confirm. Nothing installs silently. |

Runtime permission prompts follow the welcome flow ([`WelcomeFlowConfig`](app/src/main/java/dev/pointandshoot/WelcomeFlowConfig.kt)).

## Children's privacy

The app is a general-purpose camera tool not directed at children under 13. We do not knowingly collect personal information from children.

## Changes

Material changes to this policy will be noted in [`CHANGELOG.md`](CHANGELOG.md) and reflected in the GitHub-hosted copy of this file.

## F-Droid / offline reviewers

You can exercise core capture flows **without network permission grants** by declining optional connectivity features and not enabling leaderboard contribution. Engineering probe routes are not required for normal camera use.

See also [`NOTICE`](NOTICE) (third-party licenses) and [`LICENSE`](LICENSE) (Apache-2.0).
