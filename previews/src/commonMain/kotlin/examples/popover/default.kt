package examples.popover.default

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.ButtonSize
import com.komoui.components.ButtonVariant
import com.komoui.components.Popover

@Composable
fun Example() {
    var showPopover by remember { mutableStateOf(false) }

    Popover(
        open = showPopover,
        onDismissRequest = { showPopover = false },
        trigger = {
            Button(onClick = { showPopover = !showPopover }) {
                Text("Open Popover")
            }
        },
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Place any content here.")
            Text("This is your popover content.")
            Button(
                onClick = { showPopover = false },
                variant = ButtonVariant.Secondary,
                size = ButtonSize.Sm
            ) {
                Text("Close")
            }
        }
    }
}
