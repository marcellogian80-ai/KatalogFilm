package com.prares.katalogfilm.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = CurtainRed,
    onPrimary = Color.White,
    primaryContainer = RosePale,
    onPrimaryContainer = RoseDeep,
    secondary = ScreenBlue,
    onSecondary = Color.White,
    secondaryContainer = ScreenBluePale,
    onSecondaryContainer = ScreenBlueDeep,
    background = PaperLight,
    onBackground = InkLight,
    surface = PaperLight,
    onSurface = InkLight,
    surfaceVariant = PanelLight,
    onSurfaceVariant = MutedLight,
    surfaceContainer = PanelLight,
    surfaceContainerHighest = PanelLight
)

private val DarkColors = darkColorScheme(
    primary = CurtainRedLight,
    onPrimary = RoseDeep,
    primaryContainer = CurtainRedDark,
    onPrimaryContainer = RosePale,
    secondary = ScreenBlueLight,
    onSecondary = ScreenBlueDeep,
    secondaryContainer = ScreenBlueDeep,
    onSecondaryContainer = ScreenBluePale,
    background = PaperDark,
    onBackground = InkDark,
    surface = PaperDark,
    onSurface = InkDark,
    surfaceVariant = PanelDark,
    onSurfaceVariant = MutedDark,
    surfaceContainer = PanelDark,
    surfaceContainerHighest = PanelDark
)

/** Tema aplikasi. Mengikuti mode terang/gelap dari pengaturan HP. */
@Composable
fun KatalogFilmTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
