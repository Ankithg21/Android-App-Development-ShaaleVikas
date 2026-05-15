package com.shaalevikas.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = Forest,
    onPrimary = SoftSurface,
    secondary = Sky,
    onSecondary = SoftSurface,
    tertiary = Sun,
    onTertiary = Ink,
    background = SoftBackground,
    onBackground = Ink,
    surface = SoftSurface,
    onSurface = Ink,
    surfaceVariant = ColorTokens.SurfaceVariant,
    onSurfaceVariant = ColorTokens.OnSurfaceVariant,
    error = ColorTokens.Error
)

private val DarkColors = darkColorScheme(
    primary = Leaf,
    onPrimary = NightBackground,
    secondary = ColorTokens.SkyLight,
    onSecondary = NightBackground,
    tertiary = Sun,
    onTertiary = Ink,
    background = NightBackground,
    onBackground = ColorTokens.NightText,
    surface = NightSurface,
    onSurface = ColorTokens.NightText,
    surfaceVariant = ColorTokens.NightSurfaceVariant,
    onSurfaceVariant = ColorTokens.NightMuted,
    error = ColorTokens.ErrorLight
)

object ColorTokens {
    val SurfaceVariant = androidx.compose.ui.graphics.Color(0xFFE5EFE8)
    val OnSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF52615A)
    val Error = androidx.compose.ui.graphics.Color(0xFFB3261E)
    val ErrorLight = androidx.compose.ui.graphics.Color(0xFFFFB4AB)
    val SkyLight = androidx.compose.ui.graphics.Color(0xFF8ECAE6)
    val NightText = androidx.compose.ui.graphics.Color(0xFFE4EEE8)
    val NightMuted = androidx.compose.ui.graphics.Color(0xFFB8C9C1)
    val NightSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF243331)
}

@Composable
fun ShaaleVikasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colors.background.toArgb()
            window.navigationBarColor = colors.background.toArgb()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
