package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.LocalOverscrollConfiguration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChapterArtworkCatalog
import com.example.model.BookChapter
import com.example.model.BookLevelInfo
import com.example.model.BookVocabWord
import com.example.model.GradedBook
import com.example.ui.DashboardData
import com.example.ui.components.AudioPillButton
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.components.LiveSoundWaveBars
import com.example.ui.components.preloadDrawable
import com.example.ui.theme.ElectricCyanPrimary
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.oxfordBlueCoverForBook
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.absoluteValue
import kotlin.math.sin

/**
 * Full-screen classic Oxford Bookworms printed-page vertical swipe reader (`VerticalPager`).
 * - Pure edge-to-edge warm book paper while reading (tap header, artwork, or footer for controls).
 * - Centered running header + hairline rule, bold serif chapter title, soft-feathered watercolor
 *   illustration blended organically onto the paper, indented classic serif prose, and book footer.
 * - Tap any underlined vocabulary word for an instant Quick Word Peek Card; tap any paragraph to
 *   hear it aloud (or highlight); live paragraph-synced narration with `1x / 0.75x` speed toggle.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun StorySwipeVerticalReader(
    pagerState: PagerState,
    book: GradedBook,
    levelInfo: BookLevelInfo,
    fullStoryText: String,
    initialSlide: Int,
    textZoomScale: Float,
    chromeVisible: Boolean,
    onToggleChrome: () -> Unit,
    dashboardData: DashboardData,
    answeredOptions: Map<Int, Int>,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    activeSequenceKey: String?,
    slowSpeechMode: Boolean,
    highlighterActive: Boolean,
    lineHighlights: Map<String, StudyHighlightColor>,
    onToggleLineHighlight: (String) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onSpeakSequence: (String, List<Pair<String, String>>, Boolean, Boolean) -> Unit,
    onToggleSlowSpeech: () -> Unit,
    onReadingSlideChanged: (Int) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit,
    onSelectQuestionOption: (Int, Int) -> Unit,
    onCompleteBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current
    val context = LocalContext.current
    val totalSlides = book.chapters.size + 3 // Cover + Chapters + Glossary + Exercises

    var inspectedWord by remember(book.id) { mutableStateOf<BookVocabWord?>(null) }
    var showImmersiveHint by remember(book.id, initialSlide) { mutableStateOf(true) }
    var hasSettledOnce by remember(book.id) { mutableStateOf(false) }

    // Auto-fade the sleek entry / resumed hint pill after 2.6 seconds so the page stays 100% pure
    LaunchedEffect(book.id, initialSlide) {
        delay(2600L)
        showImmersiveHint = false
    }

    // Persist bookmark on real page moves, dismiss peek card, give haptic tick, and pre-warm next art
    LaunchedEffect(pagerState.settledPage, book.id) {
        inspectedWord = null
        val settled = pagerState.settledPage
        if (hasSettledOnce) {
            if (settled in 0..book.chapters.size) {
                onReadingSlideChanged(settled)
            }
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        } else {
            hasSettledOnce = true
        }
        val nextChapterIdx = settled
        if (nextChapterIdx in book.chapters.indices) {
            val nextArt = ChapterArtworkCatalog.artForChapter(book, book.chapters[nextChapterIdx])
            preloadDrawable(context, nextArt.drawableRes, ImageDecodeBuckets.BANNER_WIDTH_PX)
        }
    }

    val storyFlingBehavior = PagerDefaults.flingBehavior(
        state = pagerState,
        snapPositionalThreshold = 0.22f,
        snapAnimationSpec = spring(
            dampingRatio = 0.90f,
            stiffness = Spring.StiffnessMediumLow
        )
    )

    Box(modifier = modifier.fillMaxSize()) {
        CompositionLocalProvider(LocalOverscrollConfiguration provides null) {
            VerticalPager(
                state = pagerState,
                key = { idx -> "${book.id}_$idx" },
                beyondViewportPageCount = 1,
                flingBehavior = storyFlingBehavior,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("story_swipe_vertical_pager")
            ) { pageIndex ->
                val offsetProvider = remember(pagerState, pageIndex) {
                    { (pagerState.currentPage - pageIndex) + pagerState.currentPageOffsetFraction }
                }
                val isCurrentSlide by remember(pagerState, pageIndex) {
                    derivedStateOf { pagerState.settledPage == pageIndex }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clipToBounds()
                        .graphicsLayer {
                            val absOffset = offsetProvider().absoluteValue.coerceIn(0f, 1f)
                            alpha = 1f - (absOffset * 0.10f)
                        }
                ) {
                    when {
                        pageIndex == 0 -> StoryCoverFullScreenSlide(
                            book = book,
                            levelInfo = levelInfo,
                            fullStoryText = fullStoryText,
                            slowSpeechMode = slowSpeechMode,
                            offsetProvider = offsetProvider,
                            isCurrentSlide = isCurrentSlide,
                            isSpeaking = isSpeaking,
                            activeUtteranceKey = activeUtteranceKey,
                            onToggleChrome = onToggleChrome,
                            onSpeak = onSpeak,
                            onSwipeNext = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(1.coerceAtMost(totalSlides - 1))
                                }
                            }
                        )

                        pageIndex in 1..book.chapters.size -> {
                            val chapter = book.chapters[pageIndex - 1]
                            val nextHintLabel = if (pageIndex < book.chapters.size) {
                                "Chapter ${pageIndex + 1}"
                            } else {
                                stringResource(R.string.book_glossary_heading)
                            }
                            StoryChapterBookPageSlide(
                                book = book,
                                chapter = chapter,
                                nextHintLabel = nextHintLabel,
                                isCurrentSlide = isCurrentSlide,
                                chromeVisible = chromeVisible,
                                textZoomScale = textZoomScale,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                activeSequenceKey = activeSequenceKey,
                                slowSpeechMode = slowSpeechMode,
                                highlighterActive = highlighterActive,
                                lineHighlights = lineHighlights,
                                onToggleChrome = onToggleChrome,
                                onToggleLineHighlight = onToggleLineHighlight,
                                onInspectVocabWord = { word ->
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    inspectedWord = word
                                },
                                onSpeak = onSpeak,
                                onSpeakSequence = onSpeakSequence,
                                onToggleSlowSpeech = onToggleSlowSpeech,
                                onSwipeNext = {
                                    coroutineScope.launch {
                                        pagerState.animateScrollToPage((pageIndex + 1).coerceAtMost(totalSlides - 1))
                                    }
                                }
                            )
                        }

                        pageIndex == book.chapters.size + 1 -> StoryStudyFullScreenSlide(
                            book = book,
                            nextHintLabel = stringResource(R.string.book_exercises_heading),
                            isCurrentSlide = isCurrentSlide,
                            onToggleChrome = onToggleChrome,
                            onSwipeNext = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage((pageIndex + 1).coerceAtMost(totalSlides - 1))
                                }
                            }
                        ) {
                            OxfordGlossaryPdfPage(
                                book = book,
                                pageNumber = book.chapters.size + 1,
                                textZoomScale = textZoomScale,
                                dashboardData = dashboardData,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                onSpeak = onSpeak,
                                onToggleBookmark = onToggleBookmark
                            )
                        }

                        else -> StoryStudyFullScreenSlide(
                            book = book,
                            nextHintLabel = null,
                            isCurrentSlide = isCurrentSlide,
                            onToggleChrome = onToggleChrome,
                            onSwipeNext = null
                        ) {
                            OxfordExercisesPdfPage(
                                book = book,
                                pageNumber = book.chapters.size + 2,
                                textZoomScale = textZoomScale,
                                answeredOptions = answeredOptions,
                                onSelectOption = onSelectQuestionOption,
                                onCompleteBook = onCompleteBook,
                                isSpeaking = isSpeaking,
                                activeUtteranceKey = activeUtteranceKey,
                                onSpeak = onSpeak
                            )
                        }
                    }
                }
            }
        }

        // Sleek auto-fading hint or "Resumed · Chapter X" capsule on entry (hidden once chrome opens)
        AnimatedVisibility(
            visible = showImmersiveHint && !chromeVisible,
            enter = fadeIn(tween(240)) + slideInVertically { it / 2 },
            exit = fadeOut(tween(280)) + slideOutVertically { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 44.dp)
        ) {
            val extended = LocalWellspokenColors.current
            val isResumed = initialSlide in 1..book.chapters.size
            Surface(
                shape = CircleShape,
                color = oxfordBlueCoverForBook(book.levelNumber, book.bookNumber).copy(alpha = 0.92f),
                border = BorderStroke(1.dp, extended.oxfordCoverGoldWave.copy(alpha = 0.85f)),
                shadowElevation = 6.dp,
                modifier = Modifier.testTag("story_resumed_pill")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    if (isResumed) {
                        Icon(
                            imageVector = Icons.Rounded.Bookmark,
                            contentDescription = null,
                            tint = extended.oxfordCoverGoldWave,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                    Text(
                        text = if (isResumed) {
                            "Resumed · Ch $initialSlide · Tap artwork for controls"
                        } else {
                            "Tap header or artwork for audio & settings"
                        },
                        fontFamily = PlusJakartaFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }
        }

        // Non-intrusive Quick Word Peek Card (appears only when tapping a bold underlined vocab word)
        AnimatedVisibility(
            visible = inspectedWord != null,
            enter = fadeIn(tween(180)) + slideInVertically(
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
            ) { it / 2 },
            exit = fadeOut(tween(160)) + slideOutVertically { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(start = 16.dp, end = 16.dp, bottom = if (chromeVisible) 86.dp else 20.dp)
        ) {
            inspectedWord?.let { vocab ->
                val isBookmarked = dashboardData.wordProgress[vocab.id]?.bookmarked ?: false
                QuickWordPeekCard(
                    vocab = vocab,
                    isBookmarked = isBookmarked,
                    isPlaying = isSpeaking && activeUtteranceKey == "peek_${vocab.id}",
                    onSpeakWord = {
                        onSpeak("${vocab.word}. ${vocab.example}", slowSpeechMode, "peek_${vocab.id}")
                    },
                    onToggleBookmark = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onToggleBookmark(vocab.id, isBookmarked, false)
                    },
                    onDismiss = { inspectedWord = null }
                )
            }
        }

        // Slim vertical Stories progress rail shown only when reader controls are revealed
        AnimatedVisibility(
            visible = chromeVisible,
            enter = fadeIn(tween(200)),
            exit = fadeOut(tween(160)),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 6.dp)
        ) {
            VerticalStoryRailIndicator(
                totalSlides = totalSlides,
                currentSlideProvider = { pagerState.settledPage }
            )
        }
    }
}

@Composable
private fun QuickWordPeekCard(
    vocab: BookVocabWord,
    isBookmarked: Boolean,
    isPlaying: Boolean,
    onSpeakWord: () -> Unit,
    onToggleBookmark: () -> Unit,
    onDismiss: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val isDarkPaper = extended.bookPaper.luminance() < 0.25f
    val accent = if (isDarkPaper) ElectricCyanPrimary else MaterialTheme.colorScheme.primary

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = extended.bookPaper.copy(alpha = 0.99f),
        border = BorderStroke(1.2.dp, extended.oxfordCoverGoldWave.copy(alpha = 0.85f)),
        shadowElevation = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("story_word_peek_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = vocab.word.replaceFirstChar { it.uppercase() },
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 19.sp,
                    color = extended.bookPaperInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onSpeakWord,
                        modifier = Modifier.testTag("word_peek_listen")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = stringResource(R.string.study_listen),
                            tint = if (isPlaying) extended.gold else accent,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("word_peek_bookmark")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = stringResource(R.string.cd_bookmark_word),
                            tint = if (isBookmarked) extended.gold else extended.bookPaperMuted,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("word_peek_close")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close_session),
                            tint = extended.bookPaperMuted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Text(
                text = vocab.meaning.trim().replaceFirstChar { it.uppercase() },
                fontFamily = LoraBookFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 15.5.sp,
                lineHeight = 22.sp,
                color = extended.bookPaperInk,
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}

@Composable
private fun StoryCoverFullScreenSlide(
    book: GradedBook,
    levelInfo: BookLevelInfo,
    fullStoryText: String,
    slowSpeechMode: Boolean,
    offsetProvider: () -> Float,
    isCurrentSlide: Boolean,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onToggleChrome: () -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onSwipeNext: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val coverArt = remember(book.id) { ChapterArtworkCatalog.coverArtForBook(book) }
    val coverBlue = remember(book.levelNumber, book.bookNumber) {
        oxfordBlueCoverForBook(book.levelNumber, book.bookNumber)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
            .background(coverBlue)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onToggleChrome
            )
            .testTag("story_slide_cover")
    ) {
        val minCoverHeight = maxHeight
        val coverScrollState = rememberScrollState()
        val coverCanScroll by remember(coverScrollState) {
            derivedStateOf { coverScrollState.maxValue > 0 || coverScrollState.value > 0 }
        }

        FastDrawableImage(
            drawableRes = coverArt.drawableRes,
            contentDescription = coverArt.contentDescription,
            targetWidthPx = ImageDecodeBuckets.STORY_FULL_WIDTH_PX,
            placeholderColor = coverBlue,
            contentScale = ContentScale.Crop,
            alignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    translationY = offsetProvider() * (size.height * 0.032f)
                    scaleX = 1.09f
                    scaleY = 1.09f
                }
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.00f to coverBlue.copy(alpha = 0.28f),
                            0.18f to Color.Transparent,
                            0.42f to Color.Transparent,
                            0.62f to coverBlue.copy(alpha = 0.78f),
                            0.84f to coverBlue.copy(alpha = 0.94f),
                            1.00f to coverBlue.copy(alpha = 0.98f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(coverScrollState, enabled = coverCanScroll)
                .heightIn(min = minCoverHeight)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(start = 22.dp, end = 22.dp, top = 16.dp, bottom = 22.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.95f),
                    shadowElevation = 4.dp
                ) {
                    Text(
                        text = "STAGE ${book.levelNumber} · ${levelInfo.headwords} HEADWORDS",
                        fontFamily = PlusJakartaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        letterSpacing = 0.8.sp,
                        color = coverBlue,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = extended.oxfordCoverGoldWave,
                    shadowElevation = 4.dp
                ) {
                    Text(
                        text = book.virtueTag,
                        fontFamily = PlusJakartaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = book.settingContext.uppercase(),
                    fontFamily = PlusJakartaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp,
                    letterSpacing = 1.6.sp,
                    color = extended.oxfordCoverGoldWave
                )

                Text(
                    text = book.title,
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 34.sp,
                    lineHeight = 41.sp,
                    color = Color.White
                )

                val waveColor = extended.oxfordCoverGoldWave
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.48f)
                        .height(10.dp)
                        .drawWithCache {
                            val path = Path()
                            val steps = 48
                            val amp = size.height * 0.34f
                            val midY = size.height * 0.5f
                            for (i in 0..steps) {
                                val t = i.toFloat() / steps.toFloat()
                                val x = t * size.width
                                val y = midY + sin(t * 2f * PI.toFloat() * 4f) * amp
                                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                            }
                            val stroke = Stroke(width = 2.8.dp.toPx(), cap = StrokeCap.Round)
                            onDrawBehind {
                                drawPath(path = path, color = waveColor, style = stroke)
                            }
                        }
                )

                Text(
                    text = book.teaser,
                    fontFamily = LoraBookFontFamily,
                    fontSize = 18.sp,
                    lineHeight = 26.sp,
                    color = Color.White.copy(alpha = 0.95f)
                )

                AudioPillButton(
                    label = stringResource(R.string.book_listen_full_story),
                    slow = slowSpeechMode,
                    isPlaying = isSpeaking && activeUtteranceKey == "full_${book.id}",
                    onClick = { onSpeak(fullStoryText, slowSpeechMode, "full_${book.id}") },
                    modifier = Modifier.fillMaxWidth(),
                    testTagName = "story_listen_full_book"
                )

                SwipeUpStoryCue(
                    label = stringResource(R.string.story_swipe_start_ch1),
                    tint = Color.White,
                    containerColor = Color.White.copy(alpha = 0.18f),
                    borderColor = Color.White.copy(alpha = 0.45f),
                    animateArrow = isCurrentSlide,
                    onClick = onSwipeNext,
                    testTagName = "story_swipe_cue_cover"
                )
            }
        }
    }
}

/**
 * Authentic full-screen printed book chapter page:
 * - Warm paper stretches edge-to-edge under status & navigation bars.
 * - Centered tracked header (`WELLSPOKEN LIBRARY  •  STAGE X`) + hairline rule.
 * - Centered bold serif heading (`Chapter X: Heading`).
 * - Soft-feathered watercolor illustration blended seamlessly right onto the paper.
 * - Indented classic Lora serif prose below (tap vocab words for instant peek, tap lines to listen).
 * - Classic printed page number (bottom-left) and `Wellspoken Press` imprint (bottom-right).
 * - Floating audio & navigation dock appears only when controls are revealed or narration plays.
 */
