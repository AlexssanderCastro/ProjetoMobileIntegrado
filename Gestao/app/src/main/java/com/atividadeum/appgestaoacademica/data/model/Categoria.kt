package com.atividadeum.appgestaoacademica.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Categorias de compromissos acadêmicos suportadas pelo App de Gestão Acadêmica.
 * O enunciado cita: provas, trabalhos e palestras. Adicionamos Aula e Outro
 * para cobrir a rotina estudantil de forma mais completa.
 */
enum class Categoria(val rotulo: String, val icone: ImageVector) {
    PROVA("Prova", Icons.Filled.School),
    TRABALHO("Trabalho", Icons.Filled.Description),
    PALESTRA("Palestra", Icons.Filled.RecordVoiceOver),
    AULA("Aula", Icons.AutoMirrored.Filled.MenuBook),
    OUTRO("Outro", Icons.Filled.Event);

    companion object {
        fun porNome(nome: String): Categoria =
            entries.firstOrNull { it.name == nome } ?: OUTRO
    }
}
