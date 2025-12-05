package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.UsuarioDao
import com.example.cluade.data.database.entities.UsuarioEntity
import com.example.cluade.data.model.Usuario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.mindrot.jbcrypt.BCrypt

class UsuarioRepository(private val usuarioDao: UsuarioDao) {

    fun getUsuarioByEmail(email: String): Flow<Usuario?> {
        return usuarioDao.getUsuarioByEmailFlow(email).map { entity ->
            entity?.toUsuario()
        }
    }

    suspend fun getUsuarioByEmailSync(email: String): Usuario? {
        return usuarioDao.getUsuarioByEmail(email)?.toUsuario()
    }

    suspend fun registrarUsuario(nombre: String, email: String, password: String): Result<Usuario> {
        return try {
            val existente = usuarioDao.getUsuarioByEmail(email)
            if (existente != null) {
                return Result.failure(Exception("El email ya está registrado"))
            }

            val passwordHash = BCrypt.hashpw(password, BCrypt.gensalt())
            val entity = UsuarioEntity(
                email = email,
                nombre = nombre,
                passwordHash = passwordHash
            )

            usuarioDao.insertUsuario(entity)
            Result.success(entity.toUsuario())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(email: String, password: String): Result<Usuario> {
        return try {
            val entity = usuarioDao.getUsuarioByEmail(email)
                ?: return Result.failure(Exception("Usuario no encontrado"))

            if (!BCrypt.checkpw(password, entity.passwordHash)) {
                return Result.failure(Exception("Contraseña incorrecta"))
            }

            usuarioDao.updateUltimoAcceso(email, System.currentTimeMillis())
            Result.success(entity.toUsuario())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateNotificaciones(email: String, activadas: Boolean) {
        usuarioDao.updateNotificaciones(email, activadas)
    }

    suspend fun updateIdioma(email: String, idioma: String) {
        usuarioDao.updateIdioma(email, idioma)
    }

    suspend fun updateTema(email: String, oscuro: Boolean) {
        usuarioDao.updateTema(email, oscuro)
    }

    suspend fun cambiarPassword(email: String, passwordActual: String, passwordNueva: String): Result<Unit> {
        return try {
            val entity = usuarioDao.getUsuarioByEmail(email)
                ?: return Result.failure(Exception("Usuario no encontrado"))

            if (!BCrypt.checkpw(passwordActual, entity.passwordHash)) {
                return Result.failure(Exception("Contraseña actual incorrecta"))
            }

            val newHash = BCrypt.hashpw(passwordNueva, BCrypt.gensalt())
            usuarioDao.updatePassword(email, newHash)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun UsuarioEntity.toUsuario() = Usuario(
        nombre = nombre,
        email = email,
        fechaRegistro = fechaRegistro,
        fotoPerfil = fotoPerfil
    )
}
