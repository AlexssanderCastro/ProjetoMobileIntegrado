package com.atividadeum.appgestaoacademica.data.repository

import com.atividadeum.appgestaoacademica.data.local.Evento
import com.atividadeum.appgestaoacademica.data.local.EventoDao
import kotlinx.coroutines.flow.Flow

/** Implementação do repositório baseada no Room (EventoDao). */
class EventoRepositoryImpl(private val dao: EventoDao) : EventoRepository {

    override fun observarEventos(): Flow<List<Evento>> = dao.listarTodos()

    override suspend fun buscarPorId(id: Long): Evento? = dao.buscarPorId(id)

    override suspend fun salvar(evento: Evento): Long =
        if (evento.id == 0L) {
            dao.inserir(evento)
        } else {
            dao.atualizar(evento)
            evento.id
        }

    override suspend fun excluir(evento: Evento) = dao.excluir(evento)

    override suspend fun alternarFavorito(evento: Evento) =
        dao.definirFavorito(evento.id, !evento.favorito)
}
