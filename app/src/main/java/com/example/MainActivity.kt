package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.LearningRepository
import com.example.data.PreferencesRepository
import com.example.data.SpeechController
import com.example.data.WellspokenDatabase
import com.example.model.SpeechAccent
import com.example.model.TextSizeMode
import com.example.model.ThemeMode
import com.example.ui.DisplayRefreshRateHelper
import com.example.ui.LearningViewModel
import com.example.ui.screens.BookReaderScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LevelsMapScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.StudySessionScreen
import com.example.ui.screens.WordbookScreen
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.VividBlueBackdrop
import com.example.ui.theme.WellspokenTheme

private enum class MainTab(
    val labelRes: Int,
    @DrawableRes val outlinedIconRes: Int,
    @DrawableRes val filledIconRes: Int,
    val testTagName: String
) {
    LIBRARY(R.string.nav_library, R.drawable.ic_nav_library, R.drawable.ic_nav_library_filled, "nav_library"),
    LEVELS(R.string.nav_levels, R.drawable.ic_nav_levels, R.drawable.ic_nav_levels_filled, "nav_levels"),
    WORDBOOK(R.string.nav_wordbook, R.drawable.ic_nav_wordbook, R.drawable.ic_nav_wordbook_filled, "nav_wordbook"),
    DASHBOARD(R.string.nav_dashboard, R.drawable.ic_nav_dashboard, R.drawable.ic_nav_dashboard_filled, "nav_dashboard")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        DisplayRefreshRateHelper.applyHighRefreshRate(this)
        setContent {
            val context = LocalContext.current
            val prefsRepository = remember(context) { PreferencesRepository(context) }
            val themeMode by prefsRepository.themeMode.collectAsStateWithLifecycle(
                initialValue = ThemeMode.SYSTEM
            )
            val textSizeMode by prefsRepository.textSizeMode.collectAsStateWithLifecycle(
                initialValue = TextSizeMode.STANDARD
            )
            val useDarkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            DisposableEffect(useDarkTheme) {
                val transparent = Color.Transparent.toArgb()
                enableEdgeToEdge(
                    statusBarStyle = if (useDarkTheme) {
                        SystemBarStyle.dark(transparent)
                    } else {
                        SystemBarStyle.light(transparent, transparent)
                    },
                    navigationBarStyle = if (useDarkTheme) {
                        SystemBarStyle.dark(transparent)
                    } else {
                        SystemBarStyle.light(transparent, transparent)
                    }
                )
                onDispose {}
            }

            WellspokenTheme(
                themeMode = themeMode,
                textSizeMode = textSizeMode
            ) {
                WellspokenAppShell(prefsRepository = prefsRepository)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        DisplayRefreshRateHelper.applyHighRefreshRate(this)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            DisplayRefreshRateHelper.applyHighRefreshRate(this)
        }
    }
}

