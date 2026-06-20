package com.example.cicloestudos.notification

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.annotation.RequiresPermission

/**
 * Recebe o alarme disparado pelo [android.app.AlarmManager] no horário da revisão e
 * exibe a notificação. Funciona mesmo com o app fechado: o sistema entrega o
 * broadcast e reinicia o processo se necessário.
 */
class RevisaoAlarmReceiver : BroadcastReceiver() {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getLongExtra(EXTRA_ID, 0L)
        val disciplina = intent.getStringExtra(EXTRA_DISCIPLINA) ?: return
        val topico = intent.getStringExtra(EXTRA_TOPICO).orEmpty()

        Log.d("RevisaoNotif", "ALARME DISPAROU id=$id disciplina=$disciplina")

        NotificationHelper.notificarRevisao(
            context = context,
            id = id.toInt(),
            disciplina = disciplina,
            topico = topico
        )
    }

    companion object {
        const val EXTRA_ID = "estudo_id"
        const val EXTRA_DISCIPLINA = "disciplina"
        const val EXTRA_TOPICO = "topico"
    }
}
