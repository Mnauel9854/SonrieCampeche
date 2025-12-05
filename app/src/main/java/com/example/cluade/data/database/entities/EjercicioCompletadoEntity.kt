package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ejercicios_completados",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["email"],
            childColumns = ["usuarioEmail"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("usuarioEmail"), Index("fecha")]
)
data class EjercicioCompletadoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val usuarioEmail: String,
    val nombreEjercicio: String,
    val tipoEjercicio: String,
    val fecha: Long,
    val duracionMinutos: Int,
    val completado: Boolean = true
)
