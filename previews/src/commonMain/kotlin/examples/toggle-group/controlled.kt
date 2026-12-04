package examples.toggle_group.controlled

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.komoui.components.ToggleGroup
import com.komoui.components.ToggleGroupItem
import com.komoui.components.ToggleGroupType

@Composable
fun Example() {
    var selected by remember { mutableStateOf(setOf("email")) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ToggleGroup(
            type = ToggleGroupType.Multiple,
            values = selected,
            onValuesChange = { selected = it },
        ) {
            ToggleGroupItem(value = "email") { Text("Email") }
            ToggleGroupItem(value = "sms") { Text("SMS") }
            ToggleGroupItem(value = "push") { Text("Push") }
        }
        Text("Selected: ${selected.sorted().joinToString().ifEmpty { "none" }}")
    }
}
