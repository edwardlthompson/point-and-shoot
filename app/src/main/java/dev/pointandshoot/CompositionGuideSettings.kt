package dev.pointandshoot

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

/** XPan 65:24 width ÷ height (≈2.708). */
private const val XPAN_65_24_WIDTH_OVER_HEIGHT = 65f / 24f

/** 16:9 landscape and 9:16 portrait width ÷ height (IMP-17). */
private const val LANDSCAPE_16_9_WIDTH_OVER_HEIGHT = 16f / 9f
private const val PORTRAIT_9_16_WIDTH_OVER_HEIGHT = 9f / 16f

/**
 * Width ÷ height of the visible crop guide box.
 *
 * Persisted by **ordinal** ([CompositionGuideSettings.save]): new entries MUST be appended
 * at the end so existing users keep their stored guide.
 */
enum class CropGuideAspect(
    val label: String,
    val widthOverHeight: Float,
    /** Second frame drawn at the same time (IMP-17); 0 = none. */
    val pairedWidthOverHeight: Float = 0f,
) {
    OFF("Off", 0f),
    R1_1("1 : 1", 1f),
    R4_3("4 : 3", 4f / 3f),
    R3_2("3 : 2", 3f / 2f),
    R16_9("16 : 9", 16f / 9f),
    R235_1("2.39 : 1", 2.39f),
    R9_16("9 : 16", 9f / 16f),
    /** XPan panoramic 65:24 (IMP-17). Appended last — do not reorder. */
    R65_24("65 : 24", XPAN_65_24_WIDTH_OVER_HEIGHT),
    /** IMP-17 — 16:9 landscape and 9:16 portrait frames at once. Appended last — do not reorder. */
    DUAL_16_9_9_16("16 : 9 + 9 : 16", LANDSCAPE_16_9_WIDTH_OVER_HEIGHT, PORTRAIT_9_16_WIDTH_OVER_HEIGHT),
    ;

    fun next(): CropGuideAspect = entries[(ordinal + 1) % entries.size]
}

/** Pure crop-guide box math (IMP-17); no Compose or Android types, so it is unit-testable. */
object CropGuideGeometry {
    data class Box(val left: Float, val top: Float, val right: Float, val bottom: Float) {
        val width: Float get() = right - left
        val height: Float get() = bottom - top
    }

    /** Largest centred box of the given width ÷ height inside a w×h viewport. */
    fun fittedBox(w: Float, h: Float, widthOverHeight: Float): Box {
        val boxW: Float
        val boxH: Float
        if (w / h > widthOverHeight) {
            boxH = h
            boxW = h * widthOverHeight
        } else {
            boxW = w
            boxH = w / widthOverHeight
        }
        val left = (w - boxW) / 2f
        val top = (h - boxH) / 2f
        return Box(left, top, left + boxW, top + boxH)
    }

    /** Frames to draw for [aspect]: primary first, then the optional paired frame. Empty when OFF. */
    fun boxesFor(aspect: CropGuideAspect, w: Float, h: Float): List<Box> {
        if (aspect == CropGuideAspect.OFF || aspect.widthOverHeight <= 0f) return emptyList()
        if (w <= 0f || h <= 0f) return emptyList()
        val primary = fittedBox(w, h, aspect.widthOverHeight)
        return if (aspect.pairedWidthOverHeight > 0f) {
            listOf(primary, fittedBox(w, h, aspect.pairedWidthOverHeight))
        } else {
            listOf(primary)
        }
    }
}

enum class GridOverlayMode(val label: String) {
    OFF("Off"),
    RULE_OF_THIRDS("Rule of thirds"),
    GOLDEN_RATIO_LINES("Golden ratio"),
    GOLDEN_SPIRAL("Golden spiral"),
    DIAGONALS("Diagonals"),
    SQUARE_3X3("3 × 3 grid"),
    ;

    fun next(): GridOverlayMode = entries[(ordinal + 1) % entries.size]
}

data class CompositionGuideSettings(
    val cropGuide: CropGuideAspect = CropGuideAspect.OFF,
    val gridMode: GridOverlayMode = GridOverlayMode.OFF,
) {
    companion object {
        const val PREFS_NAME = "pns_composition_guides"

        private const val KEY_CROP = "crop_guide"
        private const val KEY_GRID = "grid_mode"

        fun load(context: Context): CompositionGuideSettings {
            val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val defaults = CompositionGuideSettings()
            val cropOrd = prefs.getInt(KEY_CROP, defaults.cropGuide.ordinal)
            val gridOrd = prefs.getInt(KEY_GRID, defaults.gridMode.ordinal)
            return CompositionGuideSettings(
                cropGuide = CropGuideAspect.entries.getOrElse(cropOrd) { CropGuideAspect.OFF },
                gridMode = GridOverlayMode.entries.getOrElse(gridOrd) { GridOverlayMode.OFF },
            )
        }

        fun save(context: Context, value: CompositionGuideSettings) {
            context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
                .putInt(KEY_CROP, value.cropGuide.ordinal)
                .putInt(KEY_GRID, value.gridMode.ordinal)
                .apply()
        }
    }
}

@Composable
fun rememberCompositionGuideSettings(): CompositionGuideSettingsState {
    val context = LocalContext.current
    var current by remember { mutableStateOf(CompositionGuideSettings.load(context)) }

    LaunchedEffect(Unit) {
        current = CompositionGuideSettings.load(context)
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, context) {
        val observer =
            LifecycleEventObserver { _, event ->
                if (event == Lifecycle.Event.ON_RESUME) {
                    current = CompositionGuideSettings.load(context)
                }
            }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    return remember(current) {
        CompositionGuideSettingsState(
            current = current,
            update = { next ->
                CompositionGuideSettings.save(context, next)
                current = next
            },
        )
    }
}

class CompositionGuideSettingsState(
    val current: CompositionGuideSettings,
    val update: (CompositionGuideSettings) -> Unit,
)
