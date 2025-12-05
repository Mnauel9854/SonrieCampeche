package com.example.cluade.util

import android.content.Context
import android.util.Log
import android.widget.Toast
import kotlinx.coroutines.CoroutineExceptionHandler

/**
 * Clase centralizada para manejo de errores en la aplicación
 */
object ErrorHandler {

    private const val TAG = "ErrorHandler"

    /**
     * Maneja errores de red
     */
    fun handleNetworkError(context: Context, error: Throwable) {
        Log.e(TAG, "Error de red", error)
        showUserMessage(context, "Error de conexión. Por favor, verifica tu internet.")
    }

    /**
     * Maneja errores de base de datos
     */
    fun handleDatabaseError(context: Context, error: Throwable) {
        Log.e(TAG, "Error de base de datos", error)
        showUserMessage(context, "Error al guardar datos. Por favor, intenta de nuevo.")
    }

    /**
     * Maneja errores de autenticación
     */
    fun handleAuthError(context: Context, error: Throwable) {
        Log.e(TAG, "Error de autenticación", error)
        showUserMessage(context, "Error de autenticación. Por favor, verifica tus credenciales.")
    }

    /**
     * Maneja errores genéricos
     */
    fun handleGenericError(context: Context, error: Throwable, userMessage: String? = null) {
        Log.e(TAG, "Error genérico", error)
        showUserMessage(context, userMessage ?: "Ha ocurrido un error. Por favor, intenta de nuevo.")
    }

    /**
     * Muestra un mensaje al usuario
     */
    private fun showUserMessage(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    /**
     * Crea un manejador de excepciones para coroutines
     */
    fun createCoroutineExceptionHandler(
        context: Context,
        onError: ((Throwable) -> Unit)? = null
    ): CoroutineExceptionHandler {
        return CoroutineExceptionHandler { _, throwable ->
            Log.e(TAG, "Error en coroutine", throwable)
            handleGenericError(context, throwable)
            onError?.invoke(throwable)
        }
    }

    /**
     * Wrapper seguro para operaciones que pueden fallar
     */
    suspend fun <T> safeCall(
        onError: ((Throwable) -> Unit)? = null,
        block: suspend () -> T
    ): Result<T> {
        return try {
            Result.success(block())
        } catch (e: Exception) {
            Log.e(TAG, "Error en operación", e)
            onError?.invoke(e)
            Result.failure(e)
        }
    }

    /**
     * Extensión para manejar resultados con error
     */
    fun <T> Result<T>.onError(action: (Throwable) -> Unit): Result<T> {
        if (isFailure) {
            action(exceptionOrNull()!!)
        }
        return this
    }
}

/**
 * Excepciones personalizadas de la aplicación
 */
sealed class AppException(message: String) : Exception(message) {
    class NetworkException(message: String = "Error de red") : AppException(message)
    class DatabaseException(message: String = "Error de base de datos") : AppException(message)
    class AuthException(message: String = "Error de autenticación") : AppException(message)
    class ValidationException(message: String = "Error de validación") : AppException(message)
    class NotFoundException(message: String = "Recurso no encontrado") : AppException(message)
}

/**
 * Validaciones comunes
 */
object Validators {

    fun validateEmail(email: String): Result<String> {
        return if (email.isBlank()) {
            Result.failure(AppException.ValidationException("El email no puede estar vacío"))
        } else if (!email.contains("@") || !email.contains(".")) {
            Result.failure(AppException.ValidationException("Email inválido"))
        } else {
            Result.success(email)
        }
    }

    fun validatePassword(password: String): Result<String> {
        return if (password.isBlank()) {
            Result.failure(AppException.ValidationException("La contraseña no puede estar vacía"))
        } else if (password.length < 6) {
            Result.failure(AppException.ValidationException("La contraseña debe tener al menos 6 caracteres"))
        } else {
            Result.success(password)
        }
    }

    fun validateNombre(nombre: String): Result<String> {
        return if (nombre.isBlank()) {
            Result.failure(AppException.ValidationException("El nombre no puede estar vacío"))
        } else if (nombre.length < 2) {
            Result.failure(AppException.ValidationException("El nombre debe tener al menos 2 caracteres"))
        } else {
            Result.success(nombre)
        }
    }
}
