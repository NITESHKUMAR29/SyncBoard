package com.example.network.interceptor

import com.example.domain.repository.TokenRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val tokenRepository: TokenRepository): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder().header("Accept", "application/json")

        val isNoAuth = originalRequest.header("No-Auth") == "true"

        if (!isNoAuth) {
            val accessToken = runBlocking(Dispatchers.IO) {
                tokenRepository.getAccessToken()
            }

            if (!accessToken.isNullOrBlank()) {
                requestBuilder.header(
                    "Authorization",
                    "Bearer $accessToken"
                )
            }
        }
        requestBuilder.removeHeader("No-Auth")

        return chain.proceed(requestBuilder.build())

    }
}