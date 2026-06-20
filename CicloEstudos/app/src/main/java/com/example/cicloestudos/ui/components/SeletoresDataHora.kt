package com.example.cicloestudos.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.window.DialogProperties

/**
 * Campo somente-leitura que abre um seletor ao ser tocado. Um Box transparente por
 * cima do [OutlinedTextField] garante o clique de forma confiável.
 */
@Composable
fun CampoSelecao(
    label: String,
    valor: String,
    icone: ImageVector,
    erro: String? = null,
    aoClicar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = valor,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            leadingIcon = { Icon(icone, contentDescription = null) },
            isError = erro != null,
            supportingText = erro?.let { { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable(onClick = aoClicar)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeletorData(
    dataInicialUtc: Long,
    aoConfirmar: (Long) -> Unit,
    aoDispensar: () -> Unit
) {
    val state = rememberDatePickerState(initialSelectedDateMillis = dataInicialUtc)
    DatePickerDialog(
        onDismissRequest = aoDispensar,
        confirmButton = {
            TextButton(
                onClick = { state.selectedDateMillis?.let(aoConfirmar) },
                enabled = state.selectedDateMillis != null
            ) { Text("OK") }
        },
        dismissButton = {
            TextButton(onClick = aoDispensar) { Text("Cancelar") }
        }
    ) {
        DatePicker(state = state)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeletorHora(
    horaInicial: Int,
    minutoInicial: Int,
    aoConfirmar: (Int, Int) -> Unit,
    aoDispensar: () -> Unit
) {
    val state = rememberTimePickerState(
        initialHour = horaInicial,
        initialMinute = minutoInicial,
        is24Hour = true
    )
    androidx.compose.material3.AlertDialog(
        onDismissRequest = aoDispensar,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        confirmButton = {
            TextButton(onClick = { aoConfirmar(state.hour, state.minute) }) { Text("OK") }
        },
        dismissButton = {
            TextButton(onClick = aoDispensar) { Text("Cancelar") }
        },
        title = { Text("Hora da revisão") },
        text = { TimePicker(state = state) }
    )
}
