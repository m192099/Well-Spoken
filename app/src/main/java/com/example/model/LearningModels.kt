package com.example.model

enum class CefrLevel(val code: String, val label: String) {
    A1("A1", "A1 Basics"),
    A2("A2", "A2 Daily"),
    B1("B1", "B1 Fluency"),
    B2("B2", "B2 Idioms")
}

enum class WordStatus {
    NEW,
    LEARNING,
    MASTERED;

    companion object {
        fun fromRaw(raw: String?): WordStatus =
            entries.firstOrNull { it.name == raw } ?: NEW
    }
}

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        fun fromRaw(raw: String?): ThemeMode =
            entries.firstOrNull { it.name == raw } ?: SYSTEM
    }
}

enum class SpeechAccent(val displayName: String) {
    US("US English"),
    UK("UK English");

    companion object {
        fun fromRaw(raw: String?): SpeechAccent =
            entries.firstOrNull { it.name == raw } ?: US
    }
}

enum class TextSizeMode {
    STANDARD,
    LARGE;

    companion object {
        fun fromRaw(raw: String?): TextSizeMode =
            entries.firstOrNull { it.name == raw } ?: STANDARD
    }
}

data class VocabEntry(
    val id: String,
    val lessonId: String,
    val level: CefrLevel,
    val term: String,
    val phonetic: String,
    val partOfSpeech: String,
    val meaning: String,
    val exampleSentence: String,
    val tip: String,
    val quizPrompt: String,
    val quizOptions: List<String>,
    val correctOptionIndex: Int,
    val builderSentence: String
)

data class LessonDeck(
    val id: String,
    val level: CefrLevel,
    val title: String,
    val subtitle: String,
    val iconKey: String,
    val estimatedMinutes: Int,
    val wordIds: List<String>
)

data class UserLearningProfile(
    val dailyGoal: Int = 10,
    val currentStreak: Int = 0,
    val lastStudyEpochDay: Long = 0L,
    val todayWordsCount: Int = 0,
    val todayEpochDay: Long = 0L,
    val completedLessonIds: List<String> = emptyList(),
    val studyHistory: Map<String, Long> = emptyMap()
)

data class WordProgressRecord(
    val wordId: String = "",
    val status: String = WordStatus.NEW.name,
    val bookmarked: Boolean = false,
    val personalNote: String = "",
    val reviewCount: Int = 0,
    val dueAtMillis: Long = 0L
) {
    fun resolvedStatus(): WordStatus = WordStatus.fromRaw(status)
}

data class CustomWordRecord(
    val id: String = "",
    val term: String = "",
    val meaning: String = "",
    val exampleSentence: String = "",
    val bookmarked: Boolean = true,
    val mastered: Boolean = false,
    val createdAtMillis: Long = 0L,
    val dueAtMillis: Long = 0L
)
