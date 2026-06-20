package com.equipe.financas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.foundation.text.KeyboardOptions
import androidx.lifecycle.viewmodel.compose.viewModel
import com.equipe.financas.model.Despesa
import com.equipe.financas.ui.theme.AmareloAlerta
import com.equipe.financas.ui.theme.FinancasTheme
import com.equipe.financas.ui.theme.VerdePrimario
import com.equipe.financas.ui.theme.VermelhoPerigo
import java.text.NumberFormat
import java.util.Locale

private fun formatarMoeda(valor: Double): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(valor)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinancasScreen(viewModel: FinancasViewModel = viewModel()) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Finanças Pessoais") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            ResumoOrcamento(viewModel)
            Spacer(Modifier.height(16.dp))
            FormularioDespesa(viewModel)
            Spacer(Modifier.height(16.dp))
            ListaDespesas(viewModel)
        }
    }
}

@Composable
private fun ResumoOrcamento(viewModel: FinancasViewModel) {
    val total = viewModel.totalConsumido
    val saldo = viewModel.saldoRestante
    val percentual = viewModel.percentualUsado

    val corAlerta: Color = when {
        percentual > 1f -> VermelhoPerigo
        percentual >= 0.8f -> AmareloAlerta
        else -> VerdePrimario
    }
    val mensagemAlerta: String = when {
        percentual > 1f -> "⚠ Orçamento estourado! Você ultrapassou o teto."
        percentual >= 0.8f -> "⚠ Atenção: você já usou mais de 80% do orçamento."
        else -> "✓ Gastos sob controle."
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Teto orçamentário", style = MaterialTheme.typography.labelLarge)
                EditarTetoDialogLauncher(viewModel)
            }
            Text(
                formatarMoeda(viewModel.tetoOrcamentario),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { percentual.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                color = corAlerta,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Total consumido", style = MaterialTheme.typography.labelLarge)
                    Text(
                        formatarMoeda(total),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Saldo restante", style = MaterialTheme.typography.labelLarge)
                    Text(
                        formatarMoeda(saldo),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (saldo < 0) VermelhoPerigo else VerdePrimario
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                mensagemAlerta,
                style = MaterialTheme.typography.bodyLarge,
                color = corAlerta,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun EditarTetoDialogLauncher(viewModel: FinancasViewModel) {
    var mostrarDialog by remember { mutableStateOf(false) }
    TextButton(onClick = { mostrarDialog = true }) { Text("Editar teto") }

    if (mostrarDialog) {
        var texto by remember { mutableStateOf(TextFieldValue("")) }
        var erro by remember { mutableStateOf<String?>(null) }

        androidx.compose.material3.AlertDialog(
            onDismissRequest = { mostrarDialog = false },
            title = { Text("Definir teto orçamentário") },
            text = {
                OutlinedTextField(
                    value = texto,
                    onValueChange = { texto = it; erro = null },
                    label = { Text("Novo teto (R$)") },
                    singleLine = true,
                    isError = erro != null,
                    supportingText = { erro?.let { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    if (viewModel.atualizarTeto(texto.text)) {
                        mostrarDialog = false
                    } else {
                        erro = "Informe um valor válido maior que zero"
                    }
                }) { Text("Salvar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialog = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun FormularioDespesa(viewModel: FinancasViewModel) {
    var nome by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var erroNome by remember { mutableStateOf<String?>(null) }
    var erroValor by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                "Nova despesa",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it; erroNome = null },
                label = { Text("Nome da despesa") },
                placeholder = { Text("Ex.: Mercado, Aluguel...") },
                singleLine = true,
                isError = erroNome != null,
                supportingText = { erroNome?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it; erroValor = null },
                label = { Text("Valor (R$)") },
                placeholder = { Text("Ex.: 150,00") },
                singleLine = true,
                isError = erroValor != null,
                supportingText = { erroValor?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    when (val resultado = viewModel.cadastrarDespesa(nome, valor)) {
                        is ResultadoCadastro.Sucesso -> {
                            nome = ""
                            valor = ""
                            erroNome = null
                            erroValor = null
                        }
                        is ResultadoCadastro.Erro -> {
                            erroNome = resultado.erroNome
                            erroValor = resultado.erroValor
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("＋  Adicionar despesa")
            }
        }
    }
}

@Composable
private fun ListaDespesas(viewModel: FinancasViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Despesas (${viewModel.despesas.size})",
            style = MaterialTheme.typography.titleLarge
        )
        if (viewModel.despesas.isNotEmpty()) {
            OutlinedButton(onClick = { viewModel.limparDespesas() }) { Text("Limpar tudo") }
        }
    }

    Spacer(Modifier.height(8.dp))

    if (viewModel.despesas.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Nenhuma despesa cadastrada ainda.\nAdicione a primeira acima!",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.despesas, key = { it.id }) { despesa ->
                ItemDespesa(despesa = despesa, onRemover = { viewModel.removerDespesa(despesa) })
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ItemDespesa(despesa: Despesa, onRemover: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                despesa.nome,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                formatarMoeda(despesa.valor),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            TextButton(onClick = onRemover) {
                Text("Excluir", color = VermelhoPerigo, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FinancasScreenPreview() {
    FinancasTheme {
        FinancasScreen()
    }
}
