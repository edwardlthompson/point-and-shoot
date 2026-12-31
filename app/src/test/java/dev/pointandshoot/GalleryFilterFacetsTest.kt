package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryFilterFacetsTest {

    @Test
    fun facetOf_readsFormatFromNameAndMediaKind() {
        assertEquals(GalleryFilterFacets.Facet.Dng, GalleryFilterFacets.facetOf("pns_20260821_0001.DNG", isVideo = false))
        assertEquals(GalleryFilterFacets.Facet.Jpeg, GalleryFilterFacets.facetOf("shot.jpeg", isVideo = false))
        assertEquals(GalleryFilterFacets.Facet.Jpeg, GalleryFilterFacets.facetOf("shot.jpg", isVideo = false))
        assertEquals(GalleryFilterFacets.Facet.Video, GalleryFilterFacets.facetOf("clip.mp4", isVideo = true))
        assertEquals(GalleryFilterFacets.Facet.Any, GalleryFilterFacets.facetOf("notes.txt", isVideo = false))
    }

    @Test
    fun matchesFacet_anyMatchesEverything_otherwiseExact() {
        assertTrue(GalleryFilterFacets.matchesFacet(GalleryFilterFacets.Facet.Any, "a.dng", false))
        assertTrue(GalleryFilterFacets.matchesFacet(GalleryFilterFacets.Facet.Dng, "a.dng", false))
        assertFalse(GalleryFilterFacets.matchesFacet(GalleryFilterFacets.Facet.Jpeg, "a.dng", false))
    }

    @Test
    fun label_describesComposedFilter() {
        val spec = GalleryFilterSpec(minRating = 5, includeRejected = false, heroOnly = true)
        assertEquals(
            "5+ stars · hero · hide rejected · DNG",
            GalleryFilterFacets.label(spec, GalleryFilterFacets.Facet.Dng),
        )
        assertEquals("All frames", GalleryFilterFacets.label(GalleryFilterSpec(includeRejected = true), GalleryFilterFacets.Facet.Any))
    }

    @Test
    fun savedSearches_roundTripThroughEncoding() {
        val spec = GalleryFilterSpec(minRating = 3, requiredKeywords = setOf("dusk", "sunset"), collection = "Trip")
        val list = listOf(
            GalleryFilterFacets.Saved("Dusk picks", spec.encode(), GalleryFilterFacets.Facet.Dng),
            GalleryFilterFacets.Saved("All", GalleryFilterSpec().encode(), GalleryFilterFacets.Facet.Any),
        )
        val back = GalleryFilterFacets.decodeSaved(GalleryFilterFacets.encodeSaved(list))
        assertEquals(list, back)
        assertEquals(spec, GalleryFilterSpec.decode(back.first().spec))
    }

    @Test
    fun savedSearches_nameWithTabOrNewlineStaysOneRecord() {
        val encoded = GalleryFilterFacets.encodeSaved(
            listOf(GalleryFilterFacets.Saved("a\tb\nc", "r3", GalleryFilterFacets.Facet.Any)),
        )
        assertEquals(1, encoded.lines().size)
        assertEquals("a b c", GalleryFilterFacets.decodeSaved(encoded).single().name)
    }

    @Test
    fun savedSearches_skipMalformedAndUnknownFacetLines() {
        val raw = "good\tDng\tr5\nbad line without tabs\nx\tNOPE\tr3\n\n"
        val decoded = GalleryFilterFacets.decodeSaved(raw)
        assertEquals(1, decoded.size)
        assertEquals("good", decoded.single().name)
        assertEquals(GalleryFilterFacets.Facet.Dng, decoded.single().facet)
    }

    @Test
    fun savedSearches_blankNameFallsBack() {
        val decoded = GalleryFilterFacets.decodeSaved("  \tAny\tr1")
        assertEquals("Saved search", decoded.single().name)
    }
}