@Composable
private fun StoryChapterBookPageSlide(
    book: GradedBook,
    chapter: BookChapter,
    nextHintLabel: String,
    isCurrentSlide: Boolean,
    chromeVisible: Boolean,
    textZoomScale: Float,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    activeSequenceKey: String?,
    slowSpeechMode: Boolean,
    highlighterActive: Boolean,
    lineHighlights: Map<String, StudyHighlightColor>,
    onToggleChrome: () -> Unit,
    onToggleLineHighlight: (String) -> Unit,
    onInspectVocabWord: (BookVocabWord) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onSpeakSequence: (String, List<Pair<String, String>>, Boolean, Boolean) -> Unit,
    onToggleSlowSpeech: () -> Unit,
    onSwipeNext: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val art = remember(book.id, chapter.chapterNumber) {
        ChapterArtworkCatalog.artForChapter(book, chapter)
    }
    val chapterBlue = remember(book.levelNumber, book.bookNumber) {
        oxfordBlueCoverForBook(book.levelNumber, book.bookNumber)
    }
    val paragraphs = remember(chapter.body) { splitIntoStoryParagraphs(chapter.body) }
    val vocabById = remember(book.vocabulary) { book.vocabulary.associateBy { it.id } }
    val readKey = "chapter_${book.id}_${chapter.chapterNumber}"
    val paragraphSegments = remember(book.id, chapter.chapterNumber, paragraphs) {
        paragraphs.mapIndexed { idx, text ->
            "line_${book.id}_${chapter.chapterNumber}_$idx" to text
        }
    }
    val isChapterPlaying = isSpeaking && (activeSequenceKey == readKey || activeUtteranceKey == readKey)
    val showBottomDock = chromeVisible || isChapterPlaying

    val paperColor = extended.bookPaper
    val isDarkPaper = paperColor.luminance() < 0.25f
    val accentOnPaper = if (isDarkPaper) ElectricCyanPrimary else chapterBlue

    val textDensity = remember(chapter.body, paragraphs.size) {
        chapter.body.length + (paragraphs.size * 28)
    }

    val scrollState = rememberScrollState()
    val canScrollMore by remember(scrollState) {
        derivedStateOf { scrollState.canScrollForward }
    }
    val innerScrollEnabled by remember(scrollState) {
        derivedStateOf { scrollState.maxValue > 0 || scrollState.value > 0 }
    }
    val coroutineScope = rememberCoroutineScope()

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
            .background(paperColor)
            .drawWithCache {
                // Ultra-subtle tactile book-paper corner vignette (cached, zero per-frame allocations)
                val edgeTint = if (isDarkPaper) {
                    Color.Black.copy(alpha = 0.20f)
                } else {
                    extended.bookPageRule.copy(alpha = 0.16f)
                }
                val vignetteBrush = Brush.radialGradient(
                    colorStops = arrayOf(
                        0.00f to Color.Transparent,
                        0.68f to Color.Transparent,
                        1.00f to edgeTint
                    ),
                    center = Offset(size.width * 0.5f, size.height * 0.5f),
                    radius = size.maxDimension * 0.72f
                )
                onDrawBehind {
                    drawRect(brush = vignetteBrush)
                }
            }
            .testTag("story_slide_chapter_${chapter.chapterNumber}"),
        contentAlignment = Alignment.TopCenter
    ) {
        val pageMinHeight = maxHeight
        val isCompactHeight = maxHeight < 720.dp
        val plateHeight = (maxHeight * 0.21f).coerceIn(124.dp, 178.dp)

        // Large, effortless storybook typography sized to stay readable while fitting on one page
        val autoBaseSp = when {
            textDensity <= 390 -> if (isCompactHeight) 19.5f else 21.0f
            textDensity <= 510 -> if (isCompactHeight) 18.5f else 19.8f
            textDensity <= 640 -> if (isCompactHeight) 17.6f else 18.6f
            else -> if (isCompactHeight) 16.8f else 17.6f
        }
        val scaledFontSp = (autoBaseSp * textZoomScale).coerceIn(15.5f, 30f).sp
        val scaledLineHeightSp = (autoBaseSp * textZoomScale * 1.42f).coerceIn(22f, 42f).sp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(scrollState, enabled = innerScrollEnabled)
                .heightIn(min = pageMinHeight)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. Classic Centered Running Header + Hairline Rule (tap to toggle reader controls)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = onToggleChrome
                        )
                        .padding(top = 2.dp, bottom = 8.dp)
                        .testTag("story_running_header_${chapter.chapterNumber}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = "WELLSPOKEN LIBRARY  •  STAGE ${book.levelNumber}",
                        fontFamily = LoraBookFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        letterSpacing = 1.5.sp,
                        color = extended.bookPaperMuted,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    HorizontalDivider(
                        thickness = 0.85.dp,
                        color = extended.bookPageRule.copy(alpha = 0.85f),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // 2. Centered Classic Serif Chapter Title
                Text(
                    text = "Chapter ${chapter.chapterNumber}: ${chapter.heading}",
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = (23.5f * textZoomScale).coerceIn(20f, 32f).sp,
                    lineHeight = (30f * textZoomScale).coerceIn(26f, 40f).sp,
                    textAlign = TextAlign.Center,
                    color = extended.bookPaperInk,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = onToggleChrome
                        )
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                        .testTag("story_centered_header_ch_${chapter.chapterNumber}")
                )

                Spacer(modifier = Modifier.height(6.dp))

                // 3. Soft-Feathered Watercolor Illustration Painted Organically Into the Book Paper
                FeatheredBookWatercolorPlate(
                    drawableRes = art.drawableRes,
                    contentDescription = art.contentDescription,
                    paperColor = paperColor,
                    onClick = onToggleChrome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(plateHeight)
                        .testTag("story_book_illustration_${chapter.chapterNumber}")
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 4. Classic Indented Oxford Bookworms Serif Prose
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    paragraphs.forEachIndexed { pIdx, paragraph ->
                        ClassicBookParagraphLine(
                            book = book,
                            vocabById = vocabById,
                            chapterNumber = chapter.chapterNumber,
                            paragraphIndex = pIdx,
                            paragraph = paragraph,
                            indentFirstLine = pIdx > 0 || paragraph.startsWith("\"") || paragraph.startsWith("“"),
                            scaledFontSp = scaledFontSp,
                            scaledLineHeightSp = scaledLineHeightSp,
                            accentColor = accentOnPaper,
                            slowSpeechMode = slowSpeechMode,
                            isSpeaking = isSpeaking,
                            activeUtteranceKey = activeUtteranceKey,
                            highlighterActive = highlighterActive,
                            appliedHighlight = lineHighlights["${chapter.chapterNumber}_$pIdx"],
                            onToggleLineHighlight = onToggleLineHighlight,
                            onInspectVocabWord = onInspectVocabWord,
                            onSpeak = onSpeak
                        )
                    }
                }
            }

            // 5. Classic Printed Book Page Footer (Page Number left · Wellspoken Press right)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                        onClick = onToggleChrome
                    )
                    .padding(top = 10.dp, bottom = if (showBottomDock) 66.dp else 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = chapter.chapterNumber.toString(),
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.5.sp,
                    color = extended.bookPaperMuted
                )
                Text(
                    text = "Wellspoken Press",
                    fontFamily = LoraBookFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.5.sp,
                    color = extended.bookPaperMuted
                )
            }
        }

        // Subtle "Read more ↓" cue only if the page text overflows vertically and dock is hidden
        androidx.compose.animation.AnimatedVisibility(
            visible = canScrollMore && !showBottomDock,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(150)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 14.dp)
        ) {
            Surface(
                onClick = {
                    coroutineScope.launch {
                        scrollState.animateScrollTo(scrollState.maxValue)
                    }
                },
                shape = CircleShape,
                color = paperColor.copy(alpha = 0.95f),
                border = BorderStroke(1.dp, extended.bookPageRule),
                shadowElevation = 3.dp,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Read more",
                        fontFamily = PlusJakartaFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = extended.bookPaperMuted
                    )
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = null,
                        tint = extended.bookPaperMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Floating Audio & Chapter Dock — smoothly appears ONLY when user taps to reveal controls or while listening
        androidx.compose.animation.AnimatedVisibility(
            visible = showBottomDock,
            enter = fadeIn(tween(200)) + slideInVertically { it / 2 },
            exit = fadeOut(tween(180)) + slideOutVertically { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = paperColor.copy(alpha = 0.97f),
                border = BorderStroke(1.dp, extended.bookPageRule),
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Live Paragraph-Synced Listen Pill
                        Surface(
                            onClick = { onSpeakSequence(readKey, paragraphSegments, slowSpeechMode, false) },
                            shape = CircleShape,
                            color = if (isChapterPlaying) extended.gold else chapterBlue,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("story_listen_ch_${chapter.chapterNumber}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                if (isChapterPlaying) {
                                    LiveSoundWaveBars(color = MaterialTheme.colorScheme.onSecondary)
                                } else {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = stringResource(R.string.book_listen_chapter),
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Text(
                                    text = if (isChapterPlaying) {
                                        stringResource(R.string.story_audio_playing)
                                    } else {
                                        stringResource(R.string.story_listen_short)
                                    },
                                    fontFamily = PlusJakartaFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.5.sp,
                                    color = if (isChapterPlaying) MaterialTheme.colorScheme.onSecondary else Color.White
                                )
                            }
                        }

                        // Compact 1x / 0.75x Narration Speed Toggle
                        Surface(
                            onClick = {
                                val nextSlow = !slowSpeechMode
                                onToggleSlowSpeech()
                                if (isChapterPlaying) {
                                    onSpeakSequence(readKey, paragraphSegments, nextSlow, true)
                                }
                            },
                            shape = CircleShape,
                            color = if (slowSpeechMode) {
                                extended.oxfordCoverGoldWave.copy(alpha = 0.24f)
                            } else {
                                Color.Transparent
                            },
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (slowSpeechMode) {
                                    extended.oxfordCoverGoldWave
                                } else {
                                    accentOnPaper.copy(alpha = 0.30f)
                                }
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("story_speed_toggle_${chapter.chapterNumber}")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            ) {
                                Text(
                                    text = if (slowSpeechMode) "0.75x" else "1x",
                                    fontFamily = PlusJakartaFontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.5.sp,
                                    color = if (slowSpeechMode) extended.bookPaperInk else accentOnPaper
                                )
                            }
                        }
                    }

                    SwipeUpStoryCue(
                        label = nextHintLabel,
                        tint = accentOnPaper,
                        containerColor = accentOnPaper.copy(alpha = 0.09f),
                        borderColor = accentOnPaper.copy(alpha = 0.28f),
                        animateArrow = isCurrentSlide,
                        onClick = onSwipeNext,
                        testTagName = "story_swipe_next_${chapter.chapterNumber}"
                    )
                }
            }
        }
    }
}

