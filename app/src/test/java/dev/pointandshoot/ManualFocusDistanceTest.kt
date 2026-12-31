package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ManualFocusDistanceTest {

    @Test
    fun `max diopters uses hal value directly in diopters`() {
        assertEquals(10f, ManualFocusDistance.maxDioptersFromHalMinimumFocus(10f), 0.01f)
        assertEquals(15f, ManualFocusDistance.maxDioptersFromHalMinimumFocus(15f), 0.01f)
    }

    @Test
    fun `zero hal means fixed at infinity`() {
        assertEquals(0f, ManualFocusDistance.maxDioptersFromHalMinimumFocus(0f), 0.001f)
    }

    @Test
    fun `unknown hal uses fallback`() {
        assertEquals(8f, ManualFocusDistance.maxDioptersFromHalMinimumFocus(null), 0.001f)
    }

    @Test
    fun `legacy alias matches hal diopters`() {
        assertEquals(
            ManualFocusDistance.maxDioptersFromHalMinimumFocus(12f),
            ManualFocusDistance.maxDioptersFromMinFocusMeters(12f),
            0.001f,
        )
    }

    @Test
    fun `clamp respects max`() {
        assertEquals(8f, ManualFocusDistance.clamp(20f, 8f), 0.001f)
    }

    @Test
    fun `drag right increases diopters`() {
        val max = 10f
        val next = ManualFocusDistance.clamp(2f + 40f * 0.0018f, max)
        assertTrue(next > 2f)
    }

    @Test
    fun `snap presets include every metre preset and infinity when lens reaches 1 m`() {
        val presets = ManualFocusDistance.snapPresetDiopters(10f)
        assertEquals(listOf(1f, 1f / 1.5f, 0.5f, 0.4f, 0.2f, 0f), presets)
    }

    @Test
    fun `snap presets drop presets the lens cannot reach`() {
        // Closest focus 1.5 m (0.6667 D): 1 m is unreachable, 1.5 m is the nearest preset.
        val presets = ManualFocusDistance.snapPresetDiopters(0.6667f)
        assertEquals(listOf(1f / 1.5f, 0.5f, 0.4f, 0.2f, 0f), presets)
    }

    @Test
    fun `snap presets fixed at infinity offers only infinity`() {
        assertEquals(listOf(0f), ManualFocusDistance.snapPresetDiopters(0f))
    }

    @Test
    fun `snap preset labels read as metres or infinity`() {
        assertEquals("1.0m", ManualFocusDistance.formatDioptersShort(1f))
        assertEquals("∞", ManualFocusDistance.formatDioptersShort(0f))
    }

    @Test
    fun `focus range slider disabled when fixed`() {
        val range =
            ManualFocusDistance.FocusRange(
                maxDiopters = 0f,
                fixedAtInfinity = true,
                halMinimumFocusDiopters = 0f,
            )
        assertFalse(range.sliderEnabled)
    }
}
