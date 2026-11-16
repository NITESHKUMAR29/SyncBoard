package com.example.data.local.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.AuthSession
import com.example.domain.model.User
import com.example.domain.repository.TokenRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(
    name = "auth_session"
)

class TokenRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val encryption: TokenEncryption
) : TokenRepository {
    companion object {
        private val ACCESS_TOKEN =
            stringPreferencesKey("access_token")

        private val REFRESH_TOKEN =
            stringPreferencesKey("refresh_token")

        private val ACCESS_EXPIRY =
            stringPreferencesKey("access_expiry")

        private val REFRESH_EXPIRY =
            stringPreferencesKey("refresh_expiry")

        private val USER_ID =
            stringPreferencesKey("user_id")

        private val USER_NAME =
            stringPreferencesKey("user_name")

        private val USER_EMAIL =
            stringPreferencesKey("user_email")

        private val USER_AVATAR =
            stringPreferencesKey("user_avatar")
    }

    override suspend fun saveSession(session: AuthSession) {
        context.dataStore.edit { preferences ->
          preferences[ACCESS_TOKEN] = encryption.encrypt(session.accessToken)
            preferences[REFRESH_TOKEN] = encryption.encrypt(session.refreshToken)
          preferences[ACCESS_EXPIRY] = session.accessTokenExpiresAt
          preferences[REFRESH_EXPIRY] = session.refreshTokenExpiresAt
            preferences[USER_ID] = session.user.id
            preferences[USER_NAME] = session.user.name
            preferences[USER_EMAIL] = session.user.email
            preferences[USER_AVATAR] = session.user.avatarUrl ?: ""
        }
    }

    override suspend fun getAccessToken(): String? {
        val preferences = context.dataStore.data.first()
        val encryptedToken = preferences[ACCESS_TOKEN]
        return if (encryptedToken != null) {
            encryption.decrypt(encryptedToken)
        } else {
            null
        }
    }

    override suspend fun getRefreshToken(): String? {
        val preferences = context.dataStore.data.first()
        val encryptedToken = preferences[REFRESH_TOKEN]
        return if (encryptedToken != null) {
            encryption.decrypt(encryptedToken)
        } else {
            null
        }
    }

    override suspend fun getUser(): User? {
        val preferences = context.dataStore.data.first()
            val userId = preferences[USER_ID]
            val userName = preferences[USER_NAME]
            val userEmail = preferences[USER_EMAIL]
            val userAvatar = preferences[USER_AVATAR]
            return if (userId != null && userName != null && userEmail != null) {
                User(
                    id = userId,
                    name = userName,
                    email = userEmail,
                    avatarUrl = userAvatar
                )
            } else {
                null
            }
    }

    override suspend fun isLoggedIn(): Boolean {
        val accessToken = getAccessToken()
        val refreshToken = getRefreshToken()

        return !accessToken.isNullOrBlank() &&
                !refreshToken.isNullOrBlank()
    }

    override suspend fun clearSession() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}