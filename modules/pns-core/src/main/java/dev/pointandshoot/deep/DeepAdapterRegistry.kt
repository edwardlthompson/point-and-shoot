package dev.pointandshoot.deep

/**
 * Data-only registry and discovery helper for optional out-of-tree Deep Adapter companions.
 *
 * Strictly discovery-only: no Camera3 compile-time dependency, no private HAL binds, and
 * never blocks Camera2 capture when absent or unsupported.
 */
object DeepAdapterRegistry {
    data class Entry(
        val id: String,
        val displayName: String,
        val adapterPackage: String,
        val minAdapterVersionCode: Long,
        val installUrl: String,
        val manufacturers: Set<String> = emptySet(),
        val models: Set<String> = emptySet(),
        val devicePrefixes: Set<String> = emptySet(),
    )

    val entries: List<Entry> =
        listOf(
            Entry(
                id = "op13",
                displayName = "Deep Adapter (OnePlus 13)",
                adapterPackage = "dev.pointandshoot.deep.op13",
                minAdapterVersionCode = 1L,
                installUrl = "https://github.com/edwardlthompson/point-and-shoot/releases",
                manufacturers = setOf("oneplus"),
                models = setOf("cph2653", "cph2655", "pjz110"),
                devicePrefixes = setOf("op5d", "dodge"),
            ),
        )

    fun matchDevice(
        manufacturer: String,
        model: String,
        device: String,
    ): Entry? {
        val mfg = manufacturer.trim().lowercase()
        val mdl = model.trim().lowercase()
        val dev = device.trim().lowercase()
        return entries.firstOrNull { entry ->
            val mfgOk = entry.manufacturers.isEmpty() || mfg in entry.manufacturers
            val modelMatch = mdl.isNotEmpty() && mdl in entry.models
            val devMatch = dev.isNotEmpty() && entry.devicePrefixes.any { dev.startsWith(it) }
            mfgOk && (modelMatch || devMatch)
        }
    }
}

sealed interface DeepAdapterDiscoveryState {
    data object UnsupportedDevice : DeepAdapterDiscoveryState

    data class InstallRecommended(val entry: DeepAdapterRegistry.Entry) : DeepAdapterDiscoveryState

    data class UpdateRecommended(
        val entry: DeepAdapterRegistry.Entry,
        val installedVersionCode: Long,
    ) : DeepAdapterDiscoveryState

    data class Ready(
        val entry: DeepAdapterRegistry.Entry,
        val installedVersionCode: Long,
    ) : DeepAdapterDiscoveryState
}

object DeepAdapterDiscovery {
    fun inspect(
        entry: DeepAdapterRegistry.Entry?,
        installedVersionCodeProvider: (packageName: String) -> Long?,
    ): DeepAdapterDiscoveryState {
        if (entry == null) return DeepAdapterDiscoveryState.UnsupportedDevice
        val installed = installedVersionCodeProvider(entry.adapterPackage)
        return when {
            installed == null -> DeepAdapterDiscoveryState.InstallRecommended(entry)
            installed < entry.minAdapterVersionCode ->
                DeepAdapterDiscoveryState.UpdateRecommended(entry, installed)
            else -> DeepAdapterDiscoveryState.Ready(entry, installed)
        }
    }
}
