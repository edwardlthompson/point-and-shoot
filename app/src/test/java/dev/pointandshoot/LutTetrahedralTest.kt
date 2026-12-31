package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class LutTetrahedralTest {

    private fun apply(lut: Lut3D, r: Float, g: Float, b: Float): FloatArray {
        val out = FloatArray(3)
        LutPipeline.applyTetrahedralInto(r, g, b, lut, out, 0)
        return out
    }

    @Test
    fun `identity LUT is a no-op at random points`() {
        val lut = Lut3D.identity(17)
        val rnd = Random(42)
        repeat(500) {
            val r = rnd.nextFloat()
            val g = rnd.nextFloat()
            val b = rnd.nextFloat()
            val out = apply(lut, r, g, b)
            assertEquals("r at ($r,$g,$b)", r, out[0], 1e-5f)
            assertEquals("g at ($r,$g,$b)", g, out[1], 1e-5f)
            assertEquals("b at ($r,$g,$b)", b, out[2], 1e-5f)
        }
    }

    @Test
    fun `affine LUT is reproduced exactly between lattice points`() {
        // Any affine function is exactly reproduced by tetrahedral interpolation.
        val size = 17
        val s = FloatArray(size * size * size * 3)
        val denom = (size - 1).toFloat()
        for (b in 0 until size) for (g in 0 until size) for (r in 0 until size) {
            val idx = ((b * size + g) * size + r) * 3
            val rf = r / denom
            val gf = g / denom
            val bf = b / denom
            s[idx] = 0.2f + 0.5f * rf + 0.1f * gf
            s[idx + 1] = 0.1f + 0.3f * gf + 0.2f * bf
            s[idx + 2] = 0.4f * bf + 0.1f * rf
        }
        val lut = Lut3D(size, s)
        val rnd = Random(7)
        repeat(300) {
            val r = rnd.nextFloat()
            val g = rnd.nextFloat()
            val b = rnd.nextFloat()
            val out = apply(lut, r, g, b)
            assertEquals(0.2f + 0.5f * r + 0.1f * g, out[0], 1e-4f)
            assertEquals(0.1f + 0.3f * g + 0.2f * b, out[1], 1e-4f)
            assertEquals(0.4f * b + 0.1f * r, out[2], 1e-4f)
        }
    }

    @Test
    fun `agrees with trilinear at lattice corners`() {
        val lut = Lut3D.identity(17)
        for (corner in 0 until 8) {
            val r = (corner shr 2 and 1).toFloat()
            val g = (corner shr 1 and 1).toFloat()
            val b = (corner and 1).toFloat()
            val tet = apply(lut, r, g, b)
            val tri = LutPipeline.applyTrilinear(floatArrayOf(r, g, b), lut)
            for (ch in 0..2) assertEquals(tri[ch], tet[ch], 1e-6f)
        }
    }

    @Test
    fun `output is clamped to the unit cube for out-of-range input`() {
        val lut = Lut3D.identity(33)
        val out = apply(lut, -0.5f, 1.5f, 0.5f)
        assertEquals(0f, out[0], 1e-6f)
        assertEquals(1f, out[1], 1e-6f)
        assertEquals(0.5f, out[2], 1e-5f)
    }

    @Test
    fun `writes at the requested offset and leaves other slots alone`() {
        val lut = Lut3D.identity(17)
        val out = FloatArray(6) { -9f }
        LutPipeline.applyTetrahedralInto(0.25f, 0.5f, 0.75f, lut, out, offset = 3)
        assertEquals(-9f, out[0], 0f)
        assertEquals(0.25f, out[3], 1e-5f)
        assertEquals(0.5f, out[4], 1e-5f)
        assertEquals(0.75f, out[5], 1e-5f)
        assertTrue(out.take(3).all { it == -9f })
    }
}
