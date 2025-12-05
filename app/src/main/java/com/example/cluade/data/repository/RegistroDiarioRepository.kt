package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.RegistroDiarioDao
import com.example.cluade.data.database.entities.RegistroDiarioEntity
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.RegistroDiario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar

class RegistroDiarioRepository(private val registroDiarioDao: RegistroDiarioDao) {

    fun getRegistrosByUsuario(email: String): Flow<List<RegistroDiario>> {
        return registroDiarioDao.getRegistrosByUsuario(email).map { entities ->
            entities.map { it.toRegistroDiario() }
        }
    }

    fun getRegistrosUltimaSemana(email: String): Flow<List<RegistroDiario>> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -7)
        val fechaInicio = cal.timeInMillis

        return registroDiarioDao.getRegistrosDesde(email, fechaInicio).map { entities ->
            entities.map { it.toRegistroDiario() }
        }
    }

    suspend fun getRegistrosEnRango(email: String, fechaInicio: Long, fechaFin: Long): List<RegistroDiario> {
        return registroDiarioDao.getRegistrosEnRango(email, fechaInicio, fechaFin)
            .map { it.toRegistroDiario() }
    }

    suspend fun getUltimoRegistro(email: String): RegistroDiario? {
        return registroDiarioDao.getUltimoRegistro(email)?.toRegistroDiario()
    }

    suspend fun guardarRegistro(email: String, estadoAnimo: EstadoAnimo, nota: String? = null) {
        val entity = RegistroDiarioEntity(
            usuarioEmail = email,
            fecha = System.currentTimeMillis(),
            estadoAnimo = estadoAnimo.name,
            nota = nota
        )
        registroDiarioDao.insertRegistro(entity)
    }

    suspend fun contarRegistrosUltimaSemana(email: String): Int {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -7)
        val fechaInicio = cal.timeInMillis
        return registroDiarioDao.contarRegistrosDesde(email, fechaInicio)
    }

    suspend fun getEstadisticasEstados(email: String, dias: Int = 30): Map<EstadoAnimo, Int> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -dias)
        val fechaInicio = cal.timeInMillis

        val stats = registroDiarioDao.getEstadisticasEstados(email, fechaInicio)
        return stats.mapKeys { EstadoAnimo.valueOf(it.key) }
    }

    private fun RegistroDiarioEntity.toRegistroDiario() = RegistroDiario(
        fecha = fecha,
        estadoAnimo = EstadoAnimo.valueOf(estadoAnimo),
        nota = nota
    )
}
