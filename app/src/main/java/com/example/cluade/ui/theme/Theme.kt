package com.example.cluade.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = BlueMain,
    secondary = SkyBlue,
    tertiary = LightBlue,
    background = TextPrimary,
    surface = TextPrimary,
    onPrimary = Cream,
    onSecondary = Cream,
    onTertiary = TextPrimary,
    onBackground = Cream,
    onSurface = Cream
)

private val LightColorScheme = lightColorScheme(
    primary = BlueMain,
    secondary = SkyBlue,
    tertiary = LightBlue,
    background = Color(0xFFF5FFFE),  // Fondo azul-verde muy pálido
    surface = Color(0xFFF5FFFE),      // Fondo azul-verde muy pálido
    onPrimary = Color(0xFFFFFFFF),    // Blanco sobre azul
    onSecondary = TextPrimary,
    onTertiary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFE8F5F4),  // Verde-azul muy suave
    onSurfaceVariant = TextSecondary
)

@Composable
fun CluadeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Deshabilitamos dynamic color para mantener la paleta animalista
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}