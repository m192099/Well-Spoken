package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.BookQuestion
import com.example.model.BookVocabWord
import com.example.model.GradedBook
import com.example.ui.DashboardData
import com.example.ui.components.EditorialPillTag
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.PlusJakartaFontFamily

/**
 * Authentic Oxford Bookworms "Glossary" printed book page (modeled on Page 25 of the PDF)
 * with centered bold title, classic bold-headword definitions, quiet Listen/Bookmark controls,
 * and a calm colophon Moral Reflection note.
 */
@Composable
internal fun OxfordGlossaryPdfPage(
    book: GradedBook,
    pageNumber: Int,
    textZoomScale: Float,
    dashboardData: DashboardData,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onSpeak: (String, Boolean, String) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit
) {
    val extended = LocalWellspokenColors.current

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 3.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("oxford_glossary_page")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OxfordBookPageHeader(bookTitle = book.title, pageNumber = pageNumber)

            Text(
                text = stringResource(R.string.book_glossary_heading),
                fontFamily = PlusJakartaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (22f * textZoomScale).coerceAtMost(28f).sp,
                color = extended.bookPaperInk,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            // Calm book-colophon Noble Character Reflection
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "${stringResource(R.string.book_moral_heading)} · ${book.virtueTag}",
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = book.moralLesson,
                    fontFamily = LoraBookFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = (15f * textZoomScale).sp,
                    lineHeight = (24f * textZoomScale).sp,
                    color = extended.bookPaperInk
                )
            }

            HorizontalDivider(thickness = 0.75.dp, color = extended.bookPageRule)

            // Classic Oxford Bookworms Glossary Entries (2-column on wide screens, 1 clean column on phone)
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val twoCol = maxWidth >= 560.dp && book.vocabulary.size >= 2
                if (twoCol) {
                    val split = (book.vocabulary.size + 1) / 2
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            book.vocabulary.subList(0, split).forEachIndexed { idx, vocab ->
                                GlossaryDictionaryEntry(
                                    vocab = vocab,
                                    index = idx,
                                    textZoomScale = textZoomScale,
                                    isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = onToggleBookmark
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            book.vocabulary.subList(split, book.vocabulary.size).forEachIndexed { offset, vocab ->
                                GlossaryDictionaryEntry(
                                    vocab = vocab,
                                    index = split + offset,
                                    textZoomScale = textZoomScale,
                                    isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = onToggleBookmark
                                )
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        book.vocabulary.forEachIndexed { idx, vocab ->
                            GlossaryDictionaryEntry(
                                vocab = vocab,
                                index = idx,
                                textZoomScale = textZoomScale,
                                isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GlossaryDictionaryEntry(
    vocab: BookVocabWord,
    index: Int,
    textZoomScale: Float,
    isBookmarked: Boolean,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onSpeak: (String, Boolean, String) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val speakKey = "bv_${vocab.id}"
    val isPlaying = isSpeaking && activeUtteranceKey == speakKey

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            fontFamily = PlusJakartaFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = extended.bookPaperInk
                        )
                    ) {
                        append(vocab.word)
                    }
                    append("   ")
                    withStyle(
                        SpanStyle(
                            fontFamily = LoraBookFontFamily,
                            fontWeight = FontWeight.Normal,
                            color = extended.bookPaperInk
                        )
                    ) {
                        append(vocab.meaning)
                    }
                },
                fontSize = (15.5f * textZoomScale).sp,
                lineHeight = (24f * textZoomScale).sp
            )

            Text(
                text = "${vocab.phonetic} (${vocab.partOfSpeech}) · \"${vocab.example}\"",
                fontFamily = LoraBookFontFamily,
                fontStyle = FontStyle.Italic,
                fontSize = (13.5f * textZoomScale).sp,
                lineHeight = (20f * textZoomScale).sp,
                color = extended.bookPaperMuted
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = { onSpeak("${vocab.word}. ${vocab.example}", false, speakKey) },
                modifier = Modifier.testTag("vocab_listen_$index")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = stringResource(R.string.study_listen),
                    tint = if (isPlaying) extended.gold else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
            IconButton(
                onClick = { onToggleBookmark(vocab.id, isBookmarked, false) },
                modifier = Modifier.testTag("vocab_bookmark_$index")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = stringResource(R.string.cd_bookmark_word),
                    tint = if (isBookmarked) extended.gold else extended.bookPaperMuted,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

/**
 * Authentic Oxford Bookworms "Exercises" printed book page (modeled on Page 23 of the PDF):
 * centered bold "Exercises" heading, "A  Checking your understanding", numbered questions
 * with clean tappable answer lines, and Finish Book CTA right at the bottom of the sheet.
 */
@Composable
internal fun OxfordExercisesPdfPage(
    book: GradedBook,
    pageNumber: Int,
    textZoomScale: Float,
    answeredOptions: Map<Int, Int>,
    onSelectOption: (Int, Int) -> Unit,
    onCompleteBook: () -> Unit
) {
    val extended = LocalWellspokenColors.current

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 3.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("oxford_exercises_page")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OxfordBookPageHeader(bookTitle = book.title, pageNumber = pageNumber)

            Text(
                text = stringResource(R.string.book_exercises_heading),
                fontFamily = PlusJakartaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (22f * textZoomScale).coerceAtMost(28f).sp,
                color = extended.bookPaperInk,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.book_exercises_section_a),
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = (15.5f * textZoomScale).sp,
                    color = extended.bookPaperInk
                )
                Text(
                    text = stringResource(R.string.book_exercises_section_hint),
                    fontFamily = LoraBookFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = (14.5f * textZoomScale).sp,
                    color = extended.bookPaperMuted
                )
            }

            book.questions.forEachIndexed { qIdx, question ->
                OxfordQuestionBlock(
                    question = question,
                    questionNumber = qIdx + 1,
                    textZoomScale = textZoomScale,
                    selectedOption = answeredOptions[qIdx],
                    onSelectOption = { optIdx -> onSelectOption(qIdx, optIdx) }
                )
                if (qIdx < book.questions.lastIndex) {
                    HorizontalDivider(
                        thickness = 0.75.dp,
                        color = extended.bookPageRule.copy(alpha = 0.55f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (answeredOptions.size < book.questions.size) {
                Text(
                    text = stringResource(R.string.book_pdf_answer_all_hint),
                    fontFamily = LoraBookFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = 13.sp,
                    color = extended.bookPaperMuted
                )
            }

            Button(
                onClick = onCompleteBook,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = extended.oxfordCoverNavy,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp)
                    .testTag("pdf_finish_book_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.book_finish_story),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Single-question printed Exercises page used in Chapter Pages mode.
 */
@Composable
internal fun OxfordSingleQuestionPdfPage(
    book: GradedBook,
    pageNumber: Int,
    question: BookQuestion,
    questionNumber: Int,
    totalQuestions: Int,
    textZoomScale: Float,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit
) {
    val extended = LocalWellspokenColors.current

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OxfordBookPageHeader(bookTitle = book.title, pageNumber = pageNumber)

            Text(
                text = "${stringResource(R.string.book_exercises_heading)} ($questionNumber/$totalQuestions)",
                fontFamily = PlusJakartaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (20f * textZoomScale).coerceAtMost(26f).sp,
                color = extended.bookPaperInk,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            OxfordQuestionBlock(
                question = question,
                questionNumber = questionNumber,
                textZoomScale = textZoomScale,
                selectedOption = selectedOption,
                onSelectOption = onSelectOption
            )
        }
    }
}

@Composable
private fun OxfordQuestionBlock(
    question: BookQuestion,
    questionNumber: Int,
    textZoomScale: Float,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val extended = LocalWellspokenColors.current
    val letters = listOf("a", "b", "c", "d")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "$questionNumber   ${question.prompt}",
            fontFamily = LoraBookFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = (16f * textZoomScale).sp,
            lineHeight = (24f * textZoomScale).sp,
            color = extended.bookPaperInk
        )

        question.options.forEachIndexed { idx, option ->
            val isSelected = selectedOption == idx
            val isCorrectChoice = idx == question.correctIndex
            val bgColor by animateColorAsState(
                targetValue = when {
                    selectedOption == null -> Color.Transparent
                    isCorrectChoice -> extended.masteryContainer.copy(alpha = 0.7f)
                    isSelected -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                    else -> Color.Transparent
                },
                label = "oxq_bg_${questionNumber}_$idx"
            )
            val borderColor by animateColorAsState(
                targetValue = when {
                    selectedOption == null -> extended.bookPageRule.copy(alpha = 0.55f)
                    isCorrectChoice -> extended.mastery
                    isSelected -> MaterialTheme.colorScheme.error
                    else -> extended.bookPageRule.copy(alpha = 0.3f)
                },
                label = "oxq_border_${questionNumber}_$idx"
            )

            Surface(
                onClick = {
                    if (selectedOption == null) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(idx)
                    }
                },
                shape = RoundedCornerShape(6.dp),
                color = bgColor,
                border = BorderStroke(1.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("pdf_q_${questionNumber}_opt_$idx")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${letters.getOrElse(idx) { "${idx + 1}" }})  $option",
                        fontFamily = LoraBookFontFamily,
                        fontSize = (15f * textZoomScale).sp,
                        lineHeight = (22f * textZoomScale).sp,
                        color = extended.bookPaperInk,
                        modifier = Modifier.weight(1f)
                    )
                    if (selectedOption != null && isCorrectChoice) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = extended.mastery,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = selectedOption != null) {
            val isCorrect = selectedOption == question.correctIndex
            Text(
                text = "${if (isCorrect) stringResource(R.string.study_quiz_correct) else stringResource(R.string.book_question_review_answer)} ${question.explanation}",
                fontFamily = LoraBookFontFamily,
                fontStyle = FontStyle.Italic,
                fontSize = (14f * textZoomScale).sp,
                lineHeight = (21f * textZoomScale).sp,
                color = if (isCorrect) extended.mastery else MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
internal fun BookCompleteStep(
    book: GradedBook,
    correctCount: Int,
    totalQuestions: Int,
    completedBookIds: Set<String>,
    onOpenNextBook: () -> Unit,
    onBackToLibrary: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val levelFinishedCount = remember(book.levelNumber, completedBookIds) {
        BookLibraryCatalog.completedBooksInLevel(book.levelNumber, completedBookIds + book.id)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = extended.bookPaper,
            border = BorderStroke(1.dp, extended.bookPageRule),
            shadowElevation = 3.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.img_lesson_celebration_1797463742920),
                    contentDescription = stringResource(R.string.cd_celebration_art),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(156.dp)
                        .clip(RoundedCornerShape(14.dp))
                )

                EditorialPillTag(
                    text = "STAGE ${book.levelNumber} · BOOK ${book.bookNumber} COMPLETED",
                    containerColor = extended.masteryContainer,
                    contentColor = extended.mastery
                )

                Text(
                    text = book.title,
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = extended.bookPaperInk,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = book.moralLesson,
                    fontFamily = LoraBookFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = extended.bookPaperMuted,
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CompletionStatTile(
                        value = "$correctCount/$totalQuestions",
                        label = "Exercises",
                        accent = extended.mastery,
                        modifier = Modifier.weight(1f)
                    )
                    CompletionStatTile(
                        value = "+${book.vocabulary.size}",
                        label = "New Words",
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    CompletionStatTile(
                        value = "$levelFinishedCount/10",
                        label = "Stage ${book.levelNumber}",
                        accent = extended.gold,
                        modifier = Modifier.weight(1f)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = stringResource(R.string.book_words_added_to_wordbook),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onOpenNextBook,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = extended.oxfordCoverNavy,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .testTag("read_next_book_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.book_read_next_story),
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedButton(
                onClick = onBackToLibrary,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = extended.bookPaper,
                    contentColor = extended.bookPaperInk
                ),
                border = BorderStroke(1.dp, extended.bookPageRule),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("book_done_library_button")
            ) {
                Text(
                    text = stringResource(R.string.book_back_to_library),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun CompletionStatTile(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val extended = LocalWellspokenColors.current
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = extended.bookPageNumFill,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontFeatureSettings = "tnum"),
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = extended.bookPaperMuted
            )
        }
    }
}