/**
 * Watercolor illustration plate whose edges softly feather into the surrounding book paper,
 * creating the authentic printed-directly-on-parchment Oxford Bookworms storybook look.
 */
@Composable
private fun FeatheredBookWatercolorPlate(
    drawableRes: Int,
    contentDescription: String,
    paperColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onClick
            )
    ) {
        FastDrawableImage(
            drawableRes = drawableRes,
            contentDescription = contentDescription,
            targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX,
            placeholderColor = paperColor,
            contentScale = ContentScale.Crop,
            alignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        )
        // Cached 4-edge + corner soft watercolor feather blending into the book paper
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val topFade = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.00f to paperColor,
                            0.05f to paperColor.copy(alpha = 0.72f),
                            0.14f to Color.Transparent,
                            0.85f to Color.Transparent,
                            0.95f to paperColor.copy(alpha = 0.78f),
                            1.00f to paperColor
                        )
                    )
                    val sideFade = Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.00f to paperColor,
                            0.04f to paperColor.copy(alpha = 0.72f),
                            0.12f to Color.Transparent,
                            0.88f to Color.Transparent,
                            0.96f to paperColor.copy(alpha = 0.72f),
                            1.00f to paperColor
                        )
                    )
                    val cornerVignette = Brush.radialGradient(
                        colorStops = arrayOf(
                            0.00f to Color.Transparent,
                            0.66f to Color.Transparent,
                            0.90f to paperColor.copy(alpha = 0.45f),
                            1.00f to paperColor.copy(alpha = 0.92f)
                        ),
                        center = Offset(size.width * 0.5f, size.height * 0.5f),
                        radius = size.width * 0.62f
                    )
                    onDrawBehind {
                        drawRect(brush = topFade)
                        drawRect(brush = sideFade)
                        drawRect(brush = cornerVignette)
                    }
                }
        )
    }
}

