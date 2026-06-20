package com.atividadeum.appgestaoacademica.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = md_primary, onPrimary = md_onPrimary,
    primaryContainer = md_primaryContainer, onPrimaryContainer = md_onPrimaryContainer,
    secondary = md_secondary, onSecondary = md_onSecondary,
    secondaryContainer = md_secondaryContainer, onSecondaryContainer = md_onSecondaryContainer,
    tertiary = md_tertiary, onTertiary = md_onTertiary,
    tertiaryContainer = md_tertiaryContainer, onTertiaryContainer = md_onTertiaryContainer,
    error = md_error, onError = md_onError,
    errorContainer = md_errorContainer, onErrorContainer = md_onErrorContainer,
    background = md_background, onBackground = md_onBackground,
    surface = md_surface, onSurface = md_onSurface,
    surfaceVariant = md_surfaceVariant, onSurfaceVariant = md_onSurfaceVariant,
    outline = md_outline, outlineVariant = md_outlineVariant,
)

private val DarkColors = darkColorScheme(
    primary = md_primary_dark, onPrimary = md_onPrimary_dark,
    primaryContainer = md_primaryContainer_dark, onPrimaryContainer = md_onPrimaryContainer_dark,
    secondary = md_secondary_dark, onSecondary = md_onSecondary_dark,
    secondaryContainer = md_secondaryContainer_dark, onSecondaryContainer = md_onSecondaryContainer_dark,
    tertiary = md_tertiary_dark, onTertiary = md_onTertiary_dark,
    error = md_error, onError = md_onError,
    background = md_background_dark, onBackground = md_onBackground_dark,
    surface = md_surface_dark, onSurface = md_onSurface_dark,
    surfaceVariant = md_surfaceVariant_dark, onSurfaceVariant = md_onSurfaceVariant_dark,
    outline = md_outline_dark,
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,   // OBRIGATÓRIO false (senão o celular troca a paleta)
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
