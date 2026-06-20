package com.equipe.financas.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = VerdePrimario,
    onPrimary = SuperficieClara,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = VerdeEscuro,
    secondary = TealSecundario,
    onSecondary = SuperficieClara,
    background = FundoClaro,
    onBackground = TextoEscuro,
    surface = SuperficieClara,
    onSurface = TextoEscuro,
    error = VermelhoPerigo,
    onError = SuperficieClara
)

private val EsquemaEscuro = darkColorScheme(
    primary = VerdePrimarioDark,
    onPrimary = VerdeEscuro,
    primaryContainer = VerdeEscuro,
    onPrimaryContainer = VerdeClaro,
    secondary = TealSecundario,
    onSecondary = SuperficieClara,
    background = FundoEscuro,
    onBackground = TextoClaro,
    surface = SuperficieEscura,
    onSurface = TextoClaro,
    error = VermelhoPerigo,
    onError = SuperficieClara
)

@Composable
fun FinancasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) EsquemaEscuro else EsquemaClaro
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
