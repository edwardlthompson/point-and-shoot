package dev.pointandshoot

import kotlin.math.log2

/**
 * Spot-meter math (NEW-09): EV100 from a measured luminance and a zone readout relative to
 * the exposure the camera is currently set to. Pure math; the on-screen readout is a
 * separate, still-open step.
 *
 * Reflected-light formula: EV = log2(L·S / K) with K = 12.5 (ISO meter constant), so at
 * ISO 100 (S = 100) EV100 = log2(8·L), with L in cd/m².
 *
 * Zone readout uses Ansel Adams' zone system: zone V is middle grey (18 % reflectance), and
 * each zone is one stop. A spot whose EV100 equals the exposure's EV100 lands on zone V.
 */
object SpotMeterMath {
    const val MIDDLE_GREY_ZONE = 5.0
    const val MIN_ZONE = 0.0
    const val MAX_ZONE = 10.0
    private const val METER_CONSTANT_K = 12.5
    private const val ISO_100 = 100.0

    /** EV100 for a reflected luminance [luminanceCdM2] (cd/m²). Must be positive. */
    fun ev100FromLuminance(luminanceCdM2: Double): Double {
        require(luminanceCdM2 > 0.0) { "luminance must be positive" }
        return log2(luminanceCdM2 * ISO_100 / METER_CONSTANT_K)
    }

    /**
     * EV100 for a given ISO. The meter reads EV at [iso]; this converts it to the ISO-100
     * equivalent so readings from different ISO settings compare directly.
     */
    fun ev100FromEv(evAtIso: Double, iso: Double): Double {
        require(iso > 0.0) { "iso must be positive" }
        return evAtIso - log2(iso / ISO_100)
    }

    /**
     * Zone for a spot reading of [spotEv100] when the camera exposure corresponds to
     * [exposureEv100]. Clamped to [MIN_ZONE, MAX_ZONE].
     */
    fun zoneFromSpot(spotEv100: Double, exposureEv100: Double): Double {
        val zone = MIDDLE_GREY_ZONE + (spotEv100 - exposureEv100)
        return zone.coerceIn(MIN_ZONE, MAX_ZONE)
    }

    private val ROMAN = arrayOf("0", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X")

    /** Zone rounded to the nearest half zone, rendered as "Zone V", "Zone VI½" style text. */
    fun zoneLabel(zone: Double): String {
        val halves = Math.round(zone.coerceIn(MIN_ZONE, MAX_ZONE) * 2.0).toInt()
        val whole = halves / 2
        val half = halves % 2 == 1
        val roman = ROMAN[whole]
        return if (half) "Zone $roman½" else "Zone $roman"
    }

    /** One-line readout: "EV100 12.3 · Zone V". */
    fun readoutLabel(spotEv100: Double, exposureEv100: Double): String {
        val zone = zoneFromSpot(spotEv100, exposureEv100)
        return "EV100 ${"%.1f".format(spotEv100)} · ${zoneLabel(zone)}"
    }
}
