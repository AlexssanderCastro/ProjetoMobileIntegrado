package com.example.cicloestudos.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.cicloestudos.data.model.EstudoUiModel
import com.example.cicloestudos.ui.theme.AppSuccess
import com.example.cicloestudos.util.DateUtils

/**
 * Card de um registro de estudo. Mostra disciplina/tópico, conteúdo, datas e status,
 * com ações para marcar como revisado e excluir. 1 card por item da lista.
 */
@Composable
fun EstudoCard(
    item: EstudoUiModel,
    aoClicar: () -> Unit,
    aoAlternarRevisado: () -> Unit,
    aoExcluir: () -> Unit,
    modifier: Modifier = Modifier
) {
    val estudo = item.estudo
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = aoClicar),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AvatarDisciplina(estudo.disciplina)
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = estudo.disciplina,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = estudo.topico,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                StatusChip(status = item.status)
            }

            if (estudo.conteudo.isNotBlank()) {
                Text(
                    text = estudo.conteudo,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 12.dp),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            LinhaInfo(
                icone = Icons.Filled.CalendarMonth,
                texto = "Estudado em ${DateUtils.formatarData(estudo.dataEstudo)}",
                tintIcone = MaterialTheme.colorScheme.primary
            )
            LinhaInfo(
                icone = Icons.Filled.Schedule,
                texto = "Revisar em ${DateUtils.formatarDataHora(estudo.dataRevisao)}",
                tintIcone = MaterialTheme.colorScheme.tertiary
            )
            LinhaInfo(
                icone = if (estudo.notificar) Icons.Filled.Notifications else Icons.Filled.NotificationsOff,
                texto = if (estudo.notificar) "Notificação ativada" else "Sem notificação",
                tintIcone = if (estudo.notificar) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = aoAlternarRevisado) {
                    if (estudo.revisado) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = "Marcar como não revisado",
                            tint = AppSuccess
                        )
                    } else {
                        Icon(
                            Icons.Filled.RadioButtonUnchecked,
                            contentDescription = "Marcar como revisado",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = aoExcluir) {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Excluir",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

/** Avatar circular com a inicial da disciplina, na cor do container primário. */
@Composable
private fun AvatarDisciplina(disciplina: String) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = disciplina.trim().take(1).uppercase(),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
private fun LinhaInfo(
    icone: ImageVector,
    texto: String,
    tintIcone: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 8.dp)
    ) {
        Icon(
            imageVector = icone,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = tintIcone
        )
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}
