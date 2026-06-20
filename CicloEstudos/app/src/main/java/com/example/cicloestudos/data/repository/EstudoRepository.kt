package com.example.cicloestudos.data.repository

import com.example.cicloestudos.data.local.EstudoEntity
import kotlinx.coroutines.flow.Flow

interface EstudoRepository {
    fun observarTodos(): Flow<List<EstudoEntity>>
    suspend fun buscarPorId(id: Long): EstudoEntity?
    suspend fun salvar(estudo: EstudoEntity): Long
    suspend fun atualizar(estudo: EstudoEntity)
    suspend fun deletar(estudo: EstudoEntity)

    /** Re-registra os alarmes das revisões pendentes (após reinstalar ou reiniciar). */
    suspend fun reagendarPendentes()
}
