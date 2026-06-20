package com.example.cicloestudos.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import com.example.cicloestudos.data.local.EstudoEntity
import com.example.cicloestudos.util.DateUtils

/**
 * Agenda/cancela a notificação de revisão usando [AlarmManager].
 *
 * Usa `setExactAndAllowWhileIdle` para disparar no horário exato mesmo em Doze e com
 * o app fechado. Caso o alarme exato não esteja disponível (permissão revogada),
 * cai para um alarme inexato que ainda acorda o dispositivo.
 */
class AlarmRevisaoScheduler(context: Context) : RevisaoScheduler {

    private val appContext = context.applicationContext
    private val alarmManager = appContext.getSystemService(AlarmManager::class.java)

    override fun agendar(estudo: EstudoEntity) {
        val disparo = estudo.dataRevisao
        val agora = System.currentTimeMillis()
        if (disparo <= agora) {
            Log.w(TAG, "NÃO agendado id=${estudo.id}: horário no passado (${DateUtils.formatarDataHora(disparo)})")
            return
        }

        val pending = pendingIntent(estudo.id, estudo.disciplina, estudo.topico)
        val exato = podeAgendarExato()
        if (exato) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, disparo, pending)
        } else {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, disparo, pending)
        }
        val minutos = (disparo - agora) / 60_000
        Log.d(TAG, "AGENDADO id=${estudo.id} para ${DateUtils.formatarDataHora(disparo)} (~$minutos min) exato=$exato")
    }

    override fun cancelar(id: Long) {
        Log.d(TAG, "cancelar id=$id")
        alarmManager.cancel(pendingIntent(id, null, null))
    }

    private fun podeAgendarExato(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()

    /**
     * O PendingIntent é identificado pelo requestCode (id do estudo) + componente, então
     * o intent de cancelamento "casa" com o de agendamento mesmo sem os extras.
     */
    private fun pendingIntent(id: Long, disciplina: String?, topico: String?): PendingIntent {
        val intent = Intent(appContext, RevisaoAlarmReceiver::class.java).apply {
            putExtra(RevisaoAlarmReceiver.EXTRA_ID, id)
            disciplina?.let { putExtra(RevisaoAlarmReceiver.EXTRA_DISCIPLINA, it) }
            topico?.let { putExtra(RevisaoAlarmReceiver.EXTRA_TOPICO, it) }
        }
        return PendingIntent.getBroadcast(
            appContext,
            id.toInt(),
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
    }

    companion object {
        private const val TAG = "RevisaoNotif"
    }
}
