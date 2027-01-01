package com.example.schoolpool.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SchoolPoolTeal,
    onPrimary = SchoolPoolWhite,

    secondary = SchoolPoolPlum,
    onSecondary = SchoolPoolWhite,

    tertiary = SchoolPoolCoral,
    onTertiary = SchoolPoolPlum,

    background = SchoolPoolBackground,
    onBackground = SchoolPoolText,

    surface = SchoolPoolWhite,
    onSurface = SchoolPoolText,

    surfaceVariant = SchoolPoolMint,
    onSurfaceVariant = SchoolPoolPlum,

    outline = SchoolPoolTeal
)

private val DarkColorScheme = darkColorScheme(
    primary = SchoolPoolMint,
    onPrimary = SchoolPoolPlum,

    secondary = SchoolPoolCoral,
    onSecondary = SchoolPoolPlum,

    tertiary = SchoolPoolSkyBlue,
    onTertiary = SchoolPoolPlum,

    background = SchoolPoolPlum,
    onBackground = SchoolPoolWhite,

    surface = Color(0xFF302333),
    onSurface = SchoolPoolWhite
)

@Composable
fun FinalProjectFall26Theme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}