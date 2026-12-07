package examples.showcase.team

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
    val members = listOf(
        Triple("SD", "Sofia Davis", "Owner"),
        Triple("JL", "Jackson Lee", "Developer"),
        Triple("IN", "Isabella Nguyen", "Designer"),
        Triple("WK", "William Kim", "Viewer"),
    )

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Team members") }
            CardDescription { Text("Invite your team to collaborate.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                members.forEach { (initials, name, role) ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Avatar(model = null, fallbackText = initials)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(name, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text(name.lowercase().replace(" ", ".") + "@example.com", fontSize = 12.sp, color = MaterialTheme.styles.mutedForeground)
                        }
                        Badge(variant = if (role == "Owner") BadgeVariant.Default else BadgeVariant.Outline) { Text(role) }
                    }
                }
            }
        }
        // CardContent has no bottom padding; a CardFooter normally provides it.
        Spacer(Modifier.height(24.dp))
    }
}
