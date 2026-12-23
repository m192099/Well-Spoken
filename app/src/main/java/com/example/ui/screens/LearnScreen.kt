package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.data.ChapterArtworkCatalog
import com.example.model.GradedBook
import com.example.ui.DashboardData
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.components.preloadDrawable
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.LoraBookFontFamily
import com.example.ui.theme.oxfordBlueCoverForBook

@Composable
fun LearnScreen(
    data: DashboardData,
    selectedBookLevel: Int,
    lastOpenedBookId: String?,
    bookReadingSlides: Map<String, Int>,
    onSelectLevel: (Int) -> Unit,
    onOpenBook: (GradedBook) -> Unit,
    onOpenLevelsTab: () -> Unit,
    onOpenDashboardTab: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val nextBook = remember(data.completedBookIds, lastOpenedBookId, bookReadingSlides) {
        val lastOpened = lastOpenedBookId?.let { BookLibraryCatalog.getBook(it) }
        val lastSavedSlide = lastOpened?.let { bookReadingSlides[it.id] ?: 0 } ?: 0
        if (lastOpened != null && lastOpened.id !in data.completedBookIds && lastSavedSlide > 0) {
            lastOpened
        } else {
            BookLibraryCatalog.nextUnreadBook(data.completedBookIds)
        }
    }
    val nextBookSavedSlide = remember(nextBook.id, nextBook.chapters.size, bookReadingSlides, data.completedBookIds) {
        if (nextBook.id in data.completedBookIds) {
            0
        } else {
            (bookReadingSlides[nextBook.id] ?: 0).coerceIn(0, nextBook.chapters.size)
        }
    }
    val levelBooks = remember(selectedBookLevel) {
        BookLibraryCatalog.booksForLevel(selectedBookLevel)
    }
    val completedByLevel = remember(data.completedBookIds) {
        BookLibraryCatalog.levels.associate { info ->
            info.levelNumber to BookLibraryCatalog.completedBooksInLevel(info.levelNumber, data.completedBookIds)
        }
    }
    val levelCompletedCount = completedByLevel[selectedBookLevel] ?: 0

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
                .widthIn(max = 700.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 1. Airy Mobbin Editorial Masthead
            item(key = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(13.dp),
                            color = MaterialTheme.colorScheme.primary,
                            shadowElevation = 3.dp,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(extended.ctaGradientStart, extended.ctaGradientEnd)
                                        )
                                    )
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_wellspoken_crest),
                                    contentDescription = null,
                                    tint = extended.oxfordCoverGoldWave,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.headlineSmall,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.5).sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Surface(
                        onClick = onOpenDashboardTab,
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.9.dp, extended.borderSubtle),
                        shadowElevation = 2.dp,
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
                                painter = painterResource(R.drawable.ic_streak_flame),
                                contentDescription = stringResource(R.string.cd_streak_icon),
                                tint = extended.gold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "${data.effectiveStreak}d",
                                style = MaterialTheme.typography.titleSmall.copy(fontFeatureSettings = "tnum"),
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 2. Full-Bleed Mobbin Flagship "Read Story Now" Feature Card
            item(key = "continue_hero") {
                SimpleContinueHeroCard(
                    nextBook = nextBook,
                    savedSlide = nextBookSavedSlide,
                    onOpenBook = { onOpenBook(nextBook) }
                )
            }

            // 3. Simple, Minimal Level Selector Bar (zero clutter, zero extra map links)
            item(key = "level_selector") {
                SimpleLevelSelectorBar(
                    selectedBookLevel = selectedBookLevel,
                    levelCompletedCount = levelCompletedCount,
                    completedByLevel = completedByLevel,
                    levelStripState = levelStripState,
                    onSelectLevel = onSelectLevel
                )
            }

            // 4. Airy, Hairline-Bordered Graded Story Cards
            items(levelBooks, key = { it.id }) { book ->
                val isCompleted = book.id in data.completedBookIds
                val savedSlide = if (isCompleted) {
                    0
                } else {
                    (bookReadingSlides[book.id] ?: 0).coerceIn(0, book.chapters.size)
                }
                SimpleStoryCard(
                    book = book,
                    isCompleted = isCompleted,
                    savedSlide = savedSlide,
                    onClick = { onOpenBook(book) }
                )
            }

            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