@Composable
private fun WellspokenAppShell(prefsRepository: PreferencesRepository) {
    val viewModel: LearningViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val dao = WellspokenDatabase.getInstance(app).wellspokenDao()
                LearningViewModel(
                    repository = LearningRepository(dao),
                    preferencesRepository = prefsRepository,
                    speechController = SpeechController(app)
                )
            }
        }
    )

    val dashboardData by viewModel.dashboardData.collectAsStateWithLifecycle()
    val selectedBookLevel by viewModel.selectedBookLevel.collectAsStateWithLifecycle()
    val bookReaderSession by viewModel.bookReaderSession.collectAsStateWithLifecycle()
    val studySession by viewModel.studySession.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val speechAccent by viewModel.speechAccent.collectAsStateWithLifecycle()
    val textSizeMode by viewModel.textSizeMode.collectAsStateWithLifecycle()
    val lastOpenedBookId by viewModel.lastOpenedBookId.collectAsStateWithLifecycle()
    val bookReadingSlides by viewModel.bookReadingSlides.collectAsStateWithLifecycle()
    val slowSpeechMode by viewModel.slowSpeechMode.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.speechController.isSpeaking.collectAsStateWithLifecycle()
    val activeUtteranceKey by viewModel.speechController.activeUtteranceKey.collectAsStateWithLifecycle()
    val activeSequenceKey by viewModel.speechController.activeSequenceKey.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var activeTab by rememberSaveable { mutableStateOf(MainTab.LIBRARY) }

    LaunchedEffect(viewModel) {
        viewModel.snackbarMessages.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    if (activeTab != MainTab.LIBRARY && bookReaderSession == null && studySession == null) {
        BackHandler { activeTab = MainTab.LIBRARY }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        VividBlueBackdrop(modifier = Modifier.fillMaxSize()) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                Scaffold(
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    bottomBar = {
                        if (!useRail) {
                            val extended = LocalWellspokenColors.current
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .navigationBarsPadding()
                                    .padding(horizontal = 18.dp, vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(28.dp),
                                    color = MaterialTheme.colorScheme.surface.copy(
                                        alpha = if (extended.isDark) 0.96f else 0.98f
                                    ),
                                    border = BorderStroke(
                                        width = 0.9.dp,
                                        color = extended.borderSubtle.copy(alpha = 0.9f)
                                    ),
                                    shadowElevation = if (extended.isDark) 10.dp else 12.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 460.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 8.dp, vertical = 6.dp),
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        MainTab.entries.forEach { tab ->
                                            val selected = activeTab == tab
                                            val pillBg by animateColorAsState(
                                                targetValue = if (selected) {
                                                    MaterialTheme.colorScheme.primaryContainer
                                                } else {
                                                    Color.Transparent
                                                },
                                                animationSpec = tween(180),
                                                label = "nav_pill_bg_${tab.name}"
                                            )
                                            val itemFg by animateColorAsState(
                                                targetValue = if (selected) {
                                                    MaterialTheme.colorScheme.primary
                                                } else {
                                                    MaterialTheme.colorScheme.onSurfaceVariant
                                                },
                                                animationSpec = tween(180),
                                                label = "nav_pill_fg_${tab.name}"
                                            )
                                            Surface(
                                                onClick = { activeTab = tab },
                                                shape = CircleShape,
                                                color = pillBg,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .heightIn(min = 52.dp)
                                                    .testTag(tab.testTagName)
                                            ) {
                                                Column(
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    verticalArrangement = Arrangement.Center,
                                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp)
                                                ) {
                                                    Icon(
                                                        painter = painterResource(
                                                            if (selected) tab.filledIconRes else tab.outlinedIconRes
                                                        ),
                                                        contentDescription = stringResource(tab.labelRes),
                                                        tint = itemFg,
                                                        modifier = Modifier.size(22.dp)
                                                    )
                                                    Spacer(modifier = Modifier.height(2.dp))
                                                    Text(
                                                        text = stringResource(tab.labelRes),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontSize = 11.sp,
                                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                        color = itemFg,
                                                        maxLines = 1
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.fillMaxHeight()
                            ) {
                                Spacer(modifier = Modifier.height(16.dp))
                                MainTab.entries.forEach { tab ->
                                    val selected = activeTab == tab
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { activeTab = tab },
                                        icon = {
                                            Icon(
                                                painter = painterResource(
                                                    if (selected) tab.filledIconRes else tab.outlinedIconRes
                                                ),
                                                contentDescription = stringResource(tab.labelRes),
                                                modifier = Modifier.size(24.dp)
                                            )
                                        },
                                        label = { Text(stringResource(tab.labelRes)) },
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primary,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        modifier = Modifier.testTag(tab.testTagName)
                                    )
                                }
                            }
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        ) {
                            AnimatedContent(
                                targetState = activeTab,
                                transitionSpec = { fadeIn() togetherWith fadeOut() },
                                label = "main_tab_content"
                            ) { tab ->
                                when (tab) {
                                    MainTab.LIBRARY -> LearnScreen(
                                        data = dashboardData,
                                        selectedBookLevel = selectedBookLevel,
                                        lastOpenedBookId = lastOpenedBookId,
                                        bookReadingSlides = bookReadingSlides,
                                        onSelectLevel = viewModel::selectBookLevel,
                                        onOpenBook = viewModel::openBook,
                                        onOpenLevelsTab = { activeTab = MainTab.LEVELS },
                                        onOpenDashboardTab = { activeTab = MainTab.DASHBOARD }
                                    )

                                    MainTab.LEVELS -> LevelsMapScreen(
                                        data = dashboardData,
                                        onSelectLevelToBrowse = { level ->
                                            viewModel.selectBookLevel(level)
                                            activeTab = MainTab.LIBRARY
                                        }
                                    )

                                    MainTab.WORDBOOK -> WordbookScreen(
                                        data = dashboardData,
                                        isSpeaking = isSpeaking,
                                        activeUtteranceKey = activeUtteranceKey,
                                        onSpeak = viewModel::speak,
                                        onToggleBookmark = viewModel::toggleBookmark,
                                        onUpdateStatus = viewModel::updateWordStatus,
                                        onSaveNote = viewModel::savePersonalNote,
                                        onAddCustomWord = viewModel::addCustomWord,
                                        onDeleteCustomWord = viewModel::deleteCustomWord,
                                        onPracticeUnlocked = {
                                            viewModel.startWordbookPractice(dashboardData, savedOnly = false)
                                        },
                                        onPracticeSaved = {
                                            viewModel.startWordbookPractice(dashboardData, savedOnly = true)
                                        }
                                    )

                                    MainTab.DASHBOARD -> ProfileScreen(
                                        data = dashboardData,
                                        themeMode = themeMode,
                                        speechAccent = speechAccent,
                                        textSizeMode = textSizeMode,
                                        onSelectThemeMode = viewModel::setThemeMode,
                                        onSelectSpeechAccent = viewModel::setSpeechAccent,
                                        onSelectTextSizeMode = viewModel::setTextSizeMode,
                                        onTestAccentAudio = {
                                            val sample = if (speechAccent == SpeechAccent.UK) {
                                                "Good afternoon! A truthful word and a noble story illuminate the mind."
                                            } else {
                                                "Hello friend! Honest habits and inspiring stories make English reading joyful."
                                            }
                                            viewModel.speak(sample, slow = false, key = "accent_sample")
                                        },
                                        onSelectDailyGoal = viewModel::setDailyGoal,
                                        onOpenBook = viewModel::openBook,
                                        onOpenLevelInLibrary = { level ->
                                            viewModel.selectBookLevel(level)
                                            activeTab = MainTab.LIBRARY
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Full-Screen Graded Storybook Reader Overlay
        val activeBookReader = bookReaderSession
        AnimatedVisibility(
            visible = activeBookReader != null,
            enter = fadeIn() + slideInVertically { it / 10 },
            exit = fadeOut() + slideOutVertically { it / 10 }
        ) {
            if (activeBookReader != null) {
                BookReaderScreen(
                    session = activeBookReader,
                    dashboardData = dashboardData,
                    isSpeaking = isSpeaking,
                    activeUtteranceKey = activeUtteranceKey,
                    activeSequenceKey = activeSequenceKey,
                    slowSpeechMode = slowSpeechMode,
                    onClose = viewModel::closeBookReader,
                    onNextPhase = viewModel::nextBookPhase,
                    onPreviousPhase = viewModel::previousBookPhase,
                    onJumpToChapter = viewModel::jumpToBookChapter,
                    onJumpToPhase = viewModel::jumpToBookPhase,
                    onSelectQuestionOption = viewModel::selectBookQuestionOption,
                    onAdvanceQuestion = viewModel::advanceBookQuestion,
                    onSelectPdfQuestionOption = viewModel::selectPdfQuestionOption,
                    onCompletePdfBook = viewModel::completeBookFromPdf,
                    onOpenNextBook = viewModel::openNextBookAfter,
                    onToggleBookmark = viewModel::toggleBookmark,
                    onSpeak = viewModel::speak,
                    onSpeakSequence = viewModel::speakSequence,
                    onToggleSlowSpeech = viewModel::toggleSlowSpeechMode,
                    onSaveReadingSlide = viewModel::saveBookReadingSlide,
                    onStopAudio = viewModel::stopAudio
                )
            }
        }

        // Full-Screen Wordbook Flashcard Practice Overlay
        val activeSession = studySession
        AnimatedVisibility(
            visible = activeSession != null,
            enter = fadeIn() + slideInVertically { it / 10 },
            exit = fadeOut() + slideOutVertically { it / 10 }
        ) {
            if (activeSession != null) {
                StudySessionScreen(
                    session = activeSession,
                    dashboardData = dashboardData,
                    isSpeaking = isSpeaking,
                    activeUtteranceKey = activeUtteranceKey,
                    onClose = viewModel::closeStudySession,
                    onSpeak = viewModel::speak,
                    onFlipCard = viewModel::toggleFlashcardFlip,
                    onMarkCard = viewModel::markCurrentCard,
                    onToggleBookmark = viewModel::toggleBookmark
                )
            }
        }
    }
}
