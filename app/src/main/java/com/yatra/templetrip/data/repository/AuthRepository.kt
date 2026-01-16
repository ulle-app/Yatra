package com.yatra.templetrip.data.repository

import com.yatra.templetrip.data.api.YatraApi
import com.yatra.templetrip.data.local.AuthPreferences
import com.yatra.templetrip.data.model.LoginRequest
import com.yatra.templetrip.data.model.RegisterRequest
import com.yatra.templetrip.data.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: YatraApi,
    private val authPreferences: AuthPreferences
) {
    val user: Flow<User?> = authPreferences.user
    val token: Flow<String?> = authPreferences.token

    suspend fun login(request: LoginRequest): Result<User> {
        return try {
            val response = api.login(request)
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                authPreferences.saveAuthData(authResponse.token, authResponse.user)
                Result.Success(authResponse.user)
            } else {
                Result.Error(response.errorBody()?.string() ?: "Login failed", response.code())
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun register(request: RegisterRequest): Result<User> {
        return try {
            val response = api.register(request)
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                authPreferences.saveAuthData(authResponse.token, authResponse.user)
                Result.Success(authResponse.user)
            } else {
                Result.Error(response.errorBody()?.string() ?: "Registration failed", response.code())
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun logout() {
        authPreferences.clearAuthData()
    }
}
