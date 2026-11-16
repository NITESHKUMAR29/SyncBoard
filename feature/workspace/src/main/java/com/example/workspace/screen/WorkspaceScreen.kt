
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

@Composable
fun WorkspaceScreen() {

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
                    BoardScreen()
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