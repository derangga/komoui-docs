package examples.toggle_group.multiple

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import com.komoui.components.ToggleGroup
import com.komoui.components.ToggleGroupItem
import com.komoui.components.ToggleGroupType

@Composable
fun Example() {
    ToggleGroup(
        type = ToggleGroupType.Multiple,
        initialValues = setOf("bold", "italic"),
    ) {
        ToggleGroupItem(value = "bold") { Text("Bold", fontWeight = FontWeight.Bold) }
        ToggleGroupItem(value = "italic") { Text("Italic", fontStyle = FontStyle.Italic) }
        ToggleGroupItem(value = "underline") { Text("Underline", textDecoration = TextDecoration.Underline) }
    }
}
