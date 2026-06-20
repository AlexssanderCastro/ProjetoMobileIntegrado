package com.example.cicloestudos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Topic
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cicloestudos.ui.components.AppTopBar
import com.example.cicloestudos.ui.components.CampoSelecao
import com.example.cicloestudos.ui.components.SeletorData
import com.example.cicloestudos.ui.components.SeletorHora
import com.example.cicloestudos.util.DateUtils
import com.example.cicloestudos.viewmodel.AppViewModelProvider
import com.example.cicloestudos.viewmodel.CadastroViewModel

private enum class DialogoAberto { NENHUM, DATA_ESTUDO, DATA_REVISAO, HORA_REVISAO }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroEstudoScreen(
    aoVoltar: () -> Unit,
    viewModel: CadastroViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var dialogo by remember { mutableStateOf(DialogoAberto.NENHUM) }

    LaunchedEffect(uiState.salvo) {
        if (uiState.salvo) aoVoltar()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                titulo = if (uiState.editando) "Editar estudo" else "Novo estudo",
                aoVoltar = aoVoltar
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.disciplina,
                onValueChange = viewModel::aoMudarDisciplina,
                label = { Text("Disciplina") },
                leadingIcon = { Icon(Icons.Filled.School, contentDescription = null) },
                singleLine = true,
                isError = uiState.disciplinaErro != null,
                supportingText = uiState.disciplinaErro?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = uiState.topico,
                onValueChange = viewModel::aoMudarTopico,
                label = { Text("Tópico estudado") },
                leadingIcon = { Icon(Icons.Filled.Topic, contentDescription = null) },
                singleLine = true,
                isError = uiState.topicoErro != null,
                supportingText = uiState.topicoErro?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = uiState.conteudo,
                onValueChange = viewModel::aoMudarConteudo,
                label = { Text("Conteúdo lido (opcional)") },
                leadingIcon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )

            CampoSelecao(
                label = "Data do estudo",
                valor = DateUtils.formatarData(uiState.dataEstudo),
                icone = Icons.Filled.CalendarMonth,
                aoClicar = { dialogo = DialogoAberto.DATA_ESTUDO }
            )

            CampoSelecao(
                label = "Data da revisão",
                valor = DateUtils.formatarData(uiState.dataRevisao),
                icone = Icons.Filled.CalendarMonth,
                erro = uiState.dataRevisaoErro,
                aoClicar = { dialogo = DialogoAberto.DATA_REVISAO }
            )

            CampoSelecao(
                label = "Hora da revisão",
                valor = DateUtils.formatarHora(uiState.dataRevisao),
                icone = Icons.Filled.Schedule,
                aoClicar = { dialogo = DialogoAberto.HORA_REVISAO }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Notificar revisão", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "Receber um lembrete no horário agendado",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = uiState.notificar,
                    onCheckedChange = viewModel::aoMudarNotificar
                )
            }

            Button(
                onClick = viewModel::salvar,
                enabled = uiState.formValido,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }

    when (dialogo) {
        DialogoAberto.DATA_ESTUDO -> SeletorData(
            dataInicialUtc = DateUtils.localParaDatePickerUtc(uiState.dataEstudo),
            aoConfirmar = {
                viewModel.aoSelecionarDataEstudo(it)
                dialogo = DialogoAberto.NENHUM
            },
            aoDispensar = { dialogo = DialogoAberto.NENHUM }
        )

        DialogoAberto.DATA_REVISAO -> SeletorData(
            dataInicialUtc = DateUtils.localParaDatePickerUtc(uiState.dataRevisao),
            aoConfirmar = {
                viewModel.aoSelecionarDataRevisao(it)
                dialogo = DialogoAberto.NENHUM
            },
            aoDispensar = { dialogo = DialogoAberto.NENHUM }
        )

        DialogoAberto.HORA_REVISAO -> {
            val (hora, minuto) = DateUtils.horaMinutoDe(uiState.dataRevisao)
            SeletorHora(
                horaInicial = hora,
                minutoInicial = minuto,
                aoConfirmar = { h, m ->
                    viewModel.aoSelecionarHoraRevisao(h, m)
                    dialogo = DialogoAberto.NENHUM
                },
                aoDispensar = { dialogo = DialogoAberto.NENHUM }
            )
        }

        DialogoAberto.NENHUM -> Unit
    }
}
