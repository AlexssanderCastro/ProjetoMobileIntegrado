package com.atividadeum.appgestaoacademica.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.atividadeum.appgestaoacademica.data.model.Categoria

/**
 * Barra de filtros: chip "Favoritos" + um chip por categoria. O chip selecionado
 * reflete o filtro ativo no [com.atividadeum.appgestaoacademica.viewmodel.EventosViewModel].
 */
@Composable
fun FiltrosCategoria(
    categoriaSelecionada: Categoria?,
    apenasFavoritos: Boolean,
    onSelecionarCategoria: (Categoria?) -> Unit,
    onAlternarFavoritos: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = apenasFavoritos,
            onClick = onAlternarFavoritos,
            label = { Text("Favoritos") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        )

        FilterChip(
            selected = categoriaSelecionada == null,
            onClick = { onSelecionarCategoria(null) },
            label = { Text("Todas") }
        )

        Categoria.entries.forEach { categoria ->
            FilterChip(
                selected = categoriaSelecionada == categoria,
                onClick = { onSelecionarCategoria(categoria) },
                label = { Text(categoria.rotulo) },
                leadingIcon = {
                    Icon(
                        imageVector = categoria.icone,
                        contentDescription = null,
                        modifier = Modifier.size(FilterChipDefaults.IconSize)
                    )
                }
            )
        }
    }
}
