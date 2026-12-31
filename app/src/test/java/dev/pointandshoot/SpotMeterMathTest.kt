package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Test

/** NEW-09: spot-meter EV100 and zone readout (pure math). */
class SpotMeterMathTest {

    @Test
    fun `ev100 at ISO 100 is log2 of 8 times luminance`() {
        // L = 8 cd/m² → EV100 = log2(64) = 6 (ISO 100, K = 12.5).
        assertEquals(6.0, SpotMeterMath.ev100FromLuminance(8.0), 1e-9)
    }

    @Test
    fun `doubling luminance adds one stop`() {
        val a = SpotMeterMath.ev100FromLuminance(10.0)
        val b = SpotMeterMath.ev100FromLuminance(20.0)
        assertEquals(1.0, b - a, 1e-9)
    }

    @Test
    fun `ev at ISO 800 converts to ISO 100 equivalent by subtracting three stops`() {
        assertEquals(9.0, SpotMeterMath.ev100FromEv(evAtIso = 12.0, iso = 800.0), 1e-9)
    }

    @Test
    fun `spot equal to exposure lands on zone V`() {
        assertEquals(5.0, SpotMeterMath.zoneFromSpot(spotEv100 = 10.0, exposureEv100 = 10.0), 1e-9)
    }

    @Test
    fun `each stop brighter is one zone higher and clamps at zone X`() {
        assertEquals(7.0, SpotMeterMath.zoneFromSpot(12.0, 10.0), 1e-9)
        assertEquals(10.0, SpotMeterMath.zoneFromSpot(40.0, 10.0), 1e-9)
        assertEquals(0.0, SpotMeterMath.zoneFromSpot(-40.0, 10.0), 1e-9)
    }

    @Test
    fun `zone label rounds to the nearest half zone`() {
        assertEquals("Zone V", SpotMeterMath.zoneLabel(5.0))
        assertEquals("Zone V½", SpotMeterMath.zoneLabel(5.6))
        assertEquals("Zone VI½", SpotMeterMath.zoneLabel(6.6))
        assertEquals("Zone VII", SpotMeterMath.zoneLabel(7.0))
    }

    @Test
    fun `readout label combines EV and zone`() {
        assertEquals("EV100 10.0 · Zone V", SpotMeterMath.readoutLabel(10.0, 10.0))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `non-positive luminance is rejected`() {
        SpotMeterMath.ev100FromLuminance(0.0)
    }
}
