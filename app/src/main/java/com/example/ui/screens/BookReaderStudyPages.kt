package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.BookQuestion
import com.example.model.BookVocabWord
import com.example.model.ExerciseType
import com.example.model.GradedBook
import com.example.ui.DashboardData
import com.example.ui.components.EditorialPillTag
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.theme.ElectricCyanPrimary
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.PlusJakartaFontFamily

/**
 * Clean, effortless Key Words Glossary page:
 * No complex phonetics, grammar jargon, or dense reading blocks — just bold Word,
 * simple plain-English meaning, Listen audio button, and Bookmark toggle.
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
        shape = RoundedCornerShape(6.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("oxford_glossary_page")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OxfordBookPageHeader(bookTitle = book.title, pageNumber = pageNumber)

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = stringResource(R.string.book_glossary_heading),
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = (22f * textZoomScale).coerceAtMost(28f).sp,
                    color = extended.bookPaperInk,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "${book.vocabulary.size} key words · Tap the speaker to hear each word",
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.5.sp,
                    color = extended.bookPaperMuted,
                    textAlign = TextAlign.Center
                )
            }

            HorizontalDivider(thickness = 0.75.dp, color = extended.bookPageRule.copy(alpha = 0.7f))

            // Clean 1-column on phone, 2-column on wide screens — Word + simple meaning only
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
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            book.vocabulary.subList(0, split).forEachIndexed { idx, vocab ->
                                SimpleGlossaryRow(
                                    vocab = vocab,
                                    index = idx,
                                    textZoomScale = textZoomScale,
                                    isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = onToggleBookmark
                                )
                                if (idx < split - 1) {
                                    HorizontalDivider(
                                        thickness = 0.6.dp,
                                        color = extended.bookPageRule.copy(alpha = 0.4f)
                                    )
                                }
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            val rightList = book.vocabulary.subList(split, book.vocabulary.size)
                            rightList.forEachIndexed { offset, vocab ->
                                SimpleGlossaryRow(
                                    vocab = vocab,
                                    index = split + offset,
                                    textZoomScale = textZoomScale,
                                    isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = onToggleBookmark
                                )
                                if (offset < rightList.lastIndex) {
                                    HorizontalDivider(
                                        thickness = 0.6.dp,
                                        color = extended.bookPageRule.copy(alpha = 0.4f)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        book.vocabulary.forEachIndexed { idx, vocab ->
                            SimpleGlossaryRow(
                                vocab = vocab,
                                index = idx,
                                textZoomScale = textZoomScale,
                                isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark
                            )
                            if (idx < book.vocabulary.lastIndex) {
                                HorizontalDivider(
                                    thickness = 0.6.dp,
                                    color = extended.bookPageRule.copy(alpha = 0.4f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SimpleGlossaryRow(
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
    val cleanMeaning = remember(vocab.meaning) {
        vocab.meaning.trim().replaceFirstChar { it.uppercase() }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = vocab.word.replaceFirstChar { it.uppercase() },
                fontFamily = PlusJakartaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (16.5f * textZoomScale).sp,
                lineHeight = (22f * textZoomScale).sp,
                color = extended.bookPaperInk
            )
            Text(
                text = cleanMeaning,
                fontFamily = LoraBookFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = (14.5f * textZoomScale).sp,
                lineHeight = (21f * textZoomScale).sp,
                color = extended.bookPaperMuted
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = { onSpeak(vocab.word, false, speakKey) },
                modifier = Modifier.testTag("vocab_listen_$index")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = stringResource(R.string.study_listen),
                    tint = if (isPlaying) {
                        extended.gold
                    } else if (extended.isDark) {
                        ElectricCyanPrimary
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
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
 * Multi-style Interactive Exercises page:
 * Supports Story Check, True or False, Complete the Line (Fill in the Blank),
 * Word Meaning (with audio), and Complete the Dialogue (speech bubble + audio).
 */
