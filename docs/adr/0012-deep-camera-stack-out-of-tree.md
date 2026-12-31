# ADR-0012 — Deep camera stack is out of tree

- **Status:** Accepted
- **Date:** 2026-12-31
- **Relates to:** [PNS_FOSS_IMPLEMENTATION_PLAN.md](../PNS_FOSS_IMPLEMENTATION_PLAN.md) (`[POLICY][M0]`)

## Context

Point & Shoot is an Apache-2.0, F-Droid-eligible Camera2 application. Some devices expose additional full-resolution sensor or high-frame-rate modes only through proprietary OEM Camera3/HAL stacks, vendor blobs, or device-specific adapters.

Bundling OEM proprietary pipelines, Spectra/APS hooks, factory-image reverse engineering, or Camera3 backends inside the Point & Shoot APK would violate FOSS distribution rules, inflate maintenance blast radius, and couple the Camera2 capture engine to non-portable vendor internals.

## Decision

1. **No Camera3 or OEM proprietary backends in this repository.** All in-tree capture remains pure Camera2 (plus standard AndroidX CameraX extensions where supported).
2. **Discovery-only boundary in P&S:** Point & Shoot may include a data-only registry (`DeepAdapterRegistry`), package/service discovery (`DeepAdapterDiscovery`), and a non-blocking `CaptureBackend` / `DeepBackendBridge` boundary that checks whether an optional external **Deep Adapter** companion package is installed and compatible.
3. **Never block Camera2:** If no Deep Adapter is installed or supported, Point & Shoot runs its full Camera2 pipeline without degradation.

## Consequences

- F-Droid and Apache-2.0 compliance remain intact with zero proprietary blobs or compile-time dependencies on Camera3 artifacts.
- Supported devices can surface an optional, non-blocking **"Install Deep Adapter for this phone"** CTA in Settings / About.
- Full-sensor / non-Camera2 HFR implementations live strictly out of tree.

## References

- [`docs/PNS_FOSS_IMPLEMENTATION_PLAN.md`](../PNS_FOSS_IMPLEMENTATION_PLAN.md)
- [`BUILD_PLAN.md`](../../BUILD_PLAN.md) (`[POLICY][M0]`, `[AGENT][M1]`, `[AGENT][M2]`)
- [`KNOWLEDGE_BASE.md`](../../KNOWLEDGE_BASE.md)
