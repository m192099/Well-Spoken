package com.example.ui.screens

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BorderColor
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material.icons.rounded.ViewCarousel
import androidx.compose.material.icons.rounded.ViewDay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.core.view.WindowInsetsControllerCompat
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.GradedBook
import com.example.ui.BookReaderPhase
import com.example.ui.BookReaderSessionState
import com.example.ui.DashboardData
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.theme.BookImageMatBorderDark
import com.example.ui.theme.BookImageMatBorderLight
import com.example.ui.theme.BookImageMatBorderSepia
import com.example.ui.theme.BookPageNumFillDark
import com.example.ui.theme.BookPageNumFillLight
import com.example.ui.theme.BookPageNumFillSepia
import com.example.ui.theme.BookPageRuleDark
import com.example.ui.theme.BookPageRuleLight
import com.example.ui.theme.BookPageRuleSepia
import com.example.ui.theme.BookPaperDark
import com.example.ui.theme.BookPaperInkDark
import com.example.ui.theme.BookPaperInkLight
import com.example.ui.theme.BookPaperInkSepia
import com.example.ui.theme.BookPaperLight
import com.example.ui.theme.BookPaperMutedDark
import com.example.ui.theme.BookPaperMutedLight
import com.example.ui.theme.BookPaperMutedSepia
import com.example.ui.theme.BookPaperSepia
import com.example.ui.theme.ElectricCyanPrimary
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.PdfDeskBackdropDark
import com.example.ui.theme.PdfDeskBackdropLight
import com.example.ui.theme.PdfDeskBackdropSepia
import com.example.ui.theme.StudyHighlightGreenDark
import com.example.ui.theme.StudyHighlightGreenLight
import com.example.ui.theme.StudyHighlightRoseDark
import com.example.ui.theme.StudyHighlightRoseLight
import com.example.ui.theme.StudyHighlightSkyDark
import com.example.ui.theme.StudyHighlightSkyLight
import com.example.ui.theme.StudyHighlightYellowDark
import com.example.ui.theme.StudyHighlightYellowLight
import com.example.ui.theme.oxfordBlueCoverForBook
import kotlinx.coroutines.launch

private enum class ReaderLayoutMode {
    STORY_SWIPE,
    PDF_SCROLL,
    CHAPTER_PAGES
}

