package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryRedactTest {
    @Test
    fun `normalizeBox clamps coordinates and rejects tiny boxes`() {
        val normalized = GalleryRedact.normalizeBox(GalleryRedact.Box(0.8f, 0.9f, 0.2f, -0.1f))
        assertNotNull(normalized)
        assertEquals(0.2f, normalized!!.left, 0.0001f)
        assertEquals(0.0f, normalized.top, 0.0001f)
        assertEquals(0.8f, normalized.right, 0.0001f)
        assertEquals(0.9f, normalized.bottom, 0.0001f)

        assertNull(GalleryRedact.normalizeBox(GalleryRedact.Box(0.5f, 0.5f, 0.502f, 0.502f)))
    }

    @Test
    fun `normalizeBoxes drops empty or invalid targets`() {
        val result =
            GalleryRedact.normalizeBoxes(
                listOf(
                    GalleryRedact.Box(0.1f, 0.1f, 0.101f, 0.2f),
                    GalleryRedact.Box(0.2f, 0.2f, 0.4f, 0.5f),
                ),
            )
        assertEquals(1, result.size)
        assertEquals(0.2f, result.first().left, 0.0001f)
    }

    @Test
    fun `faceBoxFromEyes expands midpoint into clamped head box`() {
        val box = GalleryRedact.faceBoxFromEyes(500f, 400f, 80f, 1000, 1000)
        assertNotNull(box)
        assertTrue(box!!.left < 0.5f && box.right > 0.5f)
        assertTrue(box.top < 0.4f && box.bottom > 0.4f)
        assertNull(GalleryRedact.faceBoxFromEyes(500f, 400f, 0f, 1000, 1000))
    }
}
