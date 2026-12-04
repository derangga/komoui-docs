package examples.button_group.with_icon_button

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Button
import com.komoui.components.ButtonGroup
import com.komoui.components.ButtonSize
import com.komoui.components.ButtonVariant
import com.komoui.components.IconButton

@Composable
fun Example() {
    ButtonGroup {
        item { Button(onClick = {}, variant = ButtonVariant.Outline, size = ButtonSize.Sm) { Text("Follow") } }
        item {
            IconButton(onClick = {}, variant = ButtonVariant.Outline) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "More options")
            }
        }
    }
}
