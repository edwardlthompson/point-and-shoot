package dev.pointandshoot

import kotlin.math.roundToInt

/**
 * User exposure-compensation dial math (NEW-01): index ↔ EV stops with clamping and a label.
 * Pure math; binding it to CONTROL_AE_EXPOSURE_COMPENSATION is a separate, still-open step.
 */
object EvDialMath {
    /** Clamp an EV index to the device range [minIndex, maxIndex]. */
    fun clampIndex(index: Int, minIndex: Int, maxIndex: Int): Int {
        require(minIndex <= maxIndex) { "min must not exceed max" }
        return index.coerceIn(minIndex, maxIndex)
    }

    /** Stops represented by [index] for a device step of [stepStops] (e.g. 1/3 EV). */
    fun stopsForIndex(index: Int, stepStops: Double): Double {
        require(stepStops > 0) { "step must be positive" }
        return index * stepStops
    }

    /** Nearest index for [stops] at [stepStops], clamped to the device range. */
    fun indexForStops(stops: Double, stepStops: Double, minIndex: Int, maxIndex: Int): Int {
        require(stepStops > 0) { "step must be positive" }
        return clampIndex((stops / stepStops).roundToInt(), minIndex, maxIndex)
    }

    /** Readout such as "+0.7 EV", "0 EV" or "−1.0 EV". */
    fun label(stops: Double): String = when {
        kotlin.math.abs(stops) < ZERO_EPS -> "0 EV"
        else -> (if (stops > 0) "+" else "−") + "%.1f".format(java.util.Locale.ROOT, kotlin.math.abs(stops)) + " EV"
    }

    private const val ZERO_EPS = 1e-9
}
