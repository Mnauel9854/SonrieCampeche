package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.PsicologoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PsicologoDao {

    @Query("SELECT * FROM psicologos WHERE disponible = 1 ORDER BY calificacion DESC")
    fun getAllPsicologosDisponibles(): Flow<List<PsicologoEntity>>

    @Query("SELECT * FROM psicologos ORDER BY calificacion DESC")
    fun getAllPsicologos(): Flow<List<PsicologoEntity>>

    @Query("SELECT * FROM psicologos WHERE id = :id")
    suspend fun getPsicologoById(id: Long): PsicologoEntity?

    @Query("SELECT * FROM psicologos WHERE especialidad = :especialidad AND disponible = 1")
    fun getPsicologosByEspecialidad(especialidad: String): Flow<List<PsicologoEntity>>

    @Query("SELECT * FROM psicologos WHERE email = :email")
    suspend fun getPsicologoByEmail(email: String): PsicologoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPsicologo(psicologo: PsicologoEntity): Long

    @Update
    suspend fun updatePsicologo(psicologo: PsicologoEntity)

    @Delete
    suspend fun deletePsicologo(psicologo: PsicologoEntity)

    @Query("UPDATE psicologos SET disponible = :disponible WHERE id = :id")
    suspend fun updateDisponibilidad(id: Long, disponible: Boolean)

    @Query("UPDATE psicologos SET calificacion = :calificacion, numeroResenas = :numeroResenas WHERE id = :id")
    suspend fun updateCalificacion(id: Long, calificacion: Float, numeroResenas: Int)

    @Query("SELECT COUNT(*) FROM psicologos WHERE disponible = 1")
    suspend fun contarPsicologosDisponibles(): Int
}
