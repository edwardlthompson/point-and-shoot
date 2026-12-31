package dev.pointandshoot

/**
 * Time-bounded ring buffer for a video pre-record window (NEW-06). Keeps items whose
 * timestamp is within [windowMs] of the newest timestamp. Pure logic; the encoder hookup
 * is a separate, still-open step.
 */
class PreRecordRing<T>(private val windowMs: Long) {
    private val items = ArrayDeque<Pair<Long, T>>()

    init {
        require(windowMs > 0) { "window must be positive" }
    }

    val size: Int get() = items.size

    fun add(timestampMs: Long, item: T) {
        items.addLast(timestampMs to item)
        trim(timestampMs)
    }

    /** Items still inside the window ending at [nowMs], oldest first. */
    fun snapshot(nowMs: Long): List<T> {
        trim(nowMs)
        return items.map { it.second }
    }

    fun clear() = items.clear()

    private fun trim(nowMs: Long) {
        val cutoff = nowMs - windowMs
        while (items.isNotEmpty() && items.first().first < cutoff) items.removeFirst()
    }
}
