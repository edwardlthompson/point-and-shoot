package dev.pointandshoot

/**
 * IMP-23 — the format facet and saved-search codec for the Library desk filter
 * bar. Pure JVM (no Android types), so it is unit-testable.
 *
 * The library-side facets (rating, hero, rejected, keywords, collection) live in
 * [GalleryFilterSpec]. Format comes from the file name and media kind, which are
 * already on every [MediaItem]. Focal length is not stored per frame yet, so it is
 * not offered as a facet.
 */
object GalleryFilterFacets {

    /** Fields per saved-search record: name, facet, spec. */
    private const val FIELD_COUNT: Int = 3

    /** Format facet. [Any] shows every item. */
    enum class Facet(val label: String) {
        Any("Any format"),
        Dng("DNG"),
        Jpeg("JPEG"),
        Video("Video"),
    }

    /** One saved search: a display name plus the encoded spec and format facet. */
    data class Saved(val name: String, val spec: String, val facet: Facet)

    fun facetOf(displayName: String, isVideo: Boolean): Facet {
        val lower = displayName.lowercase()
        return when {
            isVideo -> Facet.Video
            lower.endsWith(".dng") -> Facet.Dng
            lower.endsWith(".jpg") || lower.endsWith(".jpeg") -> Facet.Jpeg
            else -> Facet.Any
        }
    }

    fun matchesFacet(facet: Facet, displayName: String, isVideo: Boolean): Boolean =
        facet == Facet.Any || facetOf(displayName, isVideo) == facet

    /** Human-readable summary of a filter, used as the default saved-search name. */
    fun label(spec: GalleryFilterSpec, facet: Facet): String {
        val parts = buildList {
            if (spec.minRating > 0) add("${spec.minRating}+ stars")
            if (spec.heroOnly) add("hero")
            if (!spec.includeRejected) add("hide rejected")
            if (spec.requiredKeywords.isNotEmpty()) add(spec.requiredKeywords.sorted().joinToString(" + ") { "#$it" })
            spec.collection?.let { add("job $it") }
            if (facet != Facet.Any) add(facet.label)
        }
        return parts.joinToString(" · ").ifEmpty { "All frames" }
    }

    /**
     * One line per saved search: `name<TAB>FACET<TAB>spec`. Tabs and newlines in the
     * name are replaced by spaces so every record stays on one line.
     */
    fun encodeSaved(list: List<Saved>): String =
        list.joinToString("\n") { "${cleanName(it.name)}\t${it.facet.name}\t${it.spec}" }

    /** Inverse of [encodeSaved]. Malformed lines and unknown facets are skipped. */
    fun decodeSaved(raw: String): List<Saved> =
        raw.lineSequence()
            .map { it.trimEnd('\r') }
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val parts = line.split('\t')
                if (parts.size != FIELD_COUNT) return@mapNotNull null
                val facet = Facet.entries.firstOrNull { it.name == parts[1] } ?: return@mapNotNull null
                Saved(name = cleanName(parts[0]), spec = parts[2], facet = facet)
            }
            .toList()

    private fun cleanName(name: String): String =
        name.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ').trim().ifEmpty { "Saved search" }
}
