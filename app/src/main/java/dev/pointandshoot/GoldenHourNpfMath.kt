package dev.pointandshoot

import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI

/**
 * Sun position, golden-hour phase and NPF star-trail exposure limit (NEW-27). Pure math.
 *
 * - Solar altitude uses the standard declination / hour-angle approximation (adequate for
 *   planning, a few tenths of a degree).
 * - Golden hour is the sun between −4° and +6° altitude (photographers' convention).
 * - NPF rule: longest untrailed exposure t = (35·N + 30·p) / f seconds, with N the f-number,
 *   p the pixel pitch in µm and f the focal length in mm.
 */
object GoldenHourNpfMath {
    private const val GOLDEN_MIN_DEG = -4.0
    private const val GOLDEN_MAX_DEG = 6.0
    private const val DAYS_PER_YEAR = 365.0
    private const val HALF_DAY_H = 12.0
    private const val HOURS_PER_DAY = 24.0
    private const val DEG_PER_HOUR = 15.0
    private const val BLUE_HOUR_MIN_DEG = -6.0
    // Fourier series for solar declination (Spencer 1971), radians in, degrees out.
    private const val DECL_C0 = 0.006918
    private const val DECL_C1 = -0.399912
    private const val DECL_C2 = -0.006758
    private const val DECL_C3 = -0.002697
    private const val DECL_S1 = 0.070257
    private const val DECL_S2 = 0.000907
    private const val DECL_S3 = 0.00148
    private val DECL_COS = listOf(DECL_C1, DECL_C2, DECL_C3)
    private val DECL_SIN = listOf(DECL_S1, DECL_S2, DECL_S3)
    private const val MAX_LAT_DEG = 90.0
    private const val MAX_LON_DEG = 180.0
    private const val MAX_DAY_OF_YEAR = 366
    private const val NPF_APERTURE_WEIGHT = 35.0
    private const val NPF_PIXEL_WEIGHT = 30.0

    enum class SunPhase { NIGHT, BLUE_HOUR, GOLDEN_HOUR, DAY }

    /**
     * Sun altitude in degrees above the horizon.
     * @param latDeg latitude, north positive
     * @param lonDeg longitude, east positive
     * @param dayOfYear 1..366
     * @param utcHour decimal hour in UTC, 0..24
     */
    fun solarAltitudeDeg(latDeg: Double, lonDeg: Double, dayOfYear: Int, utcHour: Double): Double {
        require(latDeg in -MAX_LAT_DEG..MAX_LAT_DEG) { "latitude out of range" }
        require(lonDeg in -MAX_LON_DEG..MAX_LON_DEG) { "longitude out of range" }
        require(dayOfYear in 1..MAX_DAY_OF_YEAR) { "dayOfYear out of range" }
        val gamma = 2.0 * PI / DAYS_PER_YEAR * (dayOfYear - 1 + (utcHour - HALF_DAY_H) / HOURS_PER_DAY)
        var decl = DECL_C0
        for (k in DECL_COS.indices) {
            val harmonic = gamma * (k + 1)
            decl += DECL_COS[k] * cos(harmonic) + DECL_SIN[k] * sin(harmonic)
        }
        val solarHourAngle = (utcHour - HALF_DAY_H) * DEG_PER_HOUR + lonDeg
        val h = Math.toRadians(solarHourAngle)
        val phi = Math.toRadians(latDeg)
        val sinAlt = sin(phi) * sin(decl) + cos(phi) * cos(decl) * cos(h)
        return Math.toDegrees(asin(sinAlt.coerceIn(-1.0, 1.0)))
    }

    /** Phase from sun altitude: golden −4..6°, blue hour −6..−4° (civil twilight band). */
    fun phase(sunAltitudeDeg: Double): SunPhase = when {
        sunAltitudeDeg in GOLDEN_MIN_DEG..GOLDEN_MAX_DEG -> SunPhase.GOLDEN_HOUR
        sunAltitudeDeg > GOLDEN_MAX_DEG -> SunPhase.DAY
        sunAltitudeDeg >= BLUE_HOUR_MIN_DEG -> SunPhase.BLUE_HOUR
        else -> SunPhase.NIGHT
    }

    /**
     * NPF rule maximum untrailed exposure in seconds.
     * @param fNumber aperture, e.g. 1.8
     * @param pixelPitchUm sensor pixel pitch in micrometres (physical pixel, not binned)
     * @param focalMm 35 mm-equivalent or real focal length in mm (use the same basis as pitch)
     */
    fun npfMaxExposureSec(fNumber: Double, pixelPitchUm: Double, focalMm: Double): Double {
        require(fNumber > 0 && pixelPitchUm > 0 && focalMm > 0) { "inputs must be positive" }
        return (NPF_APERTURE_WEIGHT * fNumber + NPF_PIXEL_WEIGHT * pixelPitchUm) / focalMm
    }

    /** Light-trail-friendly exposure hint: the NPF limit, rounded down to a whole second. */
    fun npfHintLabel(fNumber: Double, pixelPitchUm: Double, focalMm: Double): String {
        val s = npfMaxExposureSec(fNumber, pixelPitchUm, focalMm)
        return "NPF max ${"%.0f".format(kotlin.math.floor(s).coerceAtLeast(1.0))} s"
    }
}
