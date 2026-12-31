package dev.pointandshoot

import kotlin.math.pow

/**
 * Smooth zoom math (NEW-08): ease-out ramp between two zoom factors and volume-rocker steps.
 * Pure math; wiring to pinch and volume keys is a separate, still-open step.
 */
object ZoomRamp {
    const val DEFAULT_DURATION_MS = 400L
    /** Each volume-rocker press changes zoom by this fraction of the current zoom. */
    const val VOLUME_STEP_FRACTION = 0.1
    private const val EASE_OUT_EXPONENT = 3.0

    /** Ease-out cubic, t clamped to 0..1. */
    fun easeOutCubic(t: Double): Double {
        val c = t.coerceIn(0.0, 1.0)
        return 1.0 - (1.0 - c).pow(EASE_OUT_EXPONENT)
    }

    /** Zoom value [elapsedMs] into a ramp from [from] to [to] lasting [durationMs]. */
    fun valueAt(from: Double, to: Double, elapsedMs: Long, durationMs: Long = DEFAULT_DURATION_MS): Double {
        require(durationMs > 0) { "duration must be positive" }
        val t = elapsedMs.toDouble() / durationMs
        return from + (to - from) * easeOutCubic(t)
    }

    /** Next zoom after one volume press; [direction] > 0 zooms in, < 0 zooms out. */
    fun volumeStep(current: Double, direction: Int, minZoom: Double, maxZoom: Double): Double {
        require(minZoom <= maxZoom) { "min must not exceed max" }
        val factor = if (direction > 0) 1.0 + VOLUME_STEP_FRACTION else if (direction < 0) 1.0 / (1.0 + VOLUME_STEP_FRACTION) else 1.0
        return (current * factor).coerceIn(minZoom, maxZoom)
    }

    /** Target zoom for a pinch [scaleFactor] applied to [current], clamped to limits. */
    fun pinchTarget(current: Double, scaleFactor: Double, minZoom: Double, maxZoom: Double): Double {
        require(scaleFactor > 0) { "scale must be positive" }
        return (current * scaleFactor).coerceIn(minZoom, maxZoom)
    }
}
