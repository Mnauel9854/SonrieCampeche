package com.example.cluade.data

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SessionManager(context: Context) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs: SharedPreferences = try {
        EncryptedSharedPreferences.create(
            context,
            "SonrieCampecheSession_encrypted",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    } catch (e: Exception) {
        // Fallback a SharedPreferences normal en caso de error
        context.getSharedPreferences("SonrieCampecheSession", Context.MODE_PRIVATE)
    }

    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_DIAS_ACTIVOS = "dias_activos"
        private const val KEY_EJERCICIOS_REALIZADOS = "ejercicios_realizados"
        private const val KEY_PORCENTAJE_BIENESTAR = "porcentaje_bienestar"
        private const val KEY_ULTIMO_ACCESO = "ultimo_acceso"
        private const val KEY_TEMA_OSCURO = "tema_oscuro"
        private const val KEY_IDIOMA = "idioma"
        private const val KEY_NOTIFICACIONES_ACTIVAS = "notificaciones_activas"
    }

    fun saveSession(userId: String, userName: String, userEmail: String) {
        prefs.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_USER_ID, userId)
            putString(KEY_USER_NAME, userName)
            putString(KEY_USER_EMAIL, userEmail)
            apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserId(): String? {
        return prefs.getString(KEY_USER_ID, null)
    }

    fun getUserName(): String? {
        return prefs.getString(KEY_USER_NAME, null)
    }

    fun getUserEmail(): String? {
        return prefs.getString(KEY_USER_EMAIL, null)
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }

    // Guardar progreso semanal
    fun saveProgreso(diasActivos: Int, ejerciciosRealizados: Int, porcentajeBienestar: Int) {
        prefs.edit().apply {
            putInt(KEY_DIAS_ACTIVOS, diasActivos)
            putInt(KEY_EJERCICIOS_REALIZADOS, ejerciciosRealizados)
            putInt(KEY_PORCENTAJE_BIENESTAR, porcentajeBienestar)
            putLong(KEY_ULTIMO_ACCESO, System.currentTimeMillis())
            apply()
        }
    }

    // Obtener progreso semanal
    fun getDiasActivos(): Int {
        return prefs.getInt(KEY_DIAS_ACTIVOS, 0)
    }

    fun getEjerciciosRealizados(): Int {
        return prefs.getInt(KEY_EJERCICIOS_REALIZADOS, 0)
    }

    fun getPorcentajeBienestar(): Int {
        return prefs.getInt(KEY_PORCENTAJE_BIENESTAR, 0)
    }

    fun getUltimoAcceso(): Long {
        return prefs.getLong(KEY_ULTIMO_ACCESO, 0)
    }

    // Verificar si es una nueva semana
    fun esNuevaSemana(): Boolean {
        val ultimoAcceso = getUltimoAcceso()
        if (ultimoAcceso == 0L) return true

        val calendar = java.util.Calendar.getInstance()
        val hoy = calendar.timeInMillis

        calendar.timeInMillis = ultimoAcceso
        val semanaAnterior = calendar.get(java.util.Calendar.WEEK_OF_YEAR)

        calendar.timeInMillis = hoy
        val semanaActual = calendar.get(java.util.Calendar.WEEK_OF_YEAR)

        return semanaActual != semanaAnterior
    }

    // Guardar y obtener preferencias del usuario
    fun saveTemaOscuro(oscuro: Boolean) {
        prefs.edit().putBoolean(KEY_TEMA_OSCURO, oscuro).apply()
    }

    fun getTemaOscuro(): Boolean {
        return prefs.getBoolean(KEY_TEMA_OSCURO, false)
    }

    fun saveIdioma(idioma: String) {
        prefs.edit().putString(KEY_IDIOMA, idioma).apply()
    }

    fun getIdioma(): String {
        return prefs.getString(KEY_IDIOMA, "Español") ?: "Español"
    }

    fun saveNotificacionesActivas(activas: Boolean) {
        prefs.edit().putBoolean(KEY_NOTIFICACIONES_ACTIVAS, activas).apply()
    }

    fun getNotificacionesActivas(): Boolean {
        return prefs.getBoolean(KEY_NOTIFICACIONES_ACTIVAS, true)
    }
}

