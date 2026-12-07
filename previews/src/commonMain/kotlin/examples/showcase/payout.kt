package examples.showcase.payout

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
import kotlin.math.roundToInt

@Composable
fun Example() {
    var currency by remember { mutableStateOf<String?>("USD, United States dollar") }
    var amount by remember { mutableFloatStateOf(2500f) }

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            CardTitle { Text("Payout threshold") }
            CardDescription { Text("Get paid once your balance passes this amount.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Label(text = "Currency")
                Select(
                    options = listOf("USD, United States dollar", "EUR, Euro", "IDR, Indonesian rupiah"),
                    selectedOption = currency,
                    onOptionSelected = { currency = it },
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Label(text = "Minimum payout")
                    Text("$${amount.roundToInt()}", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
                Slider(value = amount, onValueChange = { amount = it }, valueRange = 50f..10000f)
            }
        }
        CardFooter {
            Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Save threshold") }
        }
    }
}
