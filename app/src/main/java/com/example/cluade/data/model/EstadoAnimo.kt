package com.example.cluade.data.model

import androidx.compose.ui.graphics.Color
import com.example.cluade.ui.theme.EmotionAnxious
import com.example.cluade.ui.theme.EmotionHappy
import com.example.cluade.ui.theme.EmotionNeutral
import com.example.cluade.ui.theme.EmotionSad

enum class EstadoAnimo(
    val emoji: String,
    val titulo: String,
    val color: Color
) {
    BIEN("😊", "Bien", EmotionHappy),
    NORMAL("😐", "Normal", EmotionNeutral),
    TRISTE("😢", "Triste", EmotionSad),
    ANSIOSO("😰", "Ansioso", EmotionAnxious);

    companion object {
        fun getTips(estado: EstadoAnimo): List<String> {
            return when (estado) {
                BIEN -> listOf(
                    "¡Excelente! Aprovecha este momento para hacer algo que te apasione.",
                    "Tu energía positiva puede inspirar a otros. Comparte tu alegría.",
                    "Practica la gratitud: escribe tres cosas buenas que te pasaron hoy.",
                    "Es un buen momento para planificar nuevas metas y proyectos."
                )
                NORMAL -> listOf(
                    "Un día normal también es valioso. Disfruta la calma.",
                    "Prueba algo nuevo hoy, una pequeña aventura puede alegrar tu día.",
                    "La rutina está bien, pero añade un toque especial: una llamada a un amigo o tu música favorita.",
                    "Conecta con la naturaleza, aunque sea por unos minutos."
                )
                TRISTE -> listOf(
                    "Es válido sentirse triste. Permítete sentir y no juzgues tus emociones.",
                    "Habla con alguien de confianza sobre lo que sientes.",
                    "Haz algo pequeño que normalmente te guste: una película, un libro, o tu comida favorita.",
                    "Recuerda: esto es temporal. Los días mejores vendrán."
                )
                ANSIOSO -> listOf(
                    "Respira profundo: inhala 4 segundos, sostén 4, exhala 6.",
                    "Identifica qué te causa ansiedad y escríbelo. Verlo en papel ayuda.",
                    "Practica el grounding: nombra 5 cosas que ves, 4 que tocas, 3 que escuchas.",
                    "Muévete: una caminata corta o estiramientos pueden ayudar a liberar tensión."
                )
            }
        }
    }
}
