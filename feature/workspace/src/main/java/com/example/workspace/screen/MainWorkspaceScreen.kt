package com.example.workspace.screen

import ActivityScreen
import BoardScreen
import SettingsScreen
import SyncBoardBottomBar
import TaskScreen
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.navigation.WorkSpaceSelectionRoute

@Composable
fun MainWorkspaceScreen(navController: NavHostController) {

    var selectedTab by remember {
        mutableStateOf(WorkspaceTab.BOARDS)
    }

    Scaffold(
        bottomBar = {
            SyncBoardBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            when (selectedTab) {

                WorkspaceTab.BOARDS -> {
                    BoardScreen(
                        modifier = Modifier,
                        onWorkSpaceClick = { navController.navigate(WorkSpaceSelectionRoute) })
                }

                WorkspaceTab.TASKS -> {
                    TaskScreen()
                }

                WorkspaceTab.ACTIVITY -> {
                    ActivityScreen()
                }

                WorkspaceTab.SETTINGS -> {
                    SettingsScreen()
                }
            }
        }
    }
}