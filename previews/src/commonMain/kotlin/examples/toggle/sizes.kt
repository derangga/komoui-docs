package examples.toggle.sizes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.komoui.components.Toggle
import com.komoui.components.ToggleSize
import com.komoui.components.ToggleVariant

@Composable
fun Example() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Toggle(variant = ToggleVariant.Outline, size = ToggleSize.Sm) { Text("Small") }
        Toggle(variant = ToggleVariant.Outline, size = ToggleSize.Default) { Text("Default") }
        Toggle(variant = ToggleVariant.Outline, size = ToggleSize.Lg) { Text("Large") }
    }
}
