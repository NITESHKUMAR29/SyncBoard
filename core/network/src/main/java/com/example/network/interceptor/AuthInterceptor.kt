package com.example.network.interceptor

import android.util.Log
import com.example.domain.repository.TokenRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(private val tokenRepository: TokenRepository): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder().header("Accept", "application/json")

        val isNoAuth = originalRequest.header("No-Auth") == "true"


        if (isNoAuth) {
            requestBuilder.removeHeader("Authorization")
        } else {
            val accessToken = runBlocking(Dispatchers.IO) {
                tokenRepository.getAccessToken()
            }

            if (!accessToken.isNullOrBlank()) {
                requestBuilder.header("Authorization", "Bearer $accessToken")
            } else {
                requestBuilder.removeHeader("Authorization")
            }

        }
        requestBuilder.removeHeader("No-Auth")

        return chain.proceed(requestBuilder.build())

    }
}