package dev.pointandshoot

import android.content.Context

/** IMP-23 saved searches for the Library desk filter bar, persisted in private prefs. */
object GallerySavedSearches {
    private const val PREFS: String = "pns_gallery_saved_searches"
    private const val KEY: String = "searches"
    private const val MAX_SAVED: Int = 12

    fun load(context: Context): List<GalleryFilterFacets.Saved> {
        val raw = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return emptyList()
        return GalleryFilterFacets.decodeSaved(raw)
    }

    /**
     * Adds [search] to the front of the list. An identical spec and facet is not
     * duplicated; the list is capped at [MAX_SAVED] (oldest dropped).
     */
    fun add(context: Context, search: GalleryFilterFacets.Saved): List<GalleryFilterFacets.Saved> {
        val current = load(context)
        val next = (listOf(search) + current.filterNot { it.spec == search.spec && it.facet == search.facet })
            .take(MAX_SAVED)
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, GalleryFilterFacets.encodeSaved(next))
            .apply()
        return next
    }

    fun remove(context: Context, search: GalleryFilterFacets.Saved): List<GalleryFilterFacets.Saved> {
        val next = load(context).filterNot { it.spec == search.spec && it.facet == search.facet }
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, GalleryFilterFacets.encodeSaved(next))
            .apply()
        return next
    }
}
