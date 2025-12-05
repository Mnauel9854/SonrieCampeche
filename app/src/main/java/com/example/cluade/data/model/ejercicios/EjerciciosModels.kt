package com.example.cluade.data.model.ejercicios

data class Ejercicio(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val duracion: Int, // en minutos
    val emoji: String,
    val tipo: TipoEjercicio,
    val pasos: List<Paso>,
    val beneficios: List<String>
)

data class Paso(
    val numero: Int,
    val instruccion: String,
    val duracionSegundos: Int = 0
)

enum class TipoEjercicio {
    RESPIRACION,
    MEDITACION,
    RELAJACION_MUSCULAR,
    MINDFULNESS,
    YOGA,
    GROUNDING
}

data class EjercicioCompletado(
    val ejercicioId: String,
    val fecha: Long = System.currentTimeMillis(),
    val duracionRealMinutos: Int
)

object EjerciciosRepository {
    fun obtenerTodosLosEjercicios(): List<Ejercicio> {
        return listOf(
            obtenerRespiracion478(),
            obtenerMeditacionGuiada(),
            obtenerRelajacionMuscular(),
            obtenerMindfulness5Sentidos(),
            obtenerYogaBasica(),
            obtenerGroundingTecnica()
        )
    }

    fun obtenerEjercicioPorId(id: String): Ejercicio? {
        return obtenerTodosLosEjercicios().find { it.id == id }
    }

    private fun obtenerRespiracion478(): Ejercicio {
        return Ejercicio(
            id = "respiracion_478",
            titulo = "Respiración 4-7-8",
            descripcion = "Técnica de respiración para reducir ansiedad y estrés",
            duracion = 5,
            emoji = "🫁",
            tipo = TipoEjercicio.RESPIRACION,
            pasos = listOf(
                Paso(1, "Siéntate cómodamente con la espalda recta", 0),
                Paso(2, "Coloca la lengua en el paladar, detrás de los dientes superiores", 0),
                Paso(3, "Exhala completamente por la boca haciendo un sonido suave", 4),
                Paso(4, "Cierra la boca e inhala por la nariz contando mentalmente hasta 4", 4),
                Paso(5, "Mantén la respiración contando hasta 7", 7),
                Paso(6, "Exhala completamente por la boca contando hasta 8", 8),
                Paso(7, "Repite el ciclo 4 veces más", 0)
            ),
            beneficios = listOf(
                "Reduce la ansiedad inmediatamente",
                "Ayuda a conciliar el sueño",
                "Disminuye el estrés",
                "Mejora la concentración"
            )
        )
    }

    private fun obtenerMeditacionGuiada(): Ejercicio {
        return Ejercicio(
            id = "meditacion_guiada",
            titulo = "Meditación Guiada",
            descripcion = "Meditación simple para principiantes",
            duracion = 10,
            emoji = "🧘",
            tipo = TipoEjercicio.MEDITACION,
            pasos = listOf(
                Paso(1, "Busca un lugar tranquilo y cómodo para sentarte", 0),
                Paso(2, "Cierra los ojos suavemente", 0),
                Paso(3, "Respira naturalmente, observando tu respiración sin intentar cambiarla", 60),
                Paso(4, "Si tu mente divaga, gentilmente regresa tu atención a la respiración", 60),
                Paso(5, "Observa las sensaciones de tu cuerpo sin juzgarlas", 60),
                Paso(6, "Nota los sonidos a tu alrededor sin aferrarte a ellos", 60),
                Paso(7, "Mantén tu atención en el presente", 120),
                Paso(8, "Cuando estés listo, abre los ojos lentamente", 0)
            ),
            beneficios = listOf(
                "Mejora la claridad mental",
                "Reduce el estrés",
                "Aumenta la autoconciencia",
                "Mejora la regulación emocional"
            )
        )
    }

    private fun obtenerRelajacionMuscular(): Ejercicio {
        return Ejercicio(
            id = "relajacion_muscular",
            titulo = "Relajación Muscular Progresiva",
            descripcion = "Técnica para liberar tensión física",
            duracion = 15,
            emoji = "💆",
            tipo = TipoEjercicio.RELAJACION_MUSCULAR,
            pasos = listOf(
                Paso(1, "Recuéstate o siéntate cómodamente", 0),
                Paso(2, "Tensa los músculos de los pies durante 5 segundos, luego relaja", 10),
                Paso(3, "Tensa los músculos de las pantorrillas, luego relaja", 10),
                Paso(4, "Tensa los muslos, luego relaja completamente", 10),
                Paso(5, "Tensa el abdomen, luego suelta la tensión", 10),
                Paso(6, "Tensa los brazos y manos, luego relaja", 10),
                Paso(7, "Tensa los hombros elevándolos hacia las orejas, luego deja caer", 10),
                Paso(8, "Tensa los músculos faciales, luego relaja completamente", 10),
                Paso(9, "Respira profundamente y nota la diferencia en tu cuerpo", 30)
            ),
            beneficios = listOf(
                "Libera tensión muscular",
                "Reduce dolor físico por estrés",
                "Mejora la calidad del sueño",
                "Aumenta la conciencia corporal"
            )
        )
    }

