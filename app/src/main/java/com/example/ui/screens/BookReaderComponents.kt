package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChapterArtworkCatalog
import com.example.data.ChapterWatercolorArt
import com.example.model.BookChapter
import com.example.model.BookLevelInfo
import com.example.model.BookVocabWord
import com.example.model.GradedBook
import com.example.ui.components.AudioPillButton
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.oxfordBlueCoverForBook
import kotlin.math.PI
import kotlin.math.sin

internal enum class StudyHighlightColor {
    GREEN,
    SKY,
    YELLOW,
    ROSE
}

@Composable
internal fun StudyHighlightColor.resolvePaperColor(): Color {
    val extended = LocalWellspokenColors.current
    return when (this) {
        StudyHighlightColor.GREEN -> extended.highlightGreen
        StudyHighlightColor.SKY -> extended.highlightSky
        StudyHighlightColor.YELLOW -> extended.highlightYellow
        StudyHighlightColor.ROSE -> extended.highlightRose
    }
}

/**
 * Splits a chapter body into clean printed book paragraphs and spoken dialogue lines.
 */
internal fun splitIntoStoryParagraphs(body: String): List<String> {
    val trimmed = body.trim()
    if (trimmed.contains('\n')) {
        return trimmed
            .split(Regex("\\n+"))
            .map { it.trim() }
            .filter { it.isNotBlank() }
    }
    val sentences = trimmed
        .split(Regex("(?<=[.!?])\\s+"))
        .filter { it.isNotBlank() }
    if (sentences.size <= 2) return listOf(trimmed)
    val paragraphs = mutableListOf<String>()
    var i = 0
    while (i < sentences.size) {
        val nextChunk = if (i + 1 < sentences.size) {
            "${sentences[i]} ${sentences[i + 1]}"
        } else {
            sentences[i]
        }
        paragraphs.add(nextChunk)
        i += 2
    }
    return paragraphs
}

@Composable
internal fun rememberOxfordBookParagraph(
    paragraph: String,
    vocabulary: List<BookVocabWord>,
    highlightBackground: Color?
): AnnotatedString {
    val extended = LocalWellspokenColors.current
    val inkColor = extended.bookPaperInk
    val vocabHighlightColor = if (extended.isDark) {
        com.example.ui.theme.ElectricCyanPrimary
    } else {
        MaterialTheme.colorScheme.primary
    }
    return remember(paragraph, vocabulary, highlightBackground, inkColor, vocabHighlightColor) {
        buildAnnotatedString {
            append(paragraph)
            if (highlightBackground != null) {
                addStyle(
                    style = SpanStyle(background = highlightBackground),
                    start = 0,
                    end = paragraph.length
                )
            }
            val lower = paragraph.lowercase()
            vocabulary.forEach { vocab ->
                val target = vocab.word.lowercase()
                var idx = lower.indexOf(target)
                while (idx >= 0) {
                    val endIdx = idx + target.length
                    val validStart = idx == 0 || !lower[idx - 1].isLetter()
                    val validEnd = endIdx == lower.length || !lower[endIdx].isLetter()
                    if (validStart && validEnd) {
                        addStyle(
                            style = SpanStyle(
                                color = vocabHighlightColor,
                                fontWeight = FontWeight.Bold,
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
                            ),
                            start = idx,
                            end = endIdx
                        )
                        addStringAnnotation(
                            tag = VOCAB_ANNOTATION_TAG,
                            annotation = vocab.id,
                            start = idx,
                            end = endIdx
                        )
                    }
                    idx = lower.indexOf(target, startIndex = endIdx)
                }
            }
        }
    }
}

internal const val VOCAB_ANNOTATION_TAG = "vocab_id"

/**
 * Iconic Oxford Bookworms deep navy cover page with top-right series tab, white-framed
 * halal watercolor artwork, warm ivory serif title, and signature gold wavy footer rule.
 */
