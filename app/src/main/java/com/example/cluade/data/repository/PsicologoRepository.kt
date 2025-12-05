package com.example.cluade.data.repository

import com.example.cluade.data.database.dao.PsicologoDao
import com.example.cluade.data.database.entities.PsicologoEntity
import kotlinx.coroutines.flow.Flow

class PsicologoRepository(private val psicologoDao: PsicologoDao) {

    fun getAllPsicologosDisponibles(): Flow<List<PsicologoEntity>> {
        return psicologoDao.getAllPsicologosDisponibles()
    }

    fun getPsicologosByEspecialidad(especialidad: String): Flow<List<PsicologoEntity>> {
        return psicologoDao.getPsicologosByEspecialidad(especialidad)
    }

    suspend fun getPsicologoById(id: Long): PsicologoEntity? {
        return psicologoDao.getPsicologoById(id)
    }

    suspend fun insertPsicologo(psicologo: PsicologoEntity): Long {
        return psicologoDao.insertPsicologo(psicologo)
    }

    suspend fun updateDisponibilidad(id: Long, disponible: Boolean) {
        psicologoDao.updateDisponibilidad(id, disponible)
    }

    suspend fun contarPsicologosDisponibles(): Int {
        return psicologoDao.contarPsicologosDisponibles()
    }

    // Función para agregar psicólogos de ejemplo
    suspend fun agregarPsicologosEjemplo() {
        val ejemplos = listOf(
            PsicologoEntity(
                nombre = "Dra. María González",
                email = "maria.gonzalez@sonrie.com",
                telefono = "981-123-4567",
                especialidad = "Ansiedad y Estrés",
                cedulaProfesional = "1234567",
                ubicacion = "Centro, Campeche",
                horarioAtencion = "Lun-Vie 9:00-18:00",
                tarifa = "$500-800 por sesión",
                calificacion = 4.8f,
                numeroResenas = 45,
                biografia = "Especialista en trastornos de ansiedad con 10 años de experiencia. Enfoque cognitivo-conductual."
            ),
            PsicologoEntity(
                nombre = "Dr. Carlos Méndez",
                email = "carlos.mendez@sonrie.com",
                telefono = "981-234-5678",
                especialidad = "Depresión y Trastornos del Ánimo",
                cedulaProfesional = "2345678",
                ubicacion = "San Francisco, Campeche",
                horarioAtencion = "Mar-Sáb 10:00-19:00",
                tarifa = "$600-900 por sesión",
                calificacion = 4.9f,
                numeroResenas = 67,
                biografia = "Psicólogo clínico especializado en depresión. Terapia humanista y mindfulness."
            ),
            PsicologoEntity(
                nombre = "Lic. Ana Ramírez",
                email = "ana.ramirez@sonrie.com",
                telefono = "981-345-6789",
                especialidad = "Terapia Familiar y de Pareja",
                cedulaProfesional = "3456789",
                ubicacion = "Samulá, Campeche",
                horarioAtencion = "Lun-Vie 14:00-20:00",
                tarifa = "$700-1000 por sesión",
                calificacion = 4.7f,
                numeroResenas = 38,
                biografia = "Terapeuta familiar con enfoque sistémico. Experiencia en conflictos de pareja y familiares."
            ),
            PsicologoEntity(
                nombre = "Dr. Roberto Torres",
                email = "roberto.torres@sonrie.com",
                telefono = "981-456-7890",
                especialidad = "Trauma y Crisis",
                cedulaProfesional = "4567890",
                ubicacion = "Campeche (Videollamada disponible)",
                horarioAtencion = "24/7 Emergencias",
                tarifa = "$800-1200 por sesión",
                calificacion = 5.0f,
                numeroResenas = 89,
                biografia = "Especialista en trauma y crisis. Atención de emergencias 24/7. Certificado en EMDR."
            ),
            PsicologoEntity(
                nombre = "Lic. Laura Hernández",
                email = "laura.hernandez@sonrie.com",
                telefono = "981-567-8901",
                especialidad = "Adolescentes y Jóvenes",
                cedulaProfesional = "5678901",
                ubicacion = "Colonia Guadalupe, Campeche",
                horarioAtencion = "Lun-Vie 15:00-21:00",
                tarifa = "$400-600 por sesión",
                calificacion = 4.6f,
                numeroResenas = 52,
                biografia = "Psicóloga especializada en adolescentes. Enfoque en autoestima y relaciones sociales."
            ),
            PsicologoEntity(
                nombre = "Dr. Miguel Sánchez",
                email = "miguel.sanchez@sonrie.com",
                telefono = "981-678-9012",
                especialidad = "Adicciones",
                cedulaProfesional = "6789012",
                ubicacion = "Centro de Rehabilitación, Campeche",
                horarioAtencion = "Lun-Dom 8:00-20:00",
                tarifa = "$500-700 por sesión",
                calificacion = 4.8f,
                numeroResenas = 73,
                biografia = "Especialista en adicciones y recuperación. Terapia grupal e individual disponible."
            )
        )

        ejemplos.forEach { psicologo ->
            val existe = psicologoDao.getPsicologoByEmail(psicologo.email)
            if (existe == null) {
                psicologoDao.insertPsicologo(psicologo)
            }
        }
    }
}
