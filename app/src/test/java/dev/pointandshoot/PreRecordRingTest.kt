package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Test

/** NEW-06: time-bounded pre-record ring (pure logic). */
class PreRecordRingTest {
    @Test
    fun `keeps only items inside the window`() {
        val ring = PreRecordRing<String>(windowMs = 1000L)
        ring.add(0L, "a")
        ring.add(500L, "b")
        ring.add(1200L, "c")
        assertEquals(listOf("b", "c"), ring.snapshot(1200L))
    }

    @Test
    fun `snapshot trims against the query time`() {
        val ring = PreRecordRing<Int>(windowMs = 100L)
        ring.add(0L, 1)
        ring.add(50L, 2)
        assertEquals(listOf(2), ring.snapshot(120L))
        assertEquals(1, ring.size)
    }

    @Test
    fun `clear empties the buffer`() {
        val ring = PreRecordRing<Int>(windowMs = 100L)
        ring.add(0L, 1)
        ring.clear()
        assertEquals(0, ring.size)
    }
}
