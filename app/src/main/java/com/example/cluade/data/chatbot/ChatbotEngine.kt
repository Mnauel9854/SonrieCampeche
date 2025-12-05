package com.example.cluade.data.chatbot

import com.example.cluade.data.model.EstadoAnimo

object ChatbotEngine {

    private val saludos = listOf(
        "hola", "buenos días", "buenas tardes", "buenas noches", "hey", "qué tal"
    )

    private val palabrasAnsiedad = listOf(
        "ansiedad", "ansioso", "nervioso", "preocupado", "estresado", "pánico", "miedo"
    )

    private val palabrasTristeza = listOf(
        "triste", "deprimido", "solo", "vacío", "melancólico", "desanimado"
    )

    private val palabrasPositivas = listOf(
        "feliz", "bien", "contento", "alegre", "genial", "excelente", "fantástico"
    )

    private val palabrasAyuda = listOf(
        "ayuda", "consejo", "qué hago", "necesito", "cómo puedo"
    )

    fun generarRespuesta(
        mensaje: String,
        estadoAnimoActual: EstadoAnimo?,
        historialMensajes: List<String>
    ): String {
        val mensajeLower = mensaje.lowercase()

        // Detectar saludo
        if (saludos.any { mensajeLower.contains(it) }) {
            return responderSaludo(estadoAnimoActual)
        }

        // Detectar ansiedad
        if (palabrasAnsiedad.any { mensajeLower.contains(it) }) {
            return responderAnsiedad()
        }

        // Detectar tristeza
        if (palabrasTristeza.any { mensajeLower.contains(it) }) {
            return responderTristeza()
        }

        // Detectar positividad
        if (palabrasPositivas.any { mensajeLower.contains(it) }) {
            return responderPositivo()
        }

        // Detectar solicitud de ayuda
        if (palabrasAyuda.any { mensajeLower.contains(it) }) {
            return responderPeticionAyuda(estadoAnimoActual)
        }

        // Detectar preguntas
        if (mensajeLower.contains("?") || mensajeLower.startsWith("por qué") ||
            mensajeLower.startsWith("cómo") || mensajeLower.startsWith("cuándo")) {
            return responderPregunta(mensajeLower)
        }

        // Respuesta empática general
        return respuestaEmpaticaGeneral(estadoAnimoActual)
    }

    private fun responderSaludo(estadoAnimo: EstadoAnimo?): String {
        val respuestas = listOf(
            "¡Hola! Me alegra verte por aquí. ¿Cómo te sientes hoy?",
            "¡Hola! Estoy aquí para escucharte. ¿Qué tal va tu día?",
            "¡Hola! Es bueno saber de ti. Cuéntame, ¿cómo te encuentras?",
            "¡Hey! Bienvenido de nuevo. ¿Hay algo en tu mente que quieras compartir?"
        )

        return when (estadoAnimo) {
            EstadoAnimo.BIEN -> "¡Hola! Veo que seleccionaste que te sientes bien. ¡Eso es maravilloso! ¿Qué te gustaría hablar hoy?"
            EstadoAnimo.ANSIOSO -> "Hola. Noté que indicaste sentirte ansioso. Estoy aquí para ayudarte. ¿Quieres hablar sobre lo que te preocupa?"
            EstadoAnimo.TRISTE -> "Hola. Vi que te sientes triste. Está bien sentirse así a veces. Estoy aquí para escucharte."
            EstadoAnimo.NORMAL -> "¡Hola! Veo que te sientes normal. ¿Hay algo específico en lo que pueda ayudarte?"
            null -> respuestas.random()
        }
    }

    private fun responderAnsiedad(): String {
        val respuestas = listOf(
            "Entiendo que te sientas ansioso. Es una emoción muy común. ¿Has intentado la técnica de respiración 4-7-8? Inhala por 4 segundos, sostén por 7, y exhala por 8. Puede ayudarte a calmarte.",
            "La ansiedad puede ser muy abrumadora. Recuerda que es temporal. Intenta el ejercicio de grounding: nombra 5 cosas que ves, 4 que tocas, 3 que escuchas, 2 que hueles y 1 que saboreas.",
            "Siento que estés pasando por esto. La ansiedad es la forma en que tu cuerpo responde a situaciones estresantes. ¿Puedes identificar qué la está causando ahora?",
            "Te entiendo. Cuando sientas ansiedad, trata de salir a caminar unos minutos. El movimiento ayuda a liberar tensión. ¿Has probado esta técnica?",
            "La ansiedad es difícil, pero puedes manejarla. Intenta escribir tus preocupaciones en papel. A veces, verlas escritas ayuda a procesarlas mejor."
        )
        return respuestas.random()
    }

    private fun responderTristeza(): String {
        val respuestas = listOf(
            "Lamento que te sientas así. Es válido y está bien sentir tristeza. No tienes que enfrentarlo solo. ¿Hay algo específico que te esté afectando?",
            "La tristeza es parte de la experiencia humana. Permítete sentir, no juzgues tus emociones. ¿Has hablado con alguien cercano sobre cómo te sientes?",
            "Entiendo que estés pasando por un momento difícil. Recuerda: esto es temporal. Los días mejores vendrán. ¿Qué solía hacerte sentir mejor en el pasado?",
            "Siento que estés triste. A veces, hacer algo pequeño que normalmente disfrutas puede ayudar, aunque no tengas ganas. ¿Hay alguna actividad que te gustaría intentar?",
            "Te escucho. La tristeza puede sentirse pesada. Recuerda ser amable contigo mismo. ¿Hay alguien de confianza con quien puedas hablar?"
        )
        return respuestas.random()
    }

