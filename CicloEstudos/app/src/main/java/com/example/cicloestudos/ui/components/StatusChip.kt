package com.example.cicloestudos.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cicloestudos.data.model.StatusRevisao
import com.example.cicloestudos.ui.theme.AppDanger
import com.example.cicloestudos.ui.theme.AppSuccess
import com.example.cicloestudos.ui.theme.AppWarning

/** Selo colorido que indica a situação da revisão. */
@Composable
fun StatusChip(status: StatusRevisao) {
    val cor: Color = when (status) {
        StatusRevisao.CONCLUIDA -> AppSuccess
        StatusRevisao.ATRASADA -> AppDanger
        StatusRevisao.HOJE -> AppWarning
        StatusRevisao.AGENDADA -> MaterialTheme.colorScheme.tertiary
    }
    Surface(
        color = cor.copy(alpha = 0.15f),
        contentColor = cor,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = status.rotulo,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
