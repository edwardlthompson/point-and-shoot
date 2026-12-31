package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class ElZoneScaleTest {

    @Test
    fun `middle grey is zone zero`() {
        assertEquals(0, ElZoneScale.zoneForLuma(0.18f))
        assertEquals(0f, ElZoneScale.stopsFromMiddleGrey(0.18f), 1e-4f)
    }

    @Test
    fun `each doubling of linear luma is one stop`() {
        assertEquals(1, ElZoneScale.zoneForLuma(0.36f))
        assertEquals(-1, ElZoneScale.zoneForLuma(0.09f))
        assertEquals(2f, ElZoneScale.stopsFromMiddleGrey(0.72f), 1e-4f)
    }

    @Test
    fun `black and near-black clamp to minus six`() {
        assertEquals(ElZoneScale.MIN_STOPS, ElZoneScale.zoneForLuma(0f))
        assertEquals(ElZoneScale.MIN_STOPS, ElZoneScale.zoneForLuma(0.0001f))
    }

    @Test
    fun `very bright input clamps to plus six`() {
        assertEquals(ElZoneScale.MAX_STOPS, ElZoneScale.zoneForLuma(100f))
    }

    @Test
    fun `encoded Y maps through gamma 2 point 2 and endpoints are exact`() {
        assertEquals(0f, ElZoneScale.linearFromEncodedY(0), 1e-6f)
        assertEquals(1f, ElZoneScale.linearFromEncodedY(255), 1e-4f)
        assertEquals(0.18f, ElZoneScale.linearFromEncodedY(118), 0.01f)
    }

    @Test
    fun `thirteen zones each get a distinct tint with the grey alpha`() {
        val tints = (ElZoneScale.MIN_STOPS..ElZoneScale.MAX_STOPS).map { ElZoneScale.argbForZone(it) }
        assertEquals(ElZoneScale.ZONE_COUNT, tints.toSet().size)
        tints.forEach { assertEquals(0x99, it ushr 24) }
    }

    @Test
    fun `out of range zones clamp to the end palette entries`() {
        assertEquals(ElZoneScale.argbForZone(-6), ElZoneScale.argbForZone(-99))
        assertEquals(ElZoneScale.argbForZone(6), ElZoneScale.argbForZone(99))
        assertNotEquals(ElZoneScale.argbForZone(0), ElZoneScale.argbForZone(1))
    }
}
