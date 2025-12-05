package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.EjercicioCompletadoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EjercicioCompletadoDao {

    @Query("SELECT * FROM ejercicios_completados WHERE usuarioEmail = :email ORDER BY fecha DESC")
    fun getEjerciciosByUsuario(email: String): Flow<List<EjercicioCompletadoEntity>>

    @Query("SELECT * FROM ejercicios_completados WHERE usuarioEmail = :email AND fecha >= :fechaInicio ORDER BY fecha DESC")
    suspend fun getEjerciciosDesde(email: String, fechaInicio: Long): List<EjercicioCompletadoEntity>

    @Query("SELECT * FROM ejercicios_completados WHERE usuarioEmail = :email AND tipoEjercicio = :tipo ORDER BY fecha DESC")
    fun getEjerciciosByTipo(email: String, tipo: String): Flow<List<EjercicioCompletadoEntity>>

    @Query("SELECT COUNT(*) FROM ejercicios_completados WHERE usuarioEmail = :email")
    suspend fun contarEjerciciosTotal(email: String): Int

    @Query("SELECT COUNT(*) FROM ejercicios_completados WHERE usuarioEmail = :email AND fecha >= :fechaInicio")
    suspend fun contarEjerciciosDesde(email: String, fechaInicio: Long): Int

    @Query("SELECT SUM(duracionMinutos) FROM ejercicios_completados WHERE usuarioEmail = :email")
    suspend fun getDuracionTotal(email: String): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEjercicio(ejercicio: EjercicioCompletadoEntity): Long

    @Update
    suspend fun updateEjercicio(ejercicio: EjercicioCompletadoEntity)

    @Delete
    suspend fun deleteEjercicio(ejercicio: EjercicioCompletadoEntity)

    @Query("DELETE FROM ejercicios_completados WHERE usuarioEmail = :email")
    suspend fun deleteAllByUsuario(email: String)

    @Query("SELECT tipoEjercicio, COUNT(*) as count FROM ejercicios_completados WHERE usuarioEmail = :email GROUP BY tipoEjercicio")
    suspend fun getEstadisticasPorTipo(email: String): Map<String, Int>
}
