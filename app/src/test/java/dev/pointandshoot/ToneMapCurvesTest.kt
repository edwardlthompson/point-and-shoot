package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.pow

/** IMP-26: AgX-style and sigmoid display tone curves (pure math; wiring into the HDR still path is open). */
class ToneMapCurvesTest {

    private val samples = listOf(0f, 0.001f, 0.01f, 0.05f, 0.18f, 0.5f, 1f, 2f, 4f, 8f, 16f, 100f)

    @Test
    fun `agx-like endpoints are exact and output stays in unit range`() {
        assertEquals(0f, HdrCurves.agxLikeTonemap(0f), 1e-4f)
        assertEquals(1f, HdrCurves.agxLikeTonemap(2.0.pow(HdrCurves.TONEMAP_MAX_EV.toDouble()).toFloat()), 1e-3f)
        assertEquals(1f, HdrCurves.agxLikeTonemap(1000f), 1e-6f)
        samples.forEach { v ->
            val out = HdrCurves.agxLikeTonemap(v)
            assertTrue("out of range for $v: $out", out in 0f..1f)
        }
    }

    @Test
    fun `agx-like is monotonic non-decreasing`() {
        var prev = -1f
        var x = 1e-4f
        while (x < 64f) {
            val out = HdrCurves.agxLikeTonemap(x)
            assertTrue("not monotonic at $x", out >= prev - 1e-6f)
            prev = out
            x *= 1.07f
        }
    }

    @Test
    fun `agx-like rolls off highlights below the clip point`() {
        // Scene 1.0 (0 EV) should sit well below full white, and 4x that should compress further.
        val one = HdrCurves.agxLikeTonemap(1f)
        val four = HdrCurves.agxLikeTonemap(4f)
        assertTrue("0 EV should not clip: $one", one < 0.95f)
        assertTrue("highlights should keep rising: $one vs $four", four > one)
        assertTrue("4x should still be shy of white: $four", four < 1f)
    }

    @Test
    fun `sigmoid puts 18 percent grey at one half`() {
        assertEquals(0.5f, HdrCurves.sigmoidTonemap(0.18f), 1e-4f)
    }

    @Test
    fun `sigmoid is monotonic, bounded and treats negatives as black`() {
        var prev = -1f
        samples.forEach { v ->
            val out = HdrCurves.sigmoidTonemap(v)
            assertTrue("out of range for $v: $out", out in 0f..1f)
            assertTrue("not monotonic at $v", out >= prev)
            prev = out
        }
        assertEquals(HdrCurves.sigmoidTonemap(0f), HdrCurves.sigmoidTonemap(-3f), 1e-6f)
    }

    @Test
    fun `higher sigmoid contrast steepens the shoulder`() {
        val soft = HdrCurves.sigmoidTonemap(1f, contrast = 0.5f)
        val hard = HdrCurves.sigmoidTonemap(1f, contrast = 2f)
        assertTrue("harder contrast should push 1.0 closer to white: $soft vs $hard", hard > soft)
    }
}
