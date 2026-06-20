package com.atividadeum.appgestaoacademica.viewmodel

import com.atividadeum.appgestaoacademica.data.local.Evento
import com.atividadeum.appgestaoacademica.data.model.Categoria

/** Estado observável da tela de listagem de compromissos. */
data class EventosUiState(
    val carregando: Boolean = true,
    val eventos: List<Evento> = emptyList(),   // lista já filtrada exibida na tela
    val filtroCategoria: Categoria? = null,     // null = todas as categorias
    val apenasFavoritos: Boolean = false,
    val totalCadastrados: Int = 0               // total bruto, antes dos filtros
)
