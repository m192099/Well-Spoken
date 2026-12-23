package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.TextSizeMode
import com.example.model.ThemeMode

private val WellspokenLightColorScheme = lightColorScheme(
    primary = RoyalBluePrimary,
    onPrimary = RoyalBlueOnPrimary,
    primaryContainer = RoyalBluePrimaryContainer,
    onPrimaryContainer = RoyalBlueOnPrimaryContainer,
    secondary = SunburstGoldSecondary,
    onSecondary = SunburstGoldOnSecondary,
    secondaryContainer = SunburstGoldContainer,
    onSecondaryContainer = SunburstGoldOnContainer,
    tertiary = EmeraldTertiary,
    onTertiary = EmeraldOnTertiary,
    tertiaryContainer = EmeraldContainer,
    onTertiaryContainer = EmeraldOnContainer,
    background = VividBlueFallbackBg,
    onBackground = OnBackdropWhite,
    surface = CrispCardSurface,
    onSurface = DeepNavyInk,
    surfaceVariant = SkyIceSurfaceVariant,
    onSurfaceVariant = SlateBlueMuted,
    outline = SkyMistBorder,
    outlineVariant = SkyMistBorder,
    error = CrimsonError,
    onError = CrimsonOnError,
    errorContainer = CrimsonErrorContainer,
    onErrorContainer = CrimsonOnErrorContainer
)

private val WellspokenDarkColorScheme = darkColorScheme(
    primary = ElectricCyanPrimary,
    onPrimary = ElectricCyanOnPrimary,
    primaryContainer = ElectricCyanPrimaryContainer,
    onPrimaryContainer = ElectricCyanOnPrimaryContainer,
    secondary = AmberGlowSecondary,
    onSecondary = AmberGlowOnSecondary,
    secondaryContainer = AmberGlowContainer,
    onSecondaryContainer = AmberGlowOnContainer,
    tertiary = BrightMintTertiary,
    onTertiary = BrightMintOnTertiary,
    tertiaryContainer = BrightMintContainer,
    onTertiaryContainer = BrightMintOnContainer,
    background = SapphireFallbackBg,
    onBackground = FrostWhiteInk,
    surface = CobaltCardSurface,
    onSurface = FrostWhiteInk,
    surfaceVariant = CobaltSurfaceVariant,
    onSurfaceVariant = IceSlateMuted,
    outline = CobaltBorder,
    outlineVariant = CobaltBorder,
    error = RoseErrorDark,
    onError = RoseOnErrorDark,
    errorContainer = RoseErrorContainerDark,
    onErrorContainer = RoseOnErrorContainerDark
)

private val OxfordBlueSpectrumCovers = listOf(
    OxfordCoverNavy,
    OxfordBlueCobalt,
    OxfordBlueCerulean,
    OxfordBlueMarine,
    OxfordBlueIndigo
)

/**
 * Picks a rich blue-family Oxford Bookworms cover tone for each story so the library shelf
 * feels lively and distinct while staying unmistakably centered around vivid blue.
 */
fun oxfordBlueCoverForBook(levelNumber: Int, bookNumber: Int): Color {
    val index = ((levelNumber - 1) * 2 + (bookNumber - 1)).coerceAtLeast(0) % OxfordBlueSpectrumCovers.size
    return OxfordBlueSpectrumCovers[index]
}

@Immutable
data class WellspokenExtendedColors(
    val borderSubtle: Color,
    val mastery: Color,
    val masteryContainer: Color,
    val gold: Color,
    val goldContainer: Color,
    val coral: Color,
    val coralContainer: Color,
    val plum: Color,
    val plumContainer: Color,
    val indigo: Color,
    val indigoContainer: Color,
    val ctaGradientStart: Color,
    val ctaGradientEnd: Color,
    val bgGradientTop: Color,
    val bgGradientMid: Color,
    val bgGradientBottom: Color,
    val bgGlowTop: Color,
    val bgGlowBottom: Color,
    val onBackdropMuted: Color,
    val oxfordCoverNavy: Color,
    val oxfordCoverIvory: Color,
    val oxfordCoverGoldWave: Color,
    val pdfDeskBackdrop: Color,
    val bookPaper: Color,
    val bookPaperInk: Color,
    val bookPaperMuted: Color,
    val bookPageRule: Color,
    val bookPageNumFill: Color,
    val bookImageMatBorder: Color,
    val highlightGreen: Color,
    val highlightSky: Color,
    val highlightYellow: Color,
    val highlightRose: Color,
    val isDark: Boolean
)

