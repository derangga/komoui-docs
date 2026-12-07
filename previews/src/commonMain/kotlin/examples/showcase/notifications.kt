package examples.showcase.notifications

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.komoui.components.*
import com.komoui.themes.styles

@Composable
fun Example() {
    val items = listOf(
        "Transaction alerts" to "Every payment in or out.",
        "Security alerts" to "New sign-ins and password changes.",
        "Goal milestones" to "When a savings goal hits 25, 50 or 100%.",
        "Market updates" to "A weekly summary, sent on Mondays.",
    )
    val checked = remember { mutableStateListOf(true, true, false, false) }

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Notifications") }
            CardDescription { Text("Choose what we email you about.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                items.forEachIndexed { i, (title, text) ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text(text, fontSize = 12.sp, color = MaterialTheme.styles.mutedForeground)
                        }
                        Switch(checked = checked[i], onCheckedChange = { checked[i] = it })
                    }
                }
            }
        }
        // CardContent has no bottom padding; a CardFooter normally provides it.
        Spacer(Modifier.height(24.dp))
    }
}
