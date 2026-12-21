package com.example.data

import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** Scheduling state of one word. `dueAtMillis == 0` means "never scheduled". */
data class SrsState(
    val repetitions: Int = 0,
    val intervalDays: Int = 0,
    val easeFactor: Double = SpacedRepetition.DEFAULT_EASE,
    val dueAtMillis: Long = 0L
)

/**
 * Binary SM-2 variant. The flashcard UI only has "got it" / "still learning",
 * so quality is collapsed to remembered / forgot.
 */
object SpacedRepetition {
    const val DEFAULT_EASE = 2.5
    const val MIN_EASE = 1.3
    const val MAX_EASE = 3.0
    const val MAX_INTERVAL_DAYS = 365
    const val MILLIS_PER_DAY = 86_400_000L

    fun schedule(previous: SrsState, remembered: Boolean, nowMillis: Long): SrsState {
        if (!remembered) {
            return SrsState(
                repetitions = 0,
                intervalDays = 1,
                easeFactor = max(MIN_EASE, previous.easeFactor - 0.2),
                dueAtMillis = nowMillis + MILLIS_PER_DAY
            )
        }
        val repetitions = previous.repetitions + 1
        val interval = when (repetitions) {
            1 -> 1
            2 -> 3
            else -> (max(previous.intervalDays, 1) * previous.easeFactor).roundToInt()
        }.coerceIn(1, MAX_INTERVAL_DAYS)
        return SrsState(
            repetitions = repetitions,
            intervalDays = interval,
            easeFactor = min(MAX_EASE, previous.easeFactor + 0.05),
            dueAtMillis = nowMillis + interval * MILLIS_PER_DAY
        )
    }

    fun isDue(dueAtMillis: Long, nowMillis: Long): Boolean =
        dueAtMillis > 0L && dueAtMillis <= nowMillis
}
