package dev.pointandshoot

/** Five-star scale used by the gallery rating facet. */
private const val MAX_STARS = 5

/**
 * IMP-23 — filter chips and saved searches for the gallery. Pure predicate over
 * [GalleryLibrary.Meta], no Android types, so it is unit-testable on the JVM.
 *
 * Example: "DNG + 5 stars + 73 mm" composes from these fields once the DNG and
 * focal-length facets are supplied by the caller (format and focal are not in
 * [GalleryLibrary.Meta], so this spec covers the library-side facets only).
 */
data class GalleryFilterSpec(
    /** Minimum star rating (0 = any). */
    val minRating: Int = 0,
    /** Rejected frames are hidden unless this is true. */
    val includeRejected: Boolean = false,
    /** Every keyword listed here must be present (case-insensitive). */
    val requiredKeywords: Set<String> = emptySet(),
    /** When non-null, the frame must belong to this collection (exact name). */
    val collection: String? = null,
    /** When true, only frames marked as stack hero pass. */
    val heroOnly: Boolean = false,
) {
    init {
        require(minRating in 0..MAX_STARS) { "minRating must be 0..$MAX_STARS (was $minRating)" }
        // ';' is the token separator in [encode]; a name containing it could not round-trip.
        require(collection == null || ';' !in collection) { "collection name must not contain ';'" }
    }

    fun matches(meta: GalleryLibrary.Meta): Boolean {
        if (!includeRejected && meta.rejected) return false
        if (meta.rating < minRating) return false
        if (heroOnly && !meta.hero) return false
        if (collection != null && collection !in meta.collections) return false
        if (requiredKeywords.isNotEmpty()) {
            val have = meta.keywords.map { it.lowercase() }.toSet()
            if (!have.containsAll(requiredKeywords.map { it.lowercase() })) return false
        }
        return true
    }

    /** Serialises to a stable string for saved-search storage, e.g. `r5;kw=sunset,dusk;c=Trip`. */
    fun encode(): String = buildList {
        if (minRating > 0) add("r$minRating")
        if (includeRejected) add("rej")
        if (heroOnly) add("hero")
        if (requiredKeywords.isNotEmpty()) add("kw=" + requiredKeywords.map { it.lowercase() }.sorted().joinToString(","))
        collection?.let { add("c=$it") }
    }.joinToString(";")

    companion object {
        /** Inverse of [encode]. Unknown tokens are ignored so older saved searches still load. */
        fun decode(raw: String): GalleryFilterSpec {
            var minRating = 0
            var includeRejected = false
            var heroOnly = false
            var keywords: Set<String> = emptySet()
            var collection: String? = null
            raw.split(';').map { it.trim() }.filter { it.isNotEmpty() }.forEach { token ->
                when {
                    token.startsWith("r") && token.drop(1).toIntOrNull() != null ->
                        minRating = token.drop(1).toInt().coerceIn(0, MAX_STARS)
                    token == "rej" -> includeRejected = true
                    token == "hero" -> heroOnly = true
                    token.startsWith("kw=") ->
                        keywords = token.removePrefix("kw=").split(',').map { it.trim() }.filter { it.isNotEmpty() }.toSet()
                    token.startsWith("c=") -> collection = token.removePrefix("c=").takeIf { it.isNotBlank() }
                }
            }
            return GalleryFilterSpec(minRating, includeRejected, keywords, collection, heroOnly)
        }
    }
}
