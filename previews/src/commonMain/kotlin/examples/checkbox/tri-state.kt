package examples.checkbox.tri_state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import com.komoui.components.Checkbox
import com.komoui.components.TriStateCheckbox

@Composable
fun Example() {
    val options = listOf("Email", "SMS", "Push")
    var selected by remember { mutableStateOf(setOf("Email")) }
    val all = when (selected.size) {
        0 -> ToggleableState.Off
        options.size -> ToggleableState.On
        else -> ToggleableState.Indeterminate
    }

    Column {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            TriStateCheckbox(
                state = all,
                onClick = { selected = if (all == ToggleableState.On) emptySet() else options.toSet() },
            )
            Text("All notifications")
        }
        options.forEach { option ->
            Row(
                modifier = Modifier.padding(start = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Checkbox(
                    checked = option in selected,
                    onCheckedChange = { selected = if (it) selected + option else selected - option },
                )
                Text(option)
            }
        }
    }
}
