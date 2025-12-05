package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.CitaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaDao {

    @Query("SELECT * FROM citas WHERE usuarioEmail = :email ORDER BY fechaHora DESC")
    fun getCitasByUsuario(email: String): Flow<List<CitaEntity>>

    @Query("SELECT * FROM citas WHERE psicologoId = :psicologoId ORDER BY fechaHora DESC")
    fun getCitasByPsicologo(psicologoId: Long): Flow<List<CitaEntity>>

    @Query("SELECT * FROM citas WHERE id = :id")
    suspend fun getCitaById(id: Long): CitaEntity?

    @Query("SELECT * FROM citas WHERE usuarioEmail = :email AND estado = :estado ORDER BY fechaHora ASC")
    fun getCitasByUsuarioAndEstado(email: String, estado: String): Flow<List<CitaEntity>>

    @Query("SELECT * FROM citas WHERE psicologoId = :psicologoId AND estado = :estado ORDER BY fechaHora ASC")
    fun getCitasByPsicologoAndEstado(psicologoId: Long, estado: String): Flow<List<CitaEntity>>

    @Query("SELECT * FROM citas WHERE usuarioEmail = :email AND fechaHora >= :fechaInicio ORDER BY fechaHora ASC")
    fun getCitasProximas(email: String, fechaInicio: Long): Flow<List<CitaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCita(cita: CitaEntity): Long

    @Update
    suspend fun updateCita(cita: CitaEntity)

    @Delete
    suspend fun deleteCita(cita: CitaEntity)

    @Query("UPDATE citas SET estado = :estado WHERE id = :id")
    suspend fun updateEstadoCita(id: Long, estado: String)

    @Query("UPDATE citas SET notas = :notas WHERE id = :id")
    suspend fun updateNotasCita(id: Long, notas: String)

    @Query("DELETE FROM citas WHERE usuarioEmail = :email")
    suspend fun deleteAllByUsuario(email: String)

    @Query("SELECT COUNT(*) FROM citas WHERE usuarioEmail = :email AND estado = :estado")
    suspend fun contarCitasByEstado(email: String, estado: String): Int
}
