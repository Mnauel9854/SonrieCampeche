package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "publicaciones",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["email"],
            childColumns = ["autorEmail"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("autorEmail"), Index("fecha")]
)
data class PublicacionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val autorEmail: String,
    val autorNombre: String,
    val contenido: String,
    val fecha: Long,
    val estadoAnimo: String,
    val likes: Int = 0,
    val likedByCurrentUser: Boolean = false
)
