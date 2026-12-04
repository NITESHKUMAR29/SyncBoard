package com.example.data.repository

import com.example.data.local.dao.WorkSpaceDao
import com.example.data.mapper.toWorkSpace
import com.example.data.mapper.toWorkSpaceEntity
import com.example.data.mapper.toWorkSpaceRequestDto
import com.example.data.network.ApiErrorHandler
import com.example.domain.model.WorkSpace
import com.example.domain.model.WorkSpaceRequest
import com.example.domain.repository.WorkSpaceRepository
import com.example.network.apiInterface.SyncBoardApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WorkSpaceRepositoryImpl @Inject constructor(
    private val workSpaceApi: SyncBoardApi, private val workSpaceDao: WorkSpaceDao
) : WorkSpaceRepository {
    override fun getAllWorkSpaces(): Flow<List<WorkSpace>> {
        return workSpaceDao.getAllWorkSpaces().map { entities -> entities.map { it.toWorkSpace() } }
    }

    override fun getWorkSpaceById(id: String?): Flow<WorkSpace?> {
        return workSpaceDao.getWorkSpaceById(id).map { it?.toWorkSpace() }
    }

    override suspend fun deleteWorkSpaceById(id: String): Result<Unit> {
        return try {
            val deleteResponse = workSpaceApi.deleteWorkSpace(id)
            if (deleteResponse.isSuccessful) {
                workSpaceDao.deleteWorkSpaceById(id)
                Result.success(Unit)
            } else {
                Result.failure(ApiErrorHandler.handleResponse(deleteResponse))
            }
        } catch (e: Exception) {
            Result.failure(ApiErrorHandler.handleException(e))
        }
    }

    override suspend fun createWorkSpace(name: String): Result<WorkSpace> {


        return try {
            val workspace = WorkSpaceRequest(name = name)
            val requestDto = workspace.toWorkSpaceRequestDto()

            val response = workSpaceApi.createWorkSpace(requestDto)

            if (response.isSuccessful && response.body() != null) {
                val result = response.body()!!.toWorkSpace()
                workSpaceDao.upsertWorkspace(
                    response.body()?.toWorkSpaceEntity()
                        ?: return Result.failure(ApiErrorHandler.handleResponse(response))
                )
                Result.success(result)
            } else {
                Result.failure(ApiErrorHandler.handleResponse(response))


            }

        } catch (e: Exception) {
            Result.failure(ApiErrorHandler.handleException(e))
        }
    }


    override suspend fun refreshWorkSpaces() {
        val response = workSpaceApi.getWorkSpaces()

        if (!response.isSuccessful) return

        val body = response.body() ?: return

        val entities = body.items.map { it.toWorkSpaceEntity() }

        workSpaceDao.replaceAllWorkspaces(entities)
    }
}

