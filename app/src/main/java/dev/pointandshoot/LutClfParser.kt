@file:Suppress("MagicNumber")

package dev.pointandshoot

import org.w3c.dom.Element
import org.w3c.dom.Node
import java.io.ByteArrayInputStream
import javax.xml.parsers.DocumentBuilderFactory

/**
 * Academy Common LUT Format (`.clf`) reader for IMP-27.
 *
 * Scope is deliberately narrow so every accepted file maps onto a [Lut3D]
 * with the same semantics as a `.cube` import:
 *
 *   * The `ProcessList` must contain exactly one `LUT3D` node. `Description`,
 *     `Info` and `Metadata` children are ignored. Any other process node
 *     (Matrix, Range, LUT1D, ...) is rejected rather than silently dropped,
 *     because dropping it would change the colours.
 *   * `dim="N N N 3"` with N in [Lut3D.SUPPORTED_SIZES].
 *   * `interpolation` is optional and may be `trilinear` or `tetrahedral`
 *     (the app applies its own interpolation choice, so the attribute is
 *     accepted but not stored).
 *   * Integer bit depths are scaled to [0, 1] using `outBitDepth`
 *     (`8i`=255, `10i`=1023, `12i`=4095, `16i`=65535); float depths (`16f`,
 *     `32f`) are used as-is.
 *   * DOCTYPE and ENTITY declarations are refused before parsing (no
 *     external entity resolution).
 *
 * Entry order: the CLF spec LUT3D section says the array holds entries "with
 * the third component index changing fastest". The ACES reference generator
 * (`ampas/CLF` `python/aces/clf/LUT3D.py`) writes the innermost loop over the
 * blue index, so blue varies fastest, then green, then red. This parser
 * follows that. The stored [Lut3D] is red-fastest (see [Lut3D]), so values
 * are re-indexed while reading.
 *
 * Errors are `IllegalArgumentException` with messages starting `clf ...`.
 * [LutImportValidator] maps those to its failure categories. No Android
 * imports, so this is JVM-testable.
 */
object LutClfParser {

    private val ALLOWED_PROCESS_METADATA = setOf("Description", "Info", "Metadata")

    fun parse(text: String): Lut3D {
        require(!text.contains("<!DOCTYPE", ignoreCase = true) && !text.contains("<!ENTITY", ignoreCase = true)) {
            "clf rejects DOCTYPE/ENTITY declarations"
        }
        val root = parseDocument(text)
        require(root.tagName == "ProcessList") {
            "clf header: root element must be ProcessList (was ${root.tagName})"
        }
        val lutNodes = mutableListOf<Element>()
        for (child in childElements(root)) {
            require(child.tagName == "LUT3D" || child.tagName in ALLOWED_PROCESS_METADATA) {
                "clf unsupported process node <${child.tagName}>: only a single LUT3D is supported"
            }
            if (child.tagName == "LUT3D") lutNodes.add(child)
        }
        require(lutNodes.isNotEmpty()) { "clf header: ProcessList has no LUT3D node" }
        require(lutNodes.size == 1) { "clf unsupported: ProcessList has ${lutNodes.size} LUT3D nodes (expected 1)" }
        return parseLut3dNode(lutNodes.single())
    }

    private fun parseDocument(text: String): Element {
        val factory = DocumentBuilderFactory.newInstance()
        factory.isNamespaceAware = false
        factory.isExpandEntityReferences = false
        val doc = try {
            factory.newDocumentBuilder().parse(ByteArrayInputStream(text.toByteArray(Charsets.UTF_8)))
        } catch (ex: org.xml.sax.SAXException) {
            throw IllegalArgumentException("clf header: XML is malformed (${ex.message})", ex)
        } catch (ex: java.io.IOException) {
            throw IllegalArgumentException("clf header: XML could not be read (${ex.message})", ex)
        }
        return doc.documentElement
    }

    private fun parseLut3dNode(node: Element): Lut3D {
        val outDepth = node.getAttribute("outBitDepth")
        require(outDepth.isNotEmpty()) { "clf header: LUT3D is missing outBitDepth" }
        require(node.hasAttribute("inBitDepth")) { "clf header: LUT3D is missing inBitDepth" }
        val interp = node.getAttribute("interpolation")
        require(interp.isEmpty() || interp == "trilinear" || interp == "tetrahedral") {
            "clf unsupported interpolation \"$interp\" (use trilinear or tetrahedral)"
        }
        val scale = scaleFor(outDepth)

        val arrays = childElements(node).filter { it.tagName == "Array" }
        require(arrays.size == 1) { "clf header: LUT3D must contain exactly one Array (found ${arrays.size})" }
        val array = arrays.single()
        val dim = array.getAttribute("dim").trim().split(Regex("\\s+"))
        require(dim.size == 4 && dim[3] == "3" && dim[0] == dim[1] && dim[1] == dim[2]) {
            "clf header: Array dim must be \"N N N 3\" (was \"${array.getAttribute("dim")}\")"
        }
        val size = dim[0].toIntOrNull() ?: 0
        require(size in Lut3D.SUPPORTED_SIZES) {
            "clf unsupported lut3d size ${dim[0]} (supported: ${Lut3D.SUPPORTED_SIZES})"
        }

        val tokens = array.textContent.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        val expected = size * size * size * 3
        require(tokens.size == expected) {
            "clf body has ${tokens.size} values, expected $expected for size $size"
        }
        val values = FloatArray(expected) { i -> parseEntry(tokens[i]) / scale }

        // CLF flat order: red slowest, blue fastest. Lut3D storage: red fastest.
        val samples = FloatArray(expected)
        var p = 0
        for (r in 0 until size) {
            for (g in 0 until size) {
                for (b in 0 until size) {
                    val dst = ((b * size + g) * size + r) * 3
                    samples[dst] = values[p]
                    samples[dst + 1] = values[p + 1]
                    samples[dst + 2] = values[p + 2]
                    p += 3
                }
            }
        }
        return Lut3D(size, samples)
    }

    private fun parseEntry(token: String): Float {
        val value = token.toFloatOrNull()
        require(value != null) { "clf body value is not a float: $token" }
        return value
    }

    /** Divisor that maps an `outBitDepth` code to [0, 1] values. */
    internal fun scaleFor(outBitDepth: String): Float = when (outBitDepth) {
        "8i" -> 255f
        "10i" -> 1023f
        "12i" -> 4095f
        "16i" -> 65535f
        "16f", "32f" -> 1f
        else -> throw IllegalArgumentException("clf unsupported outBitDepth \"$outBitDepth\"")
    }

    private fun childElements(parent: Element): List<Element> {
        val out = mutableListOf<Element>()
        val nodes = parent.childNodes
        for (i in 0 until nodes.length) {
            val n: Node = nodes.item(i)
            if (n.nodeType == Node.ELEMENT_NODE) out.add(n as Element)
        }
        return out
    }
}
