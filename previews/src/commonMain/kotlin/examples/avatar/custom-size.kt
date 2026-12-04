package examples.avatar.custom_size

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.komoui.components.Avatar

@Composable
fun Example() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Avatar(model = null, fallbackText = "SM", size = 32.dp)
        Avatar(model = null, fallbackText = "MD")
        Avatar(model = null, fallbackText = "LG", size = 56.dp)
    }
}