    private fun responderPositivo(): String {
        val respuestas = listOf(
            "¡Qué alegría escuchar eso! Es maravilloso que te sientas bien. Aprovecha esta energía positiva para hacer algo que disfrutes.",
            "¡Me encanta! Es genial cuando las cosas van bien. ¿Qué te ha puesto de tan buen humor?",
            "¡Excelente! Tu energía positiva es contagiosa. Sigue así y comparte tu alegría con otros.",
            "¡Fantástico! Los momentos buenos son para celebrar. ¿Hay algo específico que haya mejorado tu día?",
            "¡Me alegra mucho! Mantén esta actitud positiva. Es un gran momento para planificar nuevas metas o proyectos."
        )
        return respuestas.random()
    }

    private fun responderPeticionAyuda(estadoAnimo: EstadoAnimo?): String {
        return when (estadoAnimo) {
            EstadoAnimo.ANSIOSO -> "Por supuesto que puedo ayudarte. Para la ansiedad, te recomiendo: 1) Practica respiración profunda, 2) Identifica qué la causa, 3) Habla con alguien de confianza, 4) Considera consultar con un profesional. ¿Cuál de estas opciones te gustaría explorar?"
            EstadoAnimo.TRISTE -> "Estoy aquí para ti. Para la tristeza, te sugiero: 1) No te aísles, busca compañía, 2) Haz pequeñas actividades que disfrutas, 3) Habla sobre tus sentimientos, 4) Si persiste, considera ayuda profesional. ¿Qué te parece más accesible ahora?"
            EstadoAnimo.BIEN -> "Me alegra que quieras seguir mejorando. Te recomiendo: 1) Mantén tus hábitos saludables, 2) Practica gratitud diariamente, 3) Ayuda a otros con tu energía positiva, 4) Establece nuevas metas. ¿En qué área quieres enfocarte?"
            else -> "Claro, estoy aquí para ayudarte. ¿Podrías contarme más sobre qué tipo de ayuda necesitas? Estoy preparado para escucharte y ofrecerte sugerencias."
        }
    }

    private fun responderPregunta(pregunta: String): String {
        return when {
            pregunta.contains("por qué") -> "Esa es una buena pregunta. Las emociones son complejas. A menudo son resultado de múltiples factores: nuestro pasado, situación actual, química cerebral y entorno. ¿Quieres explorar algún aspecto específico?"
            pregunta.contains("cómo") -> "Es importante abordar esto paso a paso. Primero, identifica qué necesitas mejorar. Luego, establece pequeñas metas alcanzables. La consistencia es clave. ¿Hay algo específico que quieras mejorar?"
            pregunta.contains("cuándo") -> "El tiempo de cada persona es diferente. Lo importante es dar pasos, aunque sean pequeños, en la dirección correcta. El progreso no siempre es lineal. ¿Estás tomando acciones hacia tu bienestar?"
            else -> "Esa es una pregunta importante. Para poder ayudarte mejor, ¿podrías compartir más detalles sobre lo que te preocupa?"
        }
    }

    private fun respuestaEmpaticaGeneral(estadoAnimo: EstadoAnimo?): String {
        val respuestas = listOf(
            "Gracias por compartir eso conmigo. Estoy aquí para escucharte. ¿Hay algo más que quieras hablar?",
            "Te escucho y valido lo que sientes. Tus emociones son importantes. ¿Cómo puedo apoyarte mejor?",
            "Entiendo. A veces solo necesitamos expresar lo que sentimos. Estoy aquí para ti. ¿Quieres hablar más sobre esto?",
            "Aprecio que confíes en mí para compartir esto. Recuerda que no estás solo. ¿Hay algo específico en lo que pueda ayudarte?",
            "Es valiente de tu parte hablar sobre cómo te sientes. ¿Qué te ha llevado a sentirte así?"
        )
        return respuestas.random()
    }

    fun generarPreguntaSeguimiento(contexto: String): String {
        val preguntas = listOf(
            "¿Cómo ha sido tu día hasta ahora?",
            "¿Hay algo en particular que esté en tu mente?",
            "¿Has probado alguna de las técnicas que hemos discutido?",
            "¿Cómo te sientes en este momento?",
            "¿Hay algo más que quieras compartir conmigo?",
            "¿Qué te ayudaría a sentirte mejor ahora mismo?",
            "¿Has hablado con alguien más sobre esto?",
            "¿Qué pequeña acción podrías hacer hoy por tu bienestar?"
        )
        return preguntas.random()
    }

    fun generarMensajeMotivacional(): String {
        val mensajes = listOf(
            "Recuerda: cada día es una nueva oportunidad para cuidar de ti mismo. 🌟",
            "Tu bienestar mental es tan importante como tu salud física. Cuídalo. 💚",
            "Está bien no estar bien todo el tiempo. Lo importante es buscar apoyo cuando lo necesites. 🤗",
            "Eres más fuerte de lo que crees y capaz de más de lo que imaginas. 💪",
            "El progreso, no la perfección, es lo que cuenta. Celebra tus pequeños logros. 🎉",
            "Respira. Estás haciendo lo mejor que puedes, y eso es suficiente. 🌸",
            "No estás solo en esto. Hay personas que se preocupan por ti. 🫂"
        )
        return mensajes.random()
    }
}
