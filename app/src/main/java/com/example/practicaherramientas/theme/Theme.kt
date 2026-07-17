package com.example.practicaherramientas.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MiBibliotecaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Paleta de colores para el Modo Oscuro
    val DarkColorScheme = darkColorScheme(
        primary = Color(0xFFFFB3CD), // Tonos rosados/pasteles
        secondary = Color(0xFFE5C1CD),
        background = Color(0xFF1C1B1F),
        surface = Color(0xFF252428),
        error = Color(0xFFF2B8B5)
    )

    // Paleta de colores para el Modo Claro
    val LightColorScheme = lightColorScheme(
        primary = Color(0xFF984061),
        secondary = Color(0xFF745663),
        background = Color(0xFFFFFBFD),
        surface = Color(0xFFF4DEE5),
        error = Color(0xFFB3261E)
    )

    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}