private enum class ReaderPaperTone {
    WHITE,
    SEPIA,
    NIGHT
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookReaderScreen(
    session: BookReaderSessionState,
    dashboardData: DashboardData,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    activeSequenceKey: String?,
    slowSpeechMode: Boolean,
    onClose: () -> Unit,
    onNextPhase: () -> Unit,
    onPreviousPhase: () -> Unit,
    onJumpToChapter: (Int) -> Unit,
    onJumpToPhase: (BookReaderPhase) -> Unit,
    onSelectQuestionOption: (Int) -> Unit,
    onAdvanceQuestion: () -> Unit,
    onSelectPdfQuestionOption: (Int, Int) -> Unit,
    onCompletePdfBook: () -> Unit,
    onOpenNextBook: (GradedBook) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onSpeakSequence: (String, List<Pair<String, String>>, Boolean, Boolean) -> Unit,
    onToggleSlowSpeech: () -> Unit,
    onSaveReadingSlide: (String, Int) -> Unit,
    onStopAudio: () -> Unit
) {
    val baseExtended = LocalWellspokenColors.current
    val defaultPaperTone = if (baseExtended.isDark) ReaderPaperTone.NIGHT else ReaderPaperTone.SEPIA
    var layoutMode by rememberSaveable { mutableStateOf(ReaderLayoutMode.STORY_SWIPE) }
    var paperTone by rememberSaveable { mutableStateOf(defaultPaperTone) }
    var zoomLevelIdx by rememberSaveable { mutableIntStateOf(0) } // 0 -> 1.0x, 1 -> 1.15x, 2 -> 1.30x
    var chromeVisible by rememberSaveable { mutableStateOf(false) }
    var displayBarExpanded by rememberSaveable { mutableStateOf(false) }
    var highlighterActive by rememberSaveable { mutableStateOf(false) }
    var activeHighlightColor by rememberSaveable { mutableStateOf(StudyHighlightColor.YELLOW) }
    var showContentsSheet by rememberSaveable { mutableStateOf(false) }
    val lineHighlights = remember(session.book.id) { mutableStateMapOf<String, StudyHighlightColor>() }

    // Apply chosen Paper Tone (White / Warm Cream Sepia / Night Paper) cleanly to all printed pages
    val readerExtended = remember(baseExtended, paperTone) {
        when (paperTone) {
            ReaderPaperTone.WHITE -> baseExtended.copy(
                pdfDeskBackdrop = PdfDeskBackdropLight,
                bookPaper = BookPaperLight,
                bookPaperInk = BookPaperInkLight,
                bookPaperMuted = BookPaperMutedLight,
                bookPageRule = BookPageRuleLight,
                bookPageNumFill = BookPageNumFillLight,
                bookImageMatBorder = BookImageMatBorderLight,
                highlightGreen = StudyHighlightGreenLight,
                highlightSky = StudyHighlightSkyLight,
                highlightYellow = StudyHighlightYellowLight,
                highlightRose = StudyHighlightRoseLight,
                isDark = false
            )
            ReaderPaperTone.SEPIA -> baseExtended.copy(
                pdfDeskBackdrop = PdfDeskBackdropSepia,
                bookPaper = BookPaperSepia,
                bookPaperInk = BookPaperInkSepia,
                bookPaperMuted = BookPaperMutedSepia,
                bookPageRule = BookPageRuleSepia,
                bookPageNumFill = BookPageNumFillSepia,
                bookImageMatBorder = BookImageMatBorderSepia,
                highlightGreen = StudyHighlightGreenLight,
                highlightSky = StudyHighlightSkyLight,
                highlightYellow = StudyHighlightYellowLight,
                highlightRose = StudyHighlightRoseLight,
                isDark = false
            )
            ReaderPaperTone.NIGHT -> baseExtended.copy(
                pdfDeskBackdrop = PdfDeskBackdropDark,
                bookPaper = BookPaperDark,
                bookPaperInk = BookPaperInkDark,
                bookPaperMuted = BookPaperMutedDark,
                bookPageRule = BookPageRuleDark,
                bookPageNumFill = BookPageNumFillDark,
                bookImageMatBorder = BookImageMatBorderDark,
                highlightGreen = StudyHighlightGreenDark,
                highlightSky = StudyHighlightSkyDark,
                highlightYellow = StudyHighlightYellowDark,
                highlightRose = StudyHighlightRoseDark,
                isDark = true
            )
        }
    }

    val zoomScale = when (zoomLevelIdx) {
        1 -> 1.15f
        2 -> 1.30f
        else -> 1.0f
    }

    val toggleLineHighlight: (String) -> Unit = { lineId ->
        if (lineHighlights[lineId] == activeHighlightColor) {
            lineHighlights.remove(lineId)
        } else {
            lineHighlights[lineId] = activeHighlightColor
        }
    }

    BackHandler {
        when {
            showContentsSheet -> showContentsSheet = false
            displayBarExpanded -> displayBarExpanded = false
            highlighterActive -> highlighterActive = false
            session.phase == BookReaderPhase.COMPLETE ||
                layoutMode == ReaderLayoutMode.STORY_SWIPE ||
                layoutMode == ReaderLayoutMode.PDF_SCROLL ||
                (session.phase == BookReaderPhase.CHAPTERS && session.chapterIndex == 0) -> onClose()
            else -> onPreviousPhase()
        }
    }

    val book = session.book
    val totalPrintedPages = book.chapters.size + 2 // Chapters + Glossary + Exercises
    val totalStorySlides = book.chapters.size + 3 // Cover + Chapters + Glossary + Exercises
    val coroutineScope = rememberCoroutineScope()
    val pdfListState = key(book.id) { rememberLazyListState() }
    val initialStoryPage = session.initialStorySlide.coerceIn(0, (totalStorySlides - 1).coerceAtLeast(0))
    val storyPagerState = key(book.id) {
        rememberPagerState(initialPage = initialStoryPage, pageCount = { totalStorySlides })
    }

    LaunchedEffect(book.id) {
        chromeVisible = false
        showContentsSheet = false
        displayBarExpanded = false
        highlighterActive = false
    }

    // Stop chapter/line narration cleanly when swiping to another Story slide (keep full-story audio running)
    LaunchedEffect(storyPagerState.settledPage, layoutMode) {
        if (layoutMode == ReaderLayoutMode.STORY_SWIPE &&
            isSpeaking &&
            activeUtteranceKey != null &&
            activeUtteranceKey != "full_${book.id}"
        ) {
            onStopAudio()
        }
    }

    val levelInfo = remember(book.levelNumber) {
        BookLibraryCatalog.getLevelInfo(book.levelNumber)
    }
    val fullStoryText = remember(book) {
        buildString {
            append(book.title).append(". ")
            book.chapters.forEach { ch ->
                append("Chapter ").append(ch.chapterNumber).append(": ")
                append(ch.heading).append(". ")
                append(ch.body.replace("\n", " ")).append(" ")
            }
        }
    }

    val currentStoryPageLabel by remember(storyPagerState, book.id) {
        derivedStateOf {
            val page = storyPagerState.settledPage
            when {
                page == 0 -> "Cover · Stage ${book.levelNumber}"
                page in 1..book.chapters.size -> {
                    val heading = book.chapters.getOrNull(page - 1)?.heading.orEmpty()
                    "Story $page of ${book.chapters.size} · $heading"
                }
                page == book.chapters.size + 1 -> "Key Words · ${book.vocabulary.size} words"
                else -> "Exercises · ${book.questions.size} activities"
            }
        }
    }

    val storySwipeFraction by remember(storyPagerState, totalStorySlides) {
        derivedStateOf {
            val total = totalStorySlides.coerceAtLeast(1)
            ((storyPagerState.settledPage + 1).toFloat() / total.toFloat()).coerceIn(0.08f, 1f)
        }
    }

    val currentPdfPageLabel by remember(pdfListState, book.chapters.size) {
        derivedStateOf {
            val firstIdx = pdfListState.firstVisibleItemIndex
            when {
                firstIdx == 0 -> "Cover · Stage ${book.levelNumber}"
                firstIdx <= book.chapters.size -> "Page $firstIdx of $totalPrintedPages"
                firstIdx == book.chapters.size + 1 -> "Page ${book.chapters.size + 1} of $totalPrintedPages · Key Words"
                else -> "Page $totalPrintedPages of $totalPrintedPages · Exercises"
            }
        }
    }

    val pdfScrollFraction by remember(pdfListState) {
        derivedStateOf {
            val total = pdfListState.layoutInfo.totalItemsCount.coerceAtLeast(1)
            val lastVisible = (pdfListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0) + 1
            (lastVisible.toFloat() / total.toFloat()).coerceIn(0.08f, 1f)
        }
    }

    val progressFraction = when {
        session.phase == BookReaderPhase.COMPLETE -> 1f
        layoutMode == ReaderLayoutMode.STORY_SWIPE -> storySwipeFraction
        layoutMode == ReaderLayoutMode.PDF_SCROLL -> pdfScrollFraction
        else -> when (session.phase) {
            BookReaderPhase.CHAPTERS -> {
                val totalChapters = book.chapters.size.coerceAtLeast(1)
                val step = (session.chapterIndex + 1).toFloat() / totalChapters.toFloat()
                (0.10f + 0.62f * step).coerceIn(0.10f, 0.72f)
            }
            BookReaderPhase.VOCABULARY -> 0.84f
            BookReaderPhase.QUESTIONS -> {
                val totalQ = book.questions.size.coerceAtLeast(1)
                0.88f + (0.12f * (session.questionIndex.toFloat() / totalQ.toFloat()))
            }
            BookReaderPhase.COMPLETE -> 1f
        }
    }

    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "book_reader_progress"
    )

