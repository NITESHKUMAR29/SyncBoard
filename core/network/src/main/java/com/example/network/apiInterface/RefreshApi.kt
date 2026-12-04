package com.example.network.apiInterface

import com.example.network.dto.AuthResponseDto
import com.example.network.dto.RefreshTokenRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RefreshApi {
    @POST("auth/refresh")
    suspend fun refreshToken(@Body refreshTokenRequest: RefreshTokenRequestDto): Response<AuthResponseDto>

}