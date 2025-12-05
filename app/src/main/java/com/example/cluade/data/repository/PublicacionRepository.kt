package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.PublicacionDao
import com.example.cluade.data.database.entities.PublicacionEntity
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.Publicacion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PublicacionRepository(private val publicacionDao: PublicacionDao) {

    fun getAllPublicaciones(): Flow<List<Publicacion>> {
        return publicacionDao.getAllPublicaciones().map { entities ->
            entities.map { it.toPublicacion() }
        }
    }

    fun getPublicacionesByUsuario(email: String): Flow<List<Publicacion>> {
        return publicacionDao.getPublicacionesByUsuario(email).map { entities ->
            entities.map { it.toPublicacion() }
        }
    }

    suspend fun crearPublicacion(
        autorEmail: String,
        autorNombre: String,
        contenido: String,
        estadoAnimo: EstadoAnimo
    ): Long {
        val entity = PublicacionEntity(
            autorEmail = autorEmail,
            autorNombre = autorNombre,
            contenido = contenido,
            fecha = System.currentTimeMillis(),
            estadoAnimo = estadoAnimo.name
        )
        return publicacionDao.insertPublicacion(entity)
    }

    suspend fun likePublicacion(id: Long) {
        publicacionDao.likePublicacion(id)
    }

    suspend fun unlikePublicacion(id: Long) {
        publicacionDao.unlikePublicacion(id)
    }

    suspend fun deletePublicacion(publicacion: Publicacion) {
        val entity = publicacion.toEntity()
        publicacionDao.deletePublicacion(entity)
    }

    suspend fun contarPublicacionesByUsuario(email: String): Int {
        return publicacionDao.contarPublicacionesByUsuario(email)
    }

    private fun PublicacionEntity.toPublicacion() = Publicacion(
        id = id,
        autor = autorNombre,
        contenido = contenido,
        fecha = fecha,
        estadoAnimo = EstadoAnimo.valueOf(estadoAnimo),
        likes = likes,
        likedByCurrentUser = likedByCurrentUser
    )

    private fun Publicacion.toEntity() = PublicacionEntity(
        id = id,
        autorEmail = "", // Se obtendría del contexto
        autorNombre = autor,
        contenido = contenido,
        fecha = fecha,
        estadoAnimo = estadoAnimo.name,
        likes = likes,
        likedByCurrentUser = likedByCurrentUser
    )
}