    val subtitleLabel = when {
        session.phase == BookReaderPhase.COMPLETE -> "Stage ${book.levelNumber} · Completed"
        layoutMode == ReaderLayoutMode.STORY_SWIPE -> currentStoryPageLabel
        layoutMode == ReaderLayoutMode.PDF_SCROLL -> currentPdfPageLabel
        else -> when (session.phase) {
            BookReaderPhase.CHAPTERS -> "Page ${session.chapterIndex + 1} of $totalPrintedPages"
            BookReaderPhase.VOCABULARY -> "Page ${book.chapters.size + 1} of $totalPrintedPages · Key Words"
            BookReaderPhase.QUESTIONS -> "Page $totalPrintedPages of $totalPrintedPages · Exercises"
            BookReaderPhase.COMPLETE -> "Completed"
        }
    }

    val isFullBleedStories = layoutMode == ReaderLayoutMode.STORY_SWIPE &&
        session.phase != BookReaderPhase.COMPLETE
    val showTopToolbar = !isFullBleedStories || chromeVisible || displayBarExpanded || highlighterActive

    // Sync status & navigation bar icon contrast when reading edge-to-edge full-screen light/ivory pages
    val view = LocalView.current
    val isOnStoryBookPage by remember(storyPagerState) {
        derivedStateOf { storyPagerState.settledPage > 0 }
    }
    val useDarkStatusBarIcons = isFullBleedStories &&
        !showTopToolbar &&
        isOnStoryBookPage &&
        !readerExtended.isDark
    val useDarkNavBarIcons = isFullBleedStories &&
        isOnStoryBookPage &&
        !readerExtended.isDark
    DisposableEffect(view, useDarkStatusBarIcons, useDarkNavBarIcons) {
        val window = view.context.findActivity()?.window
        val controller = window?.let { WindowInsetsControllerCompat(it, view) }
        controller?.isAppearanceLightStatusBars = useDarkStatusBarIcons
        controller?.isAppearanceLightNavigationBars = useDarkNavBarIcons
        onDispose {
            controller?.isAppearanceLightStatusBars = false
            controller?.isAppearanceLightNavigationBars = !baseExtended.isDark
        }
    }

    val toggleLayoutAction: () -> Unit = {
        when (layoutMode) {
            ReaderLayoutMode.STORY_SWIPE -> {
                val targetIdx = storyPagerState.currentPage
                layoutMode = ReaderLayoutMode.PDF_SCROLL
                coroutineScope.launch { pdfListState.scrollToItem(targetIdx) }
            }
            ReaderLayoutMode.PDF_SCROLL -> {
                val currentIdx = pdfListState.firstVisibleItemIndex
                layoutMode = ReaderLayoutMode.CHAPTER_PAGES
                when {
                    currentIdx in 1..book.chapters.size -> onJumpToChapter(currentIdx - 1)
                    currentIdx == book.chapters.size + 1 -> onJumpToPhase(BookReaderPhase.VOCABULARY)
                    currentIdx >= book.chapters.size + 2 -> onJumpToPhase(BookReaderPhase.QUESTIONS)
                    else -> onJumpToChapter(0)
                }
            }
            ReaderLayoutMode.CHAPTER_PAGES -> {
                val targetSlide = when (session.phase) {
                    BookReaderPhase.CHAPTERS -> session.chapterIndex + 1
                    BookReaderPhase.VOCABULARY -> book.chapters.size + 1
                    BookReaderPhase.QUESTIONS -> book.chapters.size + 2
                    BookReaderPhase.COMPLETE -> 0
                }.coerceIn(0, totalStorySlides - 1)
                chromeVisible = false
                displayBarExpanded = false
                layoutMode = ReaderLayoutMode.STORY_SWIPE
                coroutineScope.launch { storyPagerState.scrollToPage(targetSlide) }
            }
        }
    }

