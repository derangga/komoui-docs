package examples.alert.with_icon

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Alert

@Composable
fun Example() {
    Alert(
        modifier = Modifier.width(350.dp),
        icon = { Icon(Icons.Outlined.Info, contentDescription = null) },
        title = { Text("Tip") },
        description = { Text("This is a helpful tip for using the application effectively.") },
    )
}
