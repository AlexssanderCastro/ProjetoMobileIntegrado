package com.example.cicloestudos.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estudos")
data class EstudoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val disciplina: String,
    val topico: String,
    val conteudo: String,
    val dataEstudo: Long,
    val dataRevisao: Long,
    val notificar: Boolean,
    val revisado: Boolean = false
)