    CompositionLocalProvider(LocalWellspokenColors provides readerExtended) {
        val extended = LocalWellspokenColors.current

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(if (isFullBleedStories) extended.bookPaper else extended.pdfDeskBackdrop)
        ) {
            if (session.phase == BookReaderPhase.COMPLETE) {
                CelebrationConfettiOverlay(modifier = Modifier.fillMaxSize())
            }

            if (isFullBleedStories) {
                // Edge-to-edge full-screen printed book reader (tap header/artwork/footer for floating controls)
                StorySwipeVerticalReader(
                    pagerState = storyPagerState,
                    book = book,
                    levelInfo = levelInfo,
                    fullStoryText = fullStoryText,
                    initialSlide = initialStoryPage,
                    textZoomScale = zoomScale,
                    chromeVisible = chromeVisible,
                    onToggleChrome = {
                        val next = !chromeVisible
                        chromeVisible = next
                        if (!next) {
                            displayBarExpanded = false
                            highlighterActive = false
                        }
                    },
                    dashboardData = dashboardData,
                    answeredOptions = session.pdfAnsweredOptions,
                    isSpeaking = isSpeaking,
                    activeUtteranceKey = activeUtteranceKey,
                    activeSequenceKey = activeSequenceKey,
                    slowSpeechMode = slowSpeechMode,
                    highlighterActive = highlighterActive,
                    lineHighlights = lineHighlights,
                    onToggleLineHighlight = toggleLineHighlight,
                    onSpeak = onSpeak,
                    onSpeakSequence = onSpeakSequence,
                    onToggleSlowSpeech = onToggleSlowSpeech,
                    onReadingSlideChanged = { slide -> onSaveReadingSlide(book.id, slide) },
                    onToggleBookmark = onToggleBookmark,
                    onSelectQuestionOption = onSelectPdfQuestionOption,
                    onCompleteBook = onCompletePdfBook,
                    modifier = Modifier.fillMaxSize()
                )

                // Floating Overlay Top Toolbar — glides smoothly in only when reader controls are summoned
                AnimatedVisibility(
                    visible = showTopToolbar,
                    enter = fadeIn(tween(180)) + slideInVertically(tween(200)) { -it },
                    exit = fadeOut(tween(150)) + slideOutVertically(tween(170)) { -it },
                    modifier = Modifier.align(Alignment.TopCenter)
                ) {
                    ReaderTopToolbar(
                        book = book,
                        subtitleLabel = subtitleLabel,
                        isComplete = false,
                        animatedProgress = animatedProgress,
                        paperTone = paperTone,
                        defaultPaperTone = defaultPaperTone,
                        zoomLevelIdx = zoomLevelIdx,
                        layoutMode = layoutMode,
                        displayBarExpanded = displayBarExpanded,
                        highlighterActive = highlighterActive,
                        activeHighlightColor = activeHighlightColor,
                        hasHighlights = lineHighlights.isNotEmpty(),
                        onClose = onClose,
                        onOpenContents = { showContentsSheet = true },
                        onToggleHighlighter = {
                            highlighterActive = !highlighterActive
                            if (highlighterActive) {
                                chromeVisible = true
                                displayBarExpanded = false
                            }
                        },
                        onToggleDisplayBar = {
                            displayBarExpanded = !displayBarExpanded
                            if (displayBarExpanded) {
                                chromeVisible = true
                                highlighterActive = false
                            }
                        },
                        onSelectPaperTone = { paperTone = it },
                        onCycleZoom = { zoomLevelIdx = (zoomLevelIdx + 1) % 3 },
                        onToggleLayout = toggleLayoutAction,
                        onSelectHighlightColor = { activeHighlightColor = it },
                        onClearHighlights = { lineHighlights.clear() }
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .navigationBarsPadding()
                ) {
                    ReaderTopToolbar(
                        book = book,
                        subtitleLabel = subtitleLabel,
                        isComplete = session.phase == BookReaderPhase.COMPLETE,
                        animatedProgress = animatedProgress,
                        paperTone = paperTone,
                        defaultPaperTone = defaultPaperTone,
                        zoomLevelIdx = zoomLevelIdx,
                        layoutMode = layoutMode,
                        displayBarExpanded = displayBarExpanded,
                        highlighterActive = highlighterActive,
                        activeHighlightColor = activeHighlightColor,
                        hasHighlights = lineHighlights.isNotEmpty(),
                        onClose = onClose,
                        onOpenContents = { showContentsSheet = true },
                        onToggleHighlighter = {
                            highlighterActive = !highlighterActive
                            if (highlighterActive) displayBarExpanded = false
                        },
                        onToggleDisplayBar = {
                            displayBarExpanded = !displayBarExpanded
                            if (displayBarExpanded) highlighterActive = false
                        },
                        onSelectPaperTone = { paperTone = it },
                        onCycleZoom = { zoomLevelIdx = (zoomLevelIdx + 1) % 3 },
                        onToggleLayout = toggleLayoutAction,
                        onSelectHighlightColor = { activeHighlightColor = it },
                        onClearHighlights = { lineHighlights.clear() }
                    )

                    // Main Document Viewport (Complete / PDF Scroll / Single Page Flip)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        if (session.phase == BookReaderPhase.COMPLETE) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .widthIn(max = 760.dp)
                                    .padding(horizontal = 12.dp, vertical = 14.dp)
                            ) {
                                BookCompleteStep(
                                    book = book,
                                    correctCount = session.correctCount,
                                    totalQuestions = book.questions.size,
                                    completedBookIds = dashboardData.completedBookIds,
                                    onOpenNextBook = { onOpenNextBook(book) },
                                    onBackToLibrary = onClose
                                )
                            }
                        } else if (layoutMode == ReaderLayoutMode.PDF_SCROLL) {

                        LazyColumn(
                            state = pdfListState,
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 760.dp)
                                .testTag("pdf_scroll_reader_list"),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            // Page 0: Oxford Bookworms Navy Cover
                            item(key = "pdf_cover") {
                                OxfordBookCoverPage(
                                    book = book,
                                    levelInfo = levelInfo,
                                    fullStoryText = fullStoryText,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak
                                )
                            }

                            // Pages 1..N: Printed Book Chapter Pages
                            items(book.chapters, key = { "ch_${it.chapterNumber}" }) { chapter ->
                                OxfordChapterPdfPage(
                                    book = book,
                                    chapter = chapter,
                                    textZoomScale = zoomScale,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    highlighterActive = highlighterActive,
                                    lineHighlights = lineHighlights,
                                    onToggleLineHighlight = toggleLineHighlight,
                                    onSpeak = onSpeak
                                )
                            }

                            // Page N+1: Glossary Page
                            item(key = "pdf_glossary") {
                                OxfordGlossaryPdfPage(
                                    book = book,
                                    pageNumber = book.chapters.size + 1,
                                    textZoomScale = zoomScale,
                                    dashboardData = dashboardData,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = onToggleBookmark
                                )
                            }

                            // Page N+2: Exercises Page + Finish CTA
                            item(key = "pdf_exercises") {
                                OxfordExercisesPdfPage(
                                    book = book,
                                    pageNumber = book.chapters.size + 2,
                                    textZoomScale = zoomScale,
                                    answeredOptions = session.pdfAnsweredOptions,
                                    onSelectOption = onSelectPdfQuestionOption,
                                    onCompleteBook = onCompletePdfBook,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onSpeak = onSpeak
                                )
                            }
                        }
                    } else {
                        // Single-Page Flip View using the exact same printed sheets
                        AnimatedContent(
                            targetState = Pair(session.phase, session.chapterIndex),
                            transitionSpec = {
                                (slideInHorizontally { it / 5 } + fadeIn()) togetherWith
                                    (slideOutHorizontally { -it / 5 } + fadeOut())
                            },
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 760.dp)
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            label = "book_pages_phase"
                        ) { (phase, currentChapterIndex) ->
                            when (phase) {
                                BookReaderPhase.CHAPTERS -> {
                                    val safeIndex = currentChapterIndex.coerceIn(0, (book.chapters.size - 1).coerceAtLeast(0))
                                    val lastIdx = (book.chapters.size - 1).coerceAtLeast(0)
                                    val nextLabel = when {
                                        safeIndex == lastIdx -> stringResource(R.string.book_glossary_heading)
                                        safeIndex == lastIdx - 1 -> stringResource(R.string.book_reader_final_chapter)
                                        else -> stringResource(R.string.book_reader_next_chapter)
                                    }
                                    val chapter = book.chapters.getOrNull(safeIndex)
                                    if (chapter != null) {
                                        Column(
                                            modifier = Modifier.fillMaxSize(),
                                            verticalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .verticalScroll(rememberScrollState())
                                            ) {
                                                OxfordChapterPdfPage(
                                                    book = book,
                                                    chapter = chapter,
                                                    textZoomScale = zoomScale,
                                                    isSpeaking = isSpeaking,
                                                    activeUtteranceKey = activeUtteranceKey,
                                                    highlighterActive = highlighterActive,
                                                    lineHighlights = lineHighlights,
                                                    onToggleLineHighlight = toggleLineHighlight,
                                                    onSpeak = onSpeak
                                                )
                                                Spacer(modifier = Modifier.height(10.dp))
                                            }
                                            Spacer(modifier = Modifier.height(10.dp))
                                            PageFooterNavRow(
                                                backLabel = if (safeIndex == 0) {
                                                    stringResource(R.string.book_reader_library)
                                                } else {
                                                    stringResource(R.string.book_reader_prev_chapter)
                                                },
                                                nextLabel = nextLabel,
                                                highlightNext = safeIndex == lastIdx,
                                                onBack = if (safeIndex == 0) onClose else onPreviousPhase,
                                                onNext = onNextPhase
                                            )
                                        }
                                    }
                                }

                                BookReaderPhase.VOCABULARY -> Column(
                                    modifier = Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .verticalScroll(rememberScrollState())
                                    ) {
                                        OxfordGlossaryPdfPage(
                                            book = book,
                                            pageNumber = book.chapters.size + 1,
                                            textZoomScale = zoomScale,
                                            dashboardData = dashboardData,
                                            isSpeaking = isSpeaking,
                                            activeUtteranceKey = activeUtteranceKey,
                                            onSpeak = onSpeak,
                                            onToggleBookmark = onToggleBookmark
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = onPreviousPhase,
                                            shape = RoundedCornerShape(10.dp),
                                            colors = ButtonDefaults.outlinedButtonColors(
                                                containerColor = extended.bookPaper,
                                                contentColor = extended.bookPaperInk
                                            ),
                                            border = BorderStroke(1.dp, extended.bookPageRule),
                                            modifier = Modifier
                                                .weight(0.75f)
                                                .heightIn(min = 52.dp)
                                        ) {
                                            Text(stringResource(R.string.book_reader_reread))
                                        }
                                        Button(
                                            onClick = onNextPhase,
                                            shape = RoundedCornerShape(10.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = extended.oxfordCoverNavy,
                                                contentColor = Color.White
                                            ),
                                            modifier = Modifier
                                                .weight(1.35f)
                                                .heightIn(min = 52.dp)
                                                .testTag("start_book_questions_button")
                                        ) {
                                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(stringResource(R.string.book_exercises_heading))
                                        }
                                    }
                                }

                                BookReaderPhase.QUESTIONS -> {
                                    val question = book.questions.getOrNull(session.questionIndex)
                                    if (question != null) {
                                        Column(
                                            modifier = Modifier.fillMaxSize(),
                                            verticalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .verticalScroll(rememberScrollState())
                                            ) {
                                                OxfordSingleQuestionPdfPage(
                                                    book = book,
                                                    pageNumber = book.chapters.size + 2,
                                                    question = question,
                                                    questionNumber = session.questionIndex + 1,
                                                    totalQuestions = book.questions.size,
                                                    textZoomScale = zoomScale,
                                                    selectedOption = session.selectedOption,
                                                    onSelectOption = onSelectQuestionOption,
                                                    isSpeaking = isSpeaking,
                                                    activeUtteranceKey = activeUtteranceKey,
                                                    onSpeak = onSpeak
                                                )
                                            }
                                            if (session.selectedOption != null) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                Button(
                                                    onClick = onAdvanceQuestion,
                                                    shape = RoundedCornerShape(10.dp),
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = extended.oxfordCoverNavy,
                                                        contentColor = Color.White
                                                    ),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .heightIn(min = 54.dp)
                                                        .testTag("book_question_continue_button")
                                                ) {
                                                    Text(
                                                        text = if (session.questionIndex + 1 == book.questions.size) {
                                                            stringResource(R.string.book_finish_story)
                                                        } else {
                                                            stringResource(R.string.study_next)
                                                        },
                                                        style = MaterialTheme.typography.labelLarge
                                                    )
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                    Icon(
                                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                                        contentDescription = null,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                BookReaderPhase.COMPLETE -> Unit
                            }
                        }
                    }
                }
            }
            }

            // Book Contents / Quick Chapters Jump Modal Bottom Sheet
            if (showContentsSheet) {
                val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ModalBottomSheet(
                    onDismissRequest = { showContentsSheet = false },
                    sheetState = sheetState,
                    containerColor = extended.bookPaper,
                    contentColor = extended.bookPaperInk
                ) {
                    BookContentsJumpSheetContent(
                        book = book,
                        activePdfIndex = when (layoutMode) {
                            ReaderLayoutMode.STORY_SWIPE -> storyPagerState.currentPage
                            ReaderLayoutMode.PDF_SCROLL -> pdfListState.firstVisibleItemIndex
                            ReaderLayoutMode.CHAPTER_PAGES -> when (session.phase) {
                                BookReaderPhase.CHAPTERS -> session.chapterIndex + 1
                                BookReaderPhase.VOCABULARY -> book.chapters.size + 1
                                BookReaderPhase.QUESTIONS -> book.chapters.size + 2
                                BookReaderPhase.COMPLETE -> book.chapters.size + 2
                            }
                        },
                        onSelectCover = {
                            showContentsSheet = false
                            chromeVisible = false
                            when (layoutMode) {
                                ReaderLayoutMode.STORY_SWIPE -> coroutineScope.launch { storyPagerState.animateScrollToPage(0) }
                                ReaderLayoutMode.PDF_SCROLL -> coroutineScope.launch { pdfListState.animateScrollToItem(0) }
                                ReaderLayoutMode.CHAPTER_PAGES -> onJumpToChapter(0)
                            }
                        },
                        onSelectChapter = { chapterIdx ->
                            showContentsSheet = false
                            chromeVisible = false
                            when (layoutMode) {
                                ReaderLayoutMode.STORY_SWIPE -> coroutineScope.launch { storyPagerState.animateScrollToPage(chapterIdx + 1) }
                                ReaderLayoutMode.PDF_SCROLL -> coroutineScope.launch { pdfListState.animateScrollToItem(chapterIdx + 1) }
                                ReaderLayoutMode.CHAPTER_PAGES -> onJumpToChapter(chapterIdx)
                            }
                        },
                        onSelectGlossary = {
                            showContentsSheet = false
                            chromeVisible = false
                            when (layoutMode) {
                                ReaderLayoutMode.STORY_SWIPE -> coroutineScope.launch { storyPagerState.animateScrollToPage(book.chapters.size + 1) }
                                ReaderLayoutMode.PDF_SCROLL -> coroutineScope.launch { pdfListState.animateScrollToItem(book.chapters.size + 1) }
                                ReaderLayoutMode.CHAPTER_PAGES -> onJumpToPhase(BookReaderPhase.VOCABULARY)
                            }
                        },
                        onSelectExercises = {
                            showContentsSheet = false
                            chromeVisible = false
                            when (layoutMode) {
                                ReaderLayoutMode.STORY_SWIPE -> coroutineScope.launch { storyPagerState.animateScrollToPage(book.chapters.size + 2) }
                                ReaderLayoutMode.PDF_SCROLL -> coroutineScope.launch { pdfListState.animateScrollToItem(book.chapters.size + 2) }
                                ReaderLayoutMode.CHAPTER_PAGES -> onJumpToPhase(BookReaderPhase.QUESTIONS)
                            }
                        }
                    )
                }
            }
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
private fun ReaderTopToolbar(
    book: GradedBook,
    subtitleLabel: String,
    isComplete: Boolean,
    animatedProgress: Float,
    paperTone: ReaderPaperTone,
    defaultPaperTone: ReaderPaperTone,
    zoomLevelIdx: Int,
    layoutMode: ReaderLayoutMode,
    displayBarExpanded: Boolean,
    highlighterActive: Boolean,
    activeHighlightColor: StudyHighlightColor,
    hasHighlights: Boolean,
    onClose: () -> Unit,
    onOpenContents: () -> Unit,
    onToggleHighlighter: () -> Unit,
    onToggleDisplayBar: () -> Unit,
    onSelectPaperTone: (ReaderPaperTone) -> Unit,
    onCycleZoom: () -> Unit,
    onToggleLayout: () -> Unit,
    onSelectHighlightColor: (StudyHighlightColor) -> Unit,
    onClearHighlights: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Surface(
        color = oxfordBlueCoverForBook(book.levelNumber, book.bookNumber),
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.testTag("close_book_reader")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.cd_close_session),
                        tint = Color.White
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitleLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = extended.oxfordCoverIvory.copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (!isComplete) {
                    IconButton(
                        onClick = onOpenContents,
                        modifier = Modifier.testTag("reader_chapters_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.FormatListBulleted,
                            contentDescription = stringResource(R.string.cd_chapters_menu),
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onToggleHighlighter,
                        modifier = Modifier.testTag("reader_highlighter_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.BorderColor,
                            contentDescription = stringResource(R.string.cd_toggle_highlighter),
                            tint = if (highlighterActive) extended.oxfordCoverGoldWave else Color.White,
                            modifier = Modifier.size(21.dp)
                        )
                    }

                    IconButton(
                        onClick = onToggleDisplayBar,
                        modifier = Modifier.testTag("reader_display_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FormatSize,
                            contentDescription = stringResource(R.string.cd_paper_tone_toggle),
                            tint = if (displayBarExpanded || paperTone != defaultPaperTone || zoomLevelIdx > 0) {
                                extended.oxfordCoverGoldWave
                            } else {
                                Color.White
                            },
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = displayBarExpanded && !isComplete) {
                ReaderAppearanceBar(
                    paperTone = paperTone,
                    zoomLevelIdx = zoomLevelIdx,
                    layoutMode = layoutMode,
                    onSelectPaperTone = onSelectPaperTone,
                    onCycleZoom = onCycleZoom,
                    onToggleLayout = onToggleLayout
                )
            }

            AnimatedVisibility(visible = highlighterActive && !isComplete) {
                StudyHighlighterBar(
                    selectedColor = activeHighlightColor,
                    hasHighlights = hasHighlights,
                    onSelectColor = onSelectHighlightColor,
                    onClearAll = onClearHighlights
                )
            }

            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp),
                color = extended.oxfordCoverGoldWave,
                trackColor = Color.White.copy(alpha = 0.2f)
            )
        }
    }
}

