package com.example.data

import com.example.model.BookChapter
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
    minutes: Int = (chapters.size / 2 + 1).coerceAtLeast(3)
): GradedBook {
    val bookId = "book_%02d_%02d".format(level, number)
    return GradedBook(
        id = bookId,
        levelNumber = level,
        bookNumber = number,
        title = title,
        settingContext = setting,
        virtueTag = virtue,
        teaser = teaser,
        chapters = chapters.mapIndexed { idx, (heading, body) ->
            BookChapter(
                chapterNumber = idx + 1,
                heading = heading,
                body = body
            )
        },
        moralLesson = moral,
        vocabulary = vocab.mapIndexed { idx, spec ->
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
        },
        questions = questions,
        readingMinutes = minutes
    )
}