@Composable
private fun SimpleLevelSelectorBar(
    selectedBookLevel: Int,
    levelCompletedCount: Int,
    completedByLevel: Map<Int, Int>,
    levelStripState: androidx.compose.foundation.lazy.LazyListState,
    onSelectLevel: (Int) -> Unit
) {
    val extended = LocalWellspokenColors.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Level $selectedBookLevel",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = (-0.3).sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "$levelCompletedCount/10 read",
                style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        LazyRow(
            state = levelStripState,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(BookLibraryCatalog.levels, key = { it.levelNumber }) { info ->
                val isSelected = info.levelNumber == selectedBookLevel
                val isLevelComplete = (completedByLevel[info.levelNumber] ?: 0) == 10

                val tileBg by animateColorAsState(
                    targetValue = if (isSelected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                    animationSpec = tween(180),
                    label = "level_pill_bg_${info.levelNumber}"
                )
                val tileFg by animateColorAsState(
                    targetValue = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    animationSpec = tween(180),
                    label = "level_pill_fg_${info.levelNumber}"
                )

                Surface(
                    onClick = { onSelectLevel(info.levelNumber) },
                    shape = CircleShape,
                    color = tileBg,
                    shadowElevation = if (isSelected) 3.dp else 1.dp,
                    border = if (isSelected) {
                        null
                    } else {
                        BorderStroke(
                            width = 0.9.dp,
                            color = if (isLevelComplete) {
                                extended.mastery.copy(alpha = 0.55f)
                            } else {
                                extended.borderSubtle
                            }
                        )
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("level_pill_${info.levelNumber}")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier.padding(
                            horizontal = if (isSelected) 18.dp else 16.dp,
                            vertical = 12.dp
                        )
                    ) {
                        Text(
                            text = if (isSelected) {
                                "Level ${info.levelNumber}"
                            } else {
                                "${info.levelNumber}"
                            },
                            style = MaterialTheme.typography.labelLarge.copy(fontFeatureSettings = "tnum"),
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                            color = tileFg
                        )
                        if (isLevelComplete) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) extended.oxfordCoverGoldWave else extended.mastery)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SimpleContinueHeroCard(
    nextBook: GradedBook,
    savedSlide: Int,
    onOpenBook: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val context = LocalContext.current
    val isInProgress = savedSlide in 1..nextBook.chapters.size
    val heroArt = remember(nextBook.id, savedSlide) {
        if (isInProgress) {
            ChapterArtworkCatalog.artForChapter(nextBook, nextBook.chapters[savedSlide - 1])
        } else {
            ChapterArtworkCatalog.coverArtForBook(nextBook)
        }
    }

    // Pre-warm exact reader cache bucket off main thread so opening the story is 0ms instant
    LaunchedEffect(nextBook.id, savedSlide) {
        if (isInProgress) {
            preloadDrawable(
                context = context,
                drawableRes = heroArt.drawableRes,
                targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX
            )
        } else {
            preloadDrawable(
                context = context,
                drawableRes = heroArt.drawableRes,
                targetWidthPx = ImageDecodeBuckets.STORY_FULL_WIDTH_PX
            )
            nextBook.chapters.firstOrNull()?.let { ch1 ->
                val ch1Art = ChapterArtworkCatalog.artForChapter(nextBook, ch1)
                preloadDrawable(
                    context = context,
                    drawableRes = ch1Art.drawableRes,
                    targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX
                )
            }
        }
    }

    val ctaInteraction = remember { MutableInteractionSource() }
    val ctaPressed by ctaInteraction.collectIsPressedAsState()
    val ctaScale by animateFloatAsState(
        targetValue = if (ctaPressed) 0.98f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "hero_cta_scale"
    )
    val chapterProgress = if (isInProgress && nextBook.chapters.isNotEmpty()) {
        (savedSlide.toFloat() / nextBook.chapters.size.toFloat()).coerceIn(0.08f, 1f)
    } else {
        0f
    }
    val scrimNavy = extended.oxfordCoverNavy
    val ctaStart = extended.ctaGradientStart
    val ctaEnd = extended.ctaGradientEnd

    Surface(
        onClick = onOpenBook,
        interactionSource = ctaInteraction,
        shape = RoundedCornerShape(30.dp),
        color = scrimNavy,
        border = BorderStroke(
            width = 1.dp,
            color = Color.White.copy(alpha = if (extended.isDark) 0.14f else 0.20f)
        ),
        shadowElevation = 14.dp,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = ctaScale
                scaleY = ctaScale
            }
            .testTag("continue_reading_button")
    ) {
        // Unified Full-Bleed Poster Canvas (Mobbin flagship editorial feature card)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(386.dp)
        ) {
            FastDrawableImage(
                drawableRes = heroArt.drawableRes,
                contentDescription = heroArt.contentDescription,
                targetWidthPx = ImageDecodeBuckets.BANNER_WIDTH_PX,
                placeholderColor = scrimNavy,
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawWithCache {
                        val scrimBrush = Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.00f to scrimNavy.copy(alpha = 0.24f),
                                0.20f to Color.Transparent,
                                0.42f to scrimNavy.copy(alpha = 0.36f),
                                0.68f to scrimNavy.copy(alpha = 0.88f),
                                1.00f to scrimNavy.copy(alpha = 0.98f)
                            )
                        )
                        onDrawBehind { drawRect(brush = scrimBrush) }
                    }
            )

            // Frosted Minimal Status Bar Top
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.38f),
                    border = BorderStroke(0.85.dp, Color.White.copy(alpha = 0.24f))
                ) {
                    Text(
                        text = if (isInProgress) {
                            "Continue · Ch $savedSlide"
                        } else {
                            "Level ${nextBook.levelNumber}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.4.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.36f),
                    border = BorderStroke(0.85.dp, Color.White.copy(alpha = 0.20f))
                ) {
                    Text(
                        text = "${nextBook.readingMinutes} min",
                        style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.92f),
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                    )
                }
            }

            // Clean Title + Teaser + Embedded Luminous Sapphire Pill CTA
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = nextBook.title,
                        fontFamily = LoraBookFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp,
                        lineHeight = 35.sp,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = nextBook.teaser,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 14.5.sp,
                        lineHeight = 20.5.sp,
                        color = Color.White.copy(alpha = 0.86f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (isInProgress) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.5.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.22f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(chapterProgress)
                                .height(3.5.dp)
                                .clip(CircleShape)
                                .background(extended.oxfordCoverGoldWave)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                // Floating Luminous Imperial Sapphire Primary CTA Pill (Effortless Thumb Reach)
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.26f)),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 58.dp)
                            .drawWithCache {
                                val ctaBrush = Brush.horizontalGradient(
                                    colorStops = arrayOf(
                                        0.00f to ctaStart,
                                        0.55f to ctaEnd,
                                        1.00f to ctaStart
                                    )
                                )
                                onDrawBehind { drawRect(brush = ctaBrush) }
                            }
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_read_book),
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(21.dp)
                            )
                            Text(
                                text = if (isInProgress) {
                                    "Continue Chapter $savedSlide"
                                } else {
                                    stringResource(R.string.library_read_now)
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 16.5.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.1.sp,
                                color = Color.White
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.18f),
                            modifier = Modifier.size(34.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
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
private fun SimpleStoryCard(
    book: GradedBook,
    isCompleted: Boolean,
    savedSlide: Int,
    onClick: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    val isInProgress = !isCompleted && savedSlide in 1..book.chapters.size
    val coverArt = remember(book.id) {
        ChapterArtworkCatalog.coverArtForBook(book)
    }
    val coverBlueTone = remember(book.levelNumber, book.bookNumber) {
        oxfordBlueCoverForBook(book.levelNumber, book.bookNumber)
    }

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val cardScale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "book_card_scale"
    )
    val chapterProgress = if (isInProgress && book.chapters.isNotEmpty()) {
        (savedSlide.toFloat() / book.chapters.size.toFloat()).coerceIn(0.12f, 1f)
    } else {
        0f
    }

    Surface(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isCompleted) 1.1.dp else 0.9.dp,
            color = when {
                isCompleted -> extended.mastery.copy(alpha = 0.55f)
                isInProgress -> MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                else -> extended.borderSubtle
            }
        ),
        shadowElevation = if (extended.isDark) 0.dp else 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = cardScale
                scaleY = cardScale
            }
            .testTag("book_card_${book.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Crisp Book-Ratio Watercolor Cover Thumbnail
            Box(
                modifier = Modifier
                    .width(66.dp)
                    .height(82.dp)
                    .clip(RoundedCornerShape(14.dp))
            ) {
                FastDrawableImage(
                    drawableRes = coverArt.drawableRes,
                    contentDescription = coverArt.contentDescription,
                    targetWidthPx = ImageDecodeBuckets.THUMB_WIDTH_PX,
                    placeholderColor = coverBlueTone,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                )
                if (isInProgress) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .height(3.dp)
                            .background(Color.Black.copy(alpha = 0.35f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(chapterProgress)
                                .height(3.dp)
                                .background(extended.oxfordCoverGoldWave)
                        )
                    }
                }
            }

            // Clean, Simple Story Typography
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (isInProgress) {
                    Text(
                        text = "Chapter $savedSlide of ${book.chapters.size}",
                        style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = extended.gold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 16.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.2).sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = stringResource(R.string.cd_book_completed),
                            tint = extended.mastery,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }

                Text(
                    text = book.teaser,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 13.5.sp,
                    lineHeight = 18.5.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "${book.readingMinutes}m",
                    style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
