package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.BookLevelInfo
import com.example.model.GradedBook
import com.example.ui.DashboardData
import com.example.ui.components.DailyGoalRing
import com.example.ui.components.EditorialPillTag
import com.example.ui.theme.LocalWellspokenColors

@Composable
fun LearnScreen(
    data: DashboardData,
    selectedBookLevel: Int,
    onSelectLevel: (Int) -> Unit,
    onOpenBook: (GradedBook) -> Unit,
    onOpenLevelsTab: () -> Unit,
    onOpenDashboardTab: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val nextBook = remember(data.completedBookIds) {
        BookLibraryCatalog.nextUnreadBook(data.completedBookIds)
    }
    val levelInfo = remember(selectedBookLevel) {
        BookLibraryCatalog.getLevelInfo(selectedBookLevel)
    }
    val levelBooks = remember(selectedBookLevel) {
        BookLibraryCatalog.booksForLevel(selectedBookLevel)
    }
    val levelCompletedCount = remember(selectedBookLevel, data.completedBookIds) {
        BookLibraryCatalog.completedBooksInLevel(selectedBookLevel, data.completedBookIds)
    }

    val levelStripState = rememberLazyListState()
    LaunchedEffect(selectedBookLevel) {
        levelStripState.animateScrollToItem((selectedBookLevel - 1).coerceIn(0, 9))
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
            // Top Greeting & Streak Header
            item(key = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = stringResource(R.string.library_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = extended.onBackdropMuted
                        )
                    }

                    Surface(
                        onClick = onOpenDashboardTab,
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("header_streak_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = stringResource(R.string.cd_streak_icon),
                                tint = extended.gold,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "${data.effectiveStreak}d",
                                style = MaterialTheme.typography.titleSmall.copy(fontFeatureSettings = "tnum"),
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Continue Reading Hero Card with Daily Goal Ring
            item(key = "continue_hero") {
                ContinueReadingHeroCard(
                    nextBook = nextBook,
                    todayWords = data.todayWordsCount,
                    dailyGoal = data.profile.dailyGoal,
                    completedBooks = data.completedBooksCount,
                    onOpenBook = { onOpenBook(nextBook) }
                )
            }

            // Quick Progress Summary Strip (clickable to Levels / Dashboard)
            item(key = "quick_metrics") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LibraryMetricChip(
                        value = "${data.completedBooksCount}/100",
                        label = stringResource(R.string.metric_books_read),
                        accent = MaterialTheme.colorScheme.primary,
                        onClick = onOpenDashboardTab,
                        modifier = Modifier.weight(1f),
                        testTagName = "metric_books_chip"
                    )
                    LibraryMetricChip(
                        value = "${data.unlockedWordsCount}/400",
                        label = stringResource(R.string.metric_words_unlocked),
                        accent = extended.mastery,
                        onClick = onOpenDashboardTab,
                        modifier = Modifier.weight(1f),
                        testTagName = "metric_words_chip"
                    )
                    LibraryMetricChip(
                        value = "${data.completedLevelsCount}/10",
                        label = stringResource(R.string.metric_levels_done),
                        accent = extended.gold,
                        onClick = onOpenLevelsTab,
                        modifier = Modifier.weight(1f),
                        testTagName = "metric_levels_chip"
                    )
                }
            }

            // Level 1..10 Selector Header & Horizontal Strip
            item(key = "level_selector") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.library_choose_level),
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Surface(
                            onClick = onOpenLevelsTab,
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.18f),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("view_all_levels_button")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.library_view_map),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    LazyRow(
                        state = levelStripState,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(BookLibraryCatalog.levels, key = { it.levelNumber }) { info ->
                            val isSelected = info.levelNumber == selectedBookLevel
                            val isLevelComplete = BookLibraryCatalog.completedBooksInLevel(
                                info.levelNumber,
                                data.completedBookIds
                            ) == 10

                            Surface(
                                onClick = { onSelectLevel(info.levelNumber) },
                                shape = CircleShape,
                                color = if (isSelected) extended.gold else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) Color.White else extended.borderSubtle
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("level_pill_${info.levelNumber}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "Level ${info.levelNumber}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onSecondary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                    if (isLevelComplete) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = if (isSelected) MaterialTheme.colorScheme.onSecondary else extended.mastery,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Selected Level Info Banner
            item(key = "level_banner_$selectedBookLevel") {
                SelectedLevelInfoCard(
                    levelInfo = levelInfo,
                    completedBooks = levelCompletedCount
                )
            }

            // 10 Graded Story Cards for the Active Level
            items(levelBooks, key = { it.id }) { book ->
                val isCompleted = book.id in data.completedBookIds
                GradedBookCard(
                    book = book,
                    isCompleted = isCompleted,
                    onClick = { onOpenBook(book) }
                )
            }

            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ContinueReadingHeroCard(
    nextBook: GradedBook,
    todayWords: Int,
    dailyGoal: Int,
    completedBooks: Int,
    onOpenBook: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, extended.borderSubtle),
        tonalElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.img_daily_hero_1797463742084),
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.22f),
                                    Color.Black.copy(alpha = 0.65f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    EditorialPillTag(
                        text = if (completedBooks == 0) {
                            "START YOUR READING JOURNEY"
                        } else {
                            "UP NEXT · LEVEL ${nextBook.levelNumber} · BOOK ${nextBook.bookNumber}"
                        },
                        containerColor = extended.gold,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    )
                    Text(
                        text = nextBook.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DailyGoalRing(
                    current = todayWords,
                    goal = dailyGoal,
                    size = 76.dp
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        EditorialPillTag(
                            text = nextBook.virtueTag,
                            containerColor = extended.masteryContainer,
                            contentColor = extended.mastery
                        )
                        EditorialPillTag(
                            text = "+${nextBook.vocabulary.size} words",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Text(
                        text = nextBook.teaser,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Button(
                onClick = onOpenBook,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 18.dp, end = 18.dp, bottom = 18.dp)
                    .heightIn(min = 52.dp)
                    .testTag("continue_reading_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoStories,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.library_read_now),
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun LibraryMetricChip(
    value: String,
    label: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String
) {
    val extended = LocalWellspokenColors.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, extended.borderSubtle),
        modifier = modifier
            .heightIn(min = 66.dp)
            .testTag(testTagName)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"),
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SelectedLevelInfoCard(
    levelInfo: BookLevelInfo,
    completedBooks: Int
) {
    val extended = LocalWellspokenColors.current
    val unlockedWords = completedBooks * 4

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, extended.borderSubtle),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = levelInfo.stageName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = levelInfo.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                EditorialPillTag(
                    text = "${levelInfo.headwords} words",
                    containerColor = extended.goldContainer,
                    contentColor = extended.gold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${levelInfo.cefrBand} · ${levelInfo.focusNote}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "$completedBooks/10 books · $unlockedWords/40 vocab",
                    style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                    color = extended.mastery,
                    fontWeight = FontWeight.SemiBold
                )
            }

            LinearProgressIndicator(
                progress = { (completedBooks / 10f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = extended.mastery,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )
        }
    }
}

@Composable
private fun GradedBookCard(
    book: GradedBook,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val coverArt = remember(book.id) {
        com.example.data.ChapterArtworkCatalog.coverArtForBook(book)
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isCompleted) 1.5.dp else 1.dp,
            color = if (isCompleted) extended.mastery.copy(alpha = 0.65f) else extended.borderSubtle
        ),
        tonalElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("book_card_${book.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Miniature Oxford Bookworms Navy Cover Thumbnail
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = extended.oxfordCoverNavy,
                shadowElevation = 3.dp,
                border = BorderStroke(1.dp, extended.oxfordCoverGoldWave.copy(alpha = 0.45f)),
                modifier = Modifier
                    .width(74.dp)
                    .height(102.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 6.dp, end = 6.dp, top = 6.dp, bottom = 5.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Top mini stage & book number row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "STG ${book.levelNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 8.sp,
                                letterSpacing = 0.8.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = extended.oxfordCoverIvory,
                            maxLines = 1
                        )
                        Text(
                            text = "#%02d".format(book.bookNumber),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 8.5.sp,
                                fontFeatureSettings = "tnum",
                                fontWeight = FontWeight.Bold
                            ),
                            color = extended.oxfordCoverGoldWave,
                            maxLines = 1
                        )
                    }

                    // Thin white-framed watercolor plate
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(vertical = 4.dp)
                            .border(1.2.dp, Color.White, RoundedCornerShape(3.dp))
                            .padding(1.2.dp)
                            .clip(RoundedCornerShape(2.dp))
                    ) {
                        Image(
                            painter = painterResource(coverArt.drawableRes),
                            contentDescription = coverArt.contentDescription,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Signature gold Oxford wavy band
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                    ) {
                        val path = Path()
                        val waves = 3
                        val step = size.width / waves
                        val midY = size.height / 2f
                        val amp = size.height * 0.34f
                        path.moveTo(0f, midY)
                        for (i in 0 until waves) {
                            val startX = i * step
                            path.cubicTo(
                                startX + step * 0.28f, midY - amp,
                                startX + step * 0.72f, midY + amp,
                                startX + step, midY
                            )
                        }
                        drawPath(
                            path = path,
                            color = extended.oxfordCoverGoldWave,
                            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (isCompleted) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = stringResource(R.string.cd_book_completed),
                            tint = extended.mastery,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                // Virtue & Setting tags
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    EditorialPillTag(
                        text = book.virtueTag,
                        containerColor = extended.goldContainer,
                        contentColor = extended.gold
                    )
                    EditorialPillTag(
                        text = book.settingContext,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Text(
                    text = book.teaser,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${book.chapters.size} ch · ${book.readingMinutes} min",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "+${book.vocabulary.size} vocab · 3 Qs",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Rounded.AutoAwesome else Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = if (isCompleted) extended.mastery else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (isCompleted) "Read Again" else "Read",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isCompleted) extended.mastery else MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
