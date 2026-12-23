package com.example.data

import com.example.model.BookQuestion
import com.example.model.BookVocabWord
import com.example.model.GradedBook

internal data class VocabSpec(
    val word: String,
    val phonetic: String,
    val partOfSpeech: String,
    val meaning: String,
    val example: String
)

internal fun createBook(
    level: Int,
    number: Int,
    title: String,
    setting: String,
    virtue: String,
    teaser: String,
    chapters: List<Pair<String, String>>,
    moral: String,
    vocab: List<VocabSpec>,
    questions: List<BookQuestion>,
    minutes: Int = (chapters.size / 2 + 2).coerceAtLeast(4)
): GradedBook {
    val bookId = "book_%02d_%02d".format(level, number)

    // Merge the book's 4 core words + 8 curated level-graded words = 12 distinct words per book (1,200 total)
    val levelPool = if (level <= 5) {
        ExpandedVocabLevels1To5.allWordsForLevel(level)
    } else {
        ExpandedVocabLevels6To10.allWordsForLevel(level)
    }
    val extraSlice = if (level <= 5) {
        ExpandedVocabLevels1To5.extraWordsForBook(level, number)
    } else {
        ExpandedVocabLevels6To10.extraWordsForBook(level, number)
    }

    val seen = LinkedHashSet<String>()
    val mergedSpecs = mutableListOf<VocabSpec>()
    fun addUnique(spec: VocabSpec) {
        val key = spec.word.trim().lowercase()
        if (key.isNotEmpty() && seen.add(key)) {
            mergedSpecs.add(spec)
        }
    }
    vocab.forEach(::addUnique)
    extraSlice.forEach(::addUnique)
    // If an extra word matched one of the book's 4 core words, fill cleanly from the same level pool
    if (mergedSpecs.size < 12 && levelPool.isNotEmpty()) {
        val offset = ((number * 11) % levelPool.size)
        for (i in levelPool.indices) {
            if (mergedSpecs.size >= 12) break
            addUnique(levelPool[(offset + i) % levelPool.size])
        }
    }

    val builtVocab = mergedSpecs.mapIndexed { idx, spec ->
        BookVocabWord(
            id = "${bookId}_v${idx + 1}",
            bookId = bookId,
            levelNumber = level,
            word = spec.word,
            phonetic = spec.phonetic,
            partOfSpeech = spec.partOfSpeech,
            meaning = spec.meaning,
            example = spec.example
        )
    }

    val enrichedChapters = StoryDialogueEnricher.enrichChapters(
        level = level,
        number = number,
        setting = setting,
        virtue = virtue,
        chapters = chapters,
        vocab = builtVocab
    )

    val variedQuestions = StoryDialogueEnricher.buildVariedExercises(
        level = level,
        number = number,
        title = title,
        setting = setting,
        virtue = virtue,
        moral = moral,
        vocab = builtVocab,
        baseQuestions = questions,
        levelPool = levelPool
    )

    return GradedBook(
        id = bookId,
        levelNumber = level,
        bookNumber = number,
        title = title,
        settingContext = setting,
        virtueTag = virtue,
        teaser = teaser,
        chapters = enrichedChapters,
        moralLesson = moral,
        vocabulary = builtVocab,
        questions = variedQuestions,
        readingMinutes = minutes
    )
}
