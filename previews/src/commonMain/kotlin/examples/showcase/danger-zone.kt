package examples.showcase.danger_zone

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
    Card(modifier = Modifier.width(380.dp)) {
        CardHeader {
            CardTitle { Text("Danger zone") }
            CardDescription { Text("These actions can't be undone.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Alert(
                    variant = AlertVariant.Destructive,
                    title = { Text("This project has 3 active deployments") },
                    description = { Text("Deleting it takes them offline right away.") },
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)) {
                    Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Archive") }
                    Button(onClick = {}, variant = ButtonVariant.Destructive) { Text("Delete project") }
                }
            }
        }
        // CardContent has no bottom padding; a CardFooter normally provides it.
        Spacer(Modifier.height(24.dp))
    }
}
