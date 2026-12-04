package examples.toggle_group.disabled

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.ToggleGroup
import com.komoui.components.ToggleGroupItem
import com.komoui.components.ToggleGroupType

@Composable
fun Example() {
    ToggleGroup(
        type = ToggleGroupType.Single,
        initialValues = setOf("left"),
        enabled = false,
    ) {
        ToggleGroupItem(value = "left") { Text("Left") }
        ToggleGroupItem(value = "center") { Text("Center") }
        ToggleGroupItem(value = "right") { Text("Right") }
    }
}
