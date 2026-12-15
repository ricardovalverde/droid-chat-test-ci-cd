package com.example.droidchat.ui.validator

import org.junit.Test
import org.junit.jupiter.api.Assertions.*

class PasswordValidatorTest {

    @Test
    fun `return true for value password`() {
        val password = "Password@123"
        val result = PasswordValidator.isValid(password)
        assertTrue(result)
    }

    @Test
    fun `return false for value password`() {
        val password = "Passwo5"
        val result = PasswordValidator.isValid(password)
        assertFalse(result)
    }

    @Test
    fun `return false when missing digits`() {
        val password = "Passwoddd"
        val result = PasswordValidator.isValid(password)
        assertFalse(result)
    }

    @Test
    fun `return false when missing letter`() {
        val password = "12345678"
        val result = PasswordValidator.isValid(password)
        assertFalse(result)
    }


}