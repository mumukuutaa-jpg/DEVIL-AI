package com.devilai.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = EmberRed,
    onPrimary = EmberDark,
    secondary = AccentAmber,
    background = EmberDark,
    onBackground = EmberText,
    surface = EmberSurface,
    onSurface = EmberText,
    surfaceVariant = EmberSurface,
    onSurfaceVariant = EmberMuted,
    tertiary = AccentCyan,
    error = DangerRed,
)

private val LightColors = lightColorScheme(
    primary = EmberRed,
    onPrimary = EmberDark,
    secondary = AccentAmber,
    background = Color.White,
    onBackground = Color(0xFF1C1E26),
    surface = Color(0xFFF7F7F9),
    onSurface = Color(0xFF1C1E26),
)

@Composable
fun DevilTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
