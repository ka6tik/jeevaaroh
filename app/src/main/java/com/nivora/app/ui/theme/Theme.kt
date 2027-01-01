package com.nivora.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = NivoraGreen,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = NivoraGreenContainer,
    onPrimaryContainer = OnNivoraGreenContainer,
    secondary = NivoraAmber,
    background = BackgroundLight,
    surface = SurfaceLight,
    error = NivoraRed
)

private val DarkColors = darkColorScheme(
    primary = NivoraGreenLight,
    onPrimary = androidx.compose.ui.graphics.Color.Black,
    primaryContainer = NivoraGreenDark,
    onPrimaryContainer = NivoraGreenContainer,
    secondary = NivoraAmber,
    background = BackgroundDark,
    surface = SurfaceDark,
    error = NivoraRed
)

@Composable
fun NivoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else      -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NivoraTypography,
        content = content
    )
}
