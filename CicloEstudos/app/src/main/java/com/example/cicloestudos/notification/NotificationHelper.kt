package com.example.cicloestudos.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.cicloestudos.MainActivity
import com.example.cicloestudos.R

/** Centraliza a criação do canal e o disparo das notificações locais de revisão. */
object NotificationHelper {

    const val CHANNEL_ID = "canal_revisoes"
    private const val CHANNEL_NOME = "Revisões de estudo"
    private const val CHANNEL_DESC = "Lembretes do cronograma de revisões"

    fun criarCanal(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NOME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply { description = CHANNEL_DESC }
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(canal)
        }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun notificarRevisao(context: Context, id: Int, disciplina: String, topico: String) {
        if (!temPermissao(context)) {
            Log.w("RevisaoNotif", "Notificação BLOQUEADA: POST_NOTIFICATIONS não concedida")
            return
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pending = PendingIntent.getActivity(
            context,
            id,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notificacao = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notificacao)
            .setContentTitle("Hora de revisar: $disciplina")
            .setContentText(topico)
            .setStyle(NotificationCompat.BigTextStyle().bigText(topico))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        NotificationManagerCompat.from(context).notify(id, notificacao)
        Log.d("RevisaoNotif", "Notificação EXIBIDA id=$id")
    }

    private fun temPermissao(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return true
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED
    }
}
