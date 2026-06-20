package com.atividadeum.appgestaoacademica.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.atividadeum.appgestaoacademica.data.model.Categoria

/**
 * Entidade Room que representa um compromisso acadêmico (prova, trabalho, palestra...).
 */
@Entity(tableName = "eventos")
data class Evento(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val titulo: String,
    val descricao: String,
    val categoria: Categoria,
    val dataHora: Long,          // data/hora do compromisso em epoch millis
    val favorito: Boolean = false
)
