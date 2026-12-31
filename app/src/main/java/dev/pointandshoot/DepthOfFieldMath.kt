package dev.pointandshoot

/**
 * Thin-lens depth-of-field and hyperfocal math (IMP-10 hint).
 *
 * All lengths in **millimetres**. [circleOfConfusionMm] is the acceptable blur disc on the
 * sensor (≈0.03 mm full frame; smaller for phone sensors). Pure math: the on-screen hint is
 * a separate, still-open step.
 */
object DepthOfFieldMath {
    private const val MM_PER_M = 1000.0
    private const val DECIMALS_2_BELOW_M = 10.0
    const val DEFAULT_COC_MM = 0.03

    data class Limits(
        /** Near limit of acceptable sharpness, mm. */
        val nearMm: Double,
        /** Far limit, mm; `Double.POSITIVE_INFINITY` when focus is at/after hyperfocal. */
        val farMm: Double,
        /** Hyperfocal distance, mm. */
        val hyperfocalMm: Double,
    )

    /** Hyperfocal distance H = f²/(N·c) + f. */
    fun hyperfocalMm(focalMm: Double, fNumber: Double, circleOfConfusionMm: Double = DEFAULT_COC_MM): Double {
        require(focalMm > 0 && fNumber > 0 && circleOfConfusionMm > 0) { "inputs must be positive" }
        return focalMm * focalMm / (fNumber * circleOfConfusionMm) + focalMm
    }

    /**
     * Near/far sharp limits for focus at [focusMm]. Focus closer than [focalMm] is clamped to
     * [focalMm] (the lens cannot focus nearer than its focal length in this model).
     */
    fun limits(
        focusMm: Double,
        focalMm: Double,
        fNumber: Double,
        circleOfConfusionMm: Double = DEFAULT_COC_MM,
    ): Limits {
        val h = hyperfocalMm(focalMm, fNumber, circleOfConfusionMm)
        val s = focusMm.coerceAtLeast(focalMm)
        val near = s * (h - focalMm) / (h + s - 2 * focalMm)
        val far =
            if (s >= h) {
                Double.POSITIVE_INFINITY
            } else {
                s * (h - focalMm) / (h - s)
            }
        return Limits(nearMm = near, farMm = far, hyperfocalMm = h)
    }

    /**
     * One-line on-screen hint (IMP-10), ASCII only: `DoF 1.20-3.40 m · H 12.3 m`. Infinity
     * renders as `inf`. Metres to two decimals under 10 m, one decimal above.
     */
    fun hintLabel(focusMm: Double, focalMm: Double, fNumber: Double): String {
        val l = limits(focusMm, focalMm, fNumber)
        return "DoF ${formatMetres(l.nearMm)}-${formatMetres(l.farMm)} m, H ${formatMetres(l.hyperfocalMm)} m"
    }

    private fun formatMetres(mm: Double): String {
        if (mm.isInfinite()) return "inf"
        val m = mm / MM_PER_M
        return if (m < DECIMALS_2_BELOW_M) String.format(java.util.Locale.US, "%.2f", m)
        else String.format(java.util.Locale.US, "%.1f", m)
    }
}
