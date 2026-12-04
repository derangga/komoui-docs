package examples.alert.destructive

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Alert
import com.komoui.components.AlertVariant

@Composable
fun Example() {
    Alert(
        modifier = Modifier.width(350.dp),
        variant = AlertVariant.Destructive,
        title = { Text("Error") },
        description = { Text("Your session has expired. Please log in again.") },
    )
}
