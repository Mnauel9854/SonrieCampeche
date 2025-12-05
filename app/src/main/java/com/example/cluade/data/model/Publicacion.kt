package com.example.cluade.data.model

data class Publicacion(
    val id: String = java.util.UUID.randomUUID().toString(),
    val autorId: String,
    val autorNombre: String,
    val avatarEmoji: String,
    val fecha: Long = System.currentTimeMillis(),
    val contenido: String,
    val estadoAnimo: EstadoAnimo?,
    var likes: Int = 0,
    val likedBy: MutableList<String> = mutableListOf()
) {
    fun getTiempoTranscurrido(): String {
        val ahora = System.currentTimeMillis()
        val diff = ahora - fecha
        val minutos = diff / 60000
        val horas = diff / 3600000
        val dias = diff / 86400000

        return when {
            minutos < 1 -> "Ahora"
            minutos < 60 -> "Hace $minutos min"
            horas < 24 -> "Hace $horas h"
            dias == 1L -> "Hace 1 día"
            else -> "Hace $dias días"
        }
    }
}