@Composable
internal fun OxfordBookCoverPage(
    book: GradedBook,
    levelInfo: BookLevelInfo,
    fullStoryText: String,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onSpeak: (String, Boolean, String) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val coverArt = remember(book.id) { ChapterArtworkCatalog.coverArtForBook(book) }
    val coverBlueTone = remember(book.levelNumber, book.bookNumber) {
        oxfordBlueCoverForBook(book.levelNumber, book.bookNumber)
    }
    val waveColor = extended.oxfordCoverGoldWave

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = coverBlueTone,
        shadowElevation = 6.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("oxford_book_cover")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, bottom = 20.dp)
        ) {
            // Top-right crisp white series tab echoing Oxford Bookworms covers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Wellspoken",
                            fontFamily = LoraBookFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Italic,
                            fontSize = 18.sp,
                            color = coverBlueTone
                        )
                        Canvas(
                            modifier = Modifier
                                .width(78.dp)
                                .height(6.dp)
                        ) {
                            val path = Path().apply {
                                moveTo(0f, size.height * 0.65f)
                                cubicTo(
                                    size.width * 0.35f, 0f,
                                    size.width * 0.65f, size.height,
                                    size.width, size.height * 0.35f
                                )
                            }
                            drawPath(
                                path = path,
                                color = waveColor,
                                style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Cover Title + White-Framed Halal Watercolor Plate
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = book.title.uppercase(),
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 28.sp,
                    lineHeight = 35.sp,
                    letterSpacing = 1.6.sp,
                    color = extended.oxfordCoverIvory
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .width(34.dp)
                            .height(2.dp)
                            .background(extended.oxfordCoverGoldWave)
                    )
                    Text(
                        text = "${book.virtueTag}  ·  ${book.settingContext}",
                        fontFamily = LoraBookFontFamily,
                        fontStyle = FontStyle.Italic,
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Crisp white-bordered watercolor plate window
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(3.dp, Color.White))
                        .background(Color.White)
                ) {
                    FastDrawableImage(
                        drawableRes = coverArt.drawableRes,
                        contentDescription = coverArt.contentDescription,
                        targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX,
                        placeholderColor = coverBlueTone,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 10f)
                    )
                }

                Text(
                    text = book.teaser,
                    fontFamily = LoraBookFontFamily,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = Color.White.copy(alpha = 0.88f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Signature Gold Wavy Ribbon + Stage Line
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .weight(1f)
                        .height(12.dp)
                ) {
                    val path = Path()
                    val steps = 64
                    val amplitude = size.height * 0.34f
                    val midY = size.height * 0.5f
                    for (i in 0..steps) {
                        val t = i.toFloat() / steps.toFloat()
                        val x = t * size.width
                        val y = midY + sin(t * 2f * PI.toFloat() * 5.5f) * amplitude
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    drawPath(
                        path = path,
                        color = waveColor,
                        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                    )
                }

                Text(
                    text = "STAGE ${book.levelNumber}  ·  ${levelInfo.headwords} HEADWORDS",
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.sp,
                    letterSpacing = 1.4.sp,
                    color = Color.White.copy(alpha = 0.94f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Single Quiet Full-Story Audio Control on Cover
            Box(modifier = Modifier.padding(horizontal = 24.dp)) {
                AudioPillButton(
                    label = stringResource(R.string.book_listen_full_story),
                    slow = false,
                    isPlaying = isSpeaking && activeUtteranceKey == "full_${book.id}",
                    onClick = { onSpeak(fullStoryText, false, "full_${book.id}") },
                    modifier = Modifier.fillMaxWidth(),
                    testTagName = "pdf_listen_full_story"
                )
            }
        }
    }
}

/**
 * Authentic Oxford Bookworms running page header: thin horizontal rule, centered italic
 * book title on odd pages, and crisp framed page number box alternating left/right.
 */
@Composable
internal fun OxfordBookPageHeader(
    bookTitle: String,
    pageNumber: Int
) {
    val extended = LocalWellspokenColors.current
    val isOddPage = pageNumber % 2 == 1

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (!isOddPage) {
            OxfordPageNumberBox(pageNumber = pageNumber)
        }

        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = extended.bookPageRule
        )

        if (isOddPage) {
            Text(
                text = bookTitle,
                fontFamily = LoraBookFontFamily,
                fontStyle = FontStyle.Italic,
                fontSize = 13.sp,
                color = extended.bookPaperMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 1.dp,
                color = extended.bookPageRule
            )
            OxfordPageNumberBox(pageNumber = pageNumber)
        }
    }
}

