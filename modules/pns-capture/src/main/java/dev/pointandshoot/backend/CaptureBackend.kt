package dev.pointandshoot.backend

import dev.pointandshoot.deep.DeepAdapterDiscovery
import dev.pointandshoot.deep.DeepAdapterDiscoveryState
import dev.pointandshoot.deep.DeepAdapterRegistry

enum class CaptureBackendId {
    CAMERA2,
    DEEP_ADAPTER,
}

/**
 * In-tree capture backend boundary.
 *
 * The sole in-tree implementation is [Camera2Backend]. Optional out-of-tree Deep Adapter
 * companions are probed strictly via [DeepBackendBridge] with zero compile-time Camera3 deps.
 */
interface CaptureBackend {
    val id: CaptureBackendId
    val displayName: String

    fun isAvailable(): Boolean
}

object Camera2Backend : CaptureBackend {
    override val id: CaptureBackendId = CaptureBackendId.CAMERA2
    override val displayName: String = "Camera2 (FOSS)"

    override fun isAvailable(): Boolean = true
}

sealed interface DeepAdapterStatus {
    data object NotSupported : DeepAdapterStatus

    data class NotInstalled(val entry: DeepAdapterRegistry.Entry) : DeepAdapterStatus

    data class Outdated(
        val entry: DeepAdapterRegistry.Entry,
        val installedVersionCode: Long,
    ) : DeepAdapterStatus

    data class Ready(
        val entry: DeepAdapterRegistry.Entry,
        val installedVersionCode: Long,
    ) : DeepAdapterStatus
}

/**
 * Non-blocking bridge that detects an optional out-of-tree Deep Adapter package and checks
 * version compatibility. Always no-ops when absent and falls back to [Camera2Backend].
 */
class DeepBackendBridge(
    private val entry: DeepAdapterRegistry.Entry?,
    private val installedVersionCodeProvider: (packageName: String) -> Long?,
) {
    fun probeStatus(): DeepAdapterStatus =
        when (val state = DeepAdapterDiscovery.inspect(entry, installedVersionCodeProvider)) {
            DeepAdapterDiscoveryState.UnsupportedDevice -> DeepAdapterStatus.NotSupported
            is DeepAdapterDiscoveryState.InstallRecommended -> DeepAdapterStatus.NotInstalled(state.entry)
            is DeepAdapterDiscoveryState.UpdateRecommended ->
                DeepAdapterStatus.Outdated(state.entry, state.installedVersionCode)
            is DeepAdapterDiscoveryState.Ready ->
                DeepAdapterStatus.Ready(state.entry, state.installedVersionCode)
        }

    /** Returns true only when a compatible adapter is ready; safe no-op otherwise. */
    fun isAdapterReady(): Boolean = probeStatus() is DeepAdapterStatus.Ready

    fun resolveActiveBackend(): CaptureBackend = Camera2Backend
}
