package examples.sheet.top

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Button
import com.komoui.components.DrawerDescription
import com.komoui.components.DrawerTitle
import com.komoui.components.Sheet
import com.komoui.components.SheetSide

@Composable
fun Example() {
    var open by remember { mutableStateOf(false) }

    Button(onClick = { open = true }) { Text("Open Top") }

    Sheet(
        open = open,
        onDismissRequest = { open = false },
        side = SheetSide.Top,
        title = { DrawerTitle { Text("Notifications") } },
        description = { DrawerDescription { Text("You have 3 unread messages.") } },
    ) {
        Text("Your build finished.")
        Text("A teammate left a comment.")
    }
}
