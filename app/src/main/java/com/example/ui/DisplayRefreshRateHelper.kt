package com.example.ui

import android.app.Activity
import android.os.Build
import android.view.Display
import android.view.Window
import kotlin.math.abs

/**
 * Configures the Activity window for ultra-smooth 144Hz rendering (or the highest native
 * refresh rate supported by the user's display) across Android 7 through Android 16 (API 24–36).
 */
internal object DisplayRefreshRateHelper {

    const val TARGET_REFRESH_RATE_HZ = 144f

    internal data class DisplayModeCandidate(
        val modeId: Int,
        val physicalWidth: Int,
        val physicalHeight: Int,
        val refreshRate: Float
    )

    /**
     * Pure selection logic (unit-testable): picks the mode matching the current physical
     * resolution whose refresh rate is closest to [targetHz] without downscaling resolution,
     * preferring the highest refresh rate up to [targetHz] (or highest available if >= [targetHz]).
     */
    internal fun selectBestMode(
        currentMode: DisplayModeCandidate,
        supportedModes: List<DisplayModeCandidate>,
        targetHz: Float = TARGET_REFRESH_RATE_HZ
    ): DisplayModeCandidate {
        val sameResolution = supportedModes.filter { mode ->
            mode.physicalWidth == currentMode.physicalWidth &&
                mode.physicalHeight == currentMode.physicalHeight &&
                mode.refreshRate > 0f
        }
        val pool = sameResolution.ifEmpty { supportedModes.filter { it.refreshRate > 0f } }
        if (pool.isEmpty()) return currentMode

        // Exact or near-exact 144Hz mode wins immediately
        val exactTarget = pool.minByOrNull { abs(it.refreshRate - targetHz) }
        if (exactTarget != null && abs(exactTarget.refreshRate - targetHz) <= 1.5f) {
            return exactTarget
        }

        // Otherwise prefer highest supported mode up to targetHz, or the highest mode overall
        val upToTarget = pool.filter { it.refreshRate <= targetHz + 1.5f }
        return upToTarget.maxByOrNull { it.refreshRate }
            ?: pool.maxByOrNull { it.refreshRate }
            ?: currentMode
    }

    /**
     * Requests 144Hz (or peak native display refresh rate) on [activity]'s window and disables
     * Android 15+ Adaptive Refresh Rate throttling so scrolling and animations stay locked high.
     */
    fun applyHighRefreshRate(activity: Activity, targetHz: Float = TARGET_REFRESH_RATE_HZ) {
        val window = activity.window ?: return
        runCatching {
            val activeDisplay = resolveDisplay(activity)
            val chosenHz = if (activeDisplay != null) {
                val activeMode = activeDisplay.mode
                val supported = activeDisplay.supportedModes.orEmpty()
                if (activeMode != null && supported.isNotEmpty()) {
                    val best = selectBestMode(
                        currentMode = activeMode.toCandidate(),
                        supportedModes = supported.map { it.toCandidate() },
                        targetHz = targetHz
                    )
                    applyWindowModeParams(window, best.modeId, best.refreshRate)
                    best.refreshRate
                } else {
                    applyWindowPreferredRate(window, targetHz)
                    targetHz
                }
            } else {
                applyWindowPreferredRate(window, targetHz)
                targetHz
            }

            applyAndroid15FrameRateHints(window, chosenHz.coerceAtMost(targetHz))
        }
    }

    @Suppress("DEPRECATION")
    private fun resolveDisplay(activity: Activity): Display? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            activity.display
        } else {
            activity.windowManager?.defaultDisplay
        }
    }

    private fun Display.Mode.toCandidate(): DisplayModeCandidate =
        DisplayModeCandidate(
            modeId = modeId,
            physicalWidth = physicalWidth,
            physicalHeight = physicalHeight,
            refreshRate = refreshRate
        )

    private fun applyWindowModeParams(window: Window, modeId: Int, refreshRate: Float) {
        val params = window.attributes
        val changed = params.preferredDisplayModeId != modeId ||
            abs(params.preferredRefreshRate - refreshRate) > 0.5f
        if (changed) {
            params.preferredDisplayModeId = modeId
            params.preferredRefreshRate = refreshRate
            window.attributes = params
        }
    }

    private fun applyWindowPreferredRate(window: Window, targetHz: Float) {
        val params = window.attributes
        if (abs(params.preferredRefreshRate - targetHz) > 0.5f) {
            params.preferredRefreshRate = targetHz
            window.attributes = params
        }
    }

    private fun applyAndroid15FrameRateHints(window: Window, requestedHz: Float) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            // Keep peak refresh rate during touch/fling and prevent ARR from capping down to 60Hz
            window.setFrameRateBoostOnTouchEnabled(true)
            window.isFrameRatePowerSavingsBalanced = false
            window.decorView.requestedFrameRate = requestedHz
        }
    }
}
