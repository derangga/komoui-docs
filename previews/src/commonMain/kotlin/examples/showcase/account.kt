package examples.showcase.account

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
    var email by remember { mutableStateOf("ayu@komoui.site") }
    var password by remember { mutableStateOf("") }

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Account access") }
            CardDescription { Text("Update the email and password you sign in with.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Label(text = "Email")
                Input(value = email, onValueChange = { email = it }, singleLine = true)
                Spacer(Modifier.height(4.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Label(text = "Current password")
                    Text("Forgot?", fontSize = 13.sp, color = MaterialTheme.styles.mutedForeground)
                }
                Input(value = password, onValueChange = { password = it }, placeholder = "Enter your password", singleLine = true)
            }
        }
        CardFooter {
            Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Update security") }
        }
    }
}
