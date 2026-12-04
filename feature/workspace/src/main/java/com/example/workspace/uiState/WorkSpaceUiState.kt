package com.example.workspace.uiState

import com.example.domain.model.WorkSpace

data class WorkSpaceUiState (
    val isLoading: Boolean=false,
    val workSpaces: List<WorkSpace>?=null,
    val error: String?=null,
    val isSuccessful: Boolean=false,
    val selectedWorkSpaceId: String?=null

)

