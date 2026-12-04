package com.example.network.dto


data class WorkSpaceResponseDto(
    val items: List<WorkSpaceDto>,
    val page: Int,
    val size: Int,
    val totalItems: Int,
    val totalPages: Int
)

data class WorkSpaceDto(
    val id: String,
    val name: String,
    val myRole: String,
    val ownerId: String,
    val memberCount: Int,
    val createdAt: String,
    val updatedAt: String
)