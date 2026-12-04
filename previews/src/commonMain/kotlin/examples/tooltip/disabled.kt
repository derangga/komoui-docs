package examples.tooltip.disabled

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.Tooltip

@Composable
fun Example() {
    Tooltip(text = "You will not see this", enabled = false) {
        Button(onClick = {}, variant = ButtonVariant.Outline) { Text("No tooltip") }
    }
}
