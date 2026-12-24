@file:OptIn(ExperimentalTextApi::class)

package com.example.ui.theme

import android.os.Build
import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import com.example.R

/**
 * Genuine Google Fonts Noto Kufi Arabic variable font (NotoKufiArabic[wght].ttf,
 * 1,706 glyphs, wght axis 100..900, full Arabic + Arabic Extended + Latin + Digits,
 * GDEF/GPOS/GSUB shaping tables) for API 26+, with authentic static Regular/Medium/
 * SemiBold/Bold TTF fallbacks (849 glyphs each from notofonts/noto-fonts) for API 24–25.
 * Licensed under SIL Open Font License 1.1 (see assets/fonts/OFL.txt & OFL.txt).
 */
val NotoKufiArabicFamily: FontFamily = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    FontFamily(
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Thin,
            variationSettings = FontVariation.Settings(FontVariation.weight(100))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.ExtraLight,
            variationSettings = FontVariation.Settings(FontVariation.weight(200))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Light,
            variationSettings = FontVariation.Settings(FontVariation.weight(300))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Normal,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Medium,
            variationSettings = FontVariation.Settings(FontVariation.weight(500))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.SemiBold,
            variationSettings = FontVariation.Settings(FontVariation.weight(600))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Bold,
            variationSettings = FontVariation.Settings(FontVariation.weight(700))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.ExtraBold,
            variationSettings = FontVariation.Settings(FontVariation.weight(800))
        ),
        Font(
            resId = R.font.noto_kufi_arabic_variable,
            weight = FontWeight.Black,
            variationSettings = FontVariation.Settings(FontVariation.weight(900))
        )
    )
} else {
    FontFamily(
        Font(R.font.noto_kufi_arabic_regular, FontWeight.Thin),
        Font(R.font.noto_kufi_arabic_regular, FontWeight.ExtraLight),
        Font(R.font.noto_kufi_arabic_regular, FontWeight.Light),
        Font(R.font.noto_kufi_arabic_regular, FontWeight.Normal),
        Font(R.font.noto_kufi_arabic_medium, FontWeight.Medium),
        Font(R.font.noto_kufi_arabic_semibold, FontWeight.SemiBold),
        Font(R.font.noto_kufi_arabic_bold, FontWeight.Bold),
        Font(R.font.noto_kufi_arabic_bold, FontWeight.ExtraBold),
        Font(R.font.noto_kufi_arabic_bold, FontWeight.Black)
    )
}

val FredokaDisplayFamily = FontFamily(
    Font(R.font.fredoka, FontWeight.Normal),
    Font(R.font.fredoka, FontWeight.Medium),
    Font(R.font.fredoka, FontWeight.SemiBold),
    Font(R.font.fredoka, FontWeight.Bold)
)

private val ArabicPlatformStyle = PlatformTextStyle(includeFontPadding = true)
private val ArabicLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None
)

/**
 * Typography hierarchy:
 * - Main headings (displayLarge/Medium/Small, headlineLarge/Medium): Bold 700
 * - Section headings (headlineSmall, titleLarge/Medium/Small): SemiBold 600
 * - Buttons and labels (labelLarge/Medium/Small): Medium 500
 * - Body text (bodyLarge/Medium/Small): Regular 400
 *
 * When Arabic is active, NotoKufiArabicFamily is applied exclusively to every slot
 * with zero letter-spacing (preserving connected Arabic shaping) and generous line
 * heights so ascenders, descenders, and harakat never clip.
 */
fun buildKhalifaTypography(isArabic: Boolean): Typography {
    val displayFamily = if (isArabic) NotoKufiArabicFamily else FredokaDisplayFamily
    val bodyFamily = NotoKufiArabicFamily
    val lsTight = if (isArabic) 0.sp else (-0.25).sp
    val platformStyle = if (isArabic) ArabicPlatformStyle else null
    val lineHeightStyle = if (isArabic) ArabicLineHeightStyle else null

    return Typography(
        displayLarge = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            lineHeight = if (isArabic) 60.sp else 48.sp,
            letterSpacing = lsTight,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        displayMedium = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 34.sp,
            lineHeight = if (isArabic) 52.sp else 42.sp,
            letterSpacing = lsTight,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        displaySmall = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            lineHeight = if (isArabic) 46.sp else 38.sp,
            letterSpacing = lsTight,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        headlineLarge = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            lineHeight = if (isArabic) 40.sp else 34.sp,
            letterSpacing = lsTight,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        headlineMedium = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = if (isArabic) 38.sp else 32.sp,
            letterSpacing = lsTight,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        headlineSmall = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = if (isArabic) 32.sp else 28.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        titleLarge = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            lineHeight = if (isArabic) 30.sp else 26.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        titleMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = if (isArabic) 27.sp else 24.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        titleSmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = if (isArabic) 24.sp else 20.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        bodyLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            lineHeight = if (isArabic) 26.sp else 24.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        bodyMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 13.5.sp,
            lineHeight = if (isArabic) 24.sp else 21.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        bodySmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = if (isArabic) 21.sp else 18.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        labelLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = if (isArabic) 23.sp else 20.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        labelMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = if (isArabic) 20.sp else 16.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        ),
        labelSmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = if (isArabic) 19.sp else 15.sp,
            letterSpacing = 0.sp,
            platformStyle = platformStyle,
            lineHeightStyle = lineHeightStyle
        )
    )
}
