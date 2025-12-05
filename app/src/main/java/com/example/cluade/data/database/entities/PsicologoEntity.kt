package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "psicologos")
data class PsicologoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val email: String,
    val telefono: String,
    val especialidad: String,
    val cedulaProfesional: String,
    val ubicacion: String,
    val horarioAtencion: String,
    val tarifa: String,
    val fotoPerfil: String? = null,
    val calificacion: Float = 0f,
    val numeroResenas: Int = 0,
    val disponible: Boolean = true,
    val biografia: String? = null
)
