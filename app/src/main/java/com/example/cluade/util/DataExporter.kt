package com.example.cluade.util

import android.content.Context
import android.os.Environment
import com.example.cluade.data.model.RegistroDiario
import com.example.cluade.data.model.test.ResultadoTest
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.*

class DataExporter(private val context: Context) {

    private val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    private val fileNameDateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())

    /**
     * Exporta los registros diarios a un archivo CSV
     */
    fun exportRegistrosDiariosToCSV(
        registros: List<RegistroDiario>,
        nombreUsuario: String
    ): Result<File> {
        return try {
            val fileName = "SonrieCampeche_Registros_${fileNameDateFormat.format(Date())}.csv"
            val file = createExportFile(fileName)

            FileWriter(file).use { writer ->
                // Encabezados
                writer.append("Fecha,Estado de Ánimo,Nota\n")

                // Datos
                registros.forEach { registro ->
                    writer.append("${dateFormat.format(Date(registro.fecha))},")
                    writer.append("${registro.estadoAnimo.nombre},")
                    writer.append("\"${registro.nota ?: ""}\"\n")
                }
            }

            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Exporta los resultados de tests a un archivo CSV
     */
    fun exportResultadosTestsToCSV(
        resultados: List<ResultadoTest>,
        nombreUsuario: String
    ): Result<File> {
        return try {
            val fileName = "SonrieCampeche_Tests_${fileNameDateFormat.format(Date())}.csv"
            val file = createExportFile(fileName)

            FileWriter(file).use { writer ->
                // Encabezados
                writer.append("Fecha,Tipo de Test,Puntuación,Nivel,Recomendación\n")

                // Datos
                resultados.forEach { resultado ->
                    writer.append("${dateFormat.format(Date(resultado.fecha))},")
                    writer.append("${resultado.nombreTest},")
                    writer.append("${resultado.puntuacion},")
                    writer.append("${resultado.nivel},")
                    writer.append("\"${resultado.recomendacion}\"\n")
                }
            }

            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Exporta un reporte completo a un archivo de texto
     */
    fun exportReporteCompleto(
        nombreUsuario: String,
        registros: List<RegistroDiario>,
        resultados: List<ResultadoTest>,
        estadisticas: Map<String, Any>
    ): Result<File> {
        return try {
            val fileName = "SonrieCampeche_Reporte_${fileNameDateFormat.format(Date())}.txt"
            val file = createExportFile(fileName)

            FileWriter(file).use { writer ->
                // Encabezado del reporte
                writer.append("=" * 50 + "\n")
                writer.append("      REPORTE DE BIENESTAR MENTAL\n")
                writer.append("           SonrieCampeche\n")
                writer.append("=" * 50 + "\n\n")

                writer.append("Usuario: $nombreUsuario\n")
                writer.append("Fecha del reporte: ${dateFormat.format(Date())}\n\n")

                // Estadísticas generales
                writer.append("=" * 50 + "\n")
                writer.append("ESTADÍSTICAS GENERALES\n")
                writer.append("=" * 50 + "\n\n")

                estadisticas.forEach { (key, value) ->
                    writer.append("$key: $value\n")
                }
                writer.append("\n")

                // Registros recientes
                writer.append("=" * 50 + "\n")
                writer.append("REGISTROS DE ESTADO DE ÁNIMO (Últimos 30)\n")
                writer.append("=" * 50 + "\n\n")

                registros.take(30).forEach { registro ->
                    writer.append("${dateFormat.format(Date(registro.fecha))} - ")
                    writer.append("${registro.estadoAnimo.emoji} ${registro.estadoAnimo.nombre}")
                    if (registro.nota != null) {
                        writer.append("\n   Nota: ${registro.nota}")
                    }
                    writer.append("\n\n")
                }

                // Resultados de tests
                writer.append("=" * 50 + "\n")
                writer.append("RESULTADOS DE TESTS PSICOLÓGICOS\n")
                writer.append("=" * 50 + "\n\n")

                resultados.forEach { resultado ->
                    writer.append("${dateFormat.format(Date(resultado.fecha))}\n")
                    writer.append("Test: ${resultado.nombreTest}\n")
                    writer.append("Puntuación: ${resultado.puntuacion}\n")
                    writer.append("Nivel: ${resultado.nivel}\n")
                    writer.append("Recomendación: ${resultado.recomendacion}\n\n")
                }

                // Pie del reporte
                writer.append("\n" + "=" * 50 + "\n")
                writer.append("Generado por SonrieCampeche\n")
                writer.append("Tu bienestar es nuestra prioridad\n")
                writer.append("=" * 50 + "\n")
            }

            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun createExportFile(fileName: String): File {
        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val appDir = File(downloadsDir, "SonrieCampeche")

        if (!appDir.exists()) {
            appDir.mkdirs()
        }

        return File(appDir, fileName)
    }

    private operator fun String.times(n: Int): String = this.repeat(n)
}