    private fun obtenerMindfulness5Sentidos(): Ejercicio {
        return Ejercicio(
            id = "mindfulness_5sentidos",
            titulo = "Mindfulness de 5 Sentidos",
            descripcion = "Ejercicio para conectar con el presente",
            duracion = 7,
            emoji = "👁️",
            tipo = TipoEjercicio.MINDFULNESS,
            pasos = listOf(
                Paso(1, "Detén lo que estés haciendo y respira profundamente", 10),
                Paso(2, "VISTA: Nombra 5 cosas que puedas ver a tu alrededor", 30),
                Paso(3, "Observa colores, formas, texturas con atención plena", 20),
                Paso(4, "TACTO: Identifica 4 cosas que puedas tocar", 30),
                Paso(5, "Nota las texturas, temperaturas, sensaciones", 20),
                Paso(6, "OÍDO: Escucha 3 sonidos diferentes", 30),
                Paso(7, "Presta atención a sonidos cercanos y lejanos", 20),
                Paso(8, "OLFATO: Percibe 2 olores o aromas", 30),
                Paso(9, "GUSTO: Nota 1 sabor en tu boca o toma un sorbo de agua", 20),
                Paso(10, "Respira profundamente y nota cómo te sientes ahora", 20)
            ),
            beneficios = listOf(
                "Reduce ansiedad rápidamente",
                "Te ancla al presente",
                "Interrumpe pensamientos negativos",
                "Aumenta la atención plena"
            )
        )
    }

    private fun obtenerYogaBasica(): Ejercicio {
        return Ejercicio(
            id = "yoga_basica",
            titulo = "Yoga Básica",
            descripcion = "Secuencia simple de yoga para relajar",
            duracion = 12,
            emoji = "🤸",
            tipo = TipoEjercicio.YOGA,
            pasos = listOf(
                Paso(1, "Párate con los pies separados al ancho de caderas", 0),
                Paso(2, "Estira los brazos hacia arriba e inclínate suavemente hacia atrás", 15),
                Paso(3, "Inclínate hacia adelante dejando colgar los brazos", 20),
                Paso(4, "Vuelve a la posición inicial lentamente", 10),
                Paso(5, "Gira el torso hacia la derecha, luego hacia la izquierda", 20),
                Paso(6, "Siéntate en el piso con las piernas cruzadas", 0),
                Paso(7, "Estira los brazos lateralmente, respirando profundamente", 15),
                Paso(8, "Inclínate hacia cada lado suavemente", 20),
                Paso(9, "Recuéstate boca arriba en posición de relajación", 30),
                Paso(10, "Respira profundamente, relajando todo el cuerpo", 60)
            ),
            beneficios = listOf(
                "Aumenta flexibilidad",
                "Reduce tensión muscular",
                "Mejora el equilibrio",
                "Calma la mente"
            )
        )
    }

    private fun obtenerGroundingTecnica(): Ejercicio {
        return Ejercicio(
            id = "grounding_tecnica",
            titulo = "Técnica de Grounding",
            descripcion = "Para momentos de crisis o ansiedad intensa",
            duracion = 5,
            emoji = "🌍",
            tipo = TipoEjercicio.GROUNDING,
            pasos = listOf(
                Paso(1, "Siéntate con los pies firmes en el suelo", 0),
                Paso(2, "Respira profundamente 3 veces", 15),
                Paso(3, "Presiona tus pies contra el suelo y nota la sensación", 15),
                Paso(4, "Toca diferentes texturas a tu alrededor", 20),
                Paso(5, "Di tu nombre en voz alta 3 veces", 10),
                Paso(6, "Enumera 5 objetos de tu color favorito que veas", 30),
                Paso(7, "Toca tus brazos y piernas, sintiendo tu cuerpo", 20),
                Paso(8, "Respira profundamente y nota cómo vuelves al presente", 20)
            ),
            beneficios = listOf(
                "Detiene ataques de pánico",
                "Te conecta con el aquí y ahora",
                "Reduce disociación",
                "Calma rápidamente"
            )
        )
    }
}
