package examples.card.centered

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.Card
import com.komoui.components.CardDescription
import com.komoui.components.CardFooter
import com.komoui.components.CardHeader
import com.komoui.components.CardTitle

@Composable
fun Example() {
    Card(modifier = Modifier.width(350.dp)) {
        CardHeader(horizontalAlignment = Alignment.CenterHorizontally) {
            CardTitle { Text("Centered title") }
            CardDescription { Text("Subtitle text") }
        }
        CardFooter(horizontalArrangement = Arrangement.Center) {
            Button(onClick = {}) { Text("Action") }
        }
    }
}
