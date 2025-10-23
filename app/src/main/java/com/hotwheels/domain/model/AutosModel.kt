package com.hotwheels.domain.model

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "autos_table")
data class AutosModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val nombrePersonalizado: String,
    val imagen: String
) {
    // 1. Añade un constructor secundario vacío.
    //    Room lo necesita para poder crear la instancia inicial.
    //    @JvmOverloads también ayuda a la interoperabilidad.
    @JvmOverloads
    constructor() : this(0, "", "")

    // 2. Mueve el campo 'errores' fuera del constructor primario.
    //    Ahora es solo una propiedad de la clase que Room ignorará por completo.
    @Ignore
    val errores: AutosErrores = AutosErrores()
}

// La clase AutosErrores no necesita cambios
data class AutosErrores(
    val nombrePersonalizado: String? = null,
    val imagen: String? = null
)
