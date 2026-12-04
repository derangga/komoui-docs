package examples.combobox.default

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
import com.komoui.components.ComboBox
import com.komoui.themes.styles

@Composable
fun Example() {
    val languages = remember {
        listOf(
            "JavaScript", "Python", "Java", "C#", "C++",
            "Ruby", "Swift", "Go", "Kotlin", "TypeScript", "Rust",
        )
    }
    var selected by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ComboBox(
            options = languages,
            selectedOption = selected,
            onOptionSelected = { selected = it },
            modifier = Modifier.width(280.dp),
            placeholder = "Select a language...",
        )

        Text(
            text = "Selected: ${selected ?: "None"}",
            color = MaterialTheme.styles.mutedForeground,
        )
    }
}
