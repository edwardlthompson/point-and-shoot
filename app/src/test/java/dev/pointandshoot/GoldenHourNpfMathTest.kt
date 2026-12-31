package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** NEW-27: sun altitude, golden-hour phase and NPF star-trail limit (pure math). */
class GoldenHourNpfMathTest {

    @Test
    fun `equator at equinox solar noon is near zenith`() {
        // lat 0, lon 0, day ~80 (March equinox), 12:00 UTC → altitude ≈ 90°.
        val alt = GoldenHourNpfMath.solarAltitudeDeg(0.0, 0.0, 80, 12.0)
        assertEquals(90.0, alt, 1.0)
    }

    @Test
    fun `sun is well below the horizon at equatorial local midnight`() {
        val alt = GoldenHourNpfMath.solarAltitudeDeg(0.0, 0.0, 80, 0.0)
        assertTrue("expected night, got $alt", alt < -60.0)
    }

    @Test
    fun `phase bands follow golden and blue hour thresholds`() {
        assertEquals(GoldenHourNpfMath.SunPhase.GOLDEN_HOUR, GoldenHourNpfMath.phase(0.0))
        assertEquals(GoldenHourNpfMath.SunPhase.GOLDEN_HOUR, GoldenHourNpfMath.phase(-4.0))
        assertEquals(GoldenHourNpfMath.SunPhase.GOLDEN_HOUR, GoldenHourNpfMath.phase(6.0))
        assertEquals(GoldenHourNpfMath.SunPhase.DAY, GoldenHourNpfMath.phase(6.5))
        assertEquals(GoldenHourNpfMath.SunPhase.BLUE_HOUR, GoldenHourNpfMath.phase(-5.0))
        assertEquals(GoldenHourNpfMath.SunPhase.NIGHT, GoldenHourNpfMath.phase(-10.0))
    }

    @Test
    fun `npf limit matches the rule for a 24 mm f1 8 1 4 um pixel`() {
        // (35·1.8 + 30·1.4) / 24 = (63 + 42) / 24 = 4.375 s
        assertEquals(4.375, GoldenHourNpfMath.npfMaxExposureSec(1.8, 1.4, 24.0), 1e-9)
    }

    @Test
    fun `npf hint rounds down to whole seconds`() {
        assertEquals("NPF max 4 s", GoldenHourNpfMath.npfHintLabel(1.8, 1.4, 24.0))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `non-positive focal length is rejected`() {
        GoldenHourNpfMath.npfMaxExposureSec(1.8, 1.4, 0.0)
    }
}
