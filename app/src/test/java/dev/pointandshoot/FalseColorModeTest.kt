package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FalseColorModeTest {
    @Test
    fun cycleNext_rotatesThroughModes() {
        assertEquals(FalseColorMode.ZebraOnly, FalseColorMode.Off.cycleNext())
        assertEquals(FalseColorMode.FalseColor, FalseColorMode.ZebraOnly.cycleNext())
        assertEquals(FalseColorMode.Off, FalseColorMode.FalseColor.cycleNext())
    }

    @Test
    fun elZone_isAppendedAndUsesStopPalette() {
        assertEquals(FalseColorMode.ElZone, FalseColorMode.entries.last())
        assertEquals(FalseColorMode.ElZone, FalseColorMode.fromStorage("el_zone"))
        assertTrue(FalseColorMode.ElZone.wantsFalseColor())
        assertTrue(FalseColorMode.ElZone.wantsElZonePalette())
        assertFalse(FalseColorMode.FalseColor.wantsElZonePalette())
        assertFalse(FalseColorMode.Off.wantsFalseColor())
    }

    @Test
    fun unknownStorageFallsBackToOff() {
        assertEquals(FalseColorMode.Off, FalseColorMode.fromStorage("nope"))
    }
}
