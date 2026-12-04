package examples.card.default

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Card
import com.komoui.components.CardContent
import com.komoui.components.CardDescription
import com.komoui.components.CardFooter
import com.komoui.components.CardHeader
import com.komoui.components.CardTitle

@Composable
fun Example() {
    Card(modifier = Modifier.width(350.dp)) {
        CardHeader {
            CardTitle { Text("Card title") }
            CardDescription { Text("Card description") }
        }
        CardContent {
            Text("This is the main content of the card.")
            Spacer(modifier = Modifier.height(8.dp))
            Text("You can place any composables here.")
        }
        CardFooter {
            Text("Card footer")
        }
    }
}
