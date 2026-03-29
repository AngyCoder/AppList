package com.example.applist.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Цветовая схема приложения (светлая).
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2C71F4),
    onSurface = Color(0xFF000000),
    onSurfaceVariant = Color(0xFF666666),
    surface = Color(0xFFFFFFFF)
)

@Composable
fun AppListTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}