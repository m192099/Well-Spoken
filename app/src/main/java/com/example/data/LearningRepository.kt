package com.example.data

import com.example.model.CustomWordRecord
import com.example.model.UserLearningProfile
import com.example.model.WordProgressRecord
import com.example.model.WordStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class LearningRepository(private val dao: WellspokenDao) {

    fun observeProfile(): Flow<UserLearningProfile> = combine(
        dao.observeProfile(),
        dao.observeStudyLogs()
    ) { profileEntity, logs ->
        val historyMap = logs.associate { it.isoDate to it.wordsCount.toLong() }
        if (profileEntity == null) {
            UserLearningProfile(studyHistory = historyMap)
        } else {
            val completedIds = profileEntity.completedLessonIdsCsv
                .split(",")
                .map { it.trim() }
                .filter { it.isNotEmpty() }
            UserLearningProfile(
                dailyGoal = profileEntity.dailyGoal,
                currentStreak = profileEntity.currentStreak,
                lastStudyEpochDay = profileEntity.lastStudyEpochDay,
                todayWordsCount = profileEntity.todayWordsCount,
                todayEpochDay = profileEntity.todayEpochDay,
                completedLessonIds = completedIds,
                studyHistory = historyMap
            )
        }
    }

    fun observeWordProgress(): Flow<Map<String, WordProgressRecord>> =
        dao.observeAllWordProgress().map { rows ->
            rows.associate { row ->
                row.wordId to WordProgressRecord(
                    wordId = row.wordId,
                    status = row.status,
                    bookmarked = row.bookmarked,
                    personalNote = row.personalNote,
                    reviewCount = row.reviewCount,
                    dueAtMillis = row.dueAtMillis
                )
            }
        }

    fun observeCustomWords(): Flow<List<CustomWordRecord>> =
        dao.observeCustomWords().map { rows ->
            rows.map { row ->
                CustomWordRecord(
                    id = row.id.toString(),
                    term = row.term,
                    meaning = row.meaning,
                    exampleSentence = row.exampleSentence,
                    bookmarked = row.bookmarked,
                    mastered = row.mastered,
                    createdAtMillis = row.createdAtMillis,
                    dueAtMillis = row.dueAtMillis
                )
            }
        }

    suspend fun updateDailyGoal(goal: Int) {
        val safeGoal = if (goal in ALLOWED_GOALS) goal else 10
        val current = dao.getProfileOnce() ?: ProfileEntity(todayEpochDay = currentEpochDay())
        dao.upsertProfile(current.copy(dailyGoal = safeGoal))
    }

    suspend fun recordStudyActivity(
        wordsPracticedDelta: Int,
        completedLessonId: String? = null
    ) {
        val delta = wordsPracticedDelta.coerceIn(0, 100)
        val todayEpoch = currentEpochDay()
        val todayKey = formatIsoDate(todayEpoch)

        val current = dao.getProfileOnce() ?: ProfileEntity(todayEpochDay = todayEpoch)
        val prevTodayCount = if (current.todayEpochDay == todayEpoch) current.todayWordsCount else 0
        val newTodayCount = (prevTodayCount + delta).coerceAtMost(1000)

        val newStreak = when {
            delta == 0 && completedLessonId == null -> current.currentStreak
            current.lastStudyEpochDay == todayEpoch -> maxOf(current.currentStreak, 1)
            current.lastStudyEpochDay == todayEpoch - 1L -> current.currentStreak + 1
            else -> 1
        }
        val newLastDay = if (delta > 0 || completedLessonId != null) todayEpoch else current.lastStudyEpochDay

        val existingLessons = current.completedLessonIdsCsv
            .split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toMutableList()
        if (!completedLessonId.isNullOrBlank() && completedLessonId !in existingLessons) {
            existingLessons.add(completedLessonId)
        }

        dao.upsertProfile(
            current.copy(
                currentStreak = newStreak,
                lastStudyEpochDay = newLastDay,
                todayWordsCount = newTodayCount,
                todayEpochDay = todayEpoch,
                completedLessonIdsCsv = existingLessons.joinToString(",")
            )
        )

        if (delta > 0) {
            val prevLog = dao.getStudyLog(todayKey)
            val newDayTotal = ((prevLog?.wordsCount ?: 0) + delta).coerceAtMost(1000)
            dao.upsertStudyLog(DailyStudyLogEntity(isoDate = todayKey, wordsCount = newDayTotal))
        }
    }

    suspend fun upsertWordProgress(
        wordId: String,
        status: WordStatus? = null,
        bookmarked: Boolean? = null,
        personalNote: String? = null,
        incrementReview: Boolean = false
    ) {
        val existing = dao.getWordProgressOnce(wordId)
        val trimmedNote = personalNote?.trim()?.take(160)
        val updated = if (existing == null) {
            WordProgressEntity(
                wordId = wordId,
                status = (status ?: WordStatus.NEW).name,
                bookmarked = bookmarked ?: false,
                personalNote = trimmedNote.orEmpty(),
                reviewCount = if (incrementReview) 1 else 0,
                updatedAtMillis = System.currentTimeMillis()
            )
        } else {
            existing.copy(
                status = status?.name ?: existing.status,
                bookmarked = bookmarked ?: existing.bookmarked,
                personalNote = trimmedNote ?: existing.personalNote,
                reviewCount = existing.reviewCount + if (incrementReview) 1 else 0,
                updatedAtMillis = System.currentTimeMillis()
            )
        }
        dao.upsertWordProgress(updated)
    }

    /** Records a flashcard answer for a book word and schedules its next review. */
    suspend fun recordReview(wordId: String, remembered: Boolean, nowMillis: Long = System.currentTimeMillis()) {
        val existing = dao.getWordProgressOnce(wordId)
        val next = SpacedRepetition.schedule(
            previous = SrsState(
                repetitions = existing?.repetitions ?: 0,
                intervalDays = existing?.intervalDays ?: 0,
                easeFactor = existing?.easeFactor ?: SpacedRepetition.DEFAULT_EASE,
                dueAtMillis = existing?.dueAtMillis ?: 0L
            ),
            remembered = remembered,
            nowMillis = nowMillis
        )
        val base = existing ?: WordProgressEntity(
            wordId = wordId,
            status = WordStatus.NEW.name,
            bookmarked = false,
            personalNote = "",
            reviewCount = 0,
            updatedAtMillis = nowMillis
        )
        dao.upsertWordProgress(
            base.copy(
                status = (if (remembered) WordStatus.MASTERED else WordStatus.LEARNING).name,
                reviewCount = base.reviewCount + 1,
                repetitions = next.repetitions,
                intervalDays = next.intervalDays,
                easeFactor = next.easeFactor,
                dueAtMillis = next.dueAtMillis,
                updatedAtMillis = nowMillis
            )
        )
    }

    /** Records a flashcard answer for a personal word and schedules its next review. */
    suspend fun recordCustomReview(customWordId: String, remembered: Boolean, nowMillis: Long = System.currentTimeMillis()) {
        val numericId = customWordId.toLongOrNull() ?: return
        val existing = dao.getCustomWordOnce(numericId) ?: return
        val next = SpacedRepetition.schedule(
            previous = SrsState(existing.repetitions, existing.intervalDays, existing.easeFactor, existing.dueAtMillis),
            remembered = remembered,
            nowMillis = nowMillis
        )
        dao.upsertCustomWord(
            existing.copy(
                mastered = remembered,
                repetitions = next.repetitions,
                intervalDays = next.intervalDays,
                easeFactor = next.easeFactor,
                dueAtMillis = next.dueAtMillis
            )
        )
    }

    suspend fun addCustomWord(
        term: String,
        meaning: String,
        exampleSentence: String
    ) {
        val cleanTerm = term.trim().take(60)
        val cleanMeaning = meaning.trim().take(200)
        val cleanExample = exampleSentence.trim().take(240)
        if (cleanTerm.isEmpty() || cleanMeaning.isEmpty()) return
        dao.upsertCustomWord(
            CustomWordEntity(
                term = cleanTerm,
                meaning = cleanMeaning,
                exampleSentence = cleanExample,
                bookmarked = true,
                mastered = false,
                createdAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateCustomWord(
        customWordId: String,
        bookmarked: Boolean? = null,
        mastered: Boolean? = null
    ) {
        val numericId = customWordId.toLongOrNull() ?: return
        val existing = dao.getCustomWordOnce(numericId) ?: return
        dao.upsertCustomWord(
            existing.copy(
                bookmarked = bookmarked ?: existing.bookmarked,
                mastered = mastered ?: existing.mastered
            )
        )
    }

    suspend fun deleteCustomWord(customWordId: String) {
        val numericId = customWordId.toLongOrNull() ?: return
        dao.deleteCustomWordById(numericId)
    }

    companion object {
        private val ALLOWED_GOALS = setOf(5, 10, 20)
        private const val MILLIS_PER_DAY = 86_400_000L

        fun currentEpochDay(): Long {
            val cal = Calendar.getInstance()
            val offsetMillis = cal.timeZone.getOffset(cal.timeInMillis)
            return (cal.timeInMillis + offsetMillis) / MILLIS_PER_DAY
        }

        fun formatIsoDate(epochDay: Long): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            return sdf.format(Date(epochDay * MILLIS_PER_DAY))
        }

        fun shortDayLabel(epochDay: Long): String {
            val sdf = SimpleDateFormat("EEE", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            return sdf.format(Date(epochDay * MILLIS_PER_DAY)).take(3)
        }
    }
}
