package com.example.cicloestudos.ui.navigation

/** Rotas de navegação do app. */
object Rotas {
    const val REVISOES = "revisoes"
    const val HISTORICO = "historico"
    const val CADASTRO = "cadastro"

    const val ARG_ESTUDO_ID = "estudoId"
    const val NOVO_ID = -1L

    /** Rota completa do formulário; sem id (ou id = -1) significa novo registro. */
    fun cadastro(id: Long = NOVO_ID): String = "$CADASTRO?$ARG_ESTUDO_ID=$id"
}
