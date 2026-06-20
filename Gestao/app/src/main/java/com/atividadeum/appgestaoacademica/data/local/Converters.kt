package com.atividadeum.appgestaoacademica.data.local

import androidx.room.TypeConverter
import com.atividadeum.appgestaoacademica.data.model.Categoria

/** Conversores de tipos não suportados nativamente pelo Room. */
class Converters {
    @TypeConverter
    fun categoriaToString(categoria: Categoria): String = categoria.name

    @TypeConverter
    fun stringToCategoria(nome: String): Categoria = Categoria.porNome(nome)
}
