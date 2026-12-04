package examples.alert.default

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Alert

@Composable
fun Example() {
    Alert(
        modifier = Modifier.width(350.dp),
        title = { Text("Heads up!") },
        description = { Text("You can add components to your app using the CLI.") },
    )
}
