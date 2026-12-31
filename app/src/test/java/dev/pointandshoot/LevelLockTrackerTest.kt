package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelLockTrackerTest {

    @Test
    fun `fires once on entering the level band`() {
        val t = LevelLockTracker()
        assertFalse(t.update(5f))
        assertTrue(t.update(1f))
        assertFalse(t.update(0.5f))
        assertFalse(t.update(-0.2f))
    }

    @Test
    fun `jitter around the enter line does not re-fire`() {
        val t = LevelLockTracker()
        assertTrue(t.update(1.0f))
        // Wobbles between 1.4 and 2.2 stay inside the exit band, so no new tick.
        assertFalse(t.update(2.2f))
        assertFalse(t.update(1.4f))
        assertFalse(t.update(-2.4f))
    }

    @Test
    fun `re-arms only after leaving the exit band`() {
        val t = LevelLockTracker()
        assertTrue(t.update(0f))
        assertFalse(t.update(3f)) // beyond exit 2.5 -> disarmed
        assertTrue(t.update(-1f)) // back in -> fires again
    }

    @Test
    fun `NaN gravity disarms the tracker`() {
        val t = LevelLockTracker()
        assertTrue(t.update(0f))
        assertFalse(t.update(Float.NaN))
        assertTrue(t.update(0.3f))
    }

    @Test
    fun `invalid band ordering is rejected`() {
        var threw = false
        try {
            LevelLockTracker(enterDeg = 2f, exitDeg = 1f)
        } catch (_: IllegalArgumentException) {
            threw = true
        }
        assertTrue(threw)
        assertEquals(1.5f, LevelLockTracker().enterDeg, 0f)
    }
}
