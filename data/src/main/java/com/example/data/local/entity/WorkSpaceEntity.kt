package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workSpace")
data class WorkSpaceEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val myRole: String,
    val ownerId: String,
    val memberCount: Int,
    val createdAt: String,
    val updatedAt: String
)