package com.example.ui.components

import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.spring
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import com.example.data.LearningRepository
import com.example.ui.theme.LocalWellspokenColors
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun DailyGoalRing(
    current: Int,
    goal: Int,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp
) {
    val safeGoal = goal.coerceAtLeast(1)
    val rawProgress = (current.toFloat() / safeGoal.toFloat()).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "goal_ring_progress"
    )

    val extended = LocalWellspokenColors.current
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = extended.gold
    val masteryColor = extended.mastery

    val infiniteTransition = rememberInfiniteTransition(label = "ring_breathe")
    val goalPulse by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (rawProgress >= 1f) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "goal_pulse"
    )

    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer {
                scaleX = goalPulse
                scaleY = goalPulse
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 8.5.dp.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(this.size.width - strokePx, this.size.height - strokePx)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            if (animatedProgress > 0.005f) {
                val gradientBrush = Brush.sweepGradient(
                    colors = if (rawProgress >= 1f) {
                        listOf(masteryColor, secondaryColor, masteryColor)
                    } else {
                        listOf(primaryColor, secondaryColor, primaryColor)
                    }
                )
                drawArc(
                    brush = gradientBrush,
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$current",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFeatureSettings = "tnum"
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "/$safeGoal",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFeatureSettings = "tnum"
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun WeeklyRhythmChart(
    studyHistory: Map<String, Long>,
    dailyGoal: Int,
    modifier: Modifier = Modifier
) {
    val today = remember { LearningRepository.currentEpochDay() }
    val days = remember(today, studyHistory) {
        (6 downTo 0).map { offset ->
            val epochDay = today - offset
            val isoKey = LearningRepository.formatIsoDate(epochDay)
            val label = LearningRepository.shortDayLabel(epochDay)
            val count = (studyHistory[isoKey] ?: 0L).toInt()
            Triple(label, count, offset == 0)
        }
    }

    var selectedIndex by remember { mutableIntStateOf(6) }
    val maxCount = maxOf(dailyGoal, days.maxOfOrNull { it.second } ?: 1, 5)
    val extended = LocalWellspokenColors.current
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val masteryColor = extended.mastery
    val goldColor = extended.gold

    Column(modifier = modifier.fillMaxWidth()) {
        val selected = days[selectedIndex]
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (selected.third) "Today (${selected.first})" else selected.first,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${selected.second} words practiced",
                style = MaterialTheme.typography.titleSmall.copy(fontFeatureSettings = "tnum"),
                color = if (selected.second >= dailyGoal) masteryColor else primaryColor
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(132.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            days.forEachIndexed { index, (label, count, isToday) ->
                val isSelected = index == selectedIndex
                val targetFraction = (count.toFloat() / maxCount.toFloat()).coerceIn(0.08f, 1f)
                val animatedFraction by animateFloatAsState(
                    targetValue = targetFraction,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    ),
                    label = "bar_$index"
                )
                val barTopColor by animateColorAsState(
                    targetValue = when {
                        count >= dailyGoal -> masteryColor
                        isSelected || isToday -> goldColor
                        count > 0 -> primaryColor
                        else -> surfaceVariant
                    },
                    label = "bar_color_$index"
                )
                val barBottomColor by animateColorAsState(
                    targetValue = when {
                        count >= dailyGoal -> primaryColor
                        isSelected || isToday -> extended.coral
                        count > 0 -> primaryColor.copy(alpha = 0.65f)
                        else -> surfaceVariant
                    },
                    label = "bar_bottom_$index"
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { selectedIndex = index }
                        .padding(vertical = 4.dp)
                        .testTag("rhythm_day_$index"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(92.dp)
                    ) {
                        val barHeight = size.height * animatedFraction
                        val topY = size.height - barHeight
                        drawRoundRect(
                            color = surfaceVariant.copy(alpha = 0.45f),
                            topLeft = Offset(0f, 0f),
                            size = size,
                            cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                        )
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                colors = listOf(barTopColor, barBottomColor),
                                startY = topY,
                                endY = size.height
                            ),
                            topLeft = Offset(0f, topY),
                            size = Size(size.width, barHeight),
                            cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected || isToday) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LiveSoundWaveBars(
    color: Color,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "sound_wave")
    val bar1 by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(300, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b1"
    )
    val bar2 by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(240, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b2"
    )
    val bar3 by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(340, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b3"
    )

    Row(
        modifier = modifier.height(16.dp),
        horizontalArrangement = Arrangement.spacedBy(2.5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        listOf(bar1, bar2, bar3).forEach { fraction ->
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height((16 * fraction).dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun AudioPillButton(
    label: String,
    slow: Boolean,
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "audio_press_scale"
    )

    val containerColor by animateColorAsState(
        targetValue = when {
            isPlaying -> MaterialTheme.colorScheme.primary
            slow -> MaterialTheme.colorScheme.surfaceVariant
            else -> MaterialTheme.colorScheme.primaryContainer
        },
        label = "audio_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = when {
            isPlaying -> MaterialTheme.colorScheme.onPrimary
            slow -> MaterialTheme.colorScheme.onSurface
            else -> MaterialTheme.colorScheme.onPrimaryContainer
        },
        label = "audio_fg"
    )

    Surface(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = CircleShape,
        color = containerColor,
        border = if (!isPlaying && slow) {
            BorderStroke(1.dp, LocalWellspokenColors.current.borderSubtle)
        } else null,
        modifier = modifier
            .heightIn(min = 48.dp)
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .testTag(testTagName)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isPlaying) {
                LiveSoundWaveBars(color = contentColor)
            } else {
                Icon(
                    imageVector = if (slow) Icons.Rounded.SlowMotionVideo else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = contentColor
            )
        }
    }
}

@Composable
fun CelebrationConfettiOverlay(modifier: Modifier = Modifier) {
    val extended = LocalWellspokenColors.current
    val palette = listOf(
        extended.gold,
        extended.coral,
        extended.mastery,
        MaterialTheme.colorScheme.primary,
        extended.plum
    )
    val transition = rememberInfiniteTransition(label = "confetti")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_phase"
    )

    val particles = remember {
        List(24) { idx ->
            val seedX = ((idx * 37 + 11) % 100) / 100f
            val seedY = ((idx * 53 + 7) % 100) / 100f
            val speed = 0.7f + ((idx * 19) % 5) * 0.14f
            val swayAmp = 8f + (idx % 4) * 5f
            val isCircle = idx % 3 == 0
            ConfettiPiece(seedX, seedY, speed, swayAmp, idx % 5, isCircle)
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { piece ->
            val progress = (piece.startY + phase * piece.speed) % 1f
            val y = progress * size.height
            val x = piece.startX * size.width + sin(progress * 2f * PI.toFloat() * 2f) * piece.swayAmp
            val alpha = when {
                progress < 0.12f -> progress / 0.12f
                progress > 0.82f -> (1f - progress) / 0.18f
                else -> 0.85f
            }.coerceIn(0f, 0.85f)
            val color = palette[piece.colorIdx % palette.size].copy(alpha = alpha)

            if (piece.isCircle) {
                drawCircle(color = color, radius = 4.5.dp.toPx(), center = Offset(x, y))
            } else {
                rotate(degrees = progress * 360f, pivot = Offset(x, y)) {
                    drawRoundRect(
                        color = color,
                        topLeft = Offset(x - 5.dp.toPx(), y - 2.5.dp.toPx()),
                        size = Size(10.dp.toPx(), 5.dp.toPx()),
                        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
                    )
                }
            }
        }
    }
}

private data class ConfettiPiece(
    val startX: Float,
    val startY: Float,
    val speed: Float,
    val swayAmp: Float,
    val colorIdx: Int,
    val isCircle: Boolean
)

@Composable
fun EditorialPillTag(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = containerColor,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
