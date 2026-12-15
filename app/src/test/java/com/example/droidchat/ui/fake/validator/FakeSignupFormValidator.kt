package com.example.droidchat.ui.fake.validator

import com.example.droidchat.ui.feature.signup.SignUpFormState
import com.example.droidchat.ui.validator.FormValidator

class FakeSignupFormValidator : FormValidator<SignUpFormState> {
    override fun validate(formState: SignUpFormState): SignUpFormState {
        return formState
    }
}
