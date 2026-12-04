package examples.toggle.outline

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Toggle
import com.komoui.components.ToggleVariant

@Composable
fun Example() {
    Toggle(variant = ToggleVariant.Outline) { Text("Italic") }
}
