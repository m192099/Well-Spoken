package com.example

import com.example.data.BookLibraryCatalog
import com.example.data.ChapterArtworkCatalog
import com.example.model.ExerciseType
import com.example.ui.DisplayRefreshRateHelper
import com.example.ui.DisplayRefreshRateHelper.DisplayModeCandidate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Full-system integrity test suite validating all 100 graded books, 1,200 progressive words,
 * 700 varied multi-style exercises, chapter richness, artwork mappings, and 144Hz mode selection.
 */
class SystemIntegrityTest {

    @Test
    fun `catalog contains exactly 100 unique books across 10 levels`() {
        val books = BookLibraryCatalog.books
        assertEquals("Expected 100 graded books", 100, books.size)
        assertEquals("All book IDs must be unique", 100, books.map { it.id }.toSet().size)

        for (level in 1..10) {
            val levelBooks = BookLibraryCatalog.booksForLevel(level)
            assertEquals("Level $level must have 10 books", 10, levelBooks.size)
            assertEquals(
                "Level $level book numbers must be 1..10",
                (1..10).toList(),
                levelBooks.map { it.bookNumber }.sorted()
            )
        }
    }

    @Test
    fun `vocabulary bank provides 1200 valid words with 12 distinct words per book`() {
        val allVocab = BookLibraryCatalog.allVocabulary
        assertEquals("Total vocabulary should be 1,200 words", 1200, allVocab.size)
        assertEquals("All vocab IDs must be unique", 1200, allVocab.map { it.id }.toSet().size)

        BookLibraryCatalog.books.forEach { book ->
            assertEquals("${book.id} should have 12 words", 12, book.vocabulary.size)
            val distinctWords = book.vocabulary.map { it.word.trim().lowercase() }.toSet()
            assertEquals("${book.id} must have 12 distinct words", 12, distinctWords.size)
            book.vocabulary.forEach { vocab ->
                assertTrue("Word must not be blank in ${book.id}", vocab.word.isNotBlank())
                assertTrue("Meaning must not be blank for ${vocab.word}", vocab.meaning.isNotBlank())
                assertTrue("Example must not be blank for ${vocab.word}", vocab.example.isNotBlank())
            }
        }
    }

    @Test
    fun `all 100 books have rich non-truncated chapters and valid artwork`() {
        BookLibraryCatalog.books.forEach { book ->
            assertTrue("${book.id} must have at least 5 chapters", book.chapters.size >= 5)
            val cover = ChapterArtworkCatalog.coverArtForBook(book)
            assertNotEquals("Cover drawable must be valid for ${book.id}", 0, cover.drawableRes)
            assertNotEquals("Medallion drawable must be valid", 0, ChapterArtworkCatalog.medallionForLevel(book.levelNumber))

            book.chapters.forEachIndexed { idx, ch ->
                assertEquals("${book.id} chapter numbering mismatch", idx + 1, ch.chapterNumber)
                assertTrue("Heading blank in ${book.id} ch ${ch.chapterNumber}", ch.heading.isNotBlank())
                assertTrue(
                    "Chapter body too short in ${book.id} ch ${ch.chapterNumber}: ${ch.body.length}",
                    ch.body.length >= 160
                )
                val trimmedEnd = ch.body.trimEnd()
                val endsCleanly = trimmedEnd.endsWith(".") ||
                    trimmedEnd.endsWith("!") ||
                    trimmedEnd.endsWith("?") ||
                    trimmedEnd.endsWith("\"") ||
                    trimmedEnd.endsWith("”")
                assertTrue(
                    "Chapter body appears truncated in ${book.id} ch ${ch.chapterNumber}: ...${trimmedEnd.takeLast(30)}",
                    endsCleanly
                )
                val art = ChapterArtworkCatalog.artForChapter(book, ch)
                assertNotEquals("Chapter art drawable invalid in ${book.id}", 0, art.drawableRes)
            }
        }
    }