@Composable
private fun OxfordPageNumberBox(pageNumber: Int) {
    val extended = LocalWellspokenColors.current
    Surface(
        color = extended.bookPageNumFill,
        border = BorderStroke(1.dp, extended.bookPageRule),
        shape = RoundedCornerShape(2.dp)
    ) {
        Text(
            text = pageNumber.toString(),
            fontFamily = LoraBookFontFamily,
            fontSize = 12.sp,
            color = extended.bookPaperMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(horizontal = 10.dp, vertical = 2.dp)
        )
    }
}

/**
 * Framed halal watercolor illustration matching the Oxford Bookworms printed figure style:
 * thin white mat, hairline frame border, and centered italic serif caption directly beneath.
 */
@Composable
private fun OxfordFramedIllustration(
    art: ChapterWatercolorArt,
    modifier: Modifier = Modifier
) {
    val extended = LocalWellspokenColors.current
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            color = extended.bookPaper,
            border = BorderStroke(1.dp, extended.bookImageMatBorder),
            shape = RoundedCornerShape(1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            FastDrawableImage(
                drawableRes = art.drawableRes,
                contentDescription = art.contentDescription,
                targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX,
                placeholderColor = extended.bookPageNumFill,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
                    .aspectRatio(16f / 10f)
            )
        }
        Text(
            text = art.sceneCaption,
            fontFamily = LoraBookFontFamily,
            fontStyle = FontStyle.Italic,
            fontSize = 13.sp,
            color = extended.bookPaperMuted,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Authentic Oxford Bookworms printed chapter page: pure crisp paper sheet, running top rule
 * with page number box, bold numbered heading ("1  The Morning Scent"), classic serif prose,
 * alternating framed halal watercolor figure with italic caption, and optional pastel highlighting.
 */
@Composable
internal fun OxfordChapterPdfPage(
    book: GradedBook,
    chapter: BookChapter,
    textZoomScale: Float,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    highlighterActive: Boolean,
    lineHighlights: Map<String, StudyHighlightColor>,
    onToggleLineHighlight: (String) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val art = remember(book.id, chapter.chapterNumber) {
        ChapterArtworkCatalog.artForChapter(book, chapter)
    }
    val paragraphs = remember(chapter.body) { splitIntoStoryParagraphs(chapter.body) }
    val spokenBody = remember(chapter.heading, chapter.body) {
        "${chapter.heading}. ${chapter.body.replace("\n", " ")}"
    }
    val readKey = "chapter_${book.id}_${chapter.chapterNumber}"
    val isChapterPlaying = isSpeaking && activeUtteranceKey == readKey

    val baseBodySize = MaterialTheme.typography.bodyLarge.fontSize.value
    val scaledFontSp = (baseBodySize * 1.08f * textZoomScale).sp
    val scaledLineHeightSp = (baseBodySize * 1.08f * textZoomScale * 1.66f).sp
    val imageFirst = chapter.chapterNumber % 2 == 0

    Surface(
        shape = RoundedCornerShape(4.dp),
        color = extended.bookPaper,
        border = BorderStroke(0.75.dp, extended.bookPageRule.copy(alpha = 0.65f)),
        shadowElevation = 3.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_sheet_${chapter.chapterNumber}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OxfordBookPageHeader(
                bookTitle = book.title,
                pageNumber = chapter.chapterNumber
            )

            // Numbered Oxford Chapter Title + Crisp Vivid Blue Listen Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = oxfordBlueCoverForBook(book.levelNumber, book.bookNumber),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = chapter.chapterNumber.toString(),
                            fontFamily = PlusJakartaFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = (16f * textZoomScale).coerceAtMost(21f).sp,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = chapter.heading,
                        fontFamily = PlusJakartaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = (20f * textZoomScale).coerceAtMost(26f).sp,
                        lineHeight = (26f * textZoomScale).coerceAtMost(34f).sp,
                        color = extended.bookPaperInk
                    )
                }

                IconButton(
                    onClick = { onSpeak(spokenBody, false, readKey) },
                    modifier = Modifier.testTag("chapter_listen_${chapter.chapterNumber}")
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                color = if (isChapterPlaying) {
                                    extended.gold
                                } else {
                                    MaterialTheme.colorScheme.primaryContainer
                                },
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = stringResource(R.string.book_listen_chapter),
                            tint = if (isChapterPlaying) {
                                MaterialTheme.colorScheme.onSecondary
                            } else {
                                MaterialTheme.colorScheme.primary
                            },
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }

            // Even chapters show framed illustration first (just like Oxford Bookworms Page 2 / 4 / 6)
            if (imageFirst) {
                OxfordFramedIllustration(art = art)
            }

            // Adaptive Book Typography: authentic 2-column print on tablets/wide screens, crisp single column on phones
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val useTwoColumns = maxWidth >= 560.dp && paragraphs.size >= 2
                if (useTwoColumns) {
                    val splitIndex = (paragraphs.size + 1) / 2
                    val leftColumn = paragraphs.subList(0, splitIndex)
                    val rightColumn = paragraphs.subList(splitIndex, paragraphs.size)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            leftColumn.forEachIndexed { localIdx, paragraph ->
                                OxfordBookParagraphLine(
                                    book = book,
                                    chapterNumber = chapter.chapterNumber,
                                    paragraphIndex = localIdx,
                                    paragraph = paragraph,
                                    scaledFontSp = scaledFontSp,
                                    scaledLineHeightSp = scaledLineHeightSp,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    highlighterActive = highlighterActive,
                                    appliedHighlight = lineHighlights["${chapter.chapterNumber}_$localIdx"],
                                    onToggleLineHighlight = onToggleLineHighlight,
                                    onSpeak = onSpeak
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rightColumn.forEachIndexed { localIdx, paragraph ->
                                val realIdx = splitIndex + localIdx
                                OxfordBookParagraphLine(
                                    book = book,
                                    chapterNumber = chapter.chapterNumber,
                                    paragraphIndex = realIdx,
                                    paragraph = paragraph,
                                    scaledFontSp = scaledFontSp,
                                    scaledLineHeightSp = scaledLineHeightSp,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    highlighterActive = highlighterActive,
                                    appliedHighlight = lineHighlights["${chapter.chapterNumber}_$realIdx"],
                                    onToggleLineHighlight = onToggleLineHighlight,
                                    onSpeak = onSpeak
                                )
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        paragraphs.forEachIndexed { pIdx, paragraph ->
                            OxfordBookParagraphLine(
                                book = book,
                                chapterNumber = chapter.chapterNumber,
                                paragraphIndex = pIdx,
                                paragraph = paragraph,
                                scaledFontSp = scaledFontSp,
                                scaledLineHeightSp = scaledLineHeightSp,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                highlighterActive = highlighterActive,
                                appliedHighlight = lineHighlights["${chapter.chapterNumber}_$pIdx"],
                                onToggleLineHighlight = onToggleLineHighlight,
                                onSpeak = onSpeak
                            )
                        }
                    }
                }
            }

            // Odd chapters place the framed watercolor illustration below the story text (like Page 1 / 3 / 5)
            if (!imageFirst) {
                Spacer(modifier = Modifier.height(2.dp))
                OxfordFramedIllustration(art = art)
            }
        }
    }
}

