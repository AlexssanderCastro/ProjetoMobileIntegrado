package com.example.cicloestudos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.data.model.EstudoUiModel
import com.example.cicloestudos.data.model.FiltroRevisao
import com.example.cicloestudos.data.model.calcularStatus
import com.example.cicloestudos.data.repository.EstudoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Estado das telas de cronograma (Revisões) e Histórico. */
data class EstudosUiState(
    val revisoes: List<EstudoUiModel> = emptyList(),
    val historico: List<EstudoUiModel> = emptyList(),
    val filtro: FiltroRevisao = FiltroRevisao.TODAS,
    val carregando: Boolean = true
)

class EstudosViewModel(
    private val repositorio: EstudoRepository
) : ViewModel() {

    private val filtro = MutableStateFlow(FiltroRevisao.TODAS)

    val uiState: StateFlow<EstudosUiState> =
        combine(repositorio.observarTodos(), filtro) { lista, filtroAtual ->
            val agora = System.currentTimeMillis()
            val comStatus = lista.map { EstudoUiModel(it, calcularStatus(it, agora)) }
            EstudosUiState(
                revisoes = comStatus.filter { filtroAtual.aceita(it.status) },
                historico = comStatus.sortedByDescending { it.estudo.dataEstudo },
                filtro = filtroAtual,
                carregando = false
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EstudosUiState()
        )

    fun aoMudarFiltro(novo: FiltroRevisao) {
        filtro.value = novo
    }

    fun aoAlternarRevisado(estudo: EstudoEntity) {
        viewModelScope.launch {
            repositorio.atualizar(estudo.copy(revisado = !estudo.revisado))
        }
    }

    fun aoExcluir(estudo: EstudoEntity) {
        viewModelScope.launch {
            repositorio.deletar(estudo)
        }
    }
}
