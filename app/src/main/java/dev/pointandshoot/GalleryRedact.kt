@file:Suppress("MagicNumber")

package dev.pointandshoot

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PointF
import android.graphics.RectF
import android.media.FaceDetector
import android.net.Uri
import android.os.Build
import android.provider.MediaStore

/** Blur/box face and user-targeted regions on a JPEG copy, then share. Never edits DNG. */
object GalleryRedact {
    data class Box(val left: Float, val top: Float, val right: Float, val bottom: Float)

    private const val MIN_BOX_SPAN = 0.01f
    private const val MAX_DETECTED_FACES = 12

    fun normalizeBox(box: Box): Box? {
        val l = minOf(box.left, box.right).coerceIn(0f, 1f)
        val r = maxOf(box.left, box.right).coerceIn(0f, 1f)
        val t = minOf(box.top, box.bottom).coerceIn(0f, 1f)
        val b = maxOf(box.top, box.bottom).coerceIn(0f, 1f)
        if (r - l < MIN_BOX_SPAN || b - t < MIN_BOX_SPAN) return null
        return Box(left = l, top = t, right = r, bottom = b)
    }

    fun normalizeBoxes(boxes: List<Box>): List<Box> = boxes.mapNotNull(::normalizeBox)

    fun faceBoxFromEyes(
        midX: Float,
        midY: Float,
        eyeDist: Float,
        width: Int,
        height: Int,
    ): Box? {
        if (width <= 0 || height <= 0 || eyeDist <= 0f) return null
        val halfW = eyeDist * 1.15f
        val topPad = eyeDist * 1.1f
        val bottomPad = eyeDist * 1.55f
        return normalizeBox(
            Box(
                left = (midX - halfW) / width,
                top = (midY - topPad) / height,
                right = (midX + halfW) / width,
                bottom = (midY + bottomPad) / height,
            ),
        )
    }

    fun detectFacesInBitmap(bmp: Bitmap): List<Box> {
        if (bmp.width < 2 || bmp.height < 2) return emptyList()
        // FaceDetector requires even width and RGB_565.
        val evenWidth = bmp.width and 1.inv()
        val working =
            if (bmp.config == Bitmap.Config.RGB_565 && bmp.width == evenWidth) {
                bmp
            } else {
                val cropped = Bitmap.createBitmap(bmp, 0, 0, evenWidth, bmp.height)
                val converted = cropped.copy(Bitmap.Config.RGB_565, false)
                if (cropped !== bmp) cropped.recycle()
                converted
            }
        return try {
            val faces = arrayOfNulls<FaceDetector.Face>(MAX_DETECTED_FACES)
            val count = FaceDetector(working.width, working.height, MAX_DETECTED_FACES).findFaces(working, faces)
            val mid = PointF()
            buildList {
                for (i in 0 until count) {
                    val face = faces[i] ?: continue
                    face.getMidPoint(mid)
                    faceBoxFromEyes(mid.x, mid.y, face.eyesDistance(), working.width, working.height)?.let(::add)
                }
            }
        } finally {
            if (working !== bmp) working.recycle()
        }
    }

    suspend fun detectFaces(context: Context, source: Uri): List<Box> {
        val bmp = loadGalleryThumbnail(context, source, 1280) ?: return emptyList()
        return try {
            detectFacesInBitmap(bmp)
        } finally {
            bmp.recycle()
        }
    }

    suspend fun redactCopy(context: Context, source: Uri, boxes: List<Box>, displayName: String): Uri? {
        val validBoxes = normalizeBoxes(boxes)
        if (validBoxes.isEmpty()) return null
        val bmp = loadGalleryThumbnail(context, source, 2048) ?: return null
        val out = bmp.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(out)
        val paint =
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(235, 20, 20, 20)
                style = Paint.Style.FILL
            }
        validBoxes.forEach { box ->
            canvas.drawRoundRect(
                RectF(
                    box.left * out.width,
                    box.top * out.height,
                    box.right * out.width,
                    box.bottom * out.height,
                ),
                12f,
                12f,
                paint,
            )
        }
        val values =
            ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, "redact_${displayName.substringBeforeLast('.')}.jpg")
                put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
                if (Build.VERSION.SDK_INT >= 29) {
                    put(MediaStore.MediaColumns.RELATIVE_PATH, PnsDcimPaths.RELATIVE_PATH)
                }
            }
        val uri = context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
        uri?.let {
            context.contentResolver.openOutputStream(it)?.use { stream ->
                out.compress(Bitmap.CompressFormat.JPEG, 90, stream)
            }
        }
        if (out !== bmp) out.recycle()
        bmp.recycle()
        return uri
    }
}
