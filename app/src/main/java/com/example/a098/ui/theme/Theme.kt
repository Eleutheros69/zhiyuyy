package com.example.lanmusicplayer.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// 网易云风格主色
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD4442D),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFE95F46),
    tertiary = Color(0xFF1E1E1E),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onBackground = Color(0xFFFFFFFF),
    onSurface = Color(0xFFE0E0E0)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFD4442D),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFE95F46),
    tertiary = Color(0xFFF5F5F5),
    background = Color(0xFFF8F8F8),
    surface = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF424242)
)

@Composable
fun LanMusicPlayerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(
            headlineSmall = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            ),
            bodyLarge = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
            )
        ),
        content = content
    )
}

// 渐变工具
fun gradientBackground(colors: List<Color>): Brush = Brush.verticalGradient(colors)