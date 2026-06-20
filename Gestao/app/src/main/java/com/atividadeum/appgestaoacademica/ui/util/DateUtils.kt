package com.atividadeum.appgestaoacademica.ui.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val localeBR = Locale.forLanguageTag("pt-BR")
private val formatoData = SimpleDateFormat("dd/MM/yyyy", localeBR)
private val formatoDataHora = SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", localeBR)

fun Long.formatarData(): String = formatoData.format(Date(this))

fun Long.formatarDataHora(): String = formatoDataHora.format(Date(this))
