package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.ReporteAnonimoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReporteAnonimoDao {

    @Query("SELECT * FROM reportes_anonimos ORDER BY fechaCreacion DESC")
    fun getAllReportes(): Flow<List<ReporteAnonimoEntity>>

    @Query("SELECT * FROM reportes_anonimos WHERE estado = :estado ORDER BY nivelUrgencia DESC, fechaCreacion DESC")
    fun getReportesByEstado(estado: String): Flow<List<ReporteAnonimoEntity>>

    @Query("SELECT * FROM reportes_anonimos WHERE nivelUrgencia = :urgencia ORDER BY fechaCreacion DESC")
    fun getReportesByUrgencia(urgencia: String): Flow<List<ReporteAnonimoEntity>>

    @Query("SELECT * FROM reportes_anonimos WHERE codigoAnonimo = :codigo")
    suspend fun getReporteByCodigo(codigo: String): ReporteAnonimoEntity?

    @Query("SELECT * FROM reportes_anonimos WHERE id = :id")
    suspend fun getReporteById(id: Long): ReporteAnonimoEntity?

    @Query("SELECT * FROM reportes_anonimos WHERE psicologoAsignado = :psicologoEmail ORDER BY fechaCreacion DESC")
    fun getReportesByPsicologo(psicologoEmail: String): Flow<List<ReporteAnonimoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReporte(reporte: ReporteAnonimoEntity): Long

    @Update
    suspend fun updateReporte(reporte: ReporteAnonimoEntity)

    @Delete
    suspend fun deleteReporte(reporte: ReporteAnonimoEntity)

    @Query("UPDATE reportes_anonimos SET estado = :estado WHERE id = :id")
    suspend fun updateEstadoReporte(id: Long, estado: String)

    @Query("UPDATE reportes_anonimos SET psicologoAsignado = :psicologo, estado = 'EN_REVISION', fechaAtencion = :fechaAtencion WHERE id = :id")
    suspend fun asignarPsicologo(id: Long, psicologo: String, fechaAtencion: Long)

    @Query("UPDATE reportes_anonimos SET respuestaPsicologo = :respuesta, recomendaciones = :recomendaciones, estado = 'ATENDIDO' WHERE id = :id")
    suspend fun responderReporte(id: Long, respuesta: String, recomendaciones: String)

    @Query("SELECT COUNT(*) FROM reportes_anonimos WHERE estado = 'NUEVO'")
    suspend fun contarReportesNuevos(): Int

    @Query("SELECT COUNT(*) FROM reportes_anonimos WHERE nivelUrgencia = 'CRITICA' AND estado != 'ATENDIDO'")
    suspend fun contarReportesCriticos(): Int
}
