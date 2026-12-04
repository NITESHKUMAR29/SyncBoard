package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.OutBoxEntity

@Dao
interface OutBoxDao {

    @Insert
    suspend fun insert(outBoxEntity: OutBoxEntity)

    @Query("SELECT * FROM outbox WHERE retryCount < :maxRetries ORDER BY createdAt ASC LIMIT :limit")
    suspend fun getPendingOperations(maxRetries: Int, limit: Int = 50): List<OutBoxEntity>

    @Query("UPDATE outbox SET retryCount = retryCount + 1 WHERE id = :id")
    suspend fun incrementRetryCount(id: Int)

    @Query("DELETE FROM outbox WHERE id = :id")
    suspend fun delete(id: Int)
}

