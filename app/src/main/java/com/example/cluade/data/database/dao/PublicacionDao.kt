package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.PublicacionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PublicacionDao {

    @Query("SELECT * FROM publicaciones ORDER BY fecha DESC")
    fun getAllPublicaciones(): Flow<List<PublicacionEntity>>

    @Query("SELECT * FROM publicaciones WHERE autorEmail = :email ORDER BY fecha DESC")
    fun getPublicacionesByUsuario(email: String): Flow<List<PublicacionEntity>>

    @Query("SELECT * FROM publicaciones WHERE id = :id")
    suspend fun getPublicacionById(id: Long): PublicacionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPublicacion(publicacion: PublicacionEntity): Long

    @Update
    suspend fun updatePublicacion(publicacion: PublicacionEntity)

    @Delete
    suspend fun deletePublicacion(publicacion: PublicacionEntity)

    @Query("DELETE FROM publicaciones WHERE autorEmail = :email")
    suspend fun deleteAllByUsuario(email: String)

    @Query("UPDATE publicaciones SET likes = likes + 1, likedByCurrentUser = 1 WHERE id = :id")
    suspend fun likePublicacion(id: Long)

    @Query("UPDATE publicaciones SET likes = likes - 1, likedByCurrentUser = 0 WHERE id = :id")
    suspend fun unlikePublicacion(id: Long)

    @Query("SELECT COUNT(*) FROM publicaciones WHERE autorEmail = :email")
    suspend fun contarPublicacionesByUsuario(email: String): Int
}
