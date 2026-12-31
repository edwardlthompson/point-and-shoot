package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Test

/** NEW-01: exposure-compensation dial index ↔ stops (pure math). */
class EvDialMathTest {
    @Test
    fun `index maps to stops with device step`() {
        assertEquals(1.0, EvDialMath.stopsForIndex(3, 1.0 / 3.0), 1e-9)
    }

    @Test
    fun `stops round to nearest index and clamp to range`() {
        assertEquals(2, EvDialMath.indexForStops(0.7, 1.0 / 3.0, -6, 6))
        assertEquals(6, EvDialMath.indexForStops(9.0, 1.0 / 3.0, -6, 6))
        assertEquals(-6, EvDialMath.indexForStops(-9.0, 1.0 / 3.0, -6, 6))
    }

    @Test
    fun `label shows sign and one decimal`() {
        assertEquals("0 EV", EvDialMath.label(0.0))
        assertEquals("+0.7 EV", EvDialMath.label(0.7))
        assertEquals("−1.0 EV", EvDialMath.label(-1.0))
    }
}
