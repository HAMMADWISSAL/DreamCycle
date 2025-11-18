package com.example.dreamCycle.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Blue40 = Color(0xFF4A90E2)
val Blue30 = Color(0xFFA4D7E1)
val White = Color(0xFFFFFFFF)
val DarkGray = Color(0xFF333333)

@Composable
fun DreamCycleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue40,
            secondary = Blue30,
            background = White,
            surface = White,
            onPrimary = White,
            onSecondary = DarkGray,
            onBackground = DarkGray,
            onSurface = DarkGray,
        ),
        content = content
    )
}