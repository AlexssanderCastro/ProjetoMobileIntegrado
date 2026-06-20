package com.example.cicloestudos.data.repository

import android.util.Log
import com.example.cicloestudos.data.local.EstudoDao
import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.notification.RevisaoScheduler
import com.example.cicloestudos.util.DateUtils
import kotlinx.coroutines.flow.Flow

/**
 * Implementação do repositório. Além de persistir no Room, mantém o agendamento
 * das notificações de revisão sincronizado com o estado de cada registro.
 */
class EstudoRepositoryImpl(
    private val dao: EstudoDao,
    private val scheduler: RevisaoScheduler
) : EstudoRepository {

    override fun observarTodos(): Flow<List<EstudoEntity>> = dao.observarTodos()

    override suspend fun buscarPorId(id: Long): EstudoEntity? = dao.buscarPorId(id)

    override suspend fun salvar(estudo: EstudoEntity): Long {
        val id = dao.inserir(estudo)
        agendarOuCancelar(estudo.copy(id = id))
        return id
    }

    override suspend fun atualizar(estudo: EstudoEntity) {
        dao.atualizar(estudo)
        agendarOuCancelar(estudo)
    }

    override suspend fun deletar(estudo: EstudoEntity) {
        dao.deletar(estudo)
        scheduler.cancelar(estudo.id)
    }

    override suspend fun reagendarPendentes() {
        val todos = dao.listarTodos()
        android.util.Log.d("RevisaoNotif", "reagendarPendentes: ${todos.size} registro(s)")
        todos.forEach { agendarOuCancelar(it) }
    }

    private fun agendarOuCancelar(estudo: EstudoEntity) {
        val agora = System.currentTimeMillis()
        val futura = estudo.dataRevisao > agora
        Log.d(
            "RevisaoNotif",
            "decisao id=${estudo.id} notificar=${estudo.notificar} revisado=${estudo.revisado} " +
                "revisao=${DateUtils.formatarDataHora(estudo.dataRevisao)} " +
                "agora=${DateUtils.formatarDataHora(agora)} futura=$futura"
        )
        if (estudo.notificar && !estudo.revisado && futura) {
            scheduler.agendar(estudo)
        } else {
            scheduler.cancelar(estudo.id)
        }
    }
}
