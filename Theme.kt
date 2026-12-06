package com.aihub.app.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PurpleNeon,
    onPrimary = TextOnAccent,
    primaryContainer = PurpleNeonDark,
    onPrimaryContainer = PurpleNeonLight,
    secondary = CyanAccent,
    onSecondary = TextOnAccent,
    tertiary = GoldAccent,
    onTertiary = TextOnAccent,
    background = DarkNavy,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMedium,
    onSurfaceVariant = TextSecondary,
    error = RedAccent,
    onError = TextOnAccent,
    outline = Color(0xFF475569),
    outlineVariant = Color(0xFF334155),
    scrim = Color.Black.copy(alpha = 0.6f),
    surfaceTint = PurpleNeon
)

@Composable
fun AIHubTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkNavy.toArgb()
            window.navigationBarColor = DarkNavy.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }
    MaterialTheme(colorScheme = DarkColorScheme, typography = Typography, content = content)
}