    @Test
    fun `all 700 exercises across 100 books have valid options, indices, and all 5 varied styles`() {
        BookLibraryCatalog.books.forEach { book ->
            assertTrue("${book.id} should have at least 7 exercises", book.questions.size >= 7)
            val typesPresent = book.questions.map { it.type }.toSet()
            assertTrue("${book.id} missing STORY_CHECK", ExerciseType.STORY_CHECK in typesPresent)
            assertTrue("${book.id} missing TRUE_OR_FALSE", ExerciseType.TRUE_OR_FALSE in typesPresent)
            assertTrue("${book.id} missing FILL_IN_BLANK", ExerciseType.FILL_IN_BLANK in typesPresent)
            assertTrue("${book.id} missing WORD_MATCH", ExerciseType.WORD_MATCH in typesPresent)
            assertTrue("${book.id} missing DIALOGUE_REPLY", ExerciseType.DIALOGUE_REPLY in typesPresent)

            book.questions.forEachIndexed { qIdx, q ->
                assertTrue("Prompt blank in ${book.id} Q$qIdx", q.prompt.isNotBlank())
                assertTrue("Explanation blank in ${book.id} Q$qIdx", q.explanation.isNotBlank())
                assertTrue(
                    "Invalid correctIndex=${q.correctIndex} for ${q.options.size} options in ${book.id} Q$qIdx",
                    q.correctIndex in q.options.indices
                )
                assertTrue("Options must have at least 2 items in ${book.id} Q$qIdx", q.options.size >= 2)
                q.options.forEach { opt ->
                    assertFalse("Blank option in ${book.id} Q$qIdx", opt.isBlank())
                }
                if (q.type == ExerciseType.FILL_IN_BLANK) {
                    assertTrue(
                        "FILL_IN_BLANK missing blank marker in ${book.id}",
                        q.contextLine?.contains("______") == true
                    )
                }
                if (q.type == ExerciseType.WORD_MATCH) {
                    assertTrue(
                        "WORD_MATCH missing focusWord in ${book.id}",
                        !q.focusWord.isNullOrBlank()
                    )
                }
                if (q.type == ExerciseType.DIALOGUE_REPLY) {
                    assertTrue(
                        "DIALOGUE_REPLY missing contextLine in ${book.id}",
                        !q.contextLine.isNullOrBlank()
                    )
                }
            }
        }
    }

    @Test
    fun `display refresh rate helper selects 144Hz at native resolution without downscaling`() {
        val current60 = DisplayModeCandidate(modeId = 1, physicalWidth = 1440, physicalHeight = 3120, refreshRate = 60f)
        val modes = listOf(
            current60,
            DisplayModeCandidate(modeId = 2, physicalWidth = 1440, physicalHeight = 3120, refreshRate = 120f),
            DisplayModeCandidate(modeId = 3, physicalWidth = 1440, physicalHeight = 3120, refreshRate = 144f),
            DisplayModeCandidate(modeId = 4, physicalWidth = 1080, physicalHeight = 2340, refreshRate = 165f)
        )
        val selected = DisplayRefreshRateHelper.selectBestMode(current60, modes, 144f)
        assertEquals("Should pick 144Hz mode at native 1440x3120 resolution", 3, selected.modeId)
        assertEquals(144f, selected.refreshRate, 0.01f)
    }

    @Test
    fun `display refresh rate helper falls back cleanly to 120Hz when 144Hz is unavailable`() {
        val current60 = DisplayModeCandidate(modeId = 1, physicalWidth = 1080, physicalHeight = 2400, refreshRate = 60f)
        val modes = listOf(
            current60,
            DisplayModeCandidate(modeId = 2, physicalWidth = 1080, physicalHeight = 2400, refreshRate = 90f),
            DisplayModeCandidate(modeId = 3, physicalWidth = 1080, physicalHeight = 2400, refreshRate = 120f)
        )
        val selected = DisplayRefreshRateHelper.selectBestMode(current60, modes, 144f)
        assertEquals("Should pick highest supported 120Hz mode", 3, selected.modeId)
        assertEquals(120f, selected.refreshRate, 0.01f)
    }
}
