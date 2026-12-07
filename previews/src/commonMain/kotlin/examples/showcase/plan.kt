package examples.showcase.plan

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
    var plan by remember { mutableStateOf("pro") }

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Choose a plan") }
            CardDescription { Text("You can change plans at any time.") }
        }
        CardContent {
            RadioGroup(selectedValue = plan, onValueChange = { plan = it }, orientation = LayoutOrientation.Vertical) {
                RadioButtonWithLabel(value = "starter", label = "Starter, free for 3 projects")
                RadioButtonWithLabel(value = "pro", label = "Pro, $12 per month")
                RadioButtonWithLabel(value = "team", label = "Team, $49 per month")
            }
        }
        CardFooter {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Cancel") }
                Button(onClick = {}) { Text("Continue") }
            }
        }
    }
}
