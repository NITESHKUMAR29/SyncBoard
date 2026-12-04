package com.example.board.component

import SyncBoardBottomSheet
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.example.designsystem.component.SyncBoardInput
import com.example.designsystem.component.SyncBoardSheetActions
import com.example.designsystem.component.VerticalSpace

@Composable
fun CreateBoardBottomSheet(
    onDismiss: () -> Unit,
    onCreateBoard: () -> Unit,
    value: String,
    onValueChange: (String) -> Unit
) {
    SyncBoardBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Text(
            text = "New board",
            style = MaterialTheme.typography.displayMedium
        )

        VerticalSpace(16)

        SyncBoardInput(
            value = value,
            onValueChange = onValueChange,
            title = "Board name"
        )

        VerticalSpace(24)

        SyncBoardSheetActions(
            onCancel = onDismiss,
            onConfirm = onCreateBoard,
            confirmText = "Create board"
        )
        VerticalSpace(8)
    }
}