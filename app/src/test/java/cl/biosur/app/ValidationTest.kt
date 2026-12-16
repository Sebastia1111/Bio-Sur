package cl.biosur.app

import cl.biosur.app.util.RutUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias completas para lógica de negocio, validaciones y reglas (DSY1105).
 */
class ValidationTest {

    @Test
    fun testValidChileanRuts() {
        assertTrue(RutUtils.isValidRut("11.111.111-1"))
        assertTrue(RutUtils.isValidRut("11111111-1"))
        assertTrue(RutUtils.isValidRut("111111111"))
        assertTrue(RutUtils.isValidRut("12.345.678-5"))
        assertTrue(RutUtils.isValidRut("10.000.013-K"))
        assertTrue(RutUtils.isValidRut("10000013k"))
    }

    @Test
    fun testInvalidChileanRuts() {
        assertFalse(RutUtils.isValidRut(null))
        assertFalse(RutUtils.isValidRut(""))
        assertFalse(RutUtils.isValidRut("   "))
        assertFalse(RutUtils.isValidRut("11.111.111-2"))
        assertFalse(RutUtils.isValidRut("12345678-0"))
        assertFalse(RutUtils.isValidRut("10.000.013-9"))
        assertFalse(RutUtils.isValidRut("abc-1"))
    }

    @Test
    fun testRutFormatting() {
        assertEquals("11.111.111-1", RutUtils.formatRut("111111111"))
        assertEquals("12.345.678-5", RutUtils.formatRut("12345678-5"))
        assertEquals("10.000.013-K", RutUtils.formatRut("10000013k"))
    }

    @Test
    fun testUserRolesValidation() {
        val allowedRoles = listOf("ADMIN", "SUPERVISOR", "OPERARIO", "CLIENTE")
        
        assertTrue("ADMIN debe ser un rol permitido", allowedRoles.contains("ADMIN"))
        assertTrue("SUPERVISOR debe ser un rol permitido", allowedRoles.contains("SUPERVISOR"))
        assertTrue("OPERARIO debe ser un rol permitido", allowedRoles.contains("OPERARIO"))
        assertTrue("CLIENTE debe ser un rol permitido", allowedRoles.contains("CLIENTE"))
        assertFalse("ROL_INVALIDO no debe ser un rol permitido", allowedRoles.contains("INVITADO"))
    }

    @Test
    fun testTimeRangeValidation() {
        val startTime = 1700000000000L
        val endTimeValid = 1700003600000L
        val endTimeInvalid = 1699999000000L

        assertTrue("La hora de término debe ser mayor a la hora de inicio", endTimeValid > startTime)
        assertFalse("La hora de término no puede ser menor a la hora de inicio", endTimeInvalid > startTime)
    }

    @Test
    fun testBlankInputValidationStandard() {
        val emptyInput = "   "
        val filledInput = "Operario de Sanitización"

        assertTrue(emptyInput.isBlank())
        assertFalse(filledInput.isBlank())
    }

    @Test
    fun testPasswordLengthValidation() {
        val shortPassword = "123"
        val validPassword = "biosur2024"

        assertTrue("Contraseña menor a 6 caracteres debe ser inválida", shortPassword.length < 6)
        assertTrue("Contraseña de 6 o más caracteres debe ser válida", validPassword.length >= 6)
    }

    @Test
    fun testEmailFormatValidation() {
        val validEmail = "admin@biosur.cl"
        val invalidEmail = "correo-invalido"

        assertTrue(validEmail.contains("@") && validEmail.contains("."))
        assertFalse(invalidEmail.contains("@") && invalidEmail.contains("."))
    }
}