@Composable
private fun ClassicBookParagraphLine(
    book: GradedBook,
    vocabById: Map<String, BookVocabWord>,
    chapterNumber: Int,
    paragraphIndex: Int,
    paragraph: String,
    indentFirstLine: Boolean,
    scaledFontSp: androidx.compose.ui.unit.TextUnit,
    scaledLineHeightSp: androidx.compose.ui.unit.TextUnit,
    accentColor: Color,
    slowSpeechMode: Boolean,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    highlighterActive: Boolean,
    appliedHighlight: StudyHighlightColor?,
    onToggleLineHighlight: (String) -> Unit,
    onInspectVocabWord: (BookVocabWord) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val lineId = "${chapterNumber}_$paragraphIndex"
    val speakKey = "line_${book.id}_$lineId"
    val isLinePlaying = isSpeaking && activeUtteranceKey == speakKey

    val containerBg by animateColorAsState(
        targetValue = if (isLinePlaying) {
            extended.highlightSky.copy(alpha = 0.36f)
        } else {
            Color.Transparent
        },
        animationSpec = tween(220),
        label = "paragraph_live_bg_$lineId"
    )
    val activeAccentBar by animateColorAsState(
        targetValue = if (isLinePlaying) accentColor else Color.Transparent,
        animationSpec = tween(220),
        label = "paragraph_live_bar_$lineId"
    )

    val markerColor = appliedHighlight?.resolvePaperColor()
    val annotated = rememberOxfordBookParagraph(
        paragraph = paragraph,
        vocabulary = book.vocabulary,
        highlightBackground = markerColor
    )
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(containerBg)
            .drawBehind {
                if (activeAccentBar.alpha > 0.01f) {
                    val barWidth = 3.dp.toPx()
                    val vPad = 4.dp.toPx()
                    drawRoundRect(
                        color = activeAccentBar,
                        topLeft = Offset(1.dp.toPx(), vPad),
                        size = Size(barWidth, (size.height - vPad * 2f).coerceAtLeast(8f)),
                        cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
                    )
                }
            }
            .pointerInput(highlighterActive, slowSpeechMode, annotated) {
                detectTapGestures { tapOffset ->
                    if (highlighterActive) {
                        onToggleLineHighlight(lineId)
                        return@detectTapGestures
                    }
                    val charOffset = textLayoutResult?.getOffsetForPosition(tapOffset)
                    val tappedVocabId = if (charOffset != null) {
                        annotated
                            .getStringAnnotations(VOCAB_ANNOTATION_TAG, charOffset, charOffset)
                            .firstOrNull()
                            ?.item
                    } else {
                        null
                    }
                    val vocabWord = tappedVocabId?.let { vocabById[it] }
                    if (vocabWord != null) {
                        onInspectVocabWord(vocabWord)
                    } else {
                        onSpeak(paragraph, slowSpeechMode, speakKey)
                    }
                }
            }
            .padding(start = 6.dp, end = 4.dp, top = 1.dp, bottom = 1.dp)
            .testTag("story_turn_${chapterNumber}_$paragraphIndex")
    ) {
        Text(
            text = annotated,
            style = TextStyle(
                fontFamily = LoraBookFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = scaledFontSp,
                lineHeight = scaledLineHeightSp,
                color = extended.bookPaperInk,
                textIndent = if (indentFirstLine) TextIndent(firstLine = 18.sp) else TextIndent.None
            ),
            onTextLayout = { textLayoutResult = it },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun StoryStudyFullScreenSlide(
    book: GradedBook,
    nextHintLabel: String?,
    isCurrentSlide: Boolean,
    onToggleChrome: () -> Unit,
    onSwipeNext: (() -> Unit)?,
    content: @Composable () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val chapterBlue = remember(book.levelNumber, book.bookNumber) {
        oxfordBlueCoverForBook(book.levelNumber, book.bookNumber)
    }
    val accentOnPaper = if (extended.bookPaper.luminance() < 0.25f) ElectricCyanPrimary else chapterBlue

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
            .background(extended.bookPaper),
        contentAlignment = Alignment.TopCenter
    ) {
        val studyScrollState = rememberScrollState()
        val studyCanScroll by remember(studyScrollState) {
            derivedStateOf { studyScrollState.maxValue > 0 || studyScrollState.value > 0 }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(studyScrollState, enabled = studyCanScroll)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Subtle tap-for-controls header strip on Glossary & Exercises pages too
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                        onClick = onToggleChrome
                    )
                    .padding(vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "WELLSPOKEN LIBRARY  •  STAGE ${book.levelNumber}",
                    fontFamily = LoraBookFontFamily,
                    fontSize = 12.sp,
                    letterSpacing = 1.6.sp,
                    color = extended.bookPaperMuted,
                    textAlign = TextAlign.Center
                )
                HorizontalDivider(
                    thickness = 0.9.dp,
                    color = extended.bookPageRule.copy(alpha = 0.8f)
                )
            }

            content()

            if (nextHintLabel != null && onSwipeNext != null) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    SwipeUpStoryCue(
                        label = nextHintLabel,
                        tint = accentOnPaper,
                        containerColor = extended.bookPaper.copy(alpha = 0.96f),
                        borderColor = accentOnPaper.copy(alpha = 0.40f),
                        animateArrow = isCurrentSlide,
                        onClick = onSwipeNext,
                        testTagName = "story_swipe_to_exercises"
                    )
                }
            }
        }
    }
}

