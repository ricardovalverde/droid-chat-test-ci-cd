package com.example.droidchat.ui.fake.repository

import com.example.droidchat.data.repository.AuthRepository
import com.example.droidchat.model.CreateAccount
import com.example.droidchat.model.Image
import com.example.droidchat.model.User
import com.example.droidchat.model.fake.user1
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeAuthRepository : AuthRepository {


    private var accessToken: String? = null


    override val currentUserFlow: Flow<User>
        get() = flowOf(user1)

    override suspend fun getAccessToken() = accessToken

    override suspend fun clearAccessToken() {
        accessToken = null
    }

    override suspend fun signUp(createAccount: CreateAccount): Result<Unit> {
        accessToken = "accessToken"
        return Result.success(Unit)
    }

    override suspend fun signIn(
        username: String,
        password: String
    ): Result<Unit> {
        accessToken = "accessToken"
        return Result.success(Unit)
    }

    override suspend fun uploadProfilePicture(filePath: String): Result<Image> {
        return Result.success(
            Image(id = 1, name = "image", type = "jpg", url = "url")
        )
    }

    override suspend fun authenticate(): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun signOut() {
        accessToken = null
    }
}