package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "registros_diarios",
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
data class RegistroDiarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val usuarioEmail: String,
    val fecha: Long,
    val estadoAnimo: String, // "BIEN", "NORMAL", "TRISTE", "ANSIOSO"
    val nota: String? = null,
    val ejerciciosRealizados: Int = 0
)