@Composable
internal fun OxfordExercisesPdfPage(
    book: GradedBook,
    pageNumber: Int,
    textZoomScale: Float,
    answeredOptions: Map<Int, Int>,
    onSelectOption: (Int, Int) -> Unit,
    onCompleteBook: () -> Unit,
    isSpeaking: Boolean = false,
    activeUtteranceKey: String? = null,
    onSpeak: (String, Boolean, String) -> Unit = { _, _, _ -> }
) {
    val extended = LocalWellspokenColors.current
    val totalCount = book.questions.size.coerceAtLeast(1)
    val answeredCount = answeredOptions.size
    val correctCount = remember(answeredOptions, book.questions) {
        book.questions.indices.count { idx ->
            answeredOptions[idx] == book.questions[idx].correctIndex
        }
    }
    val progress by animateFloatAsState(
        targetValue = answeredCount.toFloat() / totalCount.toFloat(),
        label = "exercises_progress"
    )

    Surface(
        shape = RoundedCornerShape(6.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("oxford_exercises_page")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            OxfordBookPageHeader(bookTitle = book.title, pageNumber = pageNumber)

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(R.string.book_exercises_heading),
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = (22f * textZoomScale).coerceAtMost(28f).sp,
                    color = extended.bookPaperInk,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$answeredCount of $totalCount answered · $correctCount correct",
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.5.sp,
                    color = if (answeredCount > 0 && correctCount == answeredCount) {
                        extended.mastery
                    } else {
                        extended.bookPaperMuted
                    }
                )
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    color = if (answeredCount == totalCount) extended.mastery else MaterialTheme.colorScheme.primary,
                    trackColor = extended.bookPageRule.copy(alpha = 0.4f),
                    strokeCap = StrokeCap.Round,
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .height(5.dp)
                        .clip(CircleShape)
                )
            }

            book.questions.forEachIndexed { qIdx, question ->
                OxfordQuestionBlock(
                    question = question,
                    questionNumber = qIdx + 1,
                    textZoomScale = textZoomScale,
                    selectedOption = answeredOptions[qIdx],
                    onSelectOption = { optIdx -> onSelectOption(qIdx, optIdx) },
                    isSpeaking = isSpeaking,
                    activeUtteranceKey = activeUtteranceKey,
                    onSpeak = onSpeak
                )
                if (qIdx < book.questions.lastIndex) {
                    HorizontalDivider(
                        thickness = 0.75.dp,
                        color = extended.bookPageRule.copy(alpha = 0.55f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (answeredCount < book.questions.size) {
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
                shape = RoundedCornerShape(12.dp),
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
    onSelectOption: (Int) -> Unit,
    isSpeaking: Boolean = false,
    activeUtteranceKey: String? = null,
    onSpeak: (String, Boolean, String) -> Unit = { _, _, _ -> }
) {
    val extended = LocalWellspokenColors.current

    Surface(
        shape = RoundedCornerShape(6.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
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
                onSelectOption = onSelectOption,
                isSpeaking = isSpeaking,
                activeUtteranceKey = activeUtteranceKey,
                onSpeak = onSpeak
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
    onSelectOption: (Int) -> Unit,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onSpeak: (String, Boolean, String) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val extended = LocalWellspokenColors.current
    val accentPrimary = if (extended.isDark) ElectricCyanPrimary else MaterialTheme.colorScheme.primary

    val (badgeLabel, badgeContainer, badgeContent) = when (question.type) {
        ExerciseType.STORY_CHECK -> Triple(
            "Story Check",
            extended.bookPageNumFill,
            accentPrimary
        )
        ExerciseType.TRUE_OR_FALSE -> Triple(
            "True or False",
            extended.gold.copy(alpha = 0.16f),
            if (extended.isDark) extended.gold else Color(0xFF915F06)
        )
        ExerciseType.FILL_IN_BLANK -> Triple(
            "Complete the Line",
            extended.masteryContainer.copy(alpha = 0.72f),
            extended.mastery
        )
        ExerciseType.WORD_MATCH -> Triple(
            "Word Meaning",
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f),
            MaterialTheme.colorScheme.onSecondaryContainer
        )
        ExerciseType.DIALOGUE_REPLY -> Triple(
            "Complete the Dialogue",
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
            MaterialTheme.colorScheme.onPrimaryContainer
        )
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Number + Exercise Style Badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = extended.bookPageNumFill,
                border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.7f))
            ) {
                Text(
                    text = "$questionNumber",
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = extended.bookPaperInk,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                )
            }
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = badgeContainer
            ) {
                Text(
                    text = badgeLabel,
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp,
                    color = badgeContent,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        // Main Prompt
        Text(
            text = question.prompt,
            fontFamily = LoraBookFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = (15.5f * textZoomScale).sp,
            lineHeight = (23f * textZoomScale).sp,
            color = extended.bookPaperInk
        )

        // Specialized interactive layout per ExerciseType
        when (question.type) {
            ExerciseType.TRUE_OR_FALSE -> {
                question.contextLine?.let { statement ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = extended.bookPageNumFill.copy(alpha = 0.72f),
                        border = BorderStroke(0.9.dp, extended.bookPageRule.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "\"$statement\"",
                            fontFamily = LoraBookFontFamily,
                            fontStyle = FontStyle.Italic,
                            fontSize = (15f * textZoomScale).sp,
                            lineHeight = (22.5f * textZoomScale).sp,
                            color = extended.bookPaperInk,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        )
                    }
                }

                // 2-Column Tactile True / False Cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    question.options.take(2).forEachIndexed { idx, label ->
                        val isSelected = selectedOption == idx
                        val isCorrectChoice = idx == question.correctIndex
                        val bgColor by animateColorAsState(
                            targetValue = when {
                                selectedOption == null -> extended.bookPageNumFill.copy(alpha = 0.45f)
                                isCorrectChoice -> extended.masteryContainer.copy(alpha = 0.85f)
                                isSelected -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f)
                                else -> Color.Transparent
                            },
                            label = "tf_bg_${questionNumber}_$idx"
                        )
                        val borderColor by animateColorAsState(
                            targetValue = when {
                                selectedOption == null -> extended.bookPageRule.copy(alpha = 0.75f)
                                isCorrectChoice -> extended.mastery
                                isSelected -> MaterialTheme.colorScheme.error
                                else -> extended.bookPageRule.copy(alpha = 0.3f)
                            },
                            label = "tf_border_${questionNumber}_$idx"
                        )
                        val iconTint = when {
                            selectedOption != null && isCorrectChoice -> extended.mastery
                            selectedOption != null && isSelected -> MaterialTheme.colorScheme.error
                            idx == 0 -> extended.mastery
                            else -> MaterialTheme.colorScheme.error.copy(alpha = 0.85f)
                        }

                        Surface(
                            onClick = {
                                if (selectedOption == null) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelectOption(idx)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = bgColor,
                            border = BorderStroke(1.25.dp, borderColor),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 56.dp)
                                .testTag("pdf_q_${questionNumber}_opt_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = if (idx == 0) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                    contentDescription = null,
                                    tint = iconTint,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = label,
                                    fontFamily = PlusJakartaFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = (15.5f * textZoomScale).sp,
                                    color = extended.bookPaperInk
                                )
                            }
                        }
                    }
                }
            }

            ExerciseType.FILL_IN_BLANK -> {
                val sentence = question.contextLine.orEmpty()
                val chosenWord = selectedOption?.let { question.options.getOrNull(it) }
                val correctWord = question.options.getOrNull(question.correctIndex)
                val fillSpeakKey = "ex_fill_$questionNumber"
                val isFillPlaying = isSpeaking && activeUtteranceKey == fillSpeakKey

                // Highlighted sentence box with live-filled blank slot
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = extended.bookPageNumFill.copy(alpha = 0.72f),
                    border = BorderStroke(0.9.dp, extended.bookPageRule.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 14.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val parts = sentence.split("______", limit = 2)
                        val annotatedLine = buildAnnotatedString {
                            append(parts.firstOrNull().orEmpty())
                            if (parts.size > 1) {
                                val slotText = chosenWord ?: "________"
                                val slotColor = when {
                                    selectedOption == null -> accentPrimary
                                    selectedOption == question.correctIndex -> extended.mastery
                                    else -> MaterialTheme.colorScheme.error
                                }
                                withStyle(
                                    SpanStyle(
                                        fontFamily = PlusJakartaFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = slotColor,
                                        textDecoration = TextDecoration.Underline
                                    )
                                ) {
                                    append(" $slotText ")
                                }
                                append(parts[1])
                            }
                        }
                        Text(
                            text = annotatedLine,
                            fontFamily = LoraBookFontFamily,
                            fontSize = (15.5f * textZoomScale).sp,
                            lineHeight = (23.5f * textZoomScale).sp,
                            color = extended.bookPaperInk,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                val spoken = if (selectedOption != null && correctWord != null) {
                                    sentence.replace("______", correctWord)
                                } else {
                                    sentence.replace("______", "blank")
                                }
                                onSpeak(spoken, false, fillSpeakKey)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = stringResource(R.string.study_listen),
                                tint = if (isFillPlaying) extended.gold else accentPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                // 2x2 Grid of Word Chips
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    question.options.chunked(2).forEachIndexed { rowIdx, rowOptions ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowOptions.forEachIndexed { colIdx, wordChoice ->
                                val idx = rowIdx * 2 + colIdx
                                val isSelected = selectedOption == idx
                                val isCorrectChoice = idx == question.correctIndex
                                val bgColor by animateColorAsState(
                                    targetValue = when {
                                        selectedOption == null -> extended.bookPaper
                                        isCorrectChoice -> extended.masteryContainer.copy(alpha = 0.85f)
                                        isSelected -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f)
                                        else -> Color.Transparent
                                    },
                                    label = "fib_bg_${questionNumber}_$idx"
                                )
                                val borderColor by animateColorAsState(
                                    targetValue = when {
                                        selectedOption == null -> extended.bookPageRule.copy(alpha = 0.8f)
                                        isCorrectChoice -> extended.mastery
                                        isSelected -> MaterialTheme.colorScheme.error
                                        else -> extended.bookPageRule.copy(alpha = 0.3f)
                                    },
                                    label = "fib_border_${questionNumber}_$idx"
                                )
                                Surface(
                                    onClick = {
                                        if (selectedOption == null) {
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            onSelectOption(idx)
                                        }
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    color = bgColor,
                                    border = BorderStroke(1.1.dp, borderColor),
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 50.dp)
                                        .testTag("pdf_q_${questionNumber}_opt_$idx")
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                                    ) {
                                        Text(
                                            text = wordChoice,
                                            fontFamily = PlusJakartaFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = (15f * textZoomScale).sp,
                                            color = extended.bookPaperInk,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                            if (rowOptions.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            ExerciseType.WORD_MATCH -> {
                val targetWord = question.focusWord.orEmpty()
                val wordSpeakKey = "ex_word_$questionNumber"
                val isWordPlaying = isSpeaking && activeUtteranceKey == wordSpeakKey

                // Spotlight Word Banner with Listen button
                if (targetWord.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = extended.bookPageNumFill.copy(alpha = 0.82f),
                        border = BorderStroke(1.dp, accentPrimary.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = targetWord.replaceFirstChar { it.uppercase() },
                                fontFamily = PlusJakartaFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = (20f * textZoomScale).sp,
                                color = accentPrimary
                            )
                            IconButton(
                                onClick = { onSpeak(targetWord, false, wordSpeakKey) }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = stringResource(R.string.study_listen),
                                    tint = if (isWordPlaying) extended.gold else accentPrimary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }

                StandardOptionRows(
                    question = question,
                    questionNumber = questionNumber,
                    textZoomScale = textZoomScale,
                    selectedOption = selectedOption,
                    onSelectOption = { idx ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(idx)
                    }
                )
            }

            ExerciseType.DIALOGUE_REPLY -> {
                val spokenPrompt = question.contextLine.orEmpty()
                val dialogSpeakKey = "ex_dialog_$questionNumber"
                val isDialogPlaying = isSpeaking && activeUtteranceKey == dialogSpeakKey

                // Conversational Speech Bubble Card with Listen button
                if (spokenPrompt.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 14.dp,
                            topEnd = 14.dp,
                            bottomEnd = 14.dp,
                            bottomStart = 4.dp
                        ),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                        border = BorderStroke(1.dp, accentPrimary.copy(alpha = 0.32f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 14.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Chat,
                                contentDescription = null,
                                tint = accentPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = spokenPrompt,
                                fontFamily = LoraBookFontFamily,
                                fontStyle = FontStyle.Italic,
                                fontSize = (15f * textZoomScale).sp,
                                lineHeight = (22f * textZoomScale).sp,
                                color = extended.bookPaperInk,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = {
                                    onSpeak(spokenPrompt.replace("\"", ""), false, dialogSpeakKey)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = stringResource(R.string.study_listen),
                                    tint = if (isDialogPlaying) extended.gold else accentPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }

                StandardOptionRows(
                    question = question,
                    questionNumber = questionNumber,
                    textZoomScale = textZoomScale,
                    selectedOption = selectedOption,
                    onSelectOption = { idx ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(idx)
                    }
                )
            }

            ExerciseType.STORY_CHECK -> {
                StandardOptionRows(
                    question = question,
                    questionNumber = questionNumber,
                    textZoomScale = textZoomScale,
                    selectedOption = selectedOption,
                    onSelectOption = { idx ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(idx)
                    }
                )
            }
        }

        AnimatedVisibility(visible = selectedOption != null) {
            val isCorrect = selectedOption == question.correctIndex
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isCorrect) {
                    extended.masteryContainer.copy(alpha = 0.45f)
                } else {
                    MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "${if (isCorrect) stringResource(R.string.study_quiz_correct) else stringResource(R.string.book_question_review_answer)} ${question.explanation}",
                    fontFamily = LoraBookFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = (13.8f * textZoomScale).sp,
                    lineHeight = (20.5f * textZoomScale).sp,
                    color = if (isCorrect) extended.mastery else MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun StandardOptionRows(
    question: BookQuestion,
    questionNumber: Int,
    textZoomScale: Float,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val letters = listOf("a", "b", "c", "d")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                        onSelectOption(idx)
                    }
                },
                shape = RoundedCornerShape(8.dp),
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
                FastDrawableImage(
                    drawableRes = R.drawable.img_lesson_celebration_1797463742920,
                    contentDescription = stringResource(R.string.cd_celebration_art),
                    targetWidthPx = ImageDecodeBuckets.THUMB_WIDTH_PX,
                    placeholderColor = extended.bookPageNumFill,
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
                    imageVector = Icons.Rounded.MenuBook,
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
