package com.example.cicloestudos.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.EventRepeat
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.cicloestudos.ui.navigation.Rotas

private data class ItemAba(val rota: String, val rotulo: String, val icone: androidx.compose.ui.graphics.vector.ImageVector)

/** Barra de navegação inferior compartilhada entre Revisões e Histórico. */
@Composable
fun AppBottomBar(
    rotaAtual: String?,
    aoTrocarAba: (String) -> Unit
) {
    val itens = listOf(
        ItemAba(Rotas.REVISOES, "Revisões", Icons.Filled.EventRepeat),
        ItemAba(Rotas.HISTORICO, "Histórico", Icons.AutoMirrored.Filled.MenuBook)
    )
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        itens.forEach { item ->
            NavigationBarItem(
                selected = rotaAtual == item.rota,
                onClick = { if (rotaAtual != item.rota) aoTrocarAba(item.rota) },
                icon = { Icon(item.icone, contentDescription = item.rotulo) },
                label = { Text(item.rotulo) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
