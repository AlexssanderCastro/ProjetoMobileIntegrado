package com.example.cicloestudos.di

import android.content.Context
import com.example.cicloestudos.data.local.AppDatabase
import com.example.cicloestudos.data.repository.EstudoRepository
import com.example.cicloestudos.data.repository.EstudoRepositoryImpl
import com.example.cicloestudos.notification.AlarmRevisaoScheduler
import com.example.cicloestudos.notification.RevisaoScheduler

/** Injeção de dependências manual (sem Hilt), exposta pela Application. */
interface AppContainer {
    val estudoRepository: EstudoRepository
}

class AppContainerImpl(context: Context) : AppContainer {

    private val appContext = context.applicationContext

    private val scheduler: RevisaoScheduler by lazy {
        AlarmRevisaoScheduler(appContext)
    }

    override val estudoRepository: EstudoRepository by lazy {
        EstudoRepositoryImpl(
            dao = AppDatabase.getDatabase(appContext).estudoDao(),
            scheduler = scheduler
        )
    }
}
