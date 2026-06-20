package com.example.cicloestudos.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EstudoDao {

    /** Cronograma de revisões: ordenado pela data de revisão mais próxima. */
    @Query("SELECT * FROM estudos ORDER BY dataRevisao ASC")
    fun observarTodos(): Flow<List<EstudoEntity>>

    /** Snapshot único (não reativo) — usado para reagendar os alarmes. */
    @Query("SELECT * FROM estudos")
    suspend fun listarTodos(): List<EstudoEntity>

    @Query("SELECT * FROM estudos WHERE id = :id")
    suspend fun buscarPorId(id: Long): EstudoEntity?

    @Insert
    suspend fun inserir(estudo: EstudoEntity): Long

    @Update
    suspend fun atualizar(estudo: EstudoEntity)

    @Delete
    suspend fun deletar(estudo: EstudoEntity)
}
