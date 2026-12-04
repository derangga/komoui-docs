package examples.card.custom_radius

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Card
import com.komoui.components.CardContent
import com.komoui.components.CardHeader
import com.komoui.components.CardTitle

@Composable
fun Example() {
    Card(
        modifier = Modifier.width(350.dp),
        radius = 4.dp,
    ) {
        CardHeader {
            CardTitle { Text("Sharp corners") }
        }
        CardContent(modifier = Modifier.padding(bottom = 16.dp)) {
            Text("This card uses a 4 dp corner radius.")
        }
    }
}