@Composable
private fun ReaderAppearanceBar(
    paperTone: ReaderPaperTone,
    zoomLevelIdx: Int,
    layoutMode: ReaderLayoutMode,
    onSelectPaperTone: (ReaderPaperTone) -> Unit,
    onCycleZoom: () -> Unit,
    onToggleLayout: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val toneItems = listOf(
        Triple(ReaderPaperTone.WHITE, stringResource(R.string.book_paper_white), BookPaperLight),
        Triple(ReaderPaperTone.SEPIA, stringResource(R.string.book_paper_sepia), BookPaperSepia),
        Triple(ReaderPaperTone.NIGHT, stringResource(R.string.book_paper_night), BookPaperDark)
    )
    val zoomLabel = when (zoomLevelIdx) {
        1 -> "A+"
        2 -> "A++"
        else -> "A"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.22f))
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Paper Tone Swatches (White / Sepia / Night)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            toneItems.forEach { (tone, label, swatchColor) ->
                val selected = paperTone == tone
                Surface(
                    onClick = { onSelectPaperTone(tone) },
                    shape = CircleShape,
                    color = if (selected) Color.White.copy(alpha = 0.22f) else Color.Transparent,
                    border = BorderStroke(
                        width = if (selected) 1.5.dp else 1.dp,
                        color = if (selected) extended.oxfordCoverGoldWave else Color.White.copy(alpha = 0.3f)
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("paper_tone_${tone.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .background(swatchColor)
                                .border(1.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                        )
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) extended.oxfordCoverGoldWave else Color.White
                        )
                    }
                }
            }
        }

        // Compact Text Zoom + PDF/Pages Mode Switchers
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                onClick = onCycleZoom,
                shape = CircleShape,
                color = if (zoomLevelIdx > 0) extended.oxfordCoverGoldWave else Color.White.copy(alpha = 0.16f),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("reader_zoom_button")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 12.dp)
                ) {
                    Text(
                        text = zoomLabel,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (zoomLevelIdx > 0) extended.oxfordCoverNavy else Color.White
                    )
                }
            }

            val (modeIcon, modeLabel, modeTag) = when (layoutMode) {
                ReaderLayoutMode.STORY_SWIPE -> Triple(
                    Icons.Rounded.ViewDay,
                    stringResource(R.string.book_mode_stories),
                    "reader_mode_stories"
                )
                ReaderLayoutMode.PDF_SCROLL -> Triple(
                    Icons.Rounded.ViewAgenda,
                    stringResource(R.string.book_mode_pdf),
                    "reader_mode_pdf"
                )
                ReaderLayoutMode.CHAPTER_PAGES -> Triple(
                    Icons.Rounded.ViewCarousel,
                    stringResource(R.string.book_mode_pages),
                    "reader_mode_pages"
                )
            }
            Surface(
                onClick = onToggleLayout,
                shape = CircleShape,
                color = if (layoutMode == ReaderLayoutMode.STORY_SWIPE) {
                    extended.oxfordCoverGoldWave
                } else {
                    Color.White.copy(alpha = 0.16f)
                },
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag(modeTag)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = modeIcon,
                        contentDescription = stringResource(R.string.cd_toggle_layout_mode),
                        tint = if (layoutMode == ReaderLayoutMode.STORY_SWIPE) {
                            extended.oxfordCoverNavy
                        } else {
                            Color.White
                        },
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = modeLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (layoutMode == ReaderLayoutMode.STORY_SWIPE) {
                            extended.oxfordCoverNavy
                        } else {
                            Color.White
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun BookContentsJumpSheetContent(
    book: GradedBook,
    activePdfIndex: Int,
    onSelectCover: () -> Unit,
    onSelectChapter: (Int) -> Unit,
    onSelectGlossary: () -> Unit,
    onSelectExercises: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp)
            .padding(bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = stringResource(R.string.book_contents_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = extended.bookPaperInk
            )
            Text(
                text = "${book.title} · Stage ${book.levelNumber} · ${book.chapters.size} Chapters",
                fontFamily = LoraBookFontFamily,
                fontStyle = FontStyle.Italic,
                fontSize = 14.sp,
                color = extended.bookPaperMuted
            )
        }

        HorizontalDivider(color = extended.bookPageRule.copy(alpha = 0.65f))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 420.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            item(key = "toc_cover") {
                ContentsJumpRow(
                    leadingBadge = "Cover",
                    title = stringResource(R.string.book_contents_cover),
                    icon = Icons.Rounded.AutoStories,
                    selected = activePdfIndex == 0,
                    onClick = onSelectCover,
                    testTagName = "toc_item_cover"
                )
            }

            items(book.chapters, key = { "toc_ch_${it.chapterNumber}" }) { chapter ->
                ContentsJumpRow(
                    leadingBadge = "p.${chapter.chapterNumber}",
                    title = "${chapter.chapterNumber}  ${chapter.heading}",
                    icon = Icons.Rounded.MenuBook,
                    selected = activePdfIndex == chapter.chapterNumber,
                    onClick = { onSelectChapter(chapter.chapterNumber - 1) },
                    testTagName = "toc_item_ch_${chapter.chapterNumber}"
                )
            }

            item(key = "toc_glossary") {
                ContentsJumpRow(
                    leadingBadge = "p.${book.chapters.size + 1}",
                    title = "${stringResource(R.string.book_glossary_heading)} (${book.vocabulary.size} words)",
                    icon = Icons.Rounded.Translate,
                    selected = activePdfIndex == book.chapters.size + 1,
                    onClick = onSelectGlossary,
                    testTagName = "toc_item_glossary"
                )
            }

            item(key = "toc_exercises") {
                ContentsJumpRow(
                    leadingBadge = "p.${book.chapters.size + 2}",
                    title = "${stringResource(R.string.book_exercises_heading)} (${book.questions.size} questions)",
                    icon = Icons.Rounded.Quiz,
                    selected = activePdfIndex >= book.chapters.size + 2,
                    onClick = onSelectExercises,
                    testTagName = "toc_item_exercises"
                )
            }
        }
    }
}

