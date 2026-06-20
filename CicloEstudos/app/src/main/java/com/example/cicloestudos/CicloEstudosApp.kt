package com.example.cicloestudos

import android.app.Application
import com.example.cicloestudos.di.AppContainer
import com.example.cicloestudos.di.AppContainerImpl
import com.example.cicloestudos.notification.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/** Application: cria o container de dependências e o canal de notificações. */
class CicloEstudosApp : Application() {

    lateinit var container: AppContainer
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        container = AppContainerImpl(this)
        NotificationHelper.criarCanal(this)
        // Reinstalar o app apaga os alarmes; ao abrir, re-registramos os pendentes.
        appScope.launch { container.estudoRepository.reagendarPendentes() }
    }
}
