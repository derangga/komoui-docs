package examples.multi_select.default

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.MultiSelect

@Composable
fun Example() {
    var selected by remember { mutableStateOf(setOf<String>()) }

    MultiSelect(
        options = listOf("Android", "iOS", "Desktop", "Web"),
        selectedOptions = selected,
        onSelectionChange = { selected = it },
        label = { it },
        modifier = Modifier.width(280.dp),
        placeholder = "Select platforms...",
    )
}
