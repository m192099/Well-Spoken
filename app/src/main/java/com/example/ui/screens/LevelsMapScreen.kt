package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.data.ChapterArtworkCatalog
import com.example.model.BookLevelInfo
import com.example.ui.DashboardData
import com.example.ui.components.EditorialPillTag
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.oxfordBlueCoverForBook

@Composable
fun LevelsMapScreen(
    data: DashboardData,
    onSelectLevelToBrowse: (Int) -> Unit
) {
    val extended = LocalWellspokenColors.current
    val completedByLevel = remember(data.completedBookIds) {
        BookLibraryCatalog.levels.associate { info ->
            info.levelNumber to BookLibraryCatalog.completedBooksInLevel(info.levelNumber, data.completedBookIds)
        }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "levels_header") {
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = stringResource(R.string.levels_title),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = stringResource(R.string.levels_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Feature Spotlight Banner
            item(key = "levels_banner") {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(0.9.dp, extended.borderSubtle),
                    shadowElevation = if (extended.isDark) 0.dp else 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(142.dp)
                        ) {
                            FastDrawableImage(
                                drawableRes = R.drawable.img_grammar_stories_1797464562357,
                                contentDescription = stringResource(R.string.cd_levels_banner),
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
                                                0.36f to Color.Transparent,
                                                0.74f to extended.oxfordCoverNavy.copy(alpha = 0.78f),
                                                1.00f to extended.oxfordCoverNavy.copy(alpha = 0.94f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                EditorialPillTag(
                                    text = "250 → 2,600 HEADWORDS",
                                    containerColor = Color.White.copy(alpha = 0.18f),
                                    contentColor = extended.oxfordCoverGoldWave
                                )
                                Text(
                                    text = "100% Halal · Noble Manners · ${"%,d".format(BookLibraryCatalog.totalVocabCount())} New Words",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Overall Journey",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${data.completedBooksCount}/100 Books · ${data.unlockedWordsCount}/${"%,d".format(BookLibraryCatalog.totalVocabCount())} Words",
                                    style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            val overallProgress by animateFloatAsState(
                                targetValue = (data.completedBooksCount / 100f).coerceIn(0f, 1f),
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioNoBouncy,
                                    stiffness = Spring.StiffnessMediumLow
                                ),
                                label = "overall_journey_progress"
                            )
                            LinearProgressIndicator(
                                progress = { overallProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(CircleShape),
                                color = if (data.completedBooksCount == 100) extended.mastery else MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                strokeCap = StrokeCap.Round
                            )
                        }
                    }
                }
            }

            // 10 Level Journey Cards
            items(BookLibraryCatalog.levels, key = { it.levelNumber }) { info ->
                val doneInLevel = completedByLevel[info.levelNumber] ?: 0
                LevelJourneyCard(
                    info = info,
                    completedBooks = doneInLevel,
                    onOpen = { onSelectLevelToBrowse(info.levelNumber) }
                )
            }

            item(key = "levels_bottom_spacer") {
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun LevelJourneyCard(
    info: BookLevelInfo,
    completedBooks: Int,
    onOpen: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val isComplete = completedBooks == 10
    val accent = when ((info.levelNumber - 1) % 4) {
        0 -> MaterialTheme.colorScheme.primary
        1 -> extended.mastery
        2 -> extended.plum
        else -> extended.coral
    }
    val accentSoft = when ((info.levelNumber - 1) % 4) {
        0 -> MaterialTheme.colorScheme.primaryContainer
        1 -> extended.masteryContainer
        2 -> extended.plumContainer
        else -> extended.coralContainer
    }

    Surface(
        onClick = onOpen,
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isComplete) 1.2.dp else 0.9.dp,
            color = if (isComplete) extended.mastery.copy(alpha = 0.6f) else extended.borderSubtle
        ),
        shadowElevation = if (extended.isDark) 0.dp else 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("journey_level_card_${info.levelNumber}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier.size(56.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = accentSoft,
                        border = BorderStroke(
                            width = 1.2.dp,
                            color = if (isComplete) extended.mastery else extended.borderSubtle
                        ),
                        modifier = Modifier.size(54.dp)
                    ) {
                        FastDrawableImage(
                            drawableRes = ChapterArtworkCatalog.medallionForLevel(info.levelNumber),
                            contentDescription = "Level ${info.levelNumber} watercolor heritage emblem",
                            targetWidthPx = ImageDecodeBuckets.THUMB_WIDTH_PX,
                            placeholderColor = accentSoft,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = if (isComplete) extended.mastery else oxfordBlueCoverForBook(info.levelNumber, 1),
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.surface),
                        modifier = Modifier.align(Alignment.BottomEnd)
                    ) {
                        Text(
                            text = info.levelNumber.toString().padStart(2, '0'),
                            style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "${info.cefrBand} · ${info.headwords} HEADWORDS",
                        style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                    Text(
                        text = info.stageName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = info.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                }

                if (isComplete) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = stringResource(R.string.cd_level_completed),
                        tint = extended.mastery,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$completedBooks / 10 stories completed",
                        style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val levelTotalVocab = remember(info.levelNumber) {
                        BookLibraryCatalog.vocabCountForLevel(info.levelNumber)
                    }
                    Text(
                        text = "${completedBooks * 12} / $levelTotalVocab words",
                        style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                }

                val levelProgress by animateFloatAsState(
                    targetValue = (completedBooks / 10f).coerceIn(0f, 1f),
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    ),
                    label = "level_card_progress_${info.levelNumber}"
                )
                LinearProgressIndicator(
                    progress = { levelProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(CircleShape),
                    color = if (isComplete) extended.mastery else accent,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
            }
        }
    }
}
