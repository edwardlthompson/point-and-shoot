package dev.pointandshoot.deep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class DeepAdapterRegistryTest {
    @Test
    fun `matchDevice matches supported model and manufacturer`() {
        val entry = DeepAdapterRegistry.matchDevice("OnePlus", "CPH2653", "OP5D")
        assertNotNull(entry)
        assertEquals("dev.pointandshoot.deep.op13", entry?.adapterPackage)
    }

    @Test
    fun `matchDevice returns null on unsupported phone or tablet`() {
        assertNull(DeepAdapterRegistry.matchDevice("samsung", "SM-T875", "gts7l"))
        assertNull(DeepAdapterRegistry.matchDevice("Google", "Pixel 9 Pro", "caiman"))
    }

    @Test
    fun `inspect reports install update and ready states without blocking`() {
        val entry = DeepAdapterRegistry.entries.first()
        assertEquals(
            DeepAdapterDiscoveryState.UnsupportedDevice,
            DeepAdapterDiscovery.inspect(null) { 10L },
        )
        assertEquals(
            DeepAdapterDiscoveryState.InstallRecommended(entry),
            DeepAdapterDiscovery.inspect(entry) { null },
        )
        assertEquals(
            DeepAdapterDiscoveryState.UpdateRecommended(entry, 0L),
            DeepAdapterDiscovery.inspect(entry) { 0L },
        )
        assertEquals(
            DeepAdapterDiscoveryState.Ready(entry, 2L),
            DeepAdapterDiscovery.inspect(entry) { 2L },
        )
    }
}
