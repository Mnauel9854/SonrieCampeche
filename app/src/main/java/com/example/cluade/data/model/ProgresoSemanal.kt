package com.example.cluade.data.model

data class ProgresoSemanal(
    val diasActivos: Int = 0,
    val ejerciciosRealizados: Int = 0,
    val porcentajeBienestar: Int = 0,
    val semana: String = "" // Ejemplo: "Semana del 10-16 Oct"
) {
    companion object {
        fun calcularPorcentajeBienestar(diasActivos: Int): Int {
            // Simple cálculo: cada día activo representa ~14% (7 días = 100%)
            return (diasActivos * 14.3).toInt().coerceIn(0, 100)
        }
    }
}

data class RegistroDiario(
    val fecha: Long = System.currentTimeMillis(),
    val estadoAnimo: EstadoAnimo? = null,
    val ejerciciosCompletados: Int = 0,
    val notas: String = ""
)
