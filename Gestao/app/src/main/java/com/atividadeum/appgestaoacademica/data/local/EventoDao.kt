package com.atividadeum.appgestaoacademica.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EventoDao {

    @Query("SELECT * FROM eventos ORDER BY dataHora ASC")
    fun listarTodos(): Flow<List<Evento>>

    @Query("SELECT * FROM eventos WHERE id = :id")
    suspend fun buscarPorId(id: Long): Evento?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(evento: Evento): Long

    @Update
    suspend fun atualizar(evento: Evento)

    @Delete
    suspend fun excluir(evento: Evento)

    @Query("UPDATE eventos SET favorito = :favorito WHERE id = :id")
    suspend fun definirFavorito(id: Long, favorito: Boolean)
}
