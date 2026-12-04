package com.example.workspace.screen

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.designsystem.component.SyncBoardBackButton
import com.example.domain.model.WorkSpace
import com.example.workspace.component.SyncMangerProfileButton
import com.example.workspace.component.WorkSpaceCard
import com.example.workspace.component.WorkSpaceCreateCard
import com.example.workspace.viewModel.WorkSpaceViewModel

@Composable
fun WorkSpaceScreen(
    modifier: Modifier = Modifier
) {
    val workspaceViewModel: WorkSpaceViewModel = hiltViewModel()

    val uiState by workspaceViewModel.workSpaceUiState.collectAsState()
    val getUiState by workspaceViewModel.getWorkSpaceUiState.collectAsState()

    val deleteUiState by workspaceViewModel.deleteWorkSpaceUiState.collectAsState()

    val loading = uiState.isLoading
    val isSuccessful = uiState.isSuccessful
    val context = LocalContext.current

    LaunchedEffect(uiState.isSuccessful) {
        if (isSuccessful) {
            Toast.makeText(context, "WorkSpace Created", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(deleteUiState.isSuccessful) {
        if (deleteUiState.isSuccessful) {
            Toast.makeText(context, "WorkSpace Deleted", Toast.LENGTH_SHORT).show()
        }
    }


    LaunchedEffect(Unit) {
        Log.d("WorkSpaceScreen", "LaunchedEffect: ")
        workspaceViewModel.refreshWorkSpaces()
    }




    Log.d("WorkSpaceScreen", "isLoading = ${uiState.isLoading}")
    if (uiState.error != null) {
        Log.d("WorkSpaceScreen", "WorkSpaceScreen: ${uiState.error}")
    }


    val workSpaces = getUiState.workSpaces ?: emptyList()

    Column(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.statusBars)
            .imePadding()
            .padding(
                horizontal = 16.dp,
                vertical = 16.dp
            )
    ) {


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                SyncBoardBackButton(
                    onBackClick = {

                    }
                )

                Text(
                    text = "Board Screen",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            SyncMangerProfileButton(
                name = "Aman Kumar",
                onClick = {}
            )
        }


        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                vertical = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            item {
                Text(
                    text = "Choose where you want to work. You can switch any time.",
                    style = MaterialTheme.typography.labelSmall
                )
            }

            items(
                items = workSpaces,
                key = { it.id }
            ) { workSpace ->
                val isSelected = workSpace.id == getUiState.selectedWorkSpaceId
                WorkSpaceCard(
                    workSpace = workSpace,
                    selected = isSelected,
                    onCardClick = {
                        workspaceViewModel.setSelectedWorkSpace(workSpace.id)
                    },
                    boardCount = 2,
                    onDeleteClick = {
                        workspaceViewModel.deleteWorkSpace(workSpace.id)
                    }
                )
            }
        }


        WorkSpaceCreateCard(
            onCreate = {
                workspaceViewModel.createWorkSpace(it)
            }, isLoader = loading
        )
    }
}