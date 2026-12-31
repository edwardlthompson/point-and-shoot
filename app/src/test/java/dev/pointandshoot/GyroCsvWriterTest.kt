package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Test

/** NEW-03: Gyroflow .gcsv layout (pure formatting). */
class GyroCsvWriterTest {
    @Test
    fun `header has identifier version scales and column row`() {
        val lines = GyroCsvWriter.header("pns").trimEnd().split('\n')
        assertEquals("GYROFLOW IMU LOG", lines[0])
        assertEquals("version,1.3", lines[1])
        assertEquals("tscale,0.001", lines[4])
        assertEquals("t,gx,gy,gz,ax,ay,az", lines.last())
    }

    @Test
    fun `row converts ns to ms and accel m per s2 to g`() {
        val row = GyroCsvWriter.row(
            GyroCsvWriter.Sample(
                timestampNs = 2_500_000_000L,
                gx = 0.1, gy = -0.2, gz = 0.3,
                ax = 0.0, ay = 0.0, az = 9.80665,
            ),
        )
        assertEquals("2500,0.100000,-0.200000,0.300000,0.000000,0.000000,1.000000", row)
    }

    @Test
    fun `format sorts samples by timestamp and comma in id is replaced`() {
        val a = GyroCsvWriter.Sample(2_000_000L, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0)
        val b = GyroCsvWriter.Sample(1_000_000L, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0)
        val out = GyroCsvWriter.format("a,b", listOf(a, b)).trimEnd().split('\n')
        assertEquals("id,a_b", out[2])
        assertEquals("1,0.000000,0.000000,0.000000,0.000000,0.000000,0.000000", out[8])
        assertEquals("2,0.000000,0.000000,0.000000,0.000000,0.000000,0.000000", out[9])
    }
}
