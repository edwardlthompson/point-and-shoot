package dev.pointandshoot

import kotlin.math.abs
import kotlin.math.roundToInt

private const val MICROAMP_PER_AMP = 1_000_000.0
private const val MILLIVOLT_PER_VOLT = 1_000.0
private const val WATT_DECIMAL_SCALE = 10.0

/**
 * IMP-38 — live battery draw in watts for the power HUD. Pure math, no Android
 * types, so it is unit-testable on the JVM.
 *
 * `BatteryManager.BATTERY_PROPERTY_CURRENT_NOW` is reported in microamps and
 * its sign is not consistent across OEMs (some report discharge as negative,
 * some as positive), so the draw is taken as the magnitude. Voltage is the
 * sticky `ACTION_BATTERY_CHANGED` `EXTRA_VOLTAGE` in millivolts.
 */
object PreviewBatteryWatts {

    /** Upper sanity bound: no phone pulls this much from its cell; larger values are sensor noise. */
    const val MAX_PLAUSIBLE_WATTS: Float = 60f

    /**
     * @return draw in watts, or null when either input is missing or implausible
     *   (current of 0, voltage ≤ 0, or a result above [MAX_PLAUSIBLE_WATTS]).
     */
    fun watts(currentNowMicroAmp: Int?, voltageMilliVolt: Int?): Float? {
        if (currentNowMicroAmp == null || voltageMilliVolt == null) return null
        if (currentNowMicroAmp == 0 || voltageMilliVolt <= 0) return null
        // (µA / 1e6) A × (mV / 1e3) V = W
        val watts = abs(currentNowMicroAmp.toDouble()) / MICROAMP_PER_AMP *
            voltageMilliVolt.toDouble() / MILLIVOLT_PER_VOLT
        val rounded = (watts * WATT_DECIMAL_SCALE).roundToInt() / WATT_DECIMAL_SCALE
        return if (rounded > MAX_PLAUSIBLE_WATTS) null else rounded.toFloat()
    }

    /** `"3.2 W"` with one decimal, or `"—"` when unknown. */
    fun format(watts: Float?): String = watts?.let { String.format(java.util.Locale.US, "%.1f W", it) } ?: "—"
}
