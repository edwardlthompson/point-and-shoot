package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** IMP-10: on-screen DoF / hyperfocal hint text (pure formatting over [DepthOfFieldMath]). */
class DepthOfFieldHintTest {

    @Test
    fun `hint shows near far and hyperfocal in metres`() {
        // 50 mm f/8, focus at 3 m: hyperfocal ~10.47 m, near ~2.34 m, far ~4.19 m.
        val label = DepthOfFieldMath.hintLabel(focusMm = 3000.0, focalMm = 50.0, fNumber = 8.0)
        assertEquals("DoF 2.34-4.19 m, H 10.5 m", label)
    }

    @Test
    fun `far limit renders as inf at or beyond hyperfocal`() {
        val label = DepthOfFieldMath.hintLabel(focusMm = 20000.0, focalMm = 50.0, fNumber = 8.0)
        assertTrue(label.startsWith("DoF ") && label.contains("-inf m"))
    }

    @Test
    fun `focus closer than focal length clamps to focal length`() {
        val clamped = DepthOfFieldMath.hintLabel(focusMm = 10.0, focalMm = 50.0, fNumber = 8.0)
        val atFocal = DepthOfFieldMath.hintLabel(focusMm = 50.0, focalMm = 50.0, fNumber = 8.0)
        assertEquals(atFocal, clamped)
    }
}