@Composable
private fun OxfordBookParagraphLine(
    book: GradedBook,
    chapterNumber: Int,
    paragraphIndex: Int,
    paragraph: String,
    scaledFontSp: androidx.compose.ui.unit.TextUnit,
    scaledLineHeightSp: androidx.compose.ui.unit.TextUnit,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    highlighterActive: Boolean,
    appliedHighlight: StudyHighlightColor?,
    onToggleLineHighlight: (String) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val lineId = "${chapterNumber}_$paragraphIndex"
    val speakKey = "line_${book.id}_$lineId"
    val isLinePlaying = isSpeaking && activeUtteranceKey == speakKey

    val markerColor = appliedHighlight?.resolvePaperColor()
        ?: if (isLinePlaying) extended.highlightSky.copy(alpha = 0.55f) else null

    val displayParagraph = remember(paragraph, paragraphIndex) {
        if (paragraphIndex > 0 && !paragraph.startsWith("\"")) {
            "    $paragraph"
        } else {
            paragraph
        }
    }
    val annotated = rememberOxfordBookParagraph(
        paragraph = displayParagraph,
        vocabulary = book.vocabulary,
        highlightBackground = markerColor
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable {
                if (highlighterActive) {
                    onToggleLineHighlight(lineId)
                } else {
                    onSpeak(paragraph, false, speakKey)
                }
            }
            .padding(vertical = 2.dp)
            .testTag("dialogue_turn_${chapterNumber}_$paragraphIndex"),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = annotated,
            fontFamily = LoraBookFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = scaledFontSp,
            lineHeight = scaledLineHeightSp,
            color = extended.bookPaperInk
        )
    }
}
