package com.example.model

data class BookLevelInfo(
    val levelNumber: Int, // 1..10
    val stageName: String,
    val cefrBand: String,
    val headwords: Int,
    val subtitle: String,
    val focusNote: String
)

data class BookChapter(
    val chapterNumber: Int,
    val heading: String,
    val body: String
)

data class BookVocabWord(
    val id: String,
    val bookId: String,
    val levelNumber: Int,
    val word: String,
    val phonetic: String,
    val partOfSpeech: String,
    val meaning: String,
    val example: String
)

data class BookQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class GradedBook(
    val id: String,
    val levelNumber: Int, // 1..10
    val bookNumber: Int,  // 1..10 inside level
    val title: String,
    val settingContext: String,
    val virtueTag: String,
    val teaser: String,
    val chapters: List<BookChapter>,
    val moralLesson: String,
    val vocabulary: List<BookVocabWord>,
    val questions: List<BookQuestion>,
    val readingMinutes: Int
)
