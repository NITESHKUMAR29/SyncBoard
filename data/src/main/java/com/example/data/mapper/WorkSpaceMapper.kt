package com.example.data.mapper

import com.example.data.local.entity.WorkSpaceEntity
import com.example.domain.model.WorkSpace
import com.example.domain.model.WorkSpaceRequest
import com.example.network.dto.WorkSpaceRequestDto
import com.example.network.dto.WorkSpaceDto

fun WorkSpaceDto.toWorkSpace(): WorkSpace {
    return WorkSpace(
        id = id,
        name = name,
        myRole = myRole,
        ownerId = ownerId,
        memberCount = memberCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun WorkSpaceRequest.toWorkSpaceRequestDto(): WorkSpaceRequestDto {
    return WorkSpaceRequestDto(
        name = name
    )
}

fun WorkSpaceDto.toWorkSpaceEntity(): WorkSpaceEntity {
    return WorkSpaceEntity(
        id = id,
        name = name,
        myRole = myRole,
        ownerId = ownerId,
        memberCount = memberCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun WorkSpaceEntity.toWorkSpaceEntity(): WorkSpace{
    return WorkSpace(
        id = id,
        name = name,
        myRole = myRole,
        ownerId = ownerId,
        memberCount = memberCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}




fun WorkSpaceEntity.toWorkSpace(): WorkSpace {
    return WorkSpace(
        id = id,
        name = name,
        myRole = myRole,
        ownerId = ownerId,
        memberCount = memberCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

