package examples.select.default

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Select

@Composable
fun Example() {
    val fruits = remember {
        listOf(
            "Apple", "Banana", "Cherry", "Date", "Elderberry",
            "Fig", "Grape", "Honeydew", "Kiwi", "Lemon",
            "Mango", "Nectarine", "Orange", "Peach"
        )
    }
    var selectedFruit by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Select(
            options = fruits,
            selectedOption = selectedFruit,
            onOptionSelected = { selectedFruit = it },
            modifier = Modifier.width(350.dp),
            placeholder = "Select a fruit..."
        )
        Text(
            text = "Selected: ${selectedFruit ?: "None"}",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
