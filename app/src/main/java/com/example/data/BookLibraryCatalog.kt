package com.example.data

import com.example.model.BookLevelInfo
import com.example.model.BookVocabWord
import com.example.model.GradedBook

object BookLibraryCatalog {

    val levels: List<BookLevelInfo> = listOf(
        BookLevelInfo(
            levelNumber = 1,
            stageName = "Level 1 · Starter Seeds",
            cefrBand = "A1 Starter",
            headwords = 250,
            subtitle = "Short, gentle sentences about daily honesty, cleanliness & kindness",
            focusNote = "Everyday core words & clear present/past storytelling"
        ),
        BookLevelInfo(
            levelNumber = 2,
            stageName = "Level 2 · Bright Lanterns",
            cefrBand = "A1+ Elementary",
            headwords = 400,
            subtitle = "Warm neighborhood adventures with gentle surprises & good manners",
            focusNote = "Everyday verbs, feelings & polite social phrases"
        ),
        BookLevelInfo(
            levelNumber = 3,
            stageName = "Level 3 · Open Courtyards",
            cefrBand = "A2 Foundation",
            headwords = 600,
            subtitle = "Lively market & village mysteries rooted in truthfulness and sharing",
            focusNote = "Descriptive adjectives & natural dialogue"
        ),
        BookLevelInfo(
            levelNumber = 4,
            stageName = "Level 4 · Steady Bridges",
            cefrBand = "A2+ Pre-Intermediate",
            headwords = 850,
            subtitle = "Clever plot twists celebrating patience, promises & caring for elders",
            focusNote = "Story connectors, cause-and-effect & richer action verbs"
        ),
        BookLevelInfo(
            levelNumber = 5,
            stageName = "Level 5 · Brass Compass",
            cefrBand = "B1 Intermediate",
            headwords = 1100,
            subtitle = "Dramatic Bookworms-style tests of trustworthiness, reconciliation & hidden charity",
            focusNote = "Expressive narration & nuanced character vocabulary"
        ),
        BookLevelInfo(
            levelNumber = 6,
            stageName = "Level 6 · Watchman's Light",
            cefrBand = "B1+ Upper Bridge",
            headwords = 1400,
            subtitle = "Suspenseful harbor, archive & valley dramas grounded in Islamic etiquette",
            focusNote = "Precision nouns, idioms & deeper emotional shades"
        ),
        BookLevelInfo(
            levelNumber = 7,
            stageName = "Level 7 · Stone Arches",
            cefrBand = "B2 Upper-Intermediate",
            headwords = 1700,
            subtitle = "High-stakes civic & scholarly tales of justice, stewardship & humility",
            focusNote = "Professional, scientific & civic vocabulary"
        ),
        BookLevelInfo(
            levelNumber = 8,
            stageName = "Level 8 · Pure Measure",
            cefrBand = "B2+ Fluent Reader",
            headwords = 2000,
            subtitle = "Ethical dilemmas where moral courage and mercy overturn injustice",
            focusNote = "Sophisticated discourse & persuasive expression"
        ),
        BookLevelInfo(
            levelNumber = 9,
            stageName = "Level 9 · High Horizon",
            cefrBand = "C1 Advanced",
            headwords = 2300,
            subtitle = "Rich literary chronicles of impartiality, scholarly candor & magnanimity",
            focusNote = "Refined literary prose & formal vocabulary"
        ),
        BookLevelInfo(
            levelNumber = 10,
            stageName = "Level 10 · House of Wisdom",
            cefrBand = "C1+ Mastery",
            headwords = 2600,
            subtitle = "Masterwork narratives inspired by the noble ethics of the righteous predecessors",
            focusNote = "Eloquent idiom, moral reflection & mastery lexicon"
        )
    )

    val books: List<GradedBook> by lazy {
        BookCatalogLevels1To2.books +
            BookCatalogLevels3To4.books +
            BookCatalogLevels5To6.books +
            BookCatalogLevels7To8.books +
            BookCatalogLevels9To10.books
    }

    val allVocabulary: List<BookVocabWord> by lazy {
        books.flatMap { it.vocabulary }
    }

    private val booksById: Map<String, GradedBook> by lazy {
        books.associateBy { it.id }
    }

    private val booksByLevelMap: Map<Int, List<GradedBook>> by lazy {
        books.groupBy { it.levelNumber }
    }

    private val levelInfoMap: Map<Int, BookLevelInfo> by lazy {
        levels.associateBy { it.levelNumber }
    }

    fun getBook(bookId: String): GradedBook? = booksById[bookId]

    fun booksForLevel(levelNumber: Int): List<GradedBook> =
        booksByLevelMap[levelNumber].orEmpty()

    fun getLevelInfo(levelNumber: Int): BookLevelInfo =
        levelInfoMap[levelNumber] ?: levels.first()

    /**
     * Returns all vocabulary unlocked by finishing books (plus any bookmarked words),
     * so finishing more books and levels progressively grows the reader's vocabulary bank.
     */
    fun unlockedVocabulary(
        completedBookIds: Set<String>,
        bookmarkedWordIds: Set<String> = emptySet()
    ): List<BookVocabWord> {
        return allVocabulary.filter { vocab ->
            vocab.bookId in completedBookIds || vocab.id in bookmarkedWordIds
        }
    }

    fun completedBooksInLevel(levelNumber: Int, completedBookIds: Set<String>): Int =
        booksForLevel(levelNumber).count { it.id in completedBookIds }

    fun totalVocabCount(): Int = allVocabulary.size

    fun vocabCountForLevel(levelNumber: Int): Int =
        booksForLevel(levelNumber).sumOf { it.vocabulary.size }

    fun unlockedVocabCountInLevel(levelNumber: Int, completedBookIds: Set<String>): Int =
        booksForLevel(levelNumber)
            .filter { it.id in completedBookIds }
            .sumOf { it.vocabulary.size }

    fun completedLevelsCount(completedBookIds: Set<String>): Int =
        levels.count { info ->
            val levelBooks = booksForLevel(info.levelNumber)
            levelBooks.isNotEmpty() && levelBooks.all { it.id in completedBookIds }
        }

    fun nextUnreadBook(completedBookIds: Set<String>): GradedBook =
        books.firstOrNull { it.id !in completedBookIds } ?: books.first()
}