val LocalWellspokenColors = staticCompositionLocalOf {
    WellspokenExtendedColors(
        borderSubtle = SkyMistBorder,
        mastery = EmeraldTertiary,
        masteryContainer = EmeraldContainer,
        gold = SunburstGoldSecondary,
        goldContainer = SunburstGoldContainer,
        coral = DeckCoral,
        coralContainer = DeckCoralSoft,
        plum = DeckPlum,
        plumContainer = DeckPlumSoft,
        indigo = DeckIndigo,
        indigoContainer = DeckIndigoSoft,
        ctaGradientStart = CtaBlueGradientStartLight,
        ctaGradientEnd = CtaBlueGradientEndLight,
        bgGradientTop = VividBlueBgTop,
        bgGradientMid = VividBlueBgMid,
        bgGradientBottom = VividBlueBgBottom,
        bgGlowTop = VividBlueGlowTop,
        bgGlowBottom = VividBlueGlowBottom,
        onBackdropMuted = OnBackdropIce,
        oxfordCoverNavy = OxfordCoverNavy,
        oxfordCoverIvory = OxfordCoverIvory,
        oxfordCoverGoldWave = OxfordCoverGoldWave,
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
}

val WellspokenShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun VividBlueBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val extended = LocalWellspokenColors.current
    Box(
        modifier = modifier.drawWithCache {
            val isDark = extended.isDark
            if (isDark) {
                val bgBrush = Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.00f to extended.bgGradientTop,
                        0.45f to extended.bgGradientMid,
                        1.00f to extended.bgGradientBottom
                    )
                )
                val glowCenter = Offset(size.width * 0.84f, size.height * 0.06f)
                val glowRadius = size.maxDimension * 0.42f
                val glowBrush = Brush.radialGradient(
                    colors = listOf(
                        extended.bgGlowTop.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = glowCenter,
                    radius = glowRadius
                )
                onDrawBehind {
                    drawRect(brush = bgBrush)
                    drawCircle(brush = glowBrush, radius = glowRadius, center = glowCenter)
                }
            } else {
                val baseBrush = Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.00f to extended.bgGradientTop,
                        0.28f to extended.bgGradientMid,
                        1.00f to extended.bgGradientBottom
                    )
                )
                // Whisper-soft ambient sapphire mist at the top-right corner (clean Mobbin depth)
                val topHaloCenter = Offset(size.width * 0.88f, size.height * 0.03f)
                val topHaloRadius = size.width * 0.72f
                val topHaloBrush = Brush.radialGradient(
                    colors = listOf(
                        extended.bgGlowTop.copy(alpha = 0.075f),
                        Color.Transparent
                    ),
                    center = topHaloCenter,
                    radius = topHaloRadius
                )
                val warmMistCenter = Offset(size.width * 0.12f, size.height * 0.06f)
                val warmMistRadius = size.width * 0.56f
                val warmMistBrush = Brush.radialGradient(
                    colors = listOf(
                        extended.oxfordCoverGoldWave.copy(alpha = 0.055f),
                        Color.Transparent
                    ),
                    center = warmMistCenter,
                    radius = warmMistRadius
                )
                onDrawBehind {
                    drawRect(brush = baseBrush)
                    drawCircle(brush = topHaloBrush, radius = topHaloRadius, center = topHaloCenter)
                    drawCircle(brush = warmMistBrush, radius = warmMistRadius, center = warmMistCenter)
                }
            }
        },
        content = content
    )
}

@Composable
fun WellspokenTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    textSizeMode: TextSizeMode = TextSizeMode.STANDARD,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val typography = when (textSizeMode) {
        TextSizeMode.STANDARD -> Typography
        TextSizeMode.LARGE -> scaledTypography(1.15f)
    }

    val colorScheme = if (useDarkTheme) WellspokenDarkColorScheme else WellspokenLightColorScheme
    val extendedColors = if (useDarkTheme) {
        WellspokenExtendedColors(
            borderSubtle = CobaltBorder,
            mastery = BrightMintTertiary,
            masteryContainer = BrightMintContainer,
            gold = AmberGlowSecondary,
            goldContainer = AmberGlowContainer,
            coral = DeckCoralDark,
            coralContainer = DeckCoralSoftDark,
            plum = DeckPlumDark,
            plumContainer = DeckPlumSoftDark,
            indigo = DeckIndigoDark,
            indigoContainer = DeckIndigoSoftDark,
            ctaGradientStart = CtaBlueGradientStartDark,
            ctaGradientEnd = CtaBlueGradientEndDark,
            bgGradientTop = SapphireBgTop,
            bgGradientMid = SapphireBgMid,
            bgGradientBottom = SapphireBgBottom,
            bgGlowTop = SapphireGlowTop,
            bgGlowBottom = SapphireGlowBottom,
            onBackdropMuted = OnDarkBackdropIce,
            oxfordCoverNavy = OxfordCoverNavy,
            oxfordCoverIvory = OxfordCoverIvory,
            oxfordCoverGoldWave = OxfordCoverGoldWave,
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
    } else {
        WellspokenExtendedColors(
            borderSubtle = SkyMistBorder,
            mastery = EmeraldTertiary,
            masteryContainer = EmeraldContainer,
            gold = SunburstGoldSecondary,
            goldContainer = SunburstGoldContainer,
            coral = DeckCoral,
            coralContainer = DeckCoralSoft,
            plum = DeckPlum,
            plumContainer = DeckPlumSoft,
            indigo = DeckIndigo,
            indigoContainer = DeckIndigoSoft,
            ctaGradientStart = CtaBlueGradientStartLight,
            ctaGradientEnd = CtaBlueGradientEndLight,
            bgGradientTop = VividBlueBgTop,
            bgGradientMid = VividBlueBgMid,
            bgGradientBottom = VividBlueBgBottom,
            bgGlowTop = VividBlueGlowTop,
            bgGlowBottom = VividBlueGlowBottom,
            onBackdropMuted = OnBackdropIce,
            oxfordCoverNavy = OxfordCoverNavy,
            oxfordCoverIvory = OxfordCoverIvory,
            oxfordCoverGoldWave = OxfordCoverGoldWave,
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
    }

    CompositionLocalProvider(LocalWellspokenColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = WellspokenShapes,
            content = content
        )
    }
}
