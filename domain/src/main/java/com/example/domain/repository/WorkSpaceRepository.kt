package com.example.domain.repository

import com.example.domain.model.WorkSpace
import kotlinx.coroutines.flow.Flow

interface WorkSpaceRepository {
    fun getAllWorkSpaces(): Flow<List<WorkSpace>>
    fun getWorkSpaceById(id: String?): Flow<WorkSpace?>
    suspend fun deleteWorkSpaceById(id: String):Result<Unit>
    suspend fun createWorkSpace(name: String):Result<WorkSpace>

    suspend fun refreshWorkSpaces()

}