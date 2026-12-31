package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class FalseColorElZonePaletteTest {

    @Test
    fun `exposure bands are unchanged when EL Zone palette is off`() {
        assertEquals(PreviewLumaHistogram.falseColorArgbForLuma(20), PreviewLumaHistogram.tintForMaxY(20, elZonePalette = false))
        assertEquals(0, PreviewLumaHistogram.tintForMaxY(140, elZonePalette = false))
    }

    @Test
    fun `EL Zone palette tints every mid-tone cell instead of leaving it clear`() {
        // Under the normal bands mid-grey Y is untinted; EL Zone colours it so zone 0 is visible.
        assertEquals(0, PreviewLumaHistogram.tintForMaxY(140, elZonePalette = false))
        assertNotEquals(0, PreviewLumaHistogram.tintForMaxY(118, elZonePalette = true))
        assertEquals(ElZoneScale.argbForEncodedY(118), PreviewLumaHistogram.tintForMaxY(118, elZonePalette = true))
    }

    @Test
    fun `grid builder uses the chosen palette per cell`() {
        val w = 24
        val h = 24
        val plane = ByteArray(w * h) { 118.toByte() }
        val normal = PreviewLumaHistogram.buildFalseColorGridYuv420Y(plane, w, h, w, cellSizePx = 12, elZonePalette = false)
        val zone = PreviewLumaHistogram.buildFalseColorGridYuv420Y(plane, w, h, w, cellSizePx = 12, elZonePalette = true)
        assertEquals(4, zone.cellArgb.size)
        assertEquals(0, normal.cellArgb[0])
        assertEquals(ElZoneScale.argbForEncodedY(118), zone.cellArgb[0])
    }
}
