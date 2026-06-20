package com.example.cicloestudos.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.data.repository.EstudoRepository
import com.example.cicloestudos.ui.navigation.Rotas
import com.example.cicloestudos.util.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val UM_DIA_MS = 24L * 60 * 60 * 1000

/** Estado do formulário de cadastro/edição de um registro de estudo. */
data class CadastroUiState(
    val id: Long = 0L,
    val disciplina: String = "",
    val topico: String = "",
    val conteudo: String = "",
    val dataEstudo: Long = System.currentTimeMillis(),
    val dataRevisao: Long = System.currentTimeMillis() + UM_DIA_MS,
    val notificar: Boolean = true,
    val revisado: Boolean = false,
    val disciplinaTocado: Boolean = false,
    val topicoTocado: Boolean = false,
    val editando: Boolean = false,
    val salvo: Boolean = false
) {
    val disciplinaErro: String?
        get() = if (disciplinaTocado && disciplina.isBlank()) "Informe a disciplina" else null

    val topicoErro: String?
        get() = if (topicoTocado && topico.isBlank()) "Informe o tópico estudado" else null

    val dataRevisaoErro: String?
        get() = when {
            dataRevisao <= dataEstudo -> "A revisão deve ser após a data de estudo"
            notificar && dataRevisao <= System.currentTimeMillis() ->
                "Para notificar, escolha uma data/hora no futuro (use 24h: 20 = 8 da noite)"
            else -> null
        }

    val formValido: Boolean
        get() = disciplina.isNotBlank() && topico.isNotBlank() && dataRevisaoErro == null
}

class CadastroViewModel(
    private val repositorio: EstudoRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val estudoId: Long = savedStateHandle.get<Long>(Rotas.ARG_ESTUDO_ID) ?: Rotas.NOVO_ID

    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    init {
        if (estudoId > 0L) {
            viewModelScope.launch {
                repositorio.buscarPorId(estudoId)?.let { e ->
                    _uiState.value = CadastroUiState(
                        id = e.id,
                        disciplina = e.disciplina,
                        topico = e.topico,
                        conteudo = e.conteudo,
                        dataEstudo = e.dataEstudo,
                        dataRevisao = e.dataRevisao,
                        notificar = e.notificar,
                        revisado = e.revisado,
                        disciplinaTocado = true,
                        topicoTocado = true,
                        editando = true
                    )
                }
            }
        }
    }

    fun aoMudarDisciplina(valor: String) =
        _uiState.update { it.copy(disciplina = valor, disciplinaTocado = true) }

    fun aoMudarTopico(valor: String) =
        _uiState.update { it.copy(topico = valor, topicoTocado = true) }

    fun aoMudarConteudo(valor: String) =
        _uiState.update { it.copy(conteudo = valor) }

    fun aoMudarNotificar(valor: Boolean) =
        _uiState.update { it.copy(notificar = valor) }

    fun aoSelecionarDataEstudo(dataUtcMillis: Long) =
        _uiState.update { it.copy(dataEstudo = DateUtils.combinarDataHora(dataUtcMillis, 0, 0)) }

    fun aoSelecionarDataRevisao(dataUtcMillis: Long) = _uiState.update {
        val (hora, minuto) = DateUtils.horaMinutoDe(it.dataRevisao)
        it.copy(dataRevisao = DateUtils.combinarDataHora(dataUtcMillis, hora, minuto))
    }

    fun aoSelecionarHoraRevisao(hora: Int, minuto: Int) = _uiState.update {
        val utc = DateUtils.localParaDatePickerUtc(it.dataRevisao)
        it.copy(dataRevisao = DateUtils.combinarDataHora(utc, hora, minuto))
    }

    fun salvar() {
        val estado = _uiState.value
        if (!estado.formValido) {
            _uiState.update { it.copy(disciplinaTocado = true, topicoTocado = true) }
            return
        }
        viewModelScope.launch {
            val entidade = EstudoEntity(
                id = estado.id,
                disciplina = estado.disciplina.trim(),
                topico = estado.topico.trim(),
                conteudo = estado.conteudo.trim(),
                dataEstudo = estado.dataEstudo,
                dataRevisao = estado.dataRevisao,
                notificar = estado.notificar,
                revisado = estado.revisado
            )
            if (estado.editando) repositorio.atualizar(entidade) else repositorio.salvar(entidade)
            _uiState.update { it.copy(salvo = true) }
        }
    }
}
