package com.example.cicloestudos.notification

import com.example.cicloestudos.data.local.EstudoEntity

/** Abstrai o agendamento das notificações de revisão (implementado via AlarmManager). */
interface RevisaoScheduler {
    fun agendar(estudo: EstudoEntity)
    fun cancelar(id: Long)
}
