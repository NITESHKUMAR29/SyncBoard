import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.designsystem.theme.DarkAccent
import com.example.designsystem.theme.DarkAccentTint
import com.example.designsystem.theme.DarkInk
import com.example.designsystem.theme.DarkMuted
import com.example.designsystem.theme.DarkSoft
import com.example.designsystem.theme.LightAccent
import com.example.designsystem.theme.LightAccentTint
import com.example.designsystem.theme.LightInk
import com.example.designsystem.theme.LightMuted
import com.example.designsystem.theme.LightSoft

enum class WorkspaceTab(
    val title: String,
    val icon: ImageVector
) {
    BOARDS("Boards", Icons.Outlined.Dashboard),
    TASKS("My tasks", Icons.Outlined.Checklist),
    ACTIVITY("Activity", Icons.Outlined.ShowChart),
    SETTINGS("Settings", Icons.Outlined.Tune)
}

@Composable
fun SyncBoardBottomBar(
    selectedTab: WorkspaceTab,
    onTabSelected: (WorkspaceTab) -> Unit,
    modifier: Modifier = Modifier
) {
    //val isDark = isSystemInDarkTheme()

    val backgroundColor =  LightSoft
    val selectedIndicator = LightAccentTint
    val selectedColor =  LightAccent
    val selectedText = LightInk
    val unselectedColor = LightMuted

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = backgroundColor,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            WorkspaceTab.entries.forEach { tab ->

                val isSelected = selectedTab == tab

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            onTabSelected(tab)
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(76.dp)
                            .height(48.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (isSelected) selectedIndicator
                                else Color.Transparent
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = tab.title,
                            modifier = Modifier.size(28.dp),
                            tint = if (isSelected) selectedColor
                            else unselectedColor
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = tab.title,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = if (isSelected) {
                                FontWeight.SemiBold
                            } else {
                                FontWeight.Medium
                            },
                            color = if (isSelected) selectedText else unselectedColor
                        )
                    )
                }
            }
        }
    }
}