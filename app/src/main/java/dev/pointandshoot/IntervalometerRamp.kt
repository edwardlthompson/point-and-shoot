package dev.pointandshoot

import kotlin.math.roundToLong

/**
 * Linear ISO / shutter / white-balance ramps across intervalometer ticks, plus
 * a deflicker helper that nudges shutter so each frame's mean luma tracks a
 * target. Pure math only; the capture loop wires these in.
 */
object IntervalometerRamp {

    /** Largest exposure change deflicker may apply in one tick (±25%, about 0.32 stop). */
    const val DEFLICKER_MAX_CHANGE: Double = 0.25

    /** Mid-grey target used when no reference frame is available (sRGB ~ 18% grey). */
    const val DEFLICKER_MID_GREY_LUMA: Double = 0.18

    fun step(start: Int, end: Int, index: Int, total: Int): Int {
        if (total <= 1) return start
        val t = index.coerceIn(0, total - 1).toFloat() / (total - 1).toFloat()
        return (start + (end - start) * t).toInt()
    }

    fun shutterNs(startNs: Long, endNs: Long, index: Int, total: Int): Long {
        if (total <= 1L) return startNs
        val t = index.coerceIn(0, total - 1).toDouble() / (total - 1).toDouble()
        return (startNs + (endNs - startNs) * t).toLong()
    }

    /** White-balance colour temperature ramp in Kelvin across ticks (linear). */
    fun kelvinStep(startKelvin: Int, endKelvin: Int, index: Int, total: Int): Int =
        step(startKelvin, endKelvin, index, total)

    /**
     * Exposure multiplier that moves [measuredMeanLuma] toward [targetMeanLuma],
     * clamped to `1 ± maxChange`. Returns 1.0 (no change) when either luma is
     * non-positive or non-finite, so a black or failed frame never drives exposure.
     */
    fun deflickerScale(
        measuredMeanLuma: Double,
        targetMeanLuma: Double,
        maxChange: Double = DEFLICKER_MAX_CHANGE,
    ): Double {
        require(maxChange >= 0.0) { "maxChange must be >= 0 (was $maxChange)" }
        if (!measuredMeanLuma.isFinite() || measuredMeanLuma <= 0.0) return 1.0
        if (!targetMeanLuma.isFinite() || targetMeanLuma <= 0.0) return 1.0
        return (targetMeanLuma / measuredMeanLuma).coerceIn(1.0 - maxChange, 1.0 + maxChange)
    }

    /** Applies a deflicker [scale] to a base shutter time, clamped to the sensor's allowed range. */
    fun deflickerShutterNs(baseNs: Long, scale: Double, minNs: Long, maxNs: Long): Long {
        require(minNs <= maxNs) { "minNs ($minNs) must be <= maxNs ($maxNs)" }
        return (baseNs.toDouble() * scale).roundToLong().coerceIn(minNs, maxNs)
    }
}
