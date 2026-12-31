package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Test

/** NEW-05: onion-skin opacity and blend (pure math). */
class OnionSkinMathTest {
    @Test
    fun `opacity clamps to 0 to 100 percent`() {
        assertEquals(0, OnionSkinMath.clampOpacity(-5))
        assertEquals(100, OnionSkinMath.clampOpacity(250))
        assertEquals(100, OnionSkinMath.stepOpacity(95, 10))
    }

    @Test
    fun `alpha is opacity as a fraction`() {
        assertEquals(0.35f, OnionSkinMath.alpha(OnionSkinMath.DEFAULT_OPACITY_PCT), 1e-6f)
    }

    @Test
    fun `blend endpoints return live or reference unchanged`() {
        assertEquals(40, OnionSkinMath.blendChannel(40, 200, 0f))
        assertEquals(200, OnionSkinMath.blendChannel(40, 200, 1f))
    }

    @Test
    fun `blend midpoint averages and stays in byte range`() {
        assertEquals(120, OnionSkinMath.blendChannel(40, 200, 0.5f))
        assertEquals(255, OnionSkinMath.blendChannel(255, 255, 0.7f))
    }
}
