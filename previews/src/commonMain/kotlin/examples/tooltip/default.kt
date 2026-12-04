package examples.tooltip.default

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.Tooltip

@Composable
fun Example() {
    Tooltip(text = "Add to library") {
        Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Hover me") }
    }
}
