package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.ResultadoTestDao
import com.example.cluade.data.database.entities.ResultadoTestEntity
import com.example.cluade.data.model.test.ResultadoTest
import com.example.cluade.data.model.test.TipoTest
import com.example.cluade.data.model.test.NivelResultado
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ResultadoTestRepository(private val resultadoTestDao: ResultadoTestDao) {

    fun getResultadosByUsuario(email: String): Flow<List<ResultadoTest>> {
        return resultadoTestDao.getResultadosByUsuario(email).map { entities ->
            entities.map { it.toResultadoTest() }
        }
    }

    fun getResultadosByTest(email: String, nombreTest: String): Flow<List<ResultadoTest>> {
        return resultadoTestDao.getResultadosByTest(email, nombreTest).map { entities ->
            entities.map { it.toResultadoTest() }
        }
    }

    suspend fun getUltimoResultadoTest(email: String, nombreTest: String): ResultadoTest? {
        return resultadoTestDao.getUltimoResultadoTest(email, nombreTest)?.toResultadoTest()
    }

    suspend fun guardarResultado(
        email: String,
        resultado: ResultadoTest
    ): Long {
        val entity = ResultadoTestEntity(
            usuarioEmail = email,
            nombreTest = resultado.tipoTest.name,
            fecha = resultado.fecha,
            puntuacion = resultado.puntuacionTotal,
            nivel = resultado.nivel.name,
            respuestas = "" // Almacenar como string vacío por ahora
        )
        return resultadoTestDao.insertResultado(entity)
    }

    suspend fun contarTestsCompletados(email: String): Int {
        return resultadoTestDao.contarTestsCompletados(email)
    }

    suspend fun getPromedioPuntuacion(email: String, nombreTest: String): Float {
        return resultadoTestDao.getPromedioPuntuacion(email, nombreTest) ?: 0f
    }

    private fun ResultadoTestEntity.toResultadoTest(): ResultadoTest {
        val tipoTest = try {
            TipoTest.valueOf(nombreTest.uppercase().replace(" ", "_"))
        } catch (e: Exception) {
            TipoTest.ANSIEDAD
        }

        val nivelResult = try {
            NivelResultado.valueOf(nivel)
        } catch (e: Exception) {
            NivelResultado.MODERADO
        }

        return ResultadoTest(
            tipoTest = tipoTest,
            puntuacionTotal = puntuacion,
            nivel = nivelResult,
            mensaje = "Resultado guardado",
            recomendaciones = emptyList(),
            fecha = fecha
        )
    }
}
