package com.atividadeum.appgestaoacademica.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.atividadeum.appgestaoacademica.R
import com.atividadeum.appgestaoacademica.data.local.Evento
import com.atividadeum.appgestaoacademica.ui.components.EstadoVazio
import com.atividadeum.appgestaoacademica.ui.components.EventoCard
import com.atividadeum.appgestaoacademica.ui.components.FiltrosCategoria
import com.atividadeum.appgestaoacademica.viewmodel.EventosViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaEventosScreen(
    viewModel: EventosViewModel,
    onNovoEvento: () -> Unit,
    onEditarEvento: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var eventoParaExcluir by remember { mutableStateOf<Evento?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNovoEvento) {
                Icon(Icons.Default.Add, contentDescription = "Novo compromisso")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FiltrosCategoria(
                categoriaSelecionada = uiState.filtroCategoria,
                apenasFavoritos = uiState.apenasFavoritos,
                onSelecionarCategoria = viewModel::selecionarFiltroCategoria,
                onAlternarFavoritos = viewModel::alternarApenasFavoritos,
                modifier = Modifier.padding(top = 8.dp)
            )

            if (uiState.eventos.isEmpty()) {
                EstadoVazio(
                    mensagem = if (uiState.totalCadastrados == 0)
                        "Nenhum item cadastrado ainda"
                    else
                        "Nenhum compromisso para este filtro"
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.eventos, key = { it.id }) { evento ->
                        EventoCard(
                            evento = evento,
                            onClick = { onEditarEvento(evento.id) },
                            onAlternarFavorito = { viewModel.alternarFavorito(evento) },
                            onExcluir = { eventoParaExcluir = evento }
                        )
                    }
                }
            }
        }
    }

    eventoParaExcluir?.let { evento ->
        AlertDialog(
            onDismissRequest = { eventoParaExcluir = null },
            title = { Text("Excluir compromisso") },
            text = { Text("Deseja realmente excluir \"${evento.titulo}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.excluir(evento)
                    eventoParaExcluir = null
                    scope.launch { snackbarHostState.showSnackbar("Compromisso excluído") }
                }) { Text("Excluir") }
            },
            dismissButton = {
                TextButton(onClick = { eventoParaExcluir = null }) { Text("Cancelar") }
            }
        )
    }
}
