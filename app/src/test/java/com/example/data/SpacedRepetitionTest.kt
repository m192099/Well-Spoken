package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpacedRepetitionTest {

    private val now = 1_000_000_000_000L
    private val day = SpacedRepetition.MILLIS_PER_DAY

    @Test
    fun `first correct answer is due in one day`() {
        val next = SpacedRepetition.schedule(SrsState(), remembered = true, nowMillis = now)
        assertEquals(1, next.repetitions)
        assertEquals(1, next.intervalDays)
        assertEquals(now + day, next.dueAtMillis)
    }

    @Test
    fun `second correct answer is due in three days`() {
        val first = SpacedRepetition.schedule(SrsState(), remembered = true, nowMillis = now)
        val second = SpacedRepetition.schedule(first, remembered = true, nowMillis = now)
        assertEquals(2, second.repetitions)
        assertEquals(3, second.intervalDays)
    }

    @Test
    fun `interval then grows by ease factor`() {
        var state = SrsState()
        repeat(3) { state = SpacedRepetition.schedule(state, remembered = true, nowMillis = now) }
        // reps 1,2 -> 1d,3d; rep 3 -> round(3 * (2.5 + 0.05 * 2)) = round(7.8) = 8
        assertEquals(8, state.intervalDays)
        assertEquals(now + 8 * day, state.dueAtMillis)
    }

    @Test
    fun `forgetting resets progress and lowers ease`() {
        var state = SrsState()
        repeat(4) { state = SpacedRepetition.schedule(state, remembered = true, nowMillis = now) }
        val lapsed = SpacedRepetition.schedule(state, remembered = false, nowMillis = now)
        assertEquals(0, lapsed.repetitions)
        assertEquals(1, lapsed.intervalDays)
        assertEquals(now + day, lapsed.dueAtMillis)
        assertEquals(state.easeFactor - 0.2, lapsed.easeFactor, 1e-9)
    }

    @Test
    fun `ease factor never drops below minimum`() {
        var state = SrsState()
        repeat(20) { state = SpacedRepetition.schedule(state, remembered = false, nowMillis = now) }
        assertEquals(SpacedRepetition.MIN_EASE, state.easeFactor, 1e-9)
    }

    @Test
    fun `ease factor and interval are capped`() {
        var state = SrsState()
        repeat(60) { state = SpacedRepetition.schedule(state, remembered = true, nowMillis = now) }
        assertEquals(SpacedRepetition.MAX_EASE, state.easeFactor, 1e-9)
        assertEquals(SpacedRepetition.MAX_INTERVAL_DAYS, state.intervalDays)
    }

    @Test
    fun `due check treats unscheduled words as not due`() {
        assertFalse(SpacedRepetition.isDue(0L, now))
        assertFalse(SpacedRepetition.isDue(now + 1, now))
        assertTrue(SpacedRepetition.isDue(now, now))
        assertTrue(SpacedRepetition.isDue(now - day, now))
    }
}
