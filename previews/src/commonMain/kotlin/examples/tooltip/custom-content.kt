package examples.tooltip.custom_content

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.Tooltip

@Composable
fun Example() {
    Tooltip(
        tooltip = {
            Column {
                Text("Save changes", fontWeight = FontWeight.SemiBold)
                Text("Writes the draft to disk")
            }
        },
    ) {
        Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Save") }
    }
}
