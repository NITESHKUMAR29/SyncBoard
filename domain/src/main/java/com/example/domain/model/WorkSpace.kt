package com.example.domain.model

data class WorkSpace(
    val id: String,
    val name: String,
    val myRole: String,
    val ownerId: String,
    val memberCount: Int,
    val createdAt: String,
    val updatedAt: String
)
