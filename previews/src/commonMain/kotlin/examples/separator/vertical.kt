package examples.separator.vertical

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Separator
import com.komoui.components.SeparatorOrientation

@Composable
fun Example() {
    Row(
        modifier = Modifier.height(24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Blog")
        Separator(orientation = SeparatorOrientation.Vertical)
        Text("Docs")
        Separator(orientation = SeparatorOrientation.Vertical)
        Text("Source")
    }
}
