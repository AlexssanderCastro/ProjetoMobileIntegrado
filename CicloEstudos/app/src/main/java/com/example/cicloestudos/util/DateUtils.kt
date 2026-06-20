package com.example.cicloestudos.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

/**
 * Utilitários de data/hora.
 *
 * Observação: o Material 3 [androidx.compose.material3.DatePicker] trabalha em UTC,
 * enquanto o app armazena os horários no fuso local. As funções abaixo convertem
 * entre os dois mundos para evitar erros de "um dia a mais/menos".
 */
object DateUtils {

    private val ptBR = Locale.forLanguageTag("pt-BR")
    private val fmtData = SimpleDateFormat("dd/MM/yyyy", ptBR)
    private val fmtDataHora = SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", ptBR)
    private val fmtHora = SimpleDateFormat("HH:mm", ptBR)

    fun formatarData(millis: Long): String = fmtData.format(millis)

    fun formatarDataHora(millis: Long): String = fmtDataHora.format(millis)

    fun formatarHora(millis: Long): String = fmtHora.format(millis)

    fun horaMinutoDe(millis: Long): Pair<Int, Int> {
        val c = Calendar.getInstance().apply { timeInMillis = millis }
        return c.get(Calendar.HOUR_OF_DAY) to c.get(Calendar.MINUTE)
    }

    fun mesmoDia(a: Long, b: Long): Boolean {
        val ca = Calendar.getInstance().apply { timeInMillis = a }
        val cb = Calendar.getInstance().apply { timeInMillis = b }
        return ca.get(Calendar.YEAR) == cb.get(Calendar.YEAR) &&
            ca.get(Calendar.DAY_OF_YEAR) == cb.get(Calendar.DAY_OF_YEAR)
    }

    fun localParaDatePickerUtc(localMillis: Long): Long {
        val local = Calendar.getInstance().apply { timeInMillis = localMillis }
        return Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            clear()
            set(
                local.get(Calendar.YEAR),
                local.get(Calendar.MONTH),
                local.get(Calendar.DAY_OF_MONTH)
            )
        }.timeInMillis
    }

    fun combinarDataHora(dataUtcMillis: Long, hora: Int, minuto: Int): Long {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = dataUtcMillis }
        return Calendar.getInstance().apply {
            clear()
            set(
                utc.get(Calendar.YEAR),
                utc.get(Calendar.MONTH),
                utc.get(Calendar.DAY_OF_MONTH),
                hora,
                minuto,
                0
            )
        }.timeInMillis
    }
}
