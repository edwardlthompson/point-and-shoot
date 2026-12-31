package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CropGuideGeometryTest {

    @Test
    fun `off and degenerate viewports draw nothing`() {
        assertTrue(CropGuideGeometry.boxesFor(CropGuideAspect.OFF, 100f, 200f).isEmpty())
        assertTrue(CropGuideGeometry.boxesFor(CropGuideAspect.R4_3, 0f, 200f).isEmpty())
    }

    @Test
    fun `single ratio fits and centres inside a tall viewport`() {
        // 1080x1920 viewport, 16:9 fits the width: 1080 wide, 607.5 tall, centred vertically.
        val box = CropGuideGeometry.fittedBox(1080f, 1920f, 16f / 9f)
        assertEquals(0f, box.left, 1e-3f)
        assertEquals(1080f, box.right, 1e-3f)
        assertEquals((1920f - 1080f * 9f / 16f) / 2f, box.top, 1e-3f)
        assertEquals(1080f * 9f / 16f, box.height, 1e-3f)
    }

    @Test
    fun `dual mode returns a 16 by 9 box and a 9 by 16 box`() {
        val boxes = CropGuideGeometry.boxesFor(CropGuideAspect.DUAL_16_9_9_16, 1600f, 900f)
        assertEquals(2, boxes.size)
        // Landscape 16:9 fills the 1600x900 viewport exactly.
        assertEquals(1600f, boxes[0].width, 1e-3f)
        assertEquals(900f, boxes[0].height, 1e-3f)
        // Portrait 9:16 is limited by height: 506.25 wide, 900 tall, centred horizontally.
        assertEquals(900f, boxes[1].height, 1e-3f)
        assertEquals(900f * 9f / 16f, boxes[1].width, 1e-3f)
        assertEquals((1600f - boxes[1].width) / 2f, boxes[1].left, 1e-3f)
    }

    @Test
    fun `single ratio returns exactly one frame`() {
        assertEquals(1, CropGuideGeometry.boxesFor(CropGuideAspect.R16_9, 1600f, 900f).size)
    }
}
