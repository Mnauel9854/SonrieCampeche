package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "citas",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["email"],
            childColumns = ["usuarioEmail"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = PsicologoEntity::class,
            parentColumns = ["id"],
            childColumns = ["psicologoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("usuarioEmail"), Index("psicologoId"), Index("fechaHora")]
)
data class CitaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val usuarioEmail: String,
    val usuarioNombre: String,
    val psicologoId: Long,
    val psicologoNombre: String,
    val fechaHora: Long,
    val duracionMinutos: Int = 60,
    val motivo: String,
    val estado: String, // "PENDIENTE", "CONFIRMADA", "COMPLETADA", "CANCELADA"
    val modalidad: String, // "PRESENCIAL", "VIDEOLLAMADA", "TELEFONO"
    val notas: String? = null,
    val fechaCreacion: Long = System.currentTimeMillis()
)
