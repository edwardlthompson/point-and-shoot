package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CropGuideAspectTest {

    @Test
    fun `65 to 24 ratio keeps its stored ordinal`() {
        assertEquals(6, CropGuideAspect.R9_16.ordinal)
        assertEquals(7, CropGuideAspect.R65_24.ordinal)
        assertEquals(65f / 24f, CropGuideAspect.R65_24.widthOverHeight, 1e-6f)
    }

    @Test
    fun `dual 16 by 9 and 9 by 16 frame is appended last`() {
        assertEquals(CropGuideAspect.DUAL_16_9_9_16, CropGuideAspect.entries.last())
        assertEquals(8, CropGuideAspect.DUAL_16_9_9_16.ordinal)
        assertEquals(16f / 9f, CropGuideAspect.DUAL_16_9_9_16.widthOverHeight, 1e-6f)
        assertEquals(9f / 16f, CropGuideAspect.DUAL_16_9_9_16.pairedWidthOverHeight, 1e-6f)
    }

    @Test
    fun `cycle still wraps back to off after the new ratios`() {
        assertEquals(CropGuideAspect.OFF, CropGuideAspect.DUAL_16_9_9_16.next())
        assertTrue(CropGuideAspect.R65_24.next() == CropGuideAspect.DUAL_16_9_9_16)
    }
}
