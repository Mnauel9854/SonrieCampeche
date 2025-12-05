package com.example.cluade.data.model.test

data class TestPsicologico(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val emoji: String,
    val duracion: String,
    val preguntas: List<Pregunta>,
    val tipo: TipoTest
)

data class Pregunta(
    val id: Int,
    val texto: String,
    val opciones: List<OpcionRespuesta>
)

data class OpcionRespuesta(
    val texto: String,
    val puntos: Int
)

enum class TipoTest {
    ANSIEDAD,
    ESTADO_ANIMICO,
    ESTRES,
    AUTOESTIMA
}

data class ResultadoTest(
    val tipoTest: TipoTest,
    val puntuacionTotal: Int,
    val nivel: NivelResultado,
    val mensaje: String,
    val recomendaciones: List<String>,
    val fecha: Long = System.currentTimeMillis()
)

enum class NivelResultado {
    MUY_BAJO,
    BAJO,
    MODERADO,
    ALTO,
    MUY_ALTO
}

object TestRepository {
    fun obtenerTestAnsiedad(): TestPsicologico {
        return TestPsicologico(
            id = "ansiedad",
            titulo = "Test de Ansiedad",
            descripcion = "Evalúa tu nivel de ansiedad",
            emoji = "😰",
            duracion = "5 min",
            tipo = TipoTest.ANSIEDAD,
            preguntas = listOf(
                Pregunta(
                    id = 1,
                    texto = "¿Con qué frecuencia te sientes nervioso o ansioso?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 2,
                    texto = "¿Tienes dificultad para controlar tus preocupaciones?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 3,
                    texto = "¿Experimentas síntomas físicos como sudoración o palpitaciones?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 4,
                    texto = "¿Tienes problemas para relajarte?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 5,
                    texto = "¿Evitas situaciones que te causan ansiedad?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 6,
                    texto = "¿Te cuesta concentrarte debido a la preocupación?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 7,
                    texto = "¿Te sientes inquieto o al borde de un ataque de nervios?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 8,
                    texto = "¿Te preocupas excesivamente por cosas pequeñas?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                )
            )
        )
    }

    fun obtenerTestEstadoAnimico(): TestPsicologico {
        return TestPsicologico(
            id = "estado_animico",
            titulo = "Test de Estado Anímico",
            descripcion = "Conoce tu estado emocional",
            emoji = "😢",
            duracion = "7 min",
            tipo = TipoTest.ESTADO_ANIMICO,
            preguntas = listOf(
                Pregunta(
                    id = 1,
                    texto = "¿Te sientes triste o deprimido la mayor parte del día?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 2,
                    texto = "¿Has perdido interés en actividades que antes disfrutabas?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 3,
                    texto = "¿Tienes problemas para dormir o duermes demasiado?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 4,
                    texto = "¿Te sientes cansado o con poca energía?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 5,
                    texto = "¿Tienes pensamientos negativos sobre ti mismo?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 6,
                    texto = "¿Has experimentado cambios en tu apetito?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 7,
                    texto = "¿Sientes que nada te ilusiona o motiva?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 8,
                    texto = "¿Tienes dificultad para tomar decisiones simples?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                )
            )
        )
    }

    fun obtenerTestEstres(): TestPsicologico {
        return TestPsicologico(
            id = "estres",
            titulo = "Test de Estrés",
            descripcion = "Mide tus niveles de estrés",
            emoji = "😫",
            duracion = "4 min",
            tipo = TipoTest.ESTRES,
            preguntas = listOf(
                Pregunta(
                    id = 1,
                    texto = "¿Te sientes abrumado por tus responsabilidades?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 2,
                    texto = "¿Tienes dificultad para concentrarte?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 3,
                    texto = "¿Experimentas dolores de cabeza o tensión muscular?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 4,
                    texto = "¿Te irritas o enfadas con facilidad?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 5,
                    texto = "¿Sientes que tienes demasiadas cosas que hacer?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 6,
                    texto = "¿Tienes problemas para relajarte incluso en tu tiempo libre?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                )
            )
        )
    }

    fun obtenerTestAutoestima(): TestPsicologico {
        return TestPsicologico(
            id = "autoestima",
            titulo = "Test de Autoestima",
            descripcion = "Descubre tu nivel de autoestima",
            emoji = "💪",
            duracion = "6 min",
            tipo = TipoTest.AUTOESTIMA,
            preguntas = listOf(
                Pregunta(
                    id = 1,
                    texto = "¿Te sientes satisfecho contigo mismo?",
                    opciones = listOf(
                        OpcionRespuesta("Casi siempre", 0),
                        OpcionRespuesta("Con frecuencia", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Rara vez", 3),
                        OpcionRespuesta("Nunca", 4)
                    )
                ),
                Pregunta(
                    id = 2,
                    texto = "¿Crees que tienes cualidades positivas?",
                    opciones = listOf(
                        OpcionRespuesta("Totalmente de acuerdo", 0),
                        OpcionRespuesta("De acuerdo", 1),
                        OpcionRespuesta("Neutral", 2),
                        OpcionRespuesta("En desacuerdo", 3),
                        OpcionRespuesta("Totalmente en desacuerdo", 4)
                    )
                ),
                Pregunta(
                    id = 3,
                    texto = "¿Te comparas negativamente con otros?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                ),
                Pregunta(
                    id = 4,
                    texto = "¿Te sientes capaz de hacer las cosas tan bien como los demás?",
                    opciones = listOf(
                        OpcionRespuesta("Totalmente de acuerdo", 0),
                        OpcionRespuesta("De acuerdo", 1),
                        OpcionRespuesta("Neutral", 2),
                        OpcionRespuesta("En desacuerdo", 3),
                        OpcionRespuesta("Totalmente en desacuerdo", 4)
                    )
                ),
                Pregunta(
                    id = 5,
                    texto = "¿Aceptas tus errores con facilidad?",
                    opciones = listOf(
                        OpcionRespuesta("Casi siempre", 0),
                        OpcionRespuesta("Con frecuencia", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Rara vez", 3),
                        OpcionRespuesta("Nunca", 4)
                    )
                ),
                Pregunta(
                    id = 6,
                    texto = "¿Te sientes orgulloso de tus logros?",
                    opciones = listOf(
                        OpcionRespuesta("Casi siempre", 0),
                        OpcionRespuesta("Con frecuencia", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Rara vez", 3),
                        OpcionRespuesta("Nunca", 4)
                    )
                ),
                Pregunta(
                    id = 7,
                    texto = "¿Te cuesta aceptar cumplidos de los demás?",
                    opciones = listOf(
                        OpcionRespuesta("Nunca", 0),
                        OpcionRespuesta("Rara vez", 1),
                        OpcionRespuesta("A veces", 2),
                        OpcionRespuesta("Con frecuencia", 3),
                        OpcionRespuesta("Casi siempre", 4)
                    )
                )
            )
        )
    }

    fun calcularResultado(test: TestPsicologico, respuestas: List<Int>): ResultadoTest {
        val puntuacionTotal = respuestas.sum()
        val puntuacionMaxima = test.preguntas.size * 4

        val (nivel, mensaje, recomendaciones) = when (test.tipo) {
            TipoTest.ANSIEDAD -> interpretarAnsiedad(puntuacionTotal, puntuacionMaxima)
            TipoTest.ESTADO_ANIMICO -> interpretarEstadoAnimico(puntuacionTotal, puntuacionMaxima)
            TipoTest.ESTRES -> interpretarEstres(puntuacionTotal, puntuacionMaxima)
            TipoTest.AUTOESTIMA -> interpretarAutoestima(puntuacionTotal, puntuacionMaxima)
        }

        return ResultadoTest(
            tipoTest = test.tipo,
            puntuacionTotal = puntuacionTotal,
            nivel = nivel,
            mensaje = mensaje,
            recomendaciones = recomendaciones
        )
    }

    private fun interpretarAnsiedad(puntos: Int, max: Int): Triple<NivelResultado, String, List<String>> {
        val porcentaje = (puntos.toFloat() / max) * 100
        return when {
            porcentaje < 20 -> Triple(
                NivelResultado.MUY_BAJO,
                "Tu nivel de ansiedad es muy bajo. ¡Excelente! Sigues manejando bien tus emociones.",
                listOf(
                    "Mantén tus hábitos saludables",
                    "Continúa con ejercicio regular",
                    "Practica técnicas de relajación preventivas"
                )
            )
            porcentaje < 40 -> Triple(
                NivelResultado.BAJO,
                "Tu nivel de ansiedad es bajo. Estás en un buen camino.",
                listOf(
                    "Sigue practicando mindfulness",
                    "Mantén una rutina de sueño regular",
                    "Dedica tiempo a actividades que disfrutes"
                )
            )
            porcentaje < 60 -> Triple(
                NivelResultado.MODERADO,
                "Tu nivel de ansiedad es moderado. Es momento de prestar atención.",
                listOf(
                    "Practica respiración profunda diariamente",
                    "Identifica qué situaciones te generan ansiedad",
                    "Considera hablar con un profesional",
                    "Reduce el consumo de cafeína"
                )
            )
            porcentaje < 80 -> Triple(
                NivelResultado.ALTO,
                "Tu nivel de ansiedad es alto. Te recomendamos buscar apoyo.",
                listOf(
                    "Consulta con un profesional de salud mental",
                    "Practica técnicas de relajación guiadas",
                    "Establece límites en tus actividades",
                    "Busca apoyo en personas de confianza"
                )
            )
            else -> Triple(
                NivelResultado.MUY_ALTO,
                "Tu nivel de ansiedad es muy alto. Es importante buscar ayuda profesional.",
                listOf(
                    "Busca atención profesional lo antes posible",
                    "Habla con alguien de confianza",
                    "Practica ejercicios de respiración",
                    "Considera terapia cognitivo-conductual"
                )
            )
        }
    }

    private fun interpretarEstadoAnimico(puntos: Int, max: Int): Triple<NivelResultado, String, List<String>> {
        val porcentaje = (puntos.toFloat() / max) * 100
        return when {
            porcentaje < 20 -> Triple(
                NivelResultado.MUY_BAJO,
                "Tu estado anímico es muy positivo. ¡Sigue así!",
                listOf(
                    "Mantén tus actividades positivas",
                    "Comparte tu energía con otros",
                    "Sigue cuidando tu salud mental"
                )
            )
            porcentaje < 40 -> Triple(
                NivelResultado.BAJO,
                "Tu estado anímico es bueno en general.",
                listOf(
                    "Mantén conexiones sociales",
                    "Dedica tiempo a hobbies",
                    "Practica gratitud diariamente"
                )
            )
            porcentaje < 60 -> Triple(
                NivelResultado.MODERADO,
                "Tu estado anímico requiere atención.",
                listOf(
                    "Establece pequeñas metas diarias",
                    "Sal a caminar al aire libre",
                    "Conecta con amigos y familia",
                    "Considera hablar con un terapeuta"
                )
            )
            porcentaje < 80 -> Triple(
                NivelResultado.ALTO,
                "Tu estado anímico está afectado. Busca apoyo.",
                listOf(
                    "Consulta con un profesional",
                    "No te aísles, busca compañía",
                    "Establece una rutina diaria",
                    "Practica ejercicio ligero"
                )
            )
            else -> Triple(
                NivelResultado.MUY_ALTO,
                "Tu estado anímico necesita atención profesional urgente.",
                listOf(
                    "Busca ayuda profesional inmediatamente",
                    "Habla con personas de confianza",
                    "Evita tomar decisiones importantes ahora",
                    "Si tienes pensamientos de hacerte daño, busca ayuda de emergencia"
                )
            )
        }
    }

    private fun interpretarEstres(puntos: Int, max: Int): Triple<NivelResultado, String, List<String>> {
        val porcentaje = (puntos.toFloat() / max) * 100
        return when {
            porcentaje < 20 -> Triple(
                NivelResultado.MUY_BAJO,
                "Tu nivel de estrés es muy bajo. ¡Excelente manejo!",
                listOf(
                    "Mantén tu equilibrio vida-trabajo",
                    "Continúa con tus estrategias actuales",
                    "Comparte tus técnicas con otros"
                )
            )
            porcentaje < 40 -> Triple(
                NivelResultado.BAJO,
                "Tu nivel de estrés es bajo y manejable.",
                listOf(
                    "Sigue con ejercicio regular",
                    "Mantén tiempo para ti mismo",
                    "Practica hobbies relajantes"
                )
            )
            porcentaje < 60 -> Triple(
                NivelResultado.MODERADO,
                "Tu nivel de estrés es moderado. Toma medidas.",
                listOf(
                    "Organiza mejor tu tiempo",
                    "Aprende a decir no",
                    "Practica técnicas de relajación",
                    "Delega tareas cuando sea posible"
                )
            )
            porcentaje < 80 -> Triple(
                NivelResultado.ALTO,
                "Tu nivel de estrés es alto. Necesitas cambios.",
                listOf(
                    "Reduce tu carga de trabajo",
                    "Busca apoyo profesional",
                    "Practica meditación diaria",
                    "Evalúa tus prioridades"
                )
            )
            else -> Triple(
                NivelResultado.MUY_ALTO,
                "Tu nivel de estrés es crítico. Actúa ahora.",
                listOf(
                    "Busca ayuda profesional urgentemente",
                    "Toma un descanso si es posible",
                    "Habla con tu empleador sobre tu carga",
                    "Considera cambios importantes en tu vida"
                )
            )
        }
    }

    private fun interpretarAutoestima(puntos: Int, max: Int): Triple<NivelResultado, String, List<String>> {
        val porcentaje = (puntos.toFloat() / max) * 100
        return when {
            porcentaje < 20 -> Triple(
                NivelResultado.MUY_BAJO,
                "Tu autoestima es muy saludable. ¡Fantástico!",
                listOf(
                    "Mantén tu actitud positiva",
                    "Sigue estableciendo metas realistas",
                    "Ayuda a otros a mejorar su autoestima"
                )
            )
            porcentaje < 40 -> Triple(
                NivelResultado.BAJO,
                "Tu autoestima es buena en general.",
                listOf(
                    "Celebra tus logros",
                    "Practica la autocompasión",
                    "Reconoce tus fortalezas"
                )
            )
            porcentaje < 60 -> Triple(
                NivelResultado.MODERADO,
                "Tu autoestima necesita fortalecerse.",
                listOf(
                    "Trabaja en el diálogo interno positivo",
                    "Lista tus logros regularmente",
                    "Evita compararte con otros",
                    "Considera terapia de apoyo"
                )
            )
            porcentaje < 80 -> Triple(
                NivelResultado.ALTO,
                "Tu autoestima está baja. Busca apoyo.",
                listOf(
                    "Consulta con un terapeuta",
                    "Practica afirmaciones positivas",
                    "Rodéate de personas positivas",
                    "Trabaja en aceptarte como eres"
                )
            )
            else -> Triple(
                NivelResultado.MUY_ALTO,
                "Tu autoestima está muy baja. Necesitas ayuda profesional.",
                listOf(
                    "Busca terapia especializada",
                    "Únete a grupos de apoyo",
                    "Practica autocompasión diariamente",
                    "Desafía tus pensamientos negativos"
                )
            )
        }
    }
}
