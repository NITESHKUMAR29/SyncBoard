package com.example.network.apiInterface

import com.example.network.dto.AuthResponseDto
import com.example.network.dto.LoginRequestDto
import com.example.network.dto.SignUpRequestDto
import com.example.network.dto.WorkSpaceRequestDto
import com.example.network.dto.WorkSpaceDto
import com.example.network.dto.WorkSpaceResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path

interface SyncBoardApi {

    @Headers("No-Auth: true")
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequestDto): Response<AuthResponseDto>

    @Headers("No-Auth: true")
    @POST("auth/register")
    suspend fun register(@Body signUpRequest: SignUpRequestDto): Response<AuthResponseDto>

    @GET("workspaces")
    suspend fun getWorkSpaces(): Response<WorkSpaceResponseDto>

    @DELETE("workspaces/{id}")
    suspend fun deleteWorkSpace(@Path("id") id: String): Response<Unit>



    @POST("workspaces")
    suspend fun createWorkSpace(@Body workSpaceRequest: WorkSpaceRequestDto): Response<WorkSpaceDto>

}