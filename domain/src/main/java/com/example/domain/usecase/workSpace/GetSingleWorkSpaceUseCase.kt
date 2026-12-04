package com.example.domain.usecase.workSpace

import com.example.domain.repository.WorkSpaceRepository
import javax.inject.Inject

class GetSingleWorkSpaceUseCase @Inject constructor(private val workSpaceRepository: WorkSpaceRepository) {
     operator fun invoke(id: String?) = workSpaceRepository.getWorkSpaceById(id)
}