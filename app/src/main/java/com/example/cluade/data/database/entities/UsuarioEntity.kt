package com.example.cluade.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(
    @PrimaryKey
    val email: String,
    val nombre: String,
    val passwordHash: String,
    val fechaRegistro: Long = System.currentTimeMillis(),
    val ultimoAcceso: Long = System.currentTimeMillis(),
    val fotoPerfil: String? = null,
    val notificacionesActivadas: Boolean = true,
    val idiomaPreferido: String = "es",
    val temaOscuro: Boolean = false
)
