package com.example.domain.repository

import com.example.domain.model.AuthSession
import com.example.domain.model.User

interface TokenRepository {
    suspend fun saveSession(session: AuthSession)

    suspend fun getAccessToken(): String?

    suspend fun getRefreshToken(): String?

    suspend fun getUser(): User?
    suspend fun isLoggedIn(): Boolean

    suspend fun clearSession()
}