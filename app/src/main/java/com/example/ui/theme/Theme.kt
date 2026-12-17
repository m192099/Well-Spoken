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
import androidx.compose.ui.draw.drawBehind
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
        modifier = modifier.drawBehind {
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        extended.bgGradientTop,
                        extended.bgGradientMid,
                        extended.bgGradientBottom
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(size.width * 0.45f, size.height)
                )
            )
            // Luminous top-right cyan-blue atmosphere glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        extended.bgGlowTop.copy(alpha = if (extended.isDark) 0.34f else 0.48f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.88f, size.height * 0.12f),
                    radius = size.maxDimension * 0.55f
                ),
                radius = size.maxDimension * 0.55f,
                center = Offset(size.width * 0.88f, size.height * 0.12f)
            )
            // Deep royal bottom-left anchor glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        extended.bgGlowBottom.copy(alpha = if (extended.isDark) 0.42f else 0.32f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.12f, size.height * 0.88f),
                    radius = size.maxDimension * 0.52f
                ),
                radius = size.maxDimension * 0.52f,
                center = Offset(size.width * 0.12f, size.height * 0.88f)
            )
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
