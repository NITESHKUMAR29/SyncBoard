package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "outbox")
data class OutBoxEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val entityType: String,
    val entityId: String,
    val operation: String,
    val payload: String,
    val createdAt: Long,
    val updatedAt: Long,
    val retryCount: Int=0

)
