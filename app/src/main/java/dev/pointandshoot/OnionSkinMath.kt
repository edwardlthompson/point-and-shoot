package dev.pointandshoot

/**
 * Onion-skin reference overlay math (NEW-05): opacity steps and per-channel blend between
 * the live frame and a reference frame. Pure math; drawing the overlay is still open.
 */
object OnionSkinMath {
    const val MIN_OPACITY_PCT = 0
    const val MAX_OPACITY_PCT = 100
    const val DEFAULT_OPACITY_PCT = 35
    private const val PCT_SCALE = 100f
    private const val CHANNEL_MAX = 255

    fun clampOpacity(pct: Int): Int = pct.coerceIn(MIN_OPACITY_PCT, MAX_OPACITY_PCT)

    fun stepOpacity(current: Int, delta: Int): Int = clampOpacity(current + delta)

    fun alpha(opacityPct: Int): Float = clampOpacity(opacityPct) / PCT_SCALE

    /** Blend one 8-bit channel: live over reference at [alpha] (0 = live only, 1 = reference only). */
    fun blendChannel(live: Int, reference: Int, alpha: Float): Int {
        val a = alpha.coerceIn(0f, 1f)
        val v = live * (1f - a) + reference * a
        return Math.round(v).coerceIn(0, CHANNEL_MAX)
    }
}
