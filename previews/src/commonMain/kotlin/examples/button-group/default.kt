package examples.button_group.default

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonGroup
import com.komoui.components.ButtonVariant

@Composable
fun Example() {
    ButtonGroup {
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Archive") } }
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Report") } }
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Snooze") } }
    }
}
