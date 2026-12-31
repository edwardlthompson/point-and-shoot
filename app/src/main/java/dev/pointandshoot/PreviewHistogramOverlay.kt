package dev.pointandshoot

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import kotlin.math.max as kotlinMax

/**
 * Small histogram (256 bins) over the preview.
 *
 * - When [rgbBins] is null: renders [bins] as a white luma waveform (original behaviour).
 * - Sprint 13.9: When [rgbBins] is non-null, renders three overlapping colour channels
 *   (R red, G green, B blue) at reduced alpha so they blend naturally.
 *   [bins] luma waveform is still drawn underneath as a dim white reference.
 */
@Composable
fun PreviewHistogramOverlay(
    bins: IntArray?,
    modifier: Modifier = Modifier,
    rgbBins: PreviewLumaHistogram.RgbHistogramBins? = null,
) {
    if (bins == null || bins.size != PreviewLumaHistogram.BIN_COUNT) return
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas
        val barW = kotlinMax(w / PreviewLumaHistogram.BIN_COUNT, 1f)

        if (rgbBins != null) {
            // RGB mode: find a shared normalisation max across all three channels so relative
            // channel weights are preserved, then draw luma as a dim reference underneath.
            val lumaMax = bins.maxOrNull()?.coerceAtLeast(1) ?: 1
            val rgbMax = kotlinMax(
                kotlinMax(rgbBins.r.maxOrNull() ?: 0, rgbBins.g.maxOrNull() ?: 0),
                rgbBins.b.maxOrNull() ?: 0,
            ).coerceAtLeast(1)

            // Dim luma reference
            for (i in 0 until PreviewLumaHistogram.BIN_COUNT) {
                val c = bins[i]
                if (c <= 0) continue
                val bh = (c.toFloat() / lumaMax) * h * 0.88f
                drawRect(
                    color = Color.White.copy(alpha = 0.18f),
                    topLeft = Offset(i * barW, h - bh),
                    size = Size(barW.coerceAtLeast(1f), bh),
                )
            }
            // R channel
            for (i in 0 until PreviewLumaHistogram.BIN_COUNT) {
                val c = rgbBins.r[i]
                if (c <= 0) continue
                val bh = (c.toFloat() / rgbMax) * h * 0.88f
                drawRect(
                    color = Color(1f, 0.18f, 0.18f, 0.72f),
                    topLeft = Offset(i * barW, h - bh),
                    size = Size(barW.coerceAtLeast(1f), bh),
                )
            }
            // G channel
            for (i in 0 until PreviewLumaHistogram.BIN_COUNT) {
                val c = rgbBins.g[i]
                if (c <= 0) continue
                val bh = (c.toFloat() / rgbMax) * h * 0.88f
                drawRect(
                    color = Color(0.18f, 1f, 0.35f, 0.60f),
                    topLeft = Offset(i * barW, h - bh),
                    size = Size(barW.coerceAtLeast(1f), bh),
                )
            }
            // B channel
            for (i in 0 until PreviewLumaHistogram.BIN_COUNT) {
                val c = rgbBins.b[i]
                if (c <= 0) continue
                val bh = (c.toFloat() / rgbMax) * h * 0.88f
                drawRect(
                    color = Color(0.18f, 0.55f, 1f, 0.72f),
                    topLeft = Offset(i * barW, h - bh),
                    size = Size(barW.coerceAtLeast(1f), bh),
                )
            }
            // IMP-09: Per-channel R/G/B highlight clip traffic-light dots (top-right inside histogram).
            val clipFlags = PreviewLumaHistogram.computeChannelClipFlags(rgbBins)
            val dotRadius = (h * ClipDotLayout.RADIUS_HEIGHT_FRACTION).coerceIn(ClipDotLayout.RADIUS_MIN_PX, ClipDotLayout.RADIUS_MAX_PX)
            val dotGap = dotRadius * ClipDotLayout.GAP_FACTOR
            val baseX = w - dotRadius * ClipDotLayout.INSET_FACTOR
            val dotY = dotRadius * ClipDotLayout.INSET_FACTOR
            drawCircle(
                color = ClipDotLayout.RED.copy(alpha = if (clipFlags.redClipped) ClipDotLayout.ON_ALPHA else ClipDotLayout.OFF_ALPHA),
                radius = dotRadius,
                center = Offset(baseX - dotGap * 2f, dotY),
            )
            drawCircle(
                color = ClipDotLayout.GREEN.copy(alpha = if (clipFlags.greenClipped) ClipDotLayout.ON_ALPHA else ClipDotLayout.OFF_ALPHA),
                radius = dotRadius,
                center = Offset(baseX - dotGap, dotY),
            )
            drawCircle(
                color = ClipDotLayout.BLUE.copy(alpha = if (clipFlags.blueClipped) ClipDotLayout.ON_ALPHA else ClipDotLayout.OFF_ALPHA),
                radius = dotRadius,
                center = Offset(baseX, dotY),
            )
        } else {
            // Luma-only mode (original behaviour)
            val maxCount = bins.maxOrNull()?.coerceAtLeast(1) ?: 1
            for (i in 0 until PreviewLumaHistogram.BIN_COUNT) {
                val c = bins[i]
                if (c <= 0) continue
                val bh = (c.toFloat() / maxCount.toFloat()) * h * 0.88f
                drawRect(
                    color = Color.White.copy(alpha = 0.58f),
                    topLeft = Offset(i * barW, h - bh),
                    size = Size(barW.coerceAtLeast(1f), bh),
                )
            }
        }
    }
}

/** Layout and colour constants for the R/G/B highlight-clip dots (IMP-09). */
@Suppress("MagicNumber") // colour and layout constants are the point of this object
private object ClipDotLayout {
    const val RADIUS_HEIGHT_FRACTION = 0.08f
    const val RADIUS_MIN_PX = 2.5f
    const val RADIUS_MAX_PX = 5f
    const val GAP_FACTOR = 2.8f
    const val INSET_FACTOR = 1.5f
    const val ON_ALPHA = 0.95f
    const val OFF_ALPHA = 0.22f
    val RED = Color(1f, 0.22f, 0.22f)
    val GREEN = Color(0.22f, 1f, 0.40f)
    val BLUE = Color(0.25f, 0.62f, 1f)
}
