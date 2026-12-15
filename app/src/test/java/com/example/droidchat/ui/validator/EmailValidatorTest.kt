package com.example.droidchat.ui.validator

import org.junit.Test
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue

class EmailValidatorTest {

    @Test
    fun `return true for valid email`() {
        val email = "teste@teste.com"
        val result = EmailValidator.isValid(email)
        assertTrue(result)
    }

    @Test
    fun `return false for invalid email`() {
        val email = "testeteste.com"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for digits email`() {
        val email = "123@gmail.com"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for no domain email`() {
        val email = "teste@.com"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for space in email`() {
        val email = "teste @gmail.com"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for empty email`() {
        val email = ""
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for incomplete email`() {
        val email = "teste@gmailcom"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }

    @Test
    fun `return false for incomplete email2`() {
        val email = "t@gmailcom"
        val result = EmailValidator.isValid(email)
        assertFalse(result)
    }


}