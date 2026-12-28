package examples.multi_select.searchable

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
    var selected by remember { mutableStateOf(setOf("Apple")) }

    MultiSelect(
        options = listOf("Apple", "Banana", "Mango", "Carrot", "Spinach"),
        selectedOptions = selected,
        onSelectionChange = { selected = it },
        label = { it },
        modifier = Modifier.width(280.dp),
        searchable = true,
        optionEnabled = { it != "Banana" },
        optionGroup = { if (it == "Carrot" || it == "Spinach") "Vegetables" else "Fruits" },
    )
}
