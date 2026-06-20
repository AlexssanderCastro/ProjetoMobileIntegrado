package com.atividadeum.appgestaoacademica.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.atividadeum.appgestaoacademica.data.model.Categoria
import com.atividadeum.appgestaoacademica.ui.util.formatarData
import com.atividadeum.appgestaoacademica.viewmodel.CadastroViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroEventoScreen(
    viewModel: CadastroViewModel,
    eventoId: Long,
    onVoltar: () -> Unit,
    onSalvo: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(eventoId) { viewModel.carregar(eventoId) }

    LaunchedEffect(uiState.salvo) {
        if (uiState.salvo) onSalvo()
    }

    var categoriaExpandida by remember { mutableStateOf(false) }
    var mostrarDatePicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (uiState.editando) "Editar compromisso" else "Novo compromisso",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ---- Título ----
            OutlinedTextField(
                value = uiState.titulo,
                onValueChange = viewModel::onTituloChange,
                label = { Text("Título") },
                singleLine = true,
                isError = uiState.tituloErro != null,
                supportingText = uiState.tituloErro?.let {
                    { Text(it, color = MaterialTheme.colorScheme.error) }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // ---- Categoria ----
            ExposedDropdownMenuBox(
                expanded = categoriaExpandida,
                onExpandedChange = { categoriaExpandida = it }
            ) {
                OutlinedTextField(
                    value = uiState.categoria.rotulo,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Categoria") },
                    leadingIcon = { Icon(uiState.categoria.icone, contentDescription = null) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoriaExpandida)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                )
                ExposedDropdownMenu(
                    expanded = categoriaExpandida,
                    onDismissRequest = { categoriaExpandida = false }
                ) {
                    Categoria.entries.forEach { categoria ->
                        DropdownMenuItem(
                            text = { Text(categoria.rotulo) },
                            leadingIcon = { Icon(categoria.icone, contentDescription = null) },
                            onClick = {
                                viewModel.onCategoriaChange(categoria)
                                categoriaExpandida = false
                            }
                        )
                    }
                }
            }

            // ---- Data ----
            OutlinedTextField(
                value = uiState.dataHora.formatarData(),
                onValueChange = {},
                readOnly = true,
                label = { Text("Data") },
                trailingIcon = {
                    IconButton(onClick = { mostrarDatePicker = true }) {
                        Icon(Icons.Filled.CalendarMonth, contentDescription = "Escolher data")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // ---- Descrição ----
            OutlinedTextField(
                value = uiState.descricao,
                onValueChange = viewModel::onDescricaoChange,
                label = { Text("Descrição") },
                isError = uiState.descricaoErro != null,
                supportingText = uiState.descricaoErro?.let {
                    { Text(it, color = MaterialTheme.colorScheme.error) }
                },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )

            // ---- Favorito ----
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Marcar como favorito", style = MaterialTheme.typography.bodyLarge)
                Switch(
                    checked = uiState.favorito,
                    onCheckedChange = viewModel::onFavoritoChange
                )
            }

            // ---- Salvar ----
            Button(
                onClick = viewModel::salvar,
                enabled = uiState.formularioValido,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }

    if (mostrarDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = uiState.dataHora)
        DatePickerDialog(
            onDismissRequest = { mostrarDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let(viewModel::onDataChange)
                    mostrarDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDatePicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
