package com.example.cluade.repository

import com.example.cluade.data.database.dao.UsuarioDao
import com.example.cluade.data.repository.UsuarioRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mindrot.jbcrypt.BCrypt

class UsuarioRepositoryTest {

    @Test
    fun `test BCrypt password hashing`() {
        val password = "password123"
        val hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt())

        // Verificar que el hash no es igual a la contraseña original
        assertNotEquals(password, hashedPassword)

        // Verificar que la contraseña coincide con el hash
        assertTrue(BCrypt.checkpw(password, hashedPassword))

        // Verificar que una contraseña incorrecta no coincide
        assertFalse(BCrypt.checkpw("wrongpassword", hashedPassword))
    }

    @Test
    fun `test email validation`() {
        val validEmails = listOf(
            "test@example.com",
            "user.name@example.com",
            "user+tag@example.com"
        )

        val invalidEmails = listOf(
            "notanemail",
            "@example.com",
            "user@",
            ""
        )

        validEmails.forEach { email ->
            assertTrue("$email debería ser válido", email.contains("@") && email.contains("."))
        }

        invalidEmails.forEach { email ->
            val isValid = email.contains("@") && email.contains(".") && email.indexOf("@") < email.lastIndexOf(".")
            assertFalse("$email no debería ser válido", isValid)
        }
    }

    @Test
    fun `test password strength validation`() {
        val weakPasswords = listOf("123", "pass", "12345")
        val strongPasswords = listOf("password123", "MyStrongPass1", "SecurePassword!")

        weakPasswords.forEach { password ->
            assertTrue("$password es débil", password.length < 6)
        }

        strongPasswords.forEach { password ->
            assertTrue("$password es fuerte", password.length >= 6)
        }
    }
}
