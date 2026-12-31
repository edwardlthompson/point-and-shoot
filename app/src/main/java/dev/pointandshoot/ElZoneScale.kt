package dev.pointandshoot

import kotlin.math.ln
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Stop-based exposure zones for false color (IMP-08).
 *
 * Input is **linear** normalized luminance (0..1 scene-referred). Middle grey is 18 % linear.
 * Zones are whole stops from middle grey, clamped to [MIN_STOPS]..[MAX_STOPS] (13 bins).
 * [linearFromEncodedY] is an approximation (gamma 2.2) for the 8-bit preview Y plane, which is
 * display-referred, so zone labels are a finder aid, not a metering reading.
 */
object ElZoneScale {
    const val MIDDLE_GREY_LINEAR = 0.18f
    const val MIN_STOPS = -6
    const val MAX_STOPS = 6
    const val ZONE_COUNT = MAX_STOPS - MIN_STOPS + 1

    /** Alpha used for the tint drawn over the preview (same weight as the existing false-color bands). */
    private const val TINT_ALPHA = 0x99
    private const val ALPHA_SHIFT = 24
    private const val CHANNEL_MAX = 255
    /** Display-referred Y is approximately gamma 2.2 encoded. */
    private const val DISPLAY_GAMMA = 2.2

    /** RGB per zone, index = zone - [MIN_STOPS]. -6 indigo … 0 middle-grey green … +6 red. Literal palette table. */
    @Suppress("MagicNumber")
    private val ZONE_RGB = intArrayOf(
        0x4B0082, // -6 indigo
        0x3F51B5, // -5 blue
        0x2196F3, // -4 light blue
        0x26C6DA, // -3 cyan
        0x26A69A, // -2 teal
        0x80CBC4, // -1 mint
        0x43A047, //  0 middle grey (18 %)
        0xC0CA33, // +1 yellow-green
        0xFDD835, // +2 yellow
        0xFFB300, // +3 amber
        0xFB8C00, // +4 orange
        0xF4511E, // +5 red-orange
        0xE53935, // +6 red
    )

    /** Exposure offset in stops from middle grey; non-positive input maps to [MIN_STOPS]. */
    fun stopsFromMiddleGrey(linearLuma: Float): Float {
        if (linearLuma <= 0f || linearLuma.isNaN()) return MIN_STOPS.toFloat()
        return (ln(linearLuma / MIDDLE_GREY_LINEAR.toDouble()) / LN2).toFloat()
    }

    /** Integer zone in [MIN_STOPS]..[MAX_STOPS] for a linear luminance sample. */
    fun zoneForLuma(linearLuma: Float): Int {
        val stops = stopsFromMiddleGrey(linearLuma)
        return stops.roundToInt().coerceIn(MIN_STOPS, MAX_STOPS)
    }

    /** Approximate linear luminance (0..1) for an 8-bit display-referred Y sample (gamma 2.2). */
    fun linearFromEncodedY(y: Int): Float {
        val v = y.coerceIn(0, CHANNEL_MAX) / CHANNEL_MAX.toDouble()
        return v.pow(DISPLAY_GAMMA).toFloat()
    }

    /** ARGB tint for a zone in [MIN_STOPS]..[MAX_STOPS]; out-of-range zones are clamped. */
    fun argbForZone(zone: Int): Int {
        val rgb = ZONE_RGB[zone.coerceIn(MIN_STOPS, MAX_STOPS) - MIN_STOPS]
        return (TINT_ALPHA shl ALPHA_SHIFT) or rgb
    }

    /** ARGB tint for an 8-bit Y sample, via the stop math above. */
    fun argbForEncodedY(y: Int): Int = argbForZone(zoneForLuma(linearFromEncodedY(y)))

    private val LN2 = ln(2.0)
}
