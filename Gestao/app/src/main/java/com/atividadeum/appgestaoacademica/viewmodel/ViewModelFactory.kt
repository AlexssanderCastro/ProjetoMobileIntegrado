package com.atividadeum.appgestaoacademica.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.atividadeum.appgestaoacademica.data.local.AppDatabase
import com.atividadeum.appgestaoacademica.data.repository.EventoRepository
import com.atividadeum.appgestaoacademica.data.repository.EventoRepositoryImpl

/**
 * Fábrica simples (sem libs de DI) que constrói os ViewModels já com o repositório
 * apoiado no Room. Mantém a UI desacoplada da camada de dados.
 */
class ViewModelFactory(context: Context) : ViewModelProvider.Factory {

    private val repository: EventoRepository =
        EventoRepositoryImpl(AppDatabase.obter(context).eventoDao())

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(EventosViewModel::class.java) ->
            EventosViewModel(repository) as T
        modelClass.isAssignableFrom(CadastroViewModel::class.java) ->
            CadastroViewModel(repository) as T
        else -> throw IllegalArgumentException("ViewModel desconhecido: ${modelClass.name}")
    }
}
