package com.cuevas.cvx17.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CvxColorScheme = darkColorScheme(
    primary = CvxAccent,
    onPrimary = CvxText,
    secondary = CvxAccentSoft,
    onSecondary = CvxBackground,
    tertiary = CvxAccentSoft,
    background = CvxBackground,
    onBackground = CvxText,
    surface = CvxSurface,
    onSurface = CvxText,
    surfaceVariant = CvxBorder,
    onSurfaceVariant = CvxMuted,
    outline = CvxBorder
)

@Composable
fun CVX17Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CvxColorScheme,
        typography = Typography,
        content = content
    )
}
