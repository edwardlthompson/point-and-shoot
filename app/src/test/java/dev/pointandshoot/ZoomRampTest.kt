package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** NEW-08: smooth zoom ramp, volume steps and pinch targets (pure math). */
class ZoomRampTest {
    @Test
    fun `ramp starts at from and ends at to`() {
        assertEquals(1.0, ZoomRamp.valueAt(1.0, 4.0, 0L), 1e-9)
        assertEquals(4.0, ZoomRamp.valueAt(1.0, 4.0, ZoomRamp.DEFAULT_DURATION_MS), 1e-9)
        assertEquals(4.0, ZoomRamp.valueAt(1.0, 4.0, 10_000L), 1e-9)
    }

    @Test
    fun `ease out moves fast first and is monotonic`() {
        val a = ZoomRamp.valueAt(1.0, 3.0, 100L)
        val b = ZoomRamp.valueAt(1.0, 3.0, 200L)
        val c = ZoomRamp.valueAt(1.0, 3.0, 300L)
        assertTrue(a > 1.0 && a < b && b < c && c < 3.0)
        assertTrue("first 100 ms covers more than a third", (a - 1.0) > (3.0 - 1.0) / 3.0)
    }

    @Test
    fun `volume up then down returns close to start`() {
        val up = ZoomRamp.volumeStep(2.0, 1, 1.0, 10.0)
        val back = ZoomRamp.volumeStep(up, -1, 1.0, 10.0)
        assertEquals(2.0, back, 1e-9)
    }

    @Test
    fun `volume step clamps to limits`() {
        assertEquals(10.0, ZoomRamp.volumeStep(9.99, 1, 1.0, 10.0), 1e-9)
        assertEquals(1.0, ZoomRamp.volumeStep(1.0, -1, 1.0, 10.0), 1e-9)
    }

    @Test
    fun `pinch target scales and clamps`() {
        assertEquals(3.0, ZoomRamp.pinchTarget(2.0, 1.5, 1.0, 10.0), 1e-9)
        assertEquals(10.0, ZoomRamp.pinchTarget(8.0, 5.0, 1.0, 10.0), 1e-9)
    }
}
