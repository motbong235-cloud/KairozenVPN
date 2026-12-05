package com.kairozen.vpn.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = ElectricBlue,
    secondary = AccentCyan,
    background = NavyDeep,
    surface = CardBg,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Ice,
    onSurface = Ice,
    error = ErrorRed,
)

@Composable
fun KairozenTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content,
    )
}
