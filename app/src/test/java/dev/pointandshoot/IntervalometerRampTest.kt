package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class IntervalometerRampTest {

    @Test
    fun `kelvin ramp interpolates linearly and clamps the index`() {
        assertEquals(3200, IntervalometerRamp.kelvinStep(3200, 5600, 0, 5))
        assertEquals(4400, IntervalometerRamp.kelvinStep(3200, 5600, 2, 5))
        assertEquals(5600, IntervalometerRamp.kelvinStep(3200, 5600, 4, 5))
        assertEquals(5600, IntervalometerRamp.kelvinStep(3200, 5600, 99, 5))
        assertEquals(3200, IntervalometerRamp.kelvinStep(3200, 5600, -3, 5))
    }

    @Test
    fun `kelvin ramp returns start for a single tick`() {
        assertEquals(3200, IntervalometerRamp.kelvinStep(3200, 5600, 0, 1))
    }

    @Test
    fun `kelvin ramp can run downward`() {
        assertEquals(6500, IntervalometerRamp.kelvinStep(6500, 2700, 0, 3))
        assertEquals(2700, IntervalometerRamp.kelvinStep(6500, 2700, 2, 3))
    }

    @Test
    fun `deflicker returns 1 when measured matches target`() {
        assertEquals(1.0, IntervalometerRamp.deflickerScale(0.18, 0.18), 1e-9)
    }

    @Test
    fun `deflicker brightens a dark frame and darkens a bright one`() {
        // Dark frame: half the target luma -> want 2x exposure, clamped to +25%.
        assertEquals(1.25, IntervalometerRamp.deflickerScale(0.09, 0.18), 1e-9)
        // Bright frame: 1.2x target luma -> want 1/1.2, inside the clamp.
        assertEquals(1.0 / 1.2, IntervalometerRamp.deflickerScale(0.216, 0.18), 1e-9)
        // Very bright frame -> clamped to -25%.
        assertEquals(0.75, IntervalometerRamp.deflickerScale(0.9, 0.18), 1e-9)
    }

    @Test
    fun `deflicker ignores black, NaN and non-positive luma`() {
        assertEquals(1.0, IntervalometerRamp.deflickerScale(0.0, 0.18), 1e-9)
        assertEquals(1.0, IntervalometerRamp.deflickerScale(-0.1, 0.18), 1e-9)
        assertEquals(1.0, IntervalometerRamp.deflickerScale(Double.NaN, 0.18), 1e-9)
        assertEquals(1.0, IntervalometerRamp.deflickerScale(0.18, 0.0), 1e-9)
        assertEquals(1.0, IntervalometerRamp.deflickerScale(0.18, Double.POSITIVE_INFINITY), 1e-9)
    }

    @Test
    fun `deflicker honours a custom max change`() {
        assertEquals(1.1, IntervalometerRamp.deflickerScale(0.09, 0.18, maxChange = 0.1), 1e-9)
        assertEquals(1.0, IntervalometerRamp.deflickerScale(0.09, 0.18, maxChange = 0.0), 1e-9)
    }

    @Test
    fun `deflicker rejects a negative max change`() {
        assertThrows(IllegalArgumentException::class.java) {
            IntervalometerRamp.deflickerScale(0.1, 0.18, maxChange = -0.1)
        }
    }

    @Test
    fun `deflicker shutter is scaled and clamped to sensor range`() {
        assertEquals(1_250_000L, IntervalometerRamp.deflickerShutterNs(1_000_000L, 1.25, 100_000L, 2_000_000L))
        assertEquals(100_000L, IntervalometerRamp.deflickerShutterNs(1_000_000L, 0.01, 100_000L, 2_000_000L))
        assertEquals(2_000_000L, IntervalometerRamp.deflickerShutterNs(1_000_000L, 9.0, 100_000L, 2_000_000L))
    }

    @Test
    fun `deflicker shutter rejects an inverted range`() {
        assertThrows(IllegalArgumentException::class.java) {
            IntervalometerRamp.deflickerShutterNs(1_000_000L, 1.0, 2_000_000L, 100_000L)
        }
    }
}
