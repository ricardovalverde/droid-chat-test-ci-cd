package com.example.droidchat.ui.feature.signup

import com.example.droidchat.R
import com.example.droidchat.ui.MainDispatcherRule
import com.example.droidchat.ui.fake.repository.FakeAuthRepository
import com.example.droidchat.ui.fake.util.FakeImageCompressor
import com.example.droidchat.ui.fake.validator.FakeSignupFormValidator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.jupiter.api.assertNull

class SignUpViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: SignUpViewModel

    private lateinit var fakeSignUpViewModel: FakeSignupFormValidator
    private lateinit var fakeAuthRepository: FakeAuthRepository
    private lateinit var fakeImageCompressor: FakeImageCompressor


    @Before
    fun setup() {

        fakeSignUpViewModel = FakeSignupFormValidator()
        fakeAuthRepository = FakeAuthRepository()
        fakeImageCompressor = FakeImageCompressor()


        viewModel = SignUpViewModel(
            formValidator = fakeSignUpViewModel,
            authRepository = fakeAuthRepository,
            imageCompressor = fakeImageCompressor
        )
    }

    @Test
    fun `should update firstName from formState when first name change`() {
        //Arrange
        val firstName = "John"

        //Act
        viewModel.onFormEvent(SignUpFormEvent.FirstNameChanged(firstName))

        //Assert
        assertEquals(firstName, viewModel.formState.value.firstName)
    }

    @Test
    fun `should update password from formState when password changes`() {
        val password = "Password123"

        viewModel.onFormEvent(SignUpFormEvent.PasswordChanged(password))

        assertEquals(password, viewModel.formState.value.password)
    }

    @Test
    fun `should update passwordExtraText when password is valid and matches confirmation`() {
        // Arrange
        val password = "Password123"

        //Act
        viewModel.onFormEvent(SignUpFormEvent.PasswordChanged(password))
        viewModel.onFormEvent(SignUpFormEvent.PasswordConfirmationChanged(password))

        //Assert
        assertEquals(
            R.string.feature_sign_up_passwords_match,
            viewModel.formState.value.passwordExtraText
        )

    }

    @Test
    fun `should update passwordExtraText when password is valid and does not match confirmation`() {
        val password = "Password123"
        val confirmationPassword = "Password1234"

        //Act
        viewModel.onFormEvent(SignUpFormEvent.PasswordChanged(password))
        viewModel.onFormEvent(SignUpFormEvent.PasswordConfirmationChanged(confirmationPassword))

        //Assert
        assertNull(viewModel.formState.value.passwordExtraText)
    }

    @Test
    fun `should compress image and update formState when image is selected`() = runTest {
        val imagePath = "imagePath"
        val compressedImageUri = "/file.jpg"

        viewModel.onFormEvent(SignUpFormEvent.ProfilePhotoPathChanged(imagePath))


        assertEquals(compressedImageUri, viewModel.formState.value.profilePicturePath)

    }

}