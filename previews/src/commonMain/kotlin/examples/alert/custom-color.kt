package examples.alert.custom_color

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.komoui.components.Alert
import com.komoui.components.AlertDefaults

@Composable
fun Example() {
    Alert(
        modifier = Modifier.width(350.dp),
        icon = { Icon(Icons.Outlined.Info, contentDescription = null, tint = Color.White) },
        title = { Text("Information") },
        description = { Text("This is helpful information you need to know.") },
        colors = AlertDefaults.colors().copy(
            backgroundColor = Color(0xFF1E3A5F),
            borderColors = Color(0xFF2D5A8E),
            titleColor = Color.White,
            descriptionColor = Color.White.copy(alpha = 0.8f),
        ),
    )
}
