package com.atividadeum.appgestaoacademica.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atividadeum.appgestaoacademica.data.local.Evento
import com.atividadeum.appgestaoacademica.data.model.Categoria
import com.atividadeum.appgestaoacademica.data.repository.EventoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel do formulário de cadastro/edição. Concentra a validação dos campos
 * (regra do enunciado: nada de campos vazios) e a gravação no repositório.
 */
class CadastroViewModel(private val repository: EventoRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    /** Carrega um evento existente para edição. */
    fun carregar(eventoId: Long) {
        if (eventoId == 0L) return
        viewModelScope.launch {
            repository.buscarPorId(eventoId)?.let { evento ->
                _uiState.value = CadastroUiState(
                    id = evento.id,
                    titulo = evento.titulo,
                    descricao = evento.descricao,
                    categoria = evento.categoria,
                    dataHora = evento.dataHora,
                    favorito = evento.favorito
                )
            }
        }
    }

    fun onTituloChange(valor: String) = _uiState.update {
        it.copy(titulo = valor, tituloErro = validarTexto(valor))
    }

    fun onDescricaoChange(valor: String) = _uiState.update {
        it.copy(descricao = valor, descricaoErro = validarTexto(valor))
    }

    fun onCategoriaChange(categoria: Categoria) = _uiState.update {
        it.copy(categoria = categoria)
    }

    fun onDataChange(dataHora: Long) = _uiState.update {
        it.copy(dataHora = dataHora)
    }

    fun onFavoritoChange(favorito: Boolean) = _uiState.update {
        it.copy(favorito = favorito)
    }

    /** Valida e salva. Não grava nada enquanto houver campo inválido. */
    fun salvar() {
        val estado = _uiState.value
        val tituloErro = validarTexto(estado.titulo)
        val descricaoErro = validarTexto(estado.descricao)

        if (tituloErro != null || descricaoErro != null) {
            _uiState.update { it.copy(tituloErro = tituloErro, descricaoErro = descricaoErro) }
            return
        }

        viewModelScope.launch {
            repository.salvar(
                Evento(
                    id = estado.id,
                    titulo = estado.titulo.trim(),
                    descricao = estado.descricao.trim(),
                    categoria = estado.categoria,
                    dataHora = estado.dataHora,
                    favorito = estado.favorito
                )
            )
            _uiState.update { it.copy(salvo = true) }
        }
    }

    private fun validarTexto(valor: String): String? =
        if (valor.isBlank()) "Campo obrigatório" else null
}
