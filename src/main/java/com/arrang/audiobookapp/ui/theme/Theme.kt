package com.arrang.audiobookapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import com.google.accompanist.systemuicontroller.rememberSystemUiController

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    onPrimary = White,
    primaryContainer = DarkGray,
    onPrimaryContainer = PrimaryOrange,
    secondary = PrimaryOrange,
    onSecondary = White,
    surface = Surface,
    onSurface = White,
    background = Background,
    onBackground = White,
    error = Error,
    onError = White
)

@Composable
fun AudiobookTheme(content: @Composable () -> Unit) {
    val systemUiController = rememberSystemUiController()
    systemUiController.setSystemBarsColor(
        color = Background,
        darkIcons = false
    )

    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
