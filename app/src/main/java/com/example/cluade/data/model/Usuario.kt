package com.example.cluade.data.model

data class Usuario(
    val nombre: String = "",
    val email: String = "",
    val fechaRegistro: Long = System.currentTimeMillis(),
    val fotoPerfil: String? = null
) {
    // Mantener compatibilidad con código existente
    val id: String
        get() = email
}