@Composable
private fun SwipeUpStoryCue(
    label: String,
    tint: Color,
    containerColor: Color,
    borderColor: Color,
    animateArrow: Boolean,
    onClick: () -> Unit,
    testTagName: String
) {
    val arrowOffset = if (animateArrow) {
        val transition = rememberInfiniteTransition(label = "swipe_cue_bounce")
        transition.animateFloat(
            initialValue = 2f,
            targetValue = -3f,
            animationSpec = infiniteRepeatable(
                animation = tween(950, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "swipe_arrow_y"
        ).value
    } else {
        0f
    }

    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag(testTagName)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = label,
                fontFamily = PlusJakartaFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = tint
            )
            Icon(
                imageVector = Icons.Rounded.KeyboardArrowUp,
                contentDescription = label,
                tint = tint,
                modifier = Modifier
                    .size(18.dp)
                    .graphicsLayer { translationY = arrowOffset.dp.toPx() }
            )
        }
    }
}

@Composable
private fun VerticalStoryRailIndicator(
    totalSlides: Int,
    currentSlideProvider: () -> Int,
    modifier: Modifier = Modifier
) {
    val extended = LocalWellspokenColors.current
    val currentSlide = currentSlideProvider()
    val onDarkCover = currentSlide == 0
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        repeat(totalSlides) { index ->
            val isActive = index == currentSlide
            val dotHeight by animateDpAsState(
                targetValue = if (isActive) 22.dp else 8.dp,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                label = "story_rail_h_$index"
            )
            val dotColor by animateColorAsState(
                targetValue = if (isActive) {
                    extended.oxfordCoverGoldWave
                } else if (onDarkCover) {
                    Color.White.copy(alpha = 0.45f)
                } else {
                    extended.bookPaperInk.copy(alpha = 0.30f)
                },
                label = "story_rail_c_$index"
            )
            Box(
                modifier = Modifier
                    .width(if (isActive) 5.dp else 4.dp)
                    .height(dotHeight)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        }
    }
}
