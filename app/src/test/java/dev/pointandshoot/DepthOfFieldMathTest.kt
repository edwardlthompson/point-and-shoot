package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DepthOfFieldMathTest {

    @Test
    fun `hyperfocal matches f squared over N c plus f`() {
        // 50 mm, f/8, CoC 0.03 mm: 2500 / 0.24 + 50 = 10466.67 mm
        assertEquals(10466.67, DepthOfFieldMath.hyperfocalMm(50.0, 8.0), 0.01)
    }

    @Test
    fun `near and far limits for focus at 3 m`() {
        val l = DepthOfFieldMath.limits(focusMm = 3000.0, focalMm = 50.0, fNumber = 8.0)
        assertEquals(2338.19, l.nearMm, 0.5)
        assertEquals(4185.27, l.farMm, 0.5)
        assertTrue(l.nearMm < 3000.0 && l.farMm > 3000.0)
    }

    @Test
    fun `focus at or beyond hyperfocal has infinite far limit`() {
        val l = DepthOfFieldMath.limits(focusMm = 20000.0, focalMm = 50.0, fNumber = 8.0)
        assertTrue(l.farMm.isInfinite())
    }

    @Test
    fun `focus closer than focal length is clamped to focal length`() {
        val clamped = DepthOfFieldMath.limits(focusMm = 10.0, focalMm = 50.0, fNumber = 8.0)
        val atFocal = DepthOfFieldMath.limits(focusMm = 50.0, focalMm = 50.0, fNumber = 8.0)
        assertEquals(atFocal.nearMm, clamped.nearMm, 1e-6)
        assertEquals(atFocal.farMm, clamped.farMm, 1e-6)
    }

    @Test
    fun `smaller aperture widens depth of field`() {
        val wide = DepthOfFieldMath.limits(3000.0, 50.0, 2.8)
        val stopped = DepthOfFieldMath.limits(3000.0, 50.0, 11.0)
        assertTrue(stopped.farMm - stopped.nearMm > wide.farMm - wide.nearMm)
    }
}
