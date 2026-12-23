package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.GradedBook
import com.example.model.SpeechAccent
import com.example.model.TextSizeMode
import com.example.model.ThemeMode
import com.example.ui.DashboardData
import com.example.ui.components.EditorialPillTag
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.components.WeeklyRhythmChart
import com.example.ui.theme.LocalWellspokenColors

private data class MilestoneBadge(
    val title: String,
    val detail: String,
    val unlocked: Boolean,
    @DrawableRes val medallionRes: Int
)

@Composable
fun ProfileScreen(
    data: DashboardData,
    themeMode: ThemeMode,
    speechAccent: SpeechAccent,
    textSizeMode: TextSizeMode,
    onSelectThemeMode: (ThemeMode) -> Unit,
    onSelectSpeechAccent: (SpeechAccent) -> Unit,
    onSelectTextSizeMode: (TextSizeMode) -> Unit,
    onTestAccentAudio: () -> Unit,
    onSelectDailyGoal: (Int) -> Unit,
    onOpenBook: (GradedBook) -> Unit,
    onOpenLevelInLibrary: (Int) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val completedBooks = remember(data.completedBookIds) {
        BookLibraryCatalog.books.filter { it.id in data.completedBookIds }
    }
    val completedByLevel = remember(data.completedBookIds) {
        BookLibraryCatalog.levels.associate { info ->
            info.levelNumber to BookLibraryCatalog.completedBooksInLevel(info.levelNumber, data.completedBookIds)
        }
    }
    val lockedBadgeFilter = remember {
        ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.18f) })
    }
    val badges = remember(data) {
        listOf(
            MilestoneBadge(
                title = "First Story",
                detail = "Finish 1 graded book",
                unlocked = data.completedBooksCount >= 1,
                medallionRes = R.drawable.img_badge_lantern_1797498384958
            ),
            MilestoneBadge(
                title = "Level 1 Scholar",
                detail = "Finish all 10 Level 1 stories",
                unlocked = BookLibraryCatalog.completedBooksInLevel(1, data.completedBookIds) == 10,
                medallionRes = R.drawable.img_badge_dome_1797498387582
            ),
            MilestoneBadge(
                title = "Word Collector",
                detail = "Unlock 40+ story words",
                unlocked = data.unlockedWordsCount >= 40,
                medallionRes = R.drawable.img_badge_quill_1797498386298
            ),
            MilestoneBadge(
                title = "Steady Reader",
                detail = "3+ day reading streak",
                unlocked = data.effectiveStreak >= 3,
                medallionRes = R.drawable.img_badge_compass_1797498385108
            ),
            MilestoneBadge(
                title = "Quarter Library",
                detail = "Finish 25 books",
                unlocked = data.completedBooksCount >= 25,
                medallionRes = R.drawable.img_badge_lantern_1797498384958
            ),
            MilestoneBadge(
                title = "Halfway Master",
                detail = "Finish 50 books (200 words)",
                unlocked = data.completedBooksCount >= 50,
                medallionRes = R.drawable.img_badge_dome_1797498387582
            )
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Studio Banner
            item(key = "dash_banner") {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(0.9.dp, extended.borderSubtle),
                    shadowElevation = if (extended.isDark) 0.dp else 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(144.dp)
                    ) {
                        FastDrawableImage(
                            drawableRes = R.drawable.img_studio_banner_1797463749481,
                            contentDescription = stringResource(R.string.cd_studio_banner),
                            targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX,
                            placeholderColor = extended.oxfordCoverNavy,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colorStops = arrayOf(
                                            0.00f to Color.Transparent,
                                            0.35f to extended.oxfordCoverNavy.copy(alpha = 0.28f),
                                            1.00f to extended.oxfordCoverNavy.copy(alpha = 0.90f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            EditorialPillTag(
                                text = stringResource(R.string.dashboard_kicker).uppercase(),
                                containerColor = Color.White.copy(alpha = 0.18f),
                                contentColor = extended.oxfordCoverGoldWave
                            )
                            Text(
                                text = stringResource(R.string.dashboard_title),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // 2x2 Key Metrics Grid
            item(key = "dash_kpis") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        DashboardKpiCard(
                            value = "${data.completedBooksCount}/100",
                            label = stringResource(R.string.metric_books_read),
                            accent = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        val totalWords = remember { BookLibraryCatalog.totalVocabCount() }
                        DashboardKpiCard(
                            value = "${data.unlockedWordsCount}/${"%,d".format(totalWords)}",
                            label = stringResource(R.string.metric_words_unlocked),
                            accent = extended.mastery,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        DashboardKpiCard(
                            value = "${data.completedLevelsCount}/10",
                            label = stringResource(R.string.metric_levels_done),
                            accent = extended.gold,
                            modifier = Modifier.weight(1f)
                        )
                        DashboardKpiCard(
                            value = "${data.effectiveStreak}d",
                            label = stringResource(R.string.profile_stat_streak),
                            accent = extended.coral,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 10-Level Progress Ladder
            item(key = "dash_ladder") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dashboard_ladder_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = stringResource(R.string.dashboard_ladder_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        BookLibraryCatalog.levels.forEach { info ->
                            val count = completedByLevel[info.levelNumber] ?: 0
                            Surface(
                                onClick = { onOpenLevelInLibrary(info.levelNumber) },
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("dash_level_row_${info.levelNumber}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Level ${info.levelNumber} · ${info.headwords}w (${info.cefrBand})",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val levelUnlockedWords = BookLibraryCatalog.unlockedVocabCountInLevel(
                                            info.levelNumber,
                                            data.completedBookIds
                                        )
                                        Text(
                                            text = "$count/10 · ${levelUnlockedWords}w",
                                            style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                                            color = if (count == 10) extended.mastery else MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    LinearProgressIndicator(
                                        progress = { (count / 10f).coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(6.dp)
                                            .clip(CircleShape),
                                        color = if (count == 10) extended.mastery else MaterialTheme.colorScheme.primary,
                                        trackColor = MaterialTheme.colorScheme.surface,
                                        strokeCap = StrokeCap.Round
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 7-Day Study Rhythm Chart
            item(key = "dash_chart") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.profile_chart_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = stringResource(R.string.profile_chart_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        WeeklyRhythmChart(
                            studyHistory = data.profile.studyHistory,
                            dailyGoal = data.profile.dailyGoal
                        )
                    }
                }
            }

            // Milestone Badges
            item(key = "dash_badges") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dashboard_badges_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        badges.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pair.forEach { badge ->
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = if (badge.unlocked) {
                                            extended.goldContainer.copy(alpha = 0.65f)
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                        },
                                        border = BorderStroke(
                                            width = if (badge.unlocked) 1.5.dp else 1.dp,
                                            color = if (badge.unlocked) extended.gold else extended.borderSubtle
                                        ),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                                            ) {
                                                Box(
                                                    modifier = Modifier.size(46.dp),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Surface(
                                                        shape = CircleShape,
                                                        border = BorderStroke(
                                                            width = if (badge.unlocked) 1.8.dp else 1.dp,
                                                            color = if (badge.unlocked) extended.gold else extended.borderSubtle
                                                        ),
                                                        modifier = Modifier.fillMaxSize()
                                                    ) {
                                                        FastDrawableImage(
                                                            drawableRes = badge.medallionRes,
                                                            contentDescription = badge.title,
                                                            targetWidthPx = ImageDecodeBuckets.THUMB_WIDTH_PX,
                                                            placeholderColor = MaterialTheme.colorScheme.surfaceVariant,
                                                            contentScale = ContentScale.Crop,
                                                            alpha = if (badge.unlocked) 1f else 0.48f,
                                                            colorFilter = if (badge.unlocked) null else lockedBadgeFilter,
                                                            modifier = Modifier
                                                                .fillMaxSize()
                                                                .clip(CircleShape)
                                                        )
                                                    }
                                                    if (!badge.unlocked) {
                                                        Surface(
                                                            shape = CircleShape,
                                                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                                            modifier = Modifier
                                                                .align(Alignment.BottomEnd)
                                                                .size(20.dp)
                                                        ) {
                                                            Box(contentAlignment = Alignment.Center) {
                                                                Icon(
                                                                    imageVector = Icons.Rounded.Lock,
                                                                    contentDescription = null,
                                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                                    modifier = Modifier.size(12.dp)
                                                                )
                                                            }
                                                        }
                                                    } else {
                                                        Surface(
                                                            shape = CircleShape,
                                                            color = extended.mastery,
                                                            border = BorderStroke(1.dp, Color.White),
                                                            modifier = Modifier
                                                                .align(Alignment.BottomEnd)
                                                                .size(18.dp)
                                                        ) {
                                                            Box(contentAlignment = Alignment.Center) {
                                                                Icon(
                                                                    imageVector = Icons.Rounded.CheckCircle,
                                                                    contentDescription = null,
                                                                    tint = Color.White,
                                                                    modifier = Modifier.size(12.dp)
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = badge.title,
                                                        style = MaterialTheme.typography.labelLarge,
                                                        fontWeight = FontWeight.Bold,
                                                        color = MaterialTheme.colorScheme.onSurface,
                                                        maxLines = 2,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                }
                                            }
                                            Text(
                                                text = badge.detail,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Completed Books Log (Replay anytime)
            item(key = "dash_completed_books") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dashboard_completed_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (completedBooks.isEmpty()) {
                            Text(
                                text = stringResource(R.string.dashboard_completed_books_empty),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = { onOpenBook(BookLibraryCatalog.books.first()) },
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 50.dp)
                                    .testTag("dash_start_first_book_button")
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_read_book),
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.dashboard_start_first_book_cta))
                            }
                        } else {
                            completedBooks.takeLast(8).reversed().forEach { book ->
                                Surface(
                                    onClick = { onOpenBook(book) },
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 52.dp)
                                        .testTag("replay_book_${book.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = extended.mastery,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = book.title,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "Level ${book.levelNumber} · Book ${book.bookNumber} · ${book.virtueTag}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Comfort & Settings Section
            item(key = "dash_settings") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dashboard_settings_header),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        // Reading Text Size (All Ages)
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.FormatSize, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = stringResource(R.string.profile_text_size_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = stringResource(R.string.profile_text_size_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_text_standard),
                                    selected = textSizeMode == TextSizeMode.STANDARD,
                                    onClick = { onSelectTextSizeMode(TextSizeMode.STANDARD) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "text_size_standard"
                                )
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_text_large),
                                    selected = textSizeMode == TextSizeMode.LARGE,
                                    onClick = { onSelectTextSizeMode(TextSizeMode.LARGE) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "text_size_large"
                                )
                            }
                        }

                        // Male Voice Accent
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = stringResource(R.string.profile_voice_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_voice_us),
                                    selected = speechAccent == SpeechAccent.US,
                                    onClick = { onSelectSpeechAccent(SpeechAccent.US) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "voice_us_button"
                                )
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_voice_uk),
                                    selected = speechAccent == SpeechAccent.UK,
                                    onClick = { onSelectSpeechAccent(SpeechAccent.UK) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "voice_uk_button"
                                )
                            }
                            OutlinedButton(
                                onClick = onTestAccentAudio,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("test_male_voice_button")
                            ) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.profile_voice_test))
                            }
                        }

                        // Appearance Theme
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.Palette, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = stringResource(R.string.profile_theme_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_theme_system),
                                    selected = themeMode == ThemeMode.SYSTEM,
                                    onClick = { onSelectThemeMode(ThemeMode.SYSTEM) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "theme_system_button"
                                )
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_theme_light),
                                    selected = themeMode == ThemeMode.LIGHT,
                                    onClick = { onSelectThemeMode(ThemeMode.LIGHT) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "theme_light_button"
                                )
                                SettingsOptionPill(
                                    label = stringResource(R.string.profile_theme_dark),
                                    selected = themeMode == ThemeMode.DARK,
                                    onClick = { onSelectThemeMode(ThemeMode.DARK) },
                                    modifier = Modifier.weight(1f),
                                    testTagName = "theme_dark_button"
                                )
                            }
                        }

                        // Daily Goal
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.TrackChanges, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = stringResource(R.string.profile_goal_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(4, 8, 12, 20).forEach { goal ->
                                    SettingsOptionPill(
                                        label = "$goal",
                                        selected = data.profile.dailyGoal == goal,
                                        onClick = { onSelectDailyGoal(goal) },
                                        modifier = Modifier.weight(1f),
                                        testTagName = "daily_goal_$goal"
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 100% Private & Offline Trust Badge
            item(key = "dash_offline_badge") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, extended.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = extended.mastery,
                            modifier = Modifier.size(28.dp)
                        )
                        Column {
                            Text(
                                text = stringResource(R.string.profile_offline_badge_title),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.profile_offline_badge_body),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item(key = "dash_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun DashboardKpiCard(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val extended = LocalWellspokenColors.current
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.9.dp, extended.borderSubtle),
        shadowElevation = if (extended.isDark) 0.dp else 2.dp,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(width = 24.dp, height = 3.5.dp)
                    .clip(CircleShape)
                    .background(accent)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(fontFeatureSettings = "tnum"),
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SettingsOptionPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String
) {
    val extended = LocalWellspokenColors.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
        },
        shadowElevation = if (selected) 3.dp else 0.dp,
        border = if (selected) null else BorderStroke(0.85.dp, extended.borderSubtle),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTagName)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
