package dev.pointandshoot

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PreviewChannelClipTest {
    @Test
    fun `computeChannelClipFlags flags only channels exceeding clip threshold`() {
        val r = IntArray(PreviewLumaHistogram.BIN_COUNT)
        val g = IntArray(PreviewLumaHistogram.BIN_COUNT)
        val b = IntArray(PreviewLumaHistogram.BIN_COUNT)

        r[120] = 980
        r[254] = 20 // 2.0% clipped -> true

        g[120] = 999
        g[255] = 1 // 0.1% clipped -> false

        b[80] = 1000 // 0% clipped -> false

        val flags =
            PreviewLumaHistogram.computeChannelClipFlags(
                PreviewLumaHistogram.RgbHistogramBins(r = r, g = g, b = b),
            )
        assertTrue(flags.redClipped)
        assertFalse(flags.greenClipped)
        assertFalse(flags.blueClipped)
    }
}
