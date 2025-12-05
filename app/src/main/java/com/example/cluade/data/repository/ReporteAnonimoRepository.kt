package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.ReporteAnonimoDao
import com.example.cluade.data.database.entities.ReporteAnonimoEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class ReporteAnonimoRepository(private val reporteAnonimoDao: ReporteAnonimoDao) {

    fun getAllReportes(): Flow<List<ReporteAnonimoEntity>> {
        return reporteAnonimoDao.getAllReportes()
    }

    fun getReportesNuevos(): Flow<List<ReporteAnonimoEntity>> {
        return reporteAnonimoDao.getReportesByEstado("NUEVO")
    }

    fun getReportesPorPsicologo(psicologoEmail: String): Flow<List<ReporteAnonimoEntity>> {
        return reporteAnonimoDao.getReportesByPsicologo(psicologoEmail)
    }

    suspend fun crearReporte(
        nivelUrgencia: String,
        categoria: String,
        descripcion: String,
        edad: Int? = null,
        genero: String? = null
    ): Result<String> {
        return try {
            val codigoAnonimo = generarCodigoAnonimo()

            val reporte = ReporteAnonimoEntity(
                codigoAnonimo = codigoAnonimo,
                nivelUrgencia = nivelUrgencia,
                categoria = categoria,
                descripcion = descripcion,
                edad = edad,
                genero = genero,
                estado = "NUEVO"
            )

            reporteAnonimoDao.insertReporte(reporte)
            Result.success(codigoAnonimo)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getReporteByCodigo(codigo: String): ReporteAnonimoEntity? {
        return reporteAnonimoDao.getReporteByCodigo(codigo)
    }

    suspend fun asignarPsicologo(reporteId: Long, psicologoEmail: String) {
        reporteAnonimoDao.asignarPsicologo(
            id = reporteId,
            psicologo = psicologoEmail,
            fechaAtencion = System.currentTimeMillis()
        )
    }

    suspend fun responderReporte(reporteId: Long, respuesta: String, recomendaciones: String) {
        reporteAnonimoDao.responderReporte(
            id = reporteId,
            respuesta = respuesta,
            recomendaciones = recomendaciones
        )
    }

    suspend fun contarReportesNuevos(): Int {
        return reporteAnonimoDao.contarReportesNuevos()
    }

    suspend fun contarReportesCriticos(): Int {
        return reporteAnonimoDao.contarReportesCriticos()
    }

    private fun generarCodigoAnonimo(): String {
        val uuid = UUID.randomUUID().toString().replace("-", "")
        val parte1 = uuid.substring(0, 4).uppercase()
        val parte2 = uuid.substring(4, 8).uppercase()
        return "AN-$parte1-$parte2"
    }
}
