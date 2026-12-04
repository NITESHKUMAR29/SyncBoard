package com.example.domain.usecase.workSpace

import com.example.domain.repository.WorkSpaceRepository
import javax.inject.Inject

class DeleteWorkSpaceUseCase @Inject constructor(private val workSpaceRepository: WorkSpaceRepository) {
    suspend operator fun invoke(id: String) = workSpaceRepository.deleteWorkSpaceById(id)
}