package dev.pointandshoot.backend

import dev.pointandshoot.deep.DeepAdapterRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CaptureBackendTest {
    @Test
    fun `Camera2Backend is always available`() {
        assertEquals(CaptureBackendId.CAMERA2, Camera2Backend.id)
        assertTrue(Camera2Backend.isAvailable())
    }

    @Test
    fun `DeepBackendBridge no-ops when adapter missing and resolves Camera2`() {
        val entry = DeepAdapterRegistry.entries.first()
        val bridge = DeepBackendBridge(entry) { null }
        assertTrue(bridge.probeStatus() is DeepAdapterStatus.NotInstalled)
        assertFalse(bridge.isAdapterReady())
        assertEquals(Camera2Backend, bridge.resolveActiveBackend())
    }

    @Test
    fun `DeepBackendBridge detects outdated and ready adapter`() {
        val entry = DeepAdapterRegistry.entries.first()
        val outdated = DeepBackendBridge(entry) { 0L }
        assertTrue(outdated.probeStatus() is DeepAdapterStatus.Outdated)
        assertFalse(outdated.isAdapterReady())

        val ready = DeepBackendBridge(entry) { 1L }
        assertTrue(ready.probeStatus() is DeepAdapterStatus.Ready)
        assertTrue(ready.isAdapterReady())
        assertEquals(Camera2Backend, ready.resolveActiveBackend())
    }
}
