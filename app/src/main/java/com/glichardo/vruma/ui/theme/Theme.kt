package com.glichardo.vruma.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val VRUMAColorScheme = darkColorScheme(
    primary = White,
    secondary = Grey300,
    tertiary = Grey500,

    background = Black,
    surface = Grey900,

    onPrimary = Black,
    onSecondary = Black,
    onTertiary = White,

    onBackground = White,
    onSurface = White
)

@Composable
fun VRUMATheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VRUMAColorScheme,
        typography = Typography,
        content = content
    )
}