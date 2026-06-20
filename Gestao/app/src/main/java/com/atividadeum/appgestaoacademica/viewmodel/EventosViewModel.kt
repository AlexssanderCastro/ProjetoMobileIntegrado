package com.atividadeum.appgestaoacademica.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atividadeum.appgestaoacademica.data.local.Evento
import com.atividadeum.appgestaoacademica.data.model.Categoria
import com.atividadeum.appgestaoacademica.data.repository.EventoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel da tela de listagem. Expõe um [EventosUiState] via [StateFlow], combinando
 * a lista persistida (Room) com os filtros de categoria e de favoritos.
 */
class EventosViewModel(private val repository: EventoRepository) : ViewModel() {

    private val filtroCategoria = MutableStateFlow<Categoria?>(null)
    private val apenasFavoritos = MutableStateFlow(false)

    val uiState: StateFlow<EventosUiState> =
        combine(
            repository.observarEventos(),
            filtroCategoria,
            apenasFavoritos
        ) { eventos, categoria, somenteFavoritos ->
            val filtrados = eventos.filter { evento ->
                (categoria == null || evento.categoria == categoria) &&
                    (!somenteFavoritos || evento.favorito)
            }
            EventosUiState(
                carregando = false,
                eventos = filtrados,
                filtroCategoria = categoria,
                apenasFavoritos = somenteFavoritos,
                totalCadastrados = eventos.size
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EventosUiState()
        )

    fun selecionarFiltroCategoria(categoria: Categoria?) {
        filtroCategoria.value = categoria
    }

    fun alternarApenasFavoritos() {
        apenasFavoritos.value = !apenasFavoritos.value
    }

    fun alternarFavorito(evento: Evento) {
        viewModelScope.launch { repository.alternarFavorito(evento) }
    }

    fun excluir(evento: Evento) {
        viewModelScope.launch { repository.excluir(evento) }
    }
}
