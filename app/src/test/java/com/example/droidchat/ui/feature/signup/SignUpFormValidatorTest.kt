package com.example.droidchat.ui.feature.signup

import com.example.droidchat.R
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class SignUpFormValidatorTest {
    private lateinit var validator: SignUpFormValidator

    @Before
    fun setup() {
        validator = SignUpFormValidator()
    }

    @Test
    fun `retorna estado do formulário sem erro quando todos os campos são válidos`() {

        //Arrange
        val formState = SignUpFormState(
            firstName = "First",
            lastName = "Last",
            email = "teste@teste.com",
            password = "1234566789q",
            passwordConfirmation = "1234566789q",
        )

        val expectedResult = formState.copy(hasError = false)

        //Act
        val actualResult = validator.validate(formState)


        //Assert
        assertEquals(expectedResult, actualResult)
    }



    @Test
    fun `retorna estado do formulário com erro quando todos os campos são inválidos`() {

        //Arrange
        val formState = SignUpFormState(
            firstName = "",
            lastName = "",
            email = "",
            password = "",
            passwordConfirmation = "",
        )

        val expectedResult = SignUpFormState(
            firstNameError = R.string.error_message_field_blank,
            lastNameError = R.string.error_message_field_blank,
            emailError = R.string.error_message_email_invalid,
            passwordError = R.string.error_message_password_invalid,
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true
        )

        //Act
        val actualResult = validator.validate(formState)


        //Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando apenas um campo é inválido`() {

        //Arrange
        val formState = SignUpFormState(
            firstName = "",
            lastName = "teste",
            email = "teste@teste.com",
            password = "1234566789q",
            passwordConfirmation = "1234566789q",
        )

        val expectedResult = formState.copy(
            firstNameError = R.string.error_message_field_blank,
            hasError = true
        )

        //Act
        val actualResult = validator.validate(formState)


        //Assert
        assertEquals(expectedResult, actualResult)
    }




    //Generate AI
    @Test
    fun `retorna estado do formulário com erro quando o sobrenome está vazio`() {
        // Arrange
        val formState = createValidFormState(lastName = "")
        val expectedResult = formState.copy(
            lastNameError = R.string.error_message_field_blank,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando o e-mail é inválido`() {
        // Arrange
        val formState = createValidFormState(email = "invalid-email")
        val expectedResult = formState.copy(
            emailError = R.string.error_message_email_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando o e-mail está vazio`() {
        // Arrange
        val formState = createValidFormState(email = "")
        val expectedResult = formState.copy(
            emailError = R.string.error_message_email_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erros de senha e confirmação quando a senha é inválida e a confirmação é diferente`() {
        // Arrange
        val formState = createValidFormState(
            password = "123",
            passwordConfirmation = "1234566789q",
        )
        val expectedResult = formState.copy(
            passwordError = R.string.error_message_password_invalid,
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erros de senha e confirmação quando a senha é inválida mesmo que a confirmação coincida`() {
        // Arrange
        val formState = createValidFormState(
            password = "invalid",
            passwordConfirmation = "invalid",
        )
        val expectedResult = formState.copy(
            passwordError = R.string.error_message_password_invalid,
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando a confirmação de senha não coincide com a senha válida`() {
        // Arrange
        val formState = createValidFormState(
            password = "Password1",
            passwordConfirmation = "Password2",
        )
        val expectedResult = formState.copy(
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando a confirmação de senha difere apenas entre maiúsculas e minúsculas`() {
        // Arrange
        val formState = createValidFormState(
            password = "Password1",
            passwordConfirmation = "password1",
        )
        val expectedResult = formState.copy(
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com erro quando a confirmação de senha está vazia`() {
        // Arrange
        val formState = createValidFormState(
            password = "Password1",
            passwordConfirmation = "",
        )
        val expectedResult = formState.copy(
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário com todos os erros quando o estado padrão vazio é validado`() {
        // Arrange
        val formState = SignUpFormState()
        val expectedResult = SignUpFormState(
            firstNameError = R.string.error_message_field_blank,
            lastNameError = R.string.error_message_field_blank,
            emailError = R.string.error_message_email_invalid,
            passwordError = R.string.error_message_password_invalid,
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `limpa erros anteriores quando todos os campos se tornam válidos`() {
        // Arrange
        val formState = createValidFormState().copy(
            firstNameError = R.string.error_message_field_blank,
            lastNameError = R.string.error_message_field_blank,
            emailError = R.string.error_message_email_invalid,
            passwordError = R.string.error_message_password_invalid,
            passwordConfirmationError = R.string.error_message_password_confirmation_invalid,
            hasError = true,
        )
        val expectedResult = createValidFormState().copy(hasError = false)

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `limpa erros dos campos corrigidos mantendo os erros dos campos restantes`() {
        // Arrange
        val formState = createValidFormState(email = "invalid").copy(
            firstNameError = R.string.error_message_field_blank,
            lastNameError = R.string.error_message_field_blank,
            emailError = R.string.error_message_email_invalid,
            hasError = true,
        )
        val expectedResult = createValidFormState(email = "invalid").copy(
            emailError = R.string.error_message_email_invalid,
            hasError = true,
        )

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário sem erro para senha mínima válida de 8 caracteres`() {
        // Arrange
        val formState = createValidFormState(
            password = "1234567a",
            passwordConfirmation = "1234567a",
        )
        val expectedResult = formState.copy(hasError = false)

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `retorna estado do formulário sem erro quando nome e sobrenome contêm apenas espaços em branco`() {
        // Arrange
        val formState = createValidFormState(
            firstName = " ",
            lastName = " ",
        )
        val expectedResult = formState.copy(hasError = false)

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `preserva propriedades de estado não relacionadas à validação durante a validação`() {
        // Arrange
        val formState = createValidFormState().copy(
            passwordExtraText = R.string.feature_sign_up_passwords_match,
            isProfilePictureModalBottomSheetOpen = true,
            isLoading = true,
            isSignedUp = true,
            apiErrorMessageResId = R.string.common_generic_error_message,
            isCompressingImage = true,
        )
        val expectedResult = formState.copy(hasError = false)

        // Act
        val actualResult = validator.validate(formState)

        // Assert
        assertEquals(expectedResult, actualResult)
    }

    private fun createValidFormState(
        firstName: String = "First",
        lastName: String = "Last",
        email: String = "teste@teste.com",
        password: String = "1234566789q",
        passwordConfirmation: String = "1234566789q",
    ) = SignUpFormState(
        firstName = firstName,
        lastName = lastName,
        email = email,
        password = password,
        passwordConfirmation = passwordConfirmation,
    )
}