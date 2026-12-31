package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** IMP-13: pitch axis from gravity (pure math; the on-screen pitch readout is still open). */
class PitchTiltTest {

    @Test
    fun `upright phone reads zero pitch`() {
        // Portrait, screen toward the user, camera level with the horizon.
        assertEquals(0f, pitchTiltDegFromGravity(0f, 9.8f, 0f), 1e-3f)
    }

    @Test
    fun `phone lying flat reads plus or minus ninety`() {
        assertEquals(90f, pitchTiltDegFromGravity(0f, 0f, 9.8f), 1e-3f)
        assertEquals(-90f, pitchTiltDegFromGravity(0f, 0f, -9.8f), 1e-3f)
    }

    @Test
    fun `tilt sign follows the z axis`() {
        val tiltedUp = pitchTiltDegFromGravity(0f, 6.93f, 6.93f)
        val tiltedDown = pitchTiltDegFromGravity(0f, 6.93f, -6.93f)
        assertEquals(45f, tiltedUp, 0.05f)
        assertEquals(-45f, tiltedDown, 0.05f)
    }

    @Test
    fun `missing or weak gravity returns NaN`() {
        assertTrue(pitchTiltDegFromGravity(0f, 0f, 0f).isNaN())
        assertTrue(pitchTiltDegFromGravity(0.5f, 0.5f, 0.5f).isNaN())
        assertTrue(pitchTiltDegFromGravity(Float.NaN, 9.8f, 0f).isNaN())
    }
}
