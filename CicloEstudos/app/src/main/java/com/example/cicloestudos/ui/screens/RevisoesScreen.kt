package com.example.cicloestudos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.data.model.FiltroRevisao
import com.example.cicloestudos.ui.components.AppBottomBar
import com.example.cicloestudos.ui.components.AppTopBar
import com.example.cicloestudos.ui.components.EstadoVazio
import com.example.cicloestudos.ui.components.EstudoCard
import com.example.cicloestudos.viewmodel.AppViewModelProvider
import com.example.cicloestudos.viewmodel.EstudosViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RevisoesScreen(
    aoNavegarParaCadastro: (Long) -> Unit,
    aoTrocarAba: (String) -> Unit,
    rotaAtual: String,
    viewModel: EstudosViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val escopo = rememberCoroutineScope()
    var paraExcluir by remember { mutableStateOf<EstudoEntity?>(null) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(titulo = "Cronograma de Revisões")
        },
        bottomBar = {
            AppBottomBar(rotaAtual = rotaAtual, aoTrocarAba = aoTrocarAba)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { aoNavegarParaCadastro(-1L) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Novo estudo")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LinhaFiltros(
                filtroAtual = uiState.filtro,
                aoSelecionar = viewModel::aoMudarFiltro,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            if (uiState.revisoes.isEmpty()) {
                EstadoVazio(
                    icone = Icons.Filled.EventAvailable,
                    mensagem = if (uiState.filtro == FiltroRevisao.TODAS) {
                        "Nenhum item cadastrado ainda"
                    } else {
                        "Nenhuma revisão para o filtro \"${uiState.filtro.rotulo}\""
                    },
                    modifier = Modifier.weight(1f)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.revisoes, key = { it.estudo.id }) { item ->
                        EstudoCard(
                            item = item,
                            aoClicar = { aoNavegarParaCadastro(item.estudo.id) },
                            aoAlternarRevisado = {
                                viewModel.aoAlternarRevisado(item.estudo)
                                escopo.launch {
                                    snackbarHostState.showMessage(
                                        if (item.estudo.revisado) "Revisão reaberta"
                                        else "Revisão concluída"
                                    )
                                }
                            },
                            aoExcluir = { paraExcluir = item.estudo }
                        )
                    }
                }
            }
        }
    }

    paraExcluir?.let { estudo ->
        AlertDialog(
            onDismissRequest = { paraExcluir = null },
            title = { Text("Excluir registro") },
            text = { Text("Deseja excluir \"${estudo.disciplina} - ${estudo.topico}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.aoExcluir(estudo)
                    paraExcluir = null
                    escopo.launch { snackbarHostState.showMessage("Registro excluído") }
                }) { Text("Excluir") }
            },
            dismissButton = {
                TextButton(onClick = { paraExcluir = null }) { Text("Cancelar") }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LinhaFiltros(
    filtroAtual: FiltroRevisao,
    aoSelecionar: (FiltroRevisao) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FiltroRevisao.entries.forEach { filtro ->
            FilterChip(
                selected = filtro == filtroAtual,
                onClick = { aoSelecionar(filtro) },
                label = { Text(filtro.rotulo) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }
}

private suspend fun SnackbarHostState.showMessage(msg: String) {
    currentSnackbarData?.dismiss()
    showSnackbar(msg)
}
