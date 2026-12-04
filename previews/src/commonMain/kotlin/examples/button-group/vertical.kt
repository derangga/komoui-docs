package examples.button_group.vertical

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonGroup
import com.komoui.components.ButtonGroupOrientation
import com.komoui.components.ButtonVariant

@Composable
fun Example() {
    ButtonGroup(orientation = ButtonGroupOrientation.Vertical) {
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Top") } }
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Middle") } }
        item { Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Bottom") } }
    }
}
