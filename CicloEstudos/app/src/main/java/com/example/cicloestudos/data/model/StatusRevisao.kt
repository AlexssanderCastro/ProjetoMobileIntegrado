package com.example.cicloestudos.data.model

import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.util.DateUtils

/** Situação de uma revisão dentro do cronograma. */
enum class StatusRevisao(val rotulo: String) {
    CONCLUIDA("Concluída"),
    ATRASADA("Atrasada"),
    HOJE("Hoje"),
    AGENDADA("Agendada")
}

enum class FiltroRevisao(val rotulo: String) {
    TODAS("Todas"),
    PENDENTES("Pendentes"),
    CONCLUIDAS("Concluídas");

    fun aceita(status: StatusRevisao): Boolean = when (this) {
        TODAS -> true
        PENDENTES -> status != StatusRevisao.CONCLUIDA
        CONCLUIDAS -> status == StatusRevisao.CONCLUIDA
    }
}

data class EstudoUiModel(
    val estudo: EstudoEntity,
    val status: StatusRevisao
)

fun calcularStatus(estudo: EstudoEntity, agora: Long = System.currentTimeMillis()): StatusRevisao =
    when {
        estudo.revisado -> StatusRevisao.CONCLUIDA
        DateUtils.mesmoDia(estudo.dataRevisao, agora) -> StatusRevisao.HOJE
        estudo.dataRevisao < agora -> StatusRevisao.ATRASADA
        else -> StatusRevisao.AGENDADA
    }
