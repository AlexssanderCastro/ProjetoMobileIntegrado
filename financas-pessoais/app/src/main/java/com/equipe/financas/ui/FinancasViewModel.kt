package com.equipe.financas.ui

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.equipe.financas.model.Despesa

sealed interface ResultadoCadastro {
    data object Sucesso : ResultadoCadastro
    data class Erro(val erroNome: String?, val erroValor: String?) : ResultadoCadastro
}

class FinancasViewModel : ViewModel() {

    private val _despesas = mutableStateListOf<Despesa>()
    val despesas: List<Despesa> get() = _despesas

    var tetoOrcamentario by mutableStateOf(1000.0)
        private set

    val totalConsumido: Double by derivedStateOf { _despesas.sumOf { it.valor } }

    val saldoRestante: Double by derivedStateOf { tetoOrcamentario - totalConsumido }

    val percentualUsado: Float by derivedStateOf {
        if (tetoOrcamentario <= 0.0) 0f else (totalConsumido / tetoOrcamentario).toFloat()
    }

    private var proximoId = 1L

    fun cadastrarDespesa(nomeRaw: String, valorRaw: String): ResultadoCadastro {
        val nome = nomeRaw.trim()
        val valor = parseValor(valorRaw)

        val erroNome = if (nome.isEmpty()) "Informe o nome da despesa" else null
        val erroValor = when {
            valorRaw.isBlank() -> "Informe o valor"
            valor == null -> "Valor inválido (use apenas números)"
            valor <= 0.0 -> "O valor deve ser maior que zero"
            else -> null
        }

        if (erroNome != null || erroValor != null) {
            return ResultadoCadastro.Erro(erroNome, erroValor)
        }

        _despesas.add(Despesa(id = proximoId++, nome = nome, valor = valor!!))
        return ResultadoCadastro.Sucesso
    }

    fun removerDespesa(despesa: Despesa) {
        _despesas.remove(despesa)
    }

    fun limparDespesas() {
        _despesas.clear()
    }

    fun atualizarTeto(valorRaw: String): Boolean {
        val valor = parseValor(valorRaw)
        if (valor == null || valor <= 0.0) return false
        tetoOrcamentario = valor
        return true
    }

    private fun parseValor(raw: String): Double? {
        val limpo = raw.trim().replace("R$", "").replace(" ", "")
        val normalizado = if (limpo.contains(",")) {
            limpo.replace(".", "").replace(",", ".")
        } else {
            limpo
        }
        return normalizado.toDoubleOrNull()
    }
}
