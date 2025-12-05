package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.ResultadoTestEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ResultadoTestDao {

    @Query("SELECT * FROM resultados_test WHERE usuarioEmail = :email ORDER BY fecha DESC")
    fun getResultadosByUsuario(email: String): Flow<List<ResultadoTestEntity>>

    @Query("SELECT * FROM resultados_test WHERE usuarioEmail = :email AND nombreTest = :nombreTest ORDER BY fecha DESC")
    fun getResultadosByTest(email: String, nombreTest: String): Flow<List<ResultadoTestEntity>>

    @Query("SELECT * FROM resultados_test WHERE usuarioEmail = :email AND nombreTest = :nombreTest ORDER BY fecha DESC LIMIT 1")
    suspend fun getUltimoResultadoTest(email: String, nombreTest: String): ResultadoTestEntity?

    @Query("SELECT * FROM resultados_test WHERE id = :id")
    suspend fun getResultadoById(id: Long): ResultadoTestEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResultado(resultado: ResultadoTestEntity): Long

    @Update
    suspend fun updateResultado(resultado: ResultadoTestEntity)

    @Delete
    suspend fun deleteResultado(resultado: ResultadoTestEntity)

    @Query("DELETE FROM resultados_test WHERE usuarioEmail = :email")
    suspend fun deleteAllByUsuario(email: String)

    @Query("SELECT COUNT(DISTINCT nombreTest) FROM resultados_test WHERE usuarioEmail = :email")
    suspend fun contarTestsCompletados(email: String): Int

    @Query("SELECT AVG(puntuacion) FROM resultados_test WHERE usuarioEmail = :email AND nombreTest = :nombreTest")
    suspend fun getPromedioPuntuacion(email: String, nombreTest: String): Float?
}
