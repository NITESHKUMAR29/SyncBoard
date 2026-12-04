package com.example.network.auth

import com.example.domain.model.AuthSession
import com.example.domain.model.User
import com.example.domain.repository.TokenRepository
import com.example.network.apiInterface.RefreshApi
import com.example.network.dto.AuthResponseDto
import com.example.network.dto.RefreshTokenRequestDto
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import java.io.IOException
import javax.inject.Inject

class TokenAuthenticator @Inject constructor(
    private val tokenRepository: TokenRepository,
    private val refreshApi: RefreshApi
) : Authenticator {

    private val lock = Any()

    override fun authenticate(route: Route?, response: Response): Request? {

        if (responseCount(response) >= 2) {
            return null
        }

        val failedToken = response.request
            .header("Authorization")
            ?.removePrefix("Bearer ")

        synchronized(lock) {


            val currentAccessToken = runBlocking {
                tokenRepository.getAccessToken()
            }

            // Another request may have already refreshed the token
            if (!currentAccessToken.isNullOrBlank() &&
                currentAccessToken != failedToken
            ) {
                return response.request.newBuilder()
                    .header("Authorization", "Bearer $currentAccessToken")
                    .build()
            }

            val refreshToken = runBlocking {
                tokenRepository.getRefreshToken()
            }


            if (refreshToken.isNullOrBlank()) {
                runBlocking {
                    tokenRepository.clearSession()
                }
                return null
            }


            val refreshResponse = try {
                runBlocking {
                    refreshApi.refreshToken(
                        RefreshTokenRequestDto(refreshToken)
                    )
                }
            } catch (e: IOException) {

                return null
            } catch (e: Exception) {

                return null
            }


            if (refreshResponse.isSuccessful &&
                refreshResponse.body() != null
            ) {
                val newSession = refreshResponse.body()!!.toAuthSession()

                runBlocking {
                    tokenRepository.saveSession(newSession)
                }

                return response.request.newBuilder()
                    .header(
                        "Authorization",
                        "Bearer ${newSession.accessToken}"
                    )
                    .build()
            }


            if (refreshResponse.code() == 401 ||
                refreshResponse.code() == 403
            ) {
                runBlocking {
                    tokenRepository.clearSession()
                }
            }

            return null
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var priorResponse = response.priorResponse

        while (priorResponse != null) {
            count++
            priorResponse = priorResponse.priorResponse
        }

        return count
    }
}


private fun AuthResponseDto.toAuthSession(): AuthSession {
    return AuthSession(
        accessToken = accessToken,
        accessTokenExpiresAt = accessTokenExpiresAt,
        refreshToken = refreshToken,
        refreshTokenExpiresAt = refreshTokenExpiresAt,
        user = User(
            id = user.id,
            name = user.name,
            avatarUrl = user.avatarUrl,
            email = user.email
        )
    )
}