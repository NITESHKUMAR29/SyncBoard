package com.example.board.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.board.uiState.WorkSpaceUiState
import com.example.domain.repository.SaveWorkSpaceIdRepository
import com.example.domain.usecase.workSpace.GetSingleWorkSpaceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BoardViewmodel @Inject constructor(
    private val getSingleWorkSpaceUseCase: GetSingleWorkSpaceUseCase,
    private val saveWorkSpaceIdRepository: SaveWorkSpaceIdRepository
) : ViewModel() {

    private val _workSpaceUiState = MutableStateFlow(WorkSpaceUiState())
    val workSpaceUiState = _workSpaceUiState.asStateFlow()





    fun getWorkSpace() {
        viewModelScope.launch {
            val savedWorkSpaceId = saveWorkSpaceIdRepository.getWorkSpaceId()

            val workSpace = getSingleWorkSpaceUseCase(savedWorkSpaceId)

            workSpace.collect{ workSpace->
                _workSpaceUiState.update {
                    it.copy(
                        workSpaces = workSpace
                    )
                }
            }
        }
    }
}