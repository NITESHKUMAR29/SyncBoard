package com.example.workspace.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.repository.SaveWorkSpaceIdRepository
import com.example.domain.repository.WorkSpaceRepository
import com.example.domain.usecase.workSpace.CreateWorkSpaceUseCase
import com.example.domain.usecase.workSpace.DeleteWorkSpaceUseCase
import com.example.domain.usecase.workSpace.GetWorkSpacesUseCases
import com.example.workspace.uiState.WorkSpaceUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class WorkSpaceViewModel @Inject constructor(
    private val createWorkSpaceUseCase: CreateWorkSpaceUseCase,
    private val getWorkSpaceUseCases: GetWorkSpacesUseCases,
    private val workSpaceRepository: WorkSpaceRepository,
    private val deleteWorkSpaceUseCase: DeleteWorkSpaceUseCase,
    private val saveWorkSpaceIdRepository: SaveWorkSpaceIdRepository
) :
    ViewModel() {
    private val _workSpaceUiState = MutableStateFlow(WorkSpaceUiState())
    val workSpaceUiState = _workSpaceUiState.asStateFlow()


    private val _getWorkSpaceUiState = MutableStateFlow(WorkSpaceUiState())
    val getWorkSpaceUiState = _getWorkSpaceUiState.asStateFlow()


    private val _deleteWorkSpaceUiState = MutableStateFlow(WorkSpaceUiState())
    val deleteWorkSpaceUiState = _deleteWorkSpaceUiState.asStateFlow()

    init {
        getWorkSpaces()
    }

    fun createWorkSpace(name: String) {
        viewModelScope.launch {
            _workSpaceUiState.update {
                it.copy(isLoading = true)
            }
            val result = createWorkSpaceUseCase(name)
            result.onSuccess {
                _workSpaceUiState.update {
                    it.copy(
                        isSuccessful = true,
                        isLoading = false
                    )
                }

            }.onFailure {
                _workSpaceUiState.update { errorState ->
                    errorState.copy(
                        error = it.message,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun deleteWorkSpace(id: String) {
        viewModelScope.launch {
            _deleteWorkSpaceUiState.update {
                it.copy(
                    isLoading = true
                )
            }
            val result = deleteWorkSpaceUseCase(id)
            result.onSuccess {
                _deleteWorkSpaceUiState.update {
                    it.copy(
                        isSuccessful = true,
                        isLoading = false
                    )
                }
            }.onFailure {
                _deleteWorkSpaceUiState.update { errorState ->
                    errorState.copy(
                        error = it.message,
                        isLoading = false
                    )
                }

            }
        }
    }

    fun getWorkSpaces() {
        viewModelScope.launch {
            val savedWorkSpaceId = saveWorkSpaceIdRepository.getWorkSpaceId()
            getWorkSpaceUseCases().collect { list ->

                _getWorkSpaceUiState.update { currentState ->
                    val targetId = currentState.selectedWorkSpaceId ?: savedWorkSpaceId
                    val validSelectedId = list.firstOrNull { it.id == targetId }?.id
                        ?: list.firstOrNull()?.id
                    currentState.copy(
                        workSpaces = list,
                        isSuccessful = true,
                        selectedWorkSpaceId = validSelectedId
                    )

                }
            }

        }
    }

    fun setSelectedWorkSpace(id: String) {
        viewModelScope.launch {
            saveWorkSpaceIdRepository.saveWorkSpaceId(id)
            _getWorkSpaceUiState.update {
                it.copy(
                    selectedWorkSpaceId = id
                )
            }
        }

    }

    fun refreshWorkSpaces() {
        viewModelScope.launch {
            workSpaceRepository.refreshWorkSpaces()
        }
    }
}


