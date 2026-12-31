package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PreviewBatteryWattsTest {

    @Test
    fun `microamp times millivolt converts to watts`() {
        // 1.5 A at 4000 mV = 6 W
        assertEquals(6.0f, PreviewBatteryWatts.watts(1_500_000, 4_000)!!, 0.05f)
    }

    @Test
    fun `sign is ignored so charge and discharge conventions both read as draw`() {
        assertEquals(
            PreviewBatteryWatts.watts(-800_000, 3_900),
            PreviewBatteryWatts.watts(800_000, 3_900),
        )
    }

    @Test
    fun `missing inputs return null`() {
        assertNull(PreviewBatteryWatts.watts(null, 4_000))
        assertNull(PreviewBatteryWatts.watts(1_000_000, null))
    }

    @Test
    fun `zero current or non-positive voltage return null`() {
        assertNull(PreviewBatteryWatts.watts(0, 4_000))
        assertNull(PreviewBatteryWatts.watts(1_000_000, 0))
        assertNull(PreviewBatteryWatts.watts(1_000_000, -1))
    }

    @Test
    fun `implausible sensor values above the bound return null`() {
        // Integer.MIN_VALUE is what BatteryManager returns when the property is unsupported.
        assertNull(PreviewBatteryWatts.watts(Int.MIN_VALUE, 4_200))
    }

    @Test
    fun `format shows one decimal or dash`() {
        assertEquals("3.2 W", PreviewBatteryWatts.format(3.24f))
        assertEquals("—", PreviewBatteryWatts.format(null))
    }
}
