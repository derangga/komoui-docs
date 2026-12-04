package examples.toggle_group.outline

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.ToggleGroup
import com.komoui.components.ToggleGroupItem
import com.komoui.components.ToggleGroupType
import com.komoui.components.ToggleVariant

@Composable
fun Example() {
    ToggleGroup(
        type = ToggleGroupType.Single,
        variant = ToggleVariant.Outline,
    ) {
        ToggleGroupItem(value = "day") { Text("Day") }
        ToggleGroupItem(value = "week") { Text("Week") }
        ToggleGroupItem(value = "month") { Text("Month") }
    }
}
