package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.data.AppLanguage

private val KhalifaLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = CreamSurface,
    primaryContainer = EmeraldSoft,
    onPrimaryContainer = EmeraldDeep,
    secondary = TurquoiseAccent,
    onSecondary = CreamSurface,
    secondaryContainer = TurquoiseSoft,
    onSecondaryContainer = EmeraldDeep,
    tertiary = GoldWarm,
    onTertiary = InkDark,
    tertiaryContainer = GoldSoft,
    onTertiaryContainer = InkDark,
    background = CreamCanvas,
    onBackground = InkDark,
    surface = CreamSurface,
    onSurface = InkDark,
    surfaceVariant = CreamCardAlt,
    onSurfaceVariant = InkMuted,
    outline = CreamBorder,
    outlineVariant = CreamCardAlt,
    error = CoralJoy,
    onError = CreamSurface,
    errorContainer = CoralSoft,
    onErrorContainer = InkDark
)

@Composable
fun KhalifaWorldTheme(
    language: AppLanguage,
    content: @Composable () -> Unit
) {
    val direction = if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        MaterialTheme(
            colorScheme = KhalifaLightColorScheme,
            typography = buildKhalifaTypography(language == AppLanguage.AR),
            shapes = KhalifaShapes,
            content = content
        )
    }
}
