package com.example.cicloestudos.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.cicloestudos.CicloEstudosApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Reagenda as notificações de revisão após o aparelho reiniciar — os alarmes do
 * [android.app.AlarmManager] são apagados no boot.
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val repositorio = (context.applicationContext as CicloEstudosApp).container.estudoRepository
        val resultado = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                repositorio.reagendarPendentes()
            } finally {
                resultado.finish()
            }
        }
    }
}
