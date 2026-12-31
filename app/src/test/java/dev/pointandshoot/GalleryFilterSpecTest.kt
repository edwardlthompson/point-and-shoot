package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryFilterSpecTest {

    private fun meta(
        rating: Int = 0,
        rejected: Boolean = false,
        hero: Boolean = false,
        keywords: List<String> = emptyList(),
        collections: List<String> = emptyList(),
    ) = GalleryLibrary.Meta(
        keywords = keywords,
        collections = collections,
        rating = rating,
        rejected = rejected,
        hero = hero,
    )

    @Test
    fun `default spec passes any non-rejected frame`() {
        val spec = GalleryFilterSpec()
        assertTrue(spec.matches(meta()))
        assertTrue(spec.matches(meta(rating = 3, keywords = listOf("x"), collections = listOf("y"))))
    }

    @Test
    fun `rejected frames are hidden unless included`() {
        assertFalse(GalleryFilterSpec().matches(meta(rejected = true)))
        assertTrue(GalleryFilterSpec(includeRejected = true).matches(meta(rejected = true)))
    }

    @Test
    fun `minimum rating is inclusive`() {
        val spec = GalleryFilterSpec(minRating = 5)
        assertTrue(spec.matches(meta(rating = 5)))
        assertFalse(spec.matches(meta(rating = 4)))
    }

    @Test
    fun `required keywords all must match case-insensitively`() {
        val spec = GalleryFilterSpec(requiredKeywords = setOf("Sunset", "dusk"))
        assertTrue(spec.matches(meta(keywords = listOf("sunset", "DUSK", "beach"))))
        assertFalse(spec.matches(meta(keywords = listOf("sunset"))))
    }

    @Test
    fun `collection filter requires exact membership`() {
        val spec = GalleryFilterSpec(collection = "Trip")
        assertTrue(spec.matches(meta(collections = listOf("Work", "Trip"))))
        assertFalse(spec.matches(meta(collections = listOf("trip"))))
    }

    @Test
    fun `hero only passes stack heroes`() {
        val spec = GalleryFilterSpec(heroOnly = true)
        assertTrue(spec.matches(meta(hero = true)))
        assertFalse(spec.matches(meta(hero = false)))
    }

    @Test
    fun `encode and decode round-trip a combined saved search`() {
        val spec = GalleryFilterSpec(
            minRating = 5,
            includeRejected = true,
            requiredKeywords = setOf("Dusk", "beach"),
            collection = "Summer Trip",
            heroOnly = true,
        )
        val raw = spec.encode()
        assertEquals("r5;rej;hero;kw=beach,dusk;c=Summer Trip", raw)
        assertEquals(spec.copy(requiredKeywords = setOf("beach", "dusk")), GalleryFilterSpec.decode(raw))
    }

    @Test
    fun `decode ignores unknown tokens and clamps rating`() {
        val spec = GalleryFilterSpec.decode("future=thing;r9;kw=")
        assertEquals(5, spec.minRating)
        assertTrue(spec.requiredKeywords.isEmpty())
    }

    @Test(expected = IllegalArgumentException::class)
    fun `collection containing the separator is rejected`() {
        GalleryFilterSpec(collection = "a;b")
    }
}
