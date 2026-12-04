package examples.radio_group.default

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.LayoutOrientation
import com.komoui.components.RadioButtonWithLabel
import com.komoui.components.RadioGroup

@Composable
fun Example() {
    var selectedOption by remember { mutableStateOf("") }

    Column {
        Text(
            text = "Select an option:",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        RadioGroup(
            selectedValue = selectedOption,
            onValueChange = { selectedOption = it },
            orientation = LayoutOrientation.Vertical
        ) {
            RadioButtonWithLabel(value = "option-a", label = "Option A")
            RadioButtonWithLabel(value = "option-b", label = "Option B")
            RadioButtonWithLabel(value = "option-c", label = "Option C")
            RadioButtonWithLabel(value = "option-d", label = "Option D (disabled)", enabled = false)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Selected: $selectedOption",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
