package examples.tooltip.icon_button

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import com.komoui.components.ButtonVariant
import com.komoui.components.IconButton
import com.komoui.components.Tooltip

@Composable
fun Example() {
    Tooltip(text = "Add item") {
        IconButton(onClick = {}, variant = ButtonVariant.Outline) {
            Icon(Icons.Default.Add, contentDescription = "Add item")
        }
    }
}