@Composable
private fun ContentsJumpRow(
    leadingBadge: String,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    testTagName: String
) {
    val extended = LocalWellspokenColors.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) extended.bookPageNumFill else Color.Transparent,
        border = if (selected) BorderStroke(1.dp, extended.bookPageRule) else null,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .testTag(testTagName)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) {
                    if (extended.isDark) ElectricCyanPrimary else extended.oxfordCoverNavy
                } else {
                    extended.bookPaperMuted
                },
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = title,
                fontFamily = LoraBookFontFamily,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 15.sp,
                color = extended.bookPaperInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = extended.bookPageNumFill,
                border = BorderStroke(0.75.dp, extended.bookPageRule)
            ) {
                Text(
                    text = leadingBadge,
                    fontFamily = LoraBookFontFamily,
                    fontSize = 12.sp,
                    color = extended.bookPaperMuted,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun StudyHighlighterBar(
    selectedColor: StudyHighlightColor,
    hasHighlights: Boolean,
    onSelectColor: (StudyHighlightColor) -> Unit,
    onClearAll: () -> Unit
) {
    val swatches = listOf(
        StudyHighlightColor.GREEN to stringResource(R.string.cd_highlight_green),
        StudyHighlightColor.SKY to stringResource(R.string.cd_highlight_blue),
        StudyHighlightColor.YELLOW to stringResource(R.string.cd_highlight_yellow),
        StudyHighlightColor.ROSE to stringResource(R.string.cd_highlight_pink)
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.18f))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.book_highlighter_hint),
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 12.sp
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            swatches.forEach { (swatch, cd) ->
                val color = swatch.resolvePaperColor()
                val isSelected = selectedColor == swatch
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) Color.White else Color.White.copy(alpha = 0.45f),
                            shape = CircleShape
                        )
                        .clickable { onSelectColor(swatch) }
                        .semantics { contentDescription = cd }
                        .testTag("highlight_swatch_${swatch.name.lowercase()}")
                )
            }

            if (hasHighlights) {
                TextButton(
                    onClick = onClearAll,
                    modifier = Modifier.testTag("highlight_clear_button")
                ) {
                    Text(
                        text = stringResource(R.string.book_highlighter_clear),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun PageFooterNavRow(
    backLabel: String,
    nextLabel: String,
    highlightNext: Boolean,
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = extended.bookPaper,
                contentColor = extended.bookPaperInk
            ),
            border = BorderStroke(1.dp, extended.bookPageRule),
            modifier = Modifier
                .weight(0.85f)
                .heightIn(min = 52.dp)
                .testTag("chapter_back_button")
        ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = backLabel, style = MaterialTheme.typography.labelLarge)
        }

        Button(
            onClick = onNext,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (highlightNext) extended.gold else extended.oxfordCoverNavy,
                contentColor = if (highlightNext) MaterialTheme.colorScheme.onSecondary else Color.White
            ),
            modifier = Modifier
                .weight(1.25f)
                .heightIn(min = 52.dp)
                .testTag("chapter_next_button")
        ) {
            Text(text = nextLabel, style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
        }
    }
}
