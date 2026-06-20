package com.atividadeum.appgestaoacademica.data.repository

import com.atividadeum.appgestaoacademica.data.local.Evento
import kotlinx.coroutines.flow.Flow

/** Contrato do repositório de eventos (facilita testes e troca de fonte de dados). */
interface EventoRepository {
    fun observarEventos(): Flow<List<Evento>>
    suspend fun buscarPorId(id: Long): Evento?
    suspend fun salvar(evento: Evento): Long
    suspend fun excluir(evento: Evento)
    suspend fun alternarFavorito(evento: Evento)
}
