package examples.showcase.orders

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
    var tab by remember { mutableIntStateOf(0) }
    val orders = listOf(
        Triple("#3210", "Olivia Martin", "Paid"),
        Triple("#3209", "Ava Johnson", "Pending"),
        Triple("#3208", "Michael Brown", "Refunded"),
    )

    Card(modifier = Modifier.width(400.dp)) {
        CardHeader {
            CardTitle { Text("Recent orders") }
        }
        CardContent {
            Tabs(selectedTabIndex = tab, onTabSelected = { tab = it }, tabs = listOf("All", "Paid", "Pending"), modifier = Modifier.fillMaxWidth()) { _ -> }
            Column(Modifier.padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                orders.forEach { (id, name, status) ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(id, fontSize = 13.sp, color = MaterialTheme.styles.mutedForeground, modifier = Modifier.width(56.dp))
                        Text(name, fontSize = 14.sp, modifier = Modifier.weight(1f))
                        Badge(
                            variant = when (status) {
                                "Paid" -> BadgeVariant.Default
                                "Pending" -> BadgeVariant.Secondary
                                else -> BadgeVariant.Outline
                            }
                        ) { Text(status) }
                    }
                }
            }
        }
        // CardContent has no bottom padding; a CardFooter normally provides it.
        Spacer(Modifier.height(24.dp))
    }
}
