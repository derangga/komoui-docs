package examples.toggle.disabled

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Toggle

@Composable
fun Example() {
    Toggle(enabled = false) { Text("Disabled") }
}
