package examples.button_group.mixed_variants

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonGroup
import com.komoui.components.ButtonVariant

@Composable
fun Example() {
    ButtonGroup {
        item { Button(onClick = {}) { Text("Save") } }
        item { Button(onClick = {}, variant = ButtonVariant.Secondary) { Text("Draft") } }
        item { Button(onClick = {}, variant = ButtonVariant.Destructive) { Text("Delete") } }
    }
}
