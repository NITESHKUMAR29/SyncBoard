package com.example.domain.repository

interface SaveWorkSpaceIdRepository {
    suspend fun saveWorkSpaceId(workSpaceId: String)
    suspend fun getWorkSpaceId(): String?
}