package com.example.ui.components

import android.content.Context
import android.content.res.Resources
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapConfig
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Shared downsampling buckets so preloads and composables always hit the exact same LRU cache key.
 */
object ImageDecodeBuckets {
    const val THUMB_WIDTH_PX = 240
    const val BANNER_WIDTH_PX = 760
    const val STORY_FULL_WIDTH_PX = 1080
}

/**
 * In-memory downsampled bitmap cache for instant 144fps scrolling and zero main-thread image jank.
 */
private object DrawableBitmapCache {
    private val maxCacheKb: Int = ((Runtime.getRuntime().maxMemory() / 1024L) / 8L)
        .toInt()
        .coerceIn(10 * 1024, 36 * 1024)

    private val cache = object : LruCache<String, ImageBitmap>(maxCacheKb) {
        override fun sizeOf(key: String, value: ImageBitmap): Int {
            val bytesPerPixel = if (value.config == ImageBitmapConfig.Rgb565) 2L else 4L
            return ((value.width * value.height * bytesPerPixel) / 1024L).toInt().coerceAtLeast(1)
        }
    }

    fun get(resId: Int, targetWidthPx: Int): ImageBitmap? =
        cache.get("${resId}_$targetWidthPx")

    fun put(resId: Int, targetWidthPx: Int, bitmap: ImageBitmap) {
        cache.put("${resId}_$targetWidthPx", bitmap)
    }

    private val inFlightLocks = java.util.concurrent.ConcurrentHashMap<String, Any>()

    fun decodeDownsampled(
        resources: Resources,
        @DrawableRes resId: Int,
        targetWidthPx: Int
    ): ImageBitmap? {
        get(resId, targetWidthPx)?.let { return it }
        val key = "${resId}_$targetWidthPx"
        val lock = inFlightLocks.computeIfAbsent(key) { Any() }
        return synchronized(lock) {
            get(resId, targetWidthPx)?.let { return@synchronized it }
            val result = runCatching {
                val boundsOpts = BitmapFactory.Options().apply {
                    inJustDecodeBounds = true
                }
                BitmapFactory.decodeResource(resources, resId, boundsOpts)
                val srcWidth = boundsOpts.outWidth.coerceAtLeast(1)
                var sampleSize = 1
                while (srcWidth / (sampleSize * 2) >= targetWidthPx) {
                    sampleSize *= 2
                }
                val decodeOpts = BitmapFactory.Options().apply {
                    inSampleSize = sampleSize
                    inPreferredConfig = android.graphics.Bitmap.Config.RGB_565
                    inMutable = false
                }
                val rawBitmap = BitmapFactory.decodeResource(resources, resId, decodeOpts)
                // Warm GPU texture upload off main thread so 144Hz frames never stall on first draw
                rawBitmap?.prepareToDraw()
                val decoded = rawBitmap?.asImageBitmap()
                if (decoded != null) {
                    put(resId, targetWidthPx, decoded)
                }
                decoded
            }.getOrNull()
            inFlightLocks.remove(key, lock)
            result
        }
    }
}

/**
 * High-performance asynchronous drawable renderer:
 * - Hits in-memory LRU cache synchronously (0ms) when already decoded.
 * - Updates cleanly whenever [drawableRes] or [targetWidthPx] changes (no stale-bitmap lock!).
 * - Decodes and GPU-warms off the main thread on `Dispatchers.IO` with exact `inSampleSize`
 *   downsampling and RGB_565 for rock-solid 144Hz scrolling.
 */
@Composable
fun FastDrawableImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String?,
    targetWidthPx: Int,
    modifier: Modifier = Modifier,
    placeholderColor: Color = Color.Transparent,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center,
    alpha: Float = 1f,
    colorFilter: ColorFilter? = null
) {
    val context = LocalContext.current
    val cached = remember(drawableRes, targetWidthPx) {
        DrawableBitmapCache.get(drawableRes, targetWidthPx)
    }
    val bitmap by produceState<ImageBitmap?>(
        initialValue = cached,
        key1 = drawableRes,
        key2 = targetWidthPx
    ) {
        val hit = DrawableBitmapCache.get(drawableRes, targetWidthPx)
        if (hit != null) {
            value = hit
        } else {
            value = null
            value = withContext(Dispatchers.IO) {
                DrawableBitmapCache.decodeDownsampled(
                    resources = context.resources,
                    resId = drawableRes,
                    targetWidthPx = targetWidthPx
                )
            }
        }
    }

    val readyBitmap = cached ?: bitmap
    if (readyBitmap != null) {
        Image(
            bitmap = readyBitmap,
            contentDescription = contentDescription,
            contentScale = contentScale,
            alignment = alignment,
            alpha = alpha,
            colorFilter = colorFilter,
            modifier = modifier
        )
    } else {
        Box(modifier = modifier.background(placeholderColor))
    }
}

/**
 * Silently warms the downsampled in-memory LRU cache on [Dispatchers.IO] so opening
 * a story chapter displays full-bleed artwork on the very first frame.
 */
suspend fun preloadDrawable(
    context: Context,
    @DrawableRes drawableRes: Int,
    targetWidthPx: Int
) {
    if (DrawableBitmapCache.get(drawableRes, targetWidthPx) != null) return
    withContext(Dispatchers.IO) {
        DrawableBitmapCache.decodeDownsampled(
            resources = context.resources,
            resId = drawableRes,
            targetWidthPx = targetWidthPx
        )
    }
}
