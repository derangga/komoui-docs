package examples.showcase.verify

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
    var code by remember { mutableStateOf("4821") }

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Verify your email") }
            CardDescription { Text("Enter the 6-digit code we sent to ayu@komoui.site.") }
        }
        CardContent {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                InputOTP(value = code, onValueChange = { code = it })
                Spacer(Modifier.height(12.dp))
                Text("Didn't get it? Resend in 0:42", fontSize = 13.sp, color = MaterialTheme.styles.mutedForeground)
            }
        }
        CardFooter {
            Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Verify") }
        }
    }
}
