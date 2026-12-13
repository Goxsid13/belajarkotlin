package com.example.belajarkotlin.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = HijauRedup,
    secondary = HijauRedupLebihGelap,
    background = LatarHitam,
    surface = AbuAbuGelap,
    onPrimary = TeksPutih,
    onSecondary = TeksPutih,
    onBackground = TeksPutih,
    onSurface = TeksPutih
)

@Composable
fun LoginTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
