package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.DashboardData
import com.example.ui.StudyCardItem
import com.example.ui.StudyPhase
import com.example.ui.StudySessionState
import com.example.ui.components.AudioPillButton
import com.example.ui.components.CelebrationConfettiOverlay
import com.example.ui.components.EditorialPillTag
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.theme.LocalWellspokenColors
import com.example.ui.theme.VividBlueBackdrop

@Composable
fun StudySessionScreen(
    session: StudySessionState,
    dashboardData: DashboardData,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onClose: () -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onFlipCard: () -> Unit,
    onMarkCard: (Boolean) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit
) {
    BackHandler(onBack = onClose)

    val totalSteps = session.cards.size.coerceAtLeast(1)
    val completedSteps = when (session.phase) {
        StudyPhase.FLASHCARDS -> session.cardIndex
        StudyPhase.COMPLETE -> totalSteps
    }
    val animatedProgress by animateFloatAsState(
        targetValue = completedSteps.toFloat() / totalSteps.toFloat(),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "session_progress"
    )

    val extended = LocalWellspokenColors.current
    VividBlueBackdrop(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            if (session.phase == StudyPhase.COMPLETE) {
                CelebrationConfettiOverlay(modifier = Modifier.fillMaxSize())
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 620.dp)
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        onClick = onClose,
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.9.dp, extended.borderSubtle),
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("close_study_session")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.cd_close_session),
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = session.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { animatedProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                            strokeCap = StrokeCap.Round
                        )
                    }

                    val phaseLabel = if (session.phase == StudyPhase.FLASHCARDS) {
                        stringResource(R.string.study_phase_cards)
                    } else {
                        "Done"
                    }
                    EditorialPillTag(
                        text = phaseLabel,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                AnimatedContent(
                    targetState = session.phase,
                    transitionSpec = {
                        (fadeIn() + scaleIn(initialScale = 0.96f)) togetherWith fadeOut()
                    },
                    modifier = Modifier.weight(1f),
                    label = "study_phase"
                ) { phase ->
                    when (phase) {
                        StudyPhase.FLASHCARDS -> {
                            val card = session.cards.getOrNull(session.cardIndex)
                            if (card != null) {
                                val bookmarked = if (card.isCustomWord) {
                                    dashboardData.customWords.firstOrNull { it.id == card.id }?.bookmarked ?: true
                                } else {
                                    dashboardData.wordProgress[card.id]?.bookmarked ?: false
                                }
                                FlashcardStep(
                                    card = card,
                                    cardIndex = session.cardIndex,
                                    totalCards = session.cards.size,
                                    flipped = session.cardFlipped,
                                    bookmarked = bookmarked,
                                    isSpeaking = isSpeaking,
                                    activeUtteranceKey = activeUtteranceKey,
                                    onFlip = onFlipCard,
                                    onSpeak = onSpeak,
                                    onToggleBookmark = {
                                        onToggleBookmark(card.id, bookmarked, card.isCustomWord)
                                    },
                                    onStillLearning = { onMarkCard(false) },
                                    onGotIt = { onMarkCard(true) }
                                )
                            }
                        }

                        StudyPhase.COMPLETE -> {
                            SessionCompleteStep(
                                wordsReviewed = session.wordsReviewedInSession,
                                onDone = onClose
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlashcardStep(
    card: StudyCardItem,
    cardIndex: Int,
    totalCards: Int,
    flipped: Boolean,
    bookmarked: Boolean,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onFlip: () -> Unit,
    onSpeak: (String, Boolean, String) -> Unit,
    onToggleBookmark: () -> Unit,
    onStillLearning: () -> Unit,
    onGotIt: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current.density
    val extended = LocalWellspokenColors.current

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        AnimatedContent(
            targetState = card,
            transitionSpec = {
                (slideInHorizontally { it / 3 } + fadeIn()) togetherWith
                    (slideOutHorizontally { -it / 3 } + fadeOut())
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            label = "flashcard_slide"
        ) { targetCard ->
            val cardFlippedForTarget = if (targetCard.id == card.id) flipped else false
            val rotationY by animateFloatAsState(
                targetValue = if (cardFlippedForTarget) 180f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow
                ),
                label = "card_flip_rotation_${targetCard.id}"
            )
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(0.9.dp, extended.borderSubtle),
                shadowElevation = if (extended.isDark) 0.dp else 4.dp,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        this.rotationY = rotationY
                        cameraDistance = 12f * density
                    }
                    .clip(RoundedCornerShape(28.dp))
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onFlip()
                    }
                    .testTag("flashcard_surface")
            ) {
                val subtleAura = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = if (extended.isDark) 0.22f else 0.35f),
                        MaterialTheme.colorScheme.surface,
                        extended.goldContainer.copy(alpha = if (extended.isDark) 0.14f else 0.28f)
                    )
                )
                if (rotationY <= 90f) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(subtleAura)
                            .padding(24.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            EditorialPillTag(
                                text = targetCard.partOfSpeech.uppercase(),
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "${cardIndex + 1} / $totalCards",
                                style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = targetCard.term,
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                            ) {
                                Text(
                                    text = targetCard.phonetic,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TouchApp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(R.string.study_tap_to_flip),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { this.rotationY = 180f }
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = targetCard.term,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = stringResource(R.string.study_tap_to_front),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = targetCard.meaning,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = stringResource(R.string.study_example_label).uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    IconButton(
                                        onClick = { onSpeak(targetCard.exampleSentence, false, "ex_${targetCard.id}") },
                                        modifier = Modifier.testTag("play_example_audio")
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = stringResource(R.string.cd_play_audio),
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Text(
                                    text = "\"${targetCard.exampleSentence}\"",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = extended.goldContainer.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "STORY SOURCE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = targetCard.tip,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AudioPillButton(
                label = stringResource(R.string.study_listen),
                slow = false,
                isPlaying = isSpeaking && activeUtteranceKey == "term_${card.id}",
                onClick = { onSpeak(card.term, false, "term_${card.id}") },
                modifier = Modifier.weight(1f),
                testTagName = "study_listen_button"
            )
            AudioPillButton(
                label = stringResource(R.string.study_listen_slow),
                slow = true,
                isPlaying = isSpeaking && activeUtteranceKey == "slow_${card.id}",
                onClick = { onSpeak(card.term, true, "slow_${card.id}") },
                modifier = Modifier.weight(1f),
                testTagName = "study_listen_slow_button"
            )
            Surface(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onToggleBookmark()
                },
                shape = CircleShape,
                color = if (bookmarked) extended.goldContainer else MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (bookmarked) extended.gold else extended.borderSubtle),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("study_bookmark_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = stringResource(R.string.cd_bookmark_word),
                        tint = if (bookmarked) extended.gold else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onStillLearning()
                },
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                border = BorderStroke(1.dp, extended.borderSubtle),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 54.dp)
                    .testTag("still_learning_button")
            ) {
                Text(
                    text = stringResource(R.string.study_still_learning),
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Button(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onGotIt()
                },
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = extended.mastery,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 54.dp)
                    .testTag("got_it_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.study_got_it),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun SessionCompleteStep(
    wordsReviewed: Int,
    onDone: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, extended.borderSubtle),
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
                    placeholderColor = MaterialTheme.colorScheme.primaryContainer,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(164.dp)
                        .clip(RoundedCornerShape(28.dp))
                )
                Text(
                    text = stringResource(R.string.study_complete_title),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$wordsReviewed story vocabulary cards reviewed in your Wordbook!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onDone,
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
                .testTag("finish_session_button")
        ) {
            Text(
                text = stringResource(R.string.study_back_to_wordbook),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}
