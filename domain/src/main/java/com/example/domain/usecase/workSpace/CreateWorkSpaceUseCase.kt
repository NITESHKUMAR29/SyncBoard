package com.example.domain.usecase.workSpace

import com.example.domain.repository.WorkSpaceRepository
import javax.inject.Inject

class CreateWorkSpaceUseCase @Inject constructor(private val workSpaceRepository: WorkSpaceRepository) {
    suspend operator fun invoke(name: String) = workSpaceRepository.createWorkSpace(name)
}