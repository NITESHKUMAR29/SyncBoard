import android.graphics.drawable.Icon
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.board.component.CreateBoardBottomSheet
import com.example.board.viewmodel.BoardViewmodel
import com.example.designsystem.component.HorizontalSpace
import com.example.designsystem.component.VerticalSpace
import com.example.designsystem.theme.ButtonShape
import com.example.designsystem.theme.CardShape

@Composable
fun BoardScreen(modifier: Modifier = Modifier, onWorkSpaceClick: () -> Unit) {
    var showCreateBoardSheet by remember { mutableStateOf(false) }
    var boardName by remember { mutableStateOf("") }

    val boardViewmodel: BoardViewmodel = hiltViewModel()
    val workSpaceUiState by boardViewmodel.workSpaceUiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        boardViewmodel.getWorkSpace()
    }


    Column(modifier = modifier.padding(16.dp)) {

        Text(text = "Board Screen", style = MaterialTheme.typography.labelSmall)
        VerticalSpace(2)
        Row(
            modifier = modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onWorkSpaceClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when {
                workSpaceUiState.workSpaces != null -> {
                    Text(
                        text = workSpaceUiState.workSpaces!!.name,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                else -> {
                    Text(
                        text = "Board Screen",
                        modifier = modifier,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Add Note",
                modifier = Modifier.size(24.dp)
            )
        }

        VerticalSpace(8)

        SyncBoardSearchBar(
            "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = "Search boards"
        )
        VerticalSpace(12)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Board Screen", style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Row(
                modifier = modifier
                    .background(MaterialTheme.colorScheme.surface, shape = ButtonShape)
                    .border(1.dp, MaterialTheme.colorScheme.outline, shape = ButtonShape)
                    .clickable(onClick = { showCreateBoardSheet = true })
                    .padding(vertical = 10.dp, horizontal = 16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
                HorizontalSpace(4)
                Text(
                    text = "New Board", style = MaterialTheme.typography.labelLarge
                )


            }

            if (showCreateBoardSheet) {
                CreateBoardBottomSheet(
                    onDismiss = {
                        showCreateBoardSheet = false
                    },
                    onCreateBoard = {
                        // Create board action
                        showCreateBoardSheet = false
                    },
                    value = boardName,
                    onValueChange = {
                        boardName = it
                    }
                )
            }
        }
    }


}