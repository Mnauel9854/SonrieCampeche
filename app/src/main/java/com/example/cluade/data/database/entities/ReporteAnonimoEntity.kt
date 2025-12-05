package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes_anonimos")
data class ReporteAnonimoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val codigoAnonimo: String, // Código único para seguimiento anónimo (ej: "AN-1234-5678")
    val nivelUrgencia: String, // "BAJA", "MEDIA", "ALTA", "CRITICA"
    val categoria: String, // "ANSIEDAD", "DEPRESION", "CRISIS", "VIOLENCIA", "OTRO"
    val descripcion: String,
    val edad: Int? = null,
    val genero: String? = null, // "PREFIERO_NO_DECIR", "MASCULINO", "FEMENINO", "OTRO"
    val estado: String, // "NUEVO", "EN_REVISION", "ATENDIDO", "CERRADO"
    val fechaCreacion: Long = System.currentTimeMillis(),
    val fechaAtencion: Long? = null,
    val psicologoAsignado: String? = null,
    val respuestaPsicologo: String? = null,
    val recomendaciones: String? = null
)
