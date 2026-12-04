package com.example.domain.usecase.workSpace

import com.example.domain.repository.WorkSpaceRepository
import javax.inject.Inject

class GetWorkSpacesUseCases @Inject constructor(private val workSpaceRepository: WorkSpaceRepository)  {

     operator fun invoke()=workSpaceRepository.getAllWorkSpaces()

}