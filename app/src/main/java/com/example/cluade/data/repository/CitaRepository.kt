package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.CitaDao
import com.example.cluade.data.database.entities.CitaEntity
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class CitaRepository(private val citaDao: CitaDao) {

    fun getCitasByUsuario(email: String): Flow<List<CitaEntity>> {
        return citaDao.getCitasByUsuario(email)
    }

    fun getCitasProximas(email: String): Flow<List<CitaEntity>> {
        val ahora = System.currentTimeMillis()
        return citaDao.getCitasProximas(email, ahora)
    }

    fun getCitasPendientes(email: String): Flow<List<CitaEntity>> {
        return citaDao.getCitasByUsuarioAndEstado(email, "PENDIENTE")
    }

    suspend fun agendarCita(
        usuarioEmail: String,
        usuarioNombre: String,
        psicologoId: Long,
        psicologoNombre: String,
        fechaHora: Long,
        motivo: String,
        modalidad: String
    ): Result<Long> {
        return try {
            val cita = CitaEntity(
                usuarioEmail = usuarioEmail,
                usuarioNombre = usuarioNombre,
                psicologoId = psicologoId,
                psicologoNombre = psicologoNombre,
                fechaHora = fechaHora,
                motivo = motivo,
                modalidad = modalidad,
                estado = "PENDIENTE"
            )
            val citaId = citaDao.insertCita(cita)
            Result.success(citaId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun confirmarCita(citaId: Long) {
        citaDao.updateEstadoCita(citaId, "CONFIRMADA")
    }

    suspend fun cancelarCita(citaId: Long) {
        citaDao.updateEstadoCita(citaId, "CANCELADA")
    }

    suspend fun completarCita(citaId: Long, notas: String? = null) {
        citaDao.updateEstadoCita(citaId, "COMPLETADA")
        notas?.let {
            citaDao.updateNotasCita(citaId, it)
        }
    }

    suspend fun contarCitasPendientes(email: String): Int {
        return citaDao.contarCitasByEstado(email, "PENDIENTE")
    }
}
