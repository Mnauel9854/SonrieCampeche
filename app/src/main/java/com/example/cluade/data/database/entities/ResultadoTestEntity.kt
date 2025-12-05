package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "resultados_test",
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
data class ResultadoTestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val usuarioEmail: String,
    val nombreTest: String,
    val fecha: Long,
    val puntuacion: Int,
    val nivel: String, // "BAJO", "MEDIO", "ALTO", "MUY_ALTO"
    val respuestas: String // JSON string de las respuestas
)
