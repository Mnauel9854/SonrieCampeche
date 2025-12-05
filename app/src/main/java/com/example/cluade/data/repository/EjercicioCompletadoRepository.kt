package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.EjercicioCompletadoDao
import com.example.cluade.data.database.entities.EjercicioCompletadoEntity
import com.example.cluade.data.model.ejercicios.Ejercicio
import com.example.cluade.data.model.ejercicios.TipoEjercicio
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class EjercicioCompletadoRepository(private val ejercicioCompletadoDao: EjercicioCompletadoDao) {

    fun getEjerciciosByUsuario(email: String): Flow<List<EjercicioCompletadoEntity>> {
        return ejercicioCompletadoDao.getEjerciciosByUsuario(email)
    }

    suspend fun registrarEjercicioCompletado(
        email: String,
        ejercicio: Ejercicio
    ): Long {
        val entity = EjercicioCompletadoEntity(
            usuarioEmail = email,
            nombreEjercicio = ejercicio.titulo,
            tipoEjercicio = ejercicio.tipo.name,
            fecha = System.currentTimeMillis(),
            duracionMinutos = ejercicio.duracionMinutos
        )
        return ejercicioCompletadoDao.insertEjercicio(entity)
    }

    suspend fun contarEjerciciosTotal(email: String): Int {
        return ejercicioCompletadoDao.contarEjerciciosTotal(email)
    }

    suspend fun contarEjerciciosUltimaSemana(email: String): Int {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -7)
        val fechaInicio = cal.timeInMillis
        return ejercicioCompletadoDao.contarEjerciciosDesde(email, fechaInicio)
    }

    suspend fun getDuracionTotal(email: String): Int {
        return ejercicioCompletadoDao.getDuracionTotal(email) ?: 0
    }

    suspend fun getEstadisticasPorTipo(email: String): Map<TipoEjercicio, Int> {
        val stats = ejercicioCompletadoDao.getEstadisticasPorTipo(email)
        return stats.mapKeys { TipoEjercicio.valueOf(it.key) }
    }
}
