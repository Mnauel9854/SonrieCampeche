package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.RegistroDiarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroDiarioDao {

    @Query("SELECT * FROM registros_diarios WHERE usuarioEmail = :email ORDER BY fecha DESC")
    fun getRegistrosByUsuario(email: String): Flow<List<RegistroDiarioEntity>>

    @Query("SELECT * FROM registros_diarios WHERE usuarioEmail = :email AND fecha >= :fechaInicio ORDER BY fecha DESC")
    fun getRegistrosDesde(email: String, fechaInicio: Long): Flow<List<RegistroDiarioEntity>>

    @Query("SELECT * FROM registros_diarios WHERE usuarioEmail = :email AND fecha >= :fechaInicio AND fecha <= :fechaFin ORDER BY fecha DESC")
    suspend fun getRegistrosEnRango(email: String, fechaInicio: Long, fechaFin: Long): List<RegistroDiarioEntity>

    @Query("SELECT * FROM registros_diarios WHERE usuarioEmail = :email ORDER BY fecha DESC LIMIT 1")
    suspend fun getUltimoRegistro(email: String): RegistroDiarioEntity?

    @Query("SELECT COUNT(*) FROM registros_diarios WHERE usuarioEmail = :email AND fecha >= :fechaInicio")
    suspend fun contarRegistrosDesde(email: String, fechaInicio: Long): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRegistro(registro: RegistroDiarioEntity)

    @Update
    suspend fun updateRegistro(registro: RegistroDiarioEntity)

    @Delete
    suspend fun deleteRegistro(registro: RegistroDiarioEntity)

    @Query("DELETE FROM registros_diarios WHERE usuarioEmail = :email")
    suspend fun deleteAllByUsuario(email: String)

    @Query("SELECT * FROM registros_diarios WHERE usuarioEmail = :email AND estadoAnimo = :estado ORDER BY fecha DESC LIMIT :limit")
    suspend fun getRegistrosPorEstado(email: String, estado: String, limit: Int = 10): List<RegistroDiarioEntity>

    @Query("SELECT estadoAnimo, COUNT(*) as count FROM registros_diarios WHERE usuarioEmail = :email AND fecha >= :fechaInicio GROUP BY estadoAnimo")
    suspend fun getEstadisticasEstados(email: String, fechaInicio: Long): Map<String, Int>
}
