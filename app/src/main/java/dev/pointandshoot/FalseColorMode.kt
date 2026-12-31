package dev.pointandshoot

/**
 * Sprint **15.21** — preview false-color / zebra modes.
 */
enum class FalseColorMode(val storageId: String, val label: String) {
    Off("off", "Off"),
    ZebraOnly("zebra", "Zebra only"),
    FalseColor("false_color", "False color"),
    /** IMP-08 — stop-based -6..+6 zones from middle grey. Appended last (picker lists entries in order). */
    ElZone("el_zone", "EL Zone"),
    ;

    fun wantsZebra(): Boolean = this != Off

    /** True for any mode that draws the coarse tint grid (normal bands or EL Zone). */
    fun wantsFalseColor(): Boolean = this == FalseColor || this == ElZone

    /** True when the tint grid uses the EL Zone stop palette instead of the exposure bands. */
    fun wantsElZonePalette(): Boolean = this == ElZone

    /** QS tile short-press cycle: off → zebra → exposure bands → off. */
    fun cycleNext(): FalseColorMode =
        when (this) {
            Off -> ZebraOnly
            ZebraOnly -> FalseColor
            FalseColor -> Off
            ElZone -> Off
        }

    companion object {
        fun fromStorage(id: String?): FalseColorMode =
            entries.firstOrNull { it.storageId == id } ?: Off
    }
}
