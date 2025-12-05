package com.example.cluade.data.database.dao

import androidx.room.*
import com.example.cluade.data.database.entities.UsuarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuarioDao {

    @Query("SELECT * FROM usuarios WHERE email = :email")
    suspend fun getUsuarioByEmail(email: String): UsuarioEntity?

    @Query("SELECT * FROM usuarios WHERE email = :email")
    fun getUsuarioByEmailFlow(email: String): Flow<UsuarioEntity?>

    @Query("SELECT * FROM usuarios")
    fun getAllUsuarios(): Flow<List<UsuarioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsuario(usuario: UsuarioEntity)

    @Update
    suspend fun updateUsuario(usuario: UsuarioEntity)

    @Delete
    suspend fun deleteUsuario(usuario: UsuarioEntity)

    @Query("UPDATE usuarios SET ultimoAcceso = :timestamp WHERE email = :email")
    suspend fun updateUltimoAcceso(email: String, timestamp: Long)

    @Query("UPDATE usuarios SET notificacionesActivadas = :activadas WHERE email = :email")
    suspend fun updateNotificaciones(email: String, activadas: Boolean)

    @Query("UPDATE usuarios SET idiomaPreferido = :idioma WHERE email = :email")
    suspend fun updateIdioma(email: String, idioma: String)

    @Query("UPDATE usuarios SET temaOscuro = :oscuro WHERE email = :email")
    suspend fun updateTema(email: String, oscuro: Boolean)

    @Query("UPDATE usuarios SET passwordHash = :newHash WHERE email = :email")
    suspend fun updatePassword(email: String, newHash: String)
}
