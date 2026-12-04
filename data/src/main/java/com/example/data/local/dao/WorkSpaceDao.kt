package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.data.local.entity.WorkSpaceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkSpaceDao {

    @Query("SELECT * FROM workSpace ORDER BY updatedAt DESC")
    fun getAllWorkSpaces(): Flow<List<WorkSpaceEntity>>

    @Query("SELECT * FROM workSpace WHERE id = :id")
    fun getWorkSpaceById(id: String?): Flow<WorkSpaceEntity?>

    @Query("DELETE FROM workSpace WHERE id = :id")
    suspend fun deleteWorkSpaceById(id: String)

    @Upsert
    suspend fun upsertWorkspaces(workspaces: List<WorkSpaceEntity>)

    @Upsert
    suspend fun upsertWorkspace(workspaces: WorkSpaceEntity)

    @Transaction
    suspend fun replaceAllWorkspaces(workspaces: List<WorkSpaceEntity>) {
        deleteAllWorkSpaces()
        upsertWorkspaces(workspaces)
    }


    @Query("DELETE FROM workSpace")
    suspend fun deleteAllWorkSpaces()
}