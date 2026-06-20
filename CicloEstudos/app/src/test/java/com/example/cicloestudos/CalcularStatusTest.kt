package com.example.cicloestudos

import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.data.model.StatusRevisao
import com.example.cicloestudos.data.model.calcularStatus
import org.junit.Assert.assertEquals
import org.junit.Test

/** Testa a regra de negócio do status da revisão (cálculo fora da UI). */
class CalcularStatusTest {

    private val umDia = 24L * 60 * 60 * 1000

    private fun estudo(dataRevisao: Long, revisado: Boolean = false) = EstudoEntity(
        id = 1,
        disciplina = "Matemática",
        topico = "Funções",
        conteudo = "",
        dataEstudo = 0L,
        dataRevisao = dataRevisao,
        notificar = true,
        revisado = revisado
    )

    @Test
    fun revisado_resulta_concluida() {
        val agora = System.currentTimeMillis()
        assertEquals(StatusRevisao.CONCLUIDA, calcularStatus(estudo(agora, revisado = true), agora))
    }

    @Test
    fun revisao_futura_resulta_agendada() {
        val agora = System.currentTimeMillis()
        assertEquals(StatusRevisao.AGENDADA, calcularStatus(estudo(agora + 2 * umDia), agora))
    }

    @Test
    fun revisao_passada_resulta_atrasada() {
        val agora = System.currentTimeMillis()
        assertEquals(StatusRevisao.ATRASADA, calcularStatus(estudo(agora - 2 * umDia), agora))
    }

    @Test
    fun revisao_no_mesmo_dia_resulta_hoje() {
        val agora = System.currentTimeMillis()
        assertEquals(StatusRevisao.HOJE, calcularStatus(estudo(agora), agora))
    }
}
