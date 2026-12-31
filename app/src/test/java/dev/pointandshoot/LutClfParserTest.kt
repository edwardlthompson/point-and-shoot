package dev.pointandshoot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.util.Locale

class LutClfParserTest {

    /**
     * Writes an n-cube CLF whose entry at (r, g, b) is (r, g, b) / (n-1) * [scale].
     * Entries are written with red outermost and blue innermost, so blue
     * varies fastest, matching the ACES reference generator.
     */
    private fun clf(
        n: Int,
        outDepth: String = "32f",
        scale: Double = 1.0,
        interp: String? = null,
        extraNodes: String = "",
        dim: String = "$n $n $n 3",
    ): String {
        val sb = StringBuilder()
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n")
        sb.append("<ProcessList id=\"test\" compCLFversion=\"3\">\n")
        sb.append("  <Description>test</Description>\n")
        sb.append("  <LUT3D inBitDepth=\"32f\" outBitDepth=\"$outDepth\"")
        if (interp != null) sb.append(" interpolation=\"$interp\"")
        sb.append(">\n")
        sb.append("    <Array dim=\"$dim\">\n")
        val denom = (n - 1).toDouble()
        for (r in 0 until n) for (g in 0 until n) for (b in 0 until n) {
            val rv = r / denom * scale
            val gv = g / denom * scale
            val bv = b / denom * scale
            sb.append(String.format(Locale.US, "      %.6f %.6f %.6f\n", rv, gv, bv))
        }
        sb.append("    </Array>\n")
        sb.append("  </LUT3D>\n")
        sb.append(extraNodes)
        sb.append("</ProcessList>\n")
        return sb.toString()
    }

    private fun assertRejected(text: String, prefix: String) {
        try {
            LutClfParser.parse(text)
            fail("expected rejection starting with '$prefix'")
        } catch (ex: IllegalArgumentException) {
            assertTrue("message was: ${ex.message}", ex.message.orEmpty().startsWith(prefix))
        }
    }

    @Test
    fun identityClf_parsesToIdentityLut_blueFastestOrder() {
        val lut = LutClfParser.parse(clf(17))
        assertEquals(17, lut.size)
        assertTrue(lut.isIdentity(1e-5f))
    }

    @Test
    fun blueFastestOrder_entryAfterFirstIsBlueStep() {
        // Under blue-fastest order the second written entry is (r=0, g=0, b=1).
        // A red-fastest reader would store red=1/16 there instead.
        val lut = LutClfParser.parse(clf(17))
        val idxB1 = ((1 * 17 + 0) * 17 + 0) * 3
        assertEquals(0f, lut.samples[idxB1], 1e-5f)
        assertEquals(1f / 16f, lut.samples[idxB1 + 2], 1e-5f)
    }

    @Test
    fun integerTenBit_isScaledToUnitRange() {
        val lut = LutClfParser.parse(clf(17, outDepth = "10i", scale = 1023.0))
        // Values were written as r/16*1023, so after /1023 the cube is identity within rounding.
        assertTrue(lut.isIdentity(1e-3f))
    }

    @Test
    fun interpolationAttribute_trilinearAndTetrahedralAccepted() {
        assertTrue(LutClfParser.parse(clf(17, interp = "trilinear")).isIdentity(1e-5f))
        assertTrue(LutClfParser.parse(clf(17, interp = "tetrahedral")).isIdentity(1e-5f))
    }

    @Test
    fun unknownInterpolation_isRejected() {
        assertRejected(clf(17, interp = "linear"), "clf unsupported interpolation")
    }

    @Test
    fun extraProcessNode_isRejectedNotDropped() {
        val matrix = "  <Matrix inBitDepth=\"32f\" outBitDepth=\"32f\"><Array dim=\"3 3\">1 0 0 0 1 0 0 0 1</Array></Matrix>\n"
        assertRejected(clf(17, extraNodes = matrix), "clf unsupported process node <Matrix>")
    }

    @Test
    fun doctype_isRefused() {
        val withDoctype = "<!DOCTYPE foo [<!ENTITY x SYSTEM \"file:///etc/passwd\">]>\n" + clf(17)
        assertRejected(withDoctype, "clf rejects DOCTYPE/ENTITY")
    }

    @Test
    fun unsupportedSize_isRejected() {
        assertRejected(clf(16, dim = "16 16 16 3"), "clf unsupported lut3d size 16")
    }

    @Test
    fun bodyCountMismatch_isRejected() {
        // Drop one entry line so the count is wrong but the XML stays well formed.
        val truncated = clf(17).replaceFirst(Regex("\n {6}[0-9.]+ [0-9.]+ [0-9.]+\n"), "\n")
        assertRejected(truncated, "clf body has")
    }

    @Test
    fun missingBitDepth_isRejected() {
        val text = clf(17).replace(" inBitDepth=\"32f\"", "")
        assertRejected(text, "clf header: LUT3D is missing inBitDepth")
    }

    @Test
    fun unknownOutBitDepth_isRejected() {
        assertRejected(clf(17, outDepth = "7i"), "clf unsupported outBitDepth")
    }

    @Test
    fun validator_sniffsClfAndAcceptsIt() {
        val text = clf(17)
        assertEquals(LutImportValidator.Format.Clf, LutImportValidator.sniffFormat(text))
        val result = LutImportValidator.validate(text)
        assertTrue(result is LutImportValidator.Result.Success)
    }

    @Test
    fun validator_mapsMultipleLutNodesToUnsupportedProcess() {
        val twoLuts = clf(17, extraNodes = "  <LUT3D inBitDepth=\"32f\" outBitDepth=\"32f\"><Array dim=\"17 17 17 3\">0</Array></LUT3D>\n")
        val result = LutImportValidator.validate(twoLuts)
        assertTrue(result is LutImportValidator.Result.Failure)
        assertEquals(
            LutImportValidator.FailureCategory.UnsupportedProcess,
            (result as LutImportValidator.Result.Failure).category,
        )
    }

    @Test
    fun storageBytes_clfIsStoredAsReadableCube() {
        val text = clf(17)
        val lut = (LutImportValidator.validate(text) as LutImportValidator.Result.Success).lut
        val stored = LutImportValidator.storageBytes(text.toByteArray(Charsets.UTF_8), lut, "grade")
        val reparsed = LutPipeline.parseCube(stored.toString(Charsets.UTF_8))
        assertEquals(17, reparsed.size)
        assertTrue(reparsed.isIdentity(1e-4f))
    }

    @Test
    fun storageBytes_cubeIsKeptByteForByte() {
        val cube = LutPipeline.serializeCube(Lut3D.identity(17), "id").toByteArray(Charsets.UTF_8)
        val lut = LutPipeline.parseCube(cube.toString(Charsets.UTF_8))
        assertTrue(LutImportValidator.storageBytes(cube, lut, "id").contentEquals(cube))
    }

    @Test
    fun stemOf_stripsKnownLutExtensions() {
        assertEquals("grade", ImportedLutStore.stemOf("grade.clf"))
        assertEquals("grade", ImportedLutStore.stemOf("grade.cube"))
        assertEquals("grade", ImportedLutStore.stemOf("grade.3dl"))
        assertEquals("grade", ImportedLutStore.stemOf("grade.spi3d"))
        assertEquals("grade.png", ImportedLutStore.stemOf("grade.png"))
        assertFalse(ImportedLutStore.stemOf("x.clf").endsWith(".clf"))
    }
}
