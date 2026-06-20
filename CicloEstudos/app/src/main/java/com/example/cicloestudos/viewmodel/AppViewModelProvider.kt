package com.example.cicloestudos.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cicloestudos.CicloEstudosApp

/** Factory que fornece os ViewModels com suas dependências (repositório, SavedStateHandle). */
object AppViewModelProvider {

    val Factory = viewModelFactory {
        initializer {
            EstudosViewModel(cicloApp().container.estudoRepository)
        }
        initializer {
            CadastroViewModel(
                repositorio = cicloApp().container.estudoRepository,
                savedStateHandle = createSavedStateHandle()
            )
        }
    }
}

private fun CreationExtras.cicloApp(): CicloEstudosApp =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as CicloEstudosApp
