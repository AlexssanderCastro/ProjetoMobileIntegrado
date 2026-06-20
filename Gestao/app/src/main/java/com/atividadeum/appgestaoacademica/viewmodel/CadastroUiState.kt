package com.atividadeum.appgestaoacademica.viewmodel

import com.atividadeum.appgestaoacademica.data.model.Categoria

/** Estado observável da tela de cadastro/edição de um compromisso. */
data class CadastroUiState(
    val id: Long = 0L,
    val titulo: String = "",
    val descricao: String = "",
    val categoria: Categoria = Categoria.PROVA,
    val dataHora: Long = System.currentTimeMillis(),
    val favorito: Boolean = false,
    val tituloErro: String? = null,
    val descricaoErro: String? = null,
    val salvo: Boolean = false
) {
    val editando: Boolean get() = id != 0L

    /** Formulário só é válido quando todos os campos de texto estão preenchidos. */
    val formularioValido: Boolean
        get() = titulo.isNotBlank() && descricao.isNotBlank()
}
