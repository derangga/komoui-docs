package examples.dropdown_menu.items

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Button
import com.komoui.components.DropdownMenu
import com.komoui.components.DropdownMenuCheckboxItem
import com.komoui.components.DropdownMenuItem
import com.komoui.components.DropdownMenuLabel
import com.komoui.components.DropdownMenuRadioItem
import com.komoui.components.DropdownMenuSeparator
import com.komoui.components.DropdownMenuShortcut
import com.komoui.components.DropdownMenuSub

@Composable
fun Example() {
    var open by remember { mutableStateOf(false) }
    var statusBar by remember { mutableStateOf(true) }
    var side by remember { mutableStateOf("Left") }

    DropdownMenu(
        expanded = open,
        onDismissRequest = { open = false },
        trigger = {
            Button(onClick = { open = !open }) { Text("View options") }
        }
    ) {
        DropdownMenuLabel("View")
        DropdownMenuCheckboxItem(checked = statusBar, onCheckedChange = { statusBar = it }) {
            Text("Status bar")
        }
        DropdownMenuSeparator()
        DropdownMenuLabel("Panel side")
        DropdownMenuRadioItem(selected = side == "Left", onClick = { side = "Left" }) {
            Text("Left")
        }
        DropdownMenuRadioItem(selected = side == "Right", onClick = { side = "Right" }) {
            Text("Right")
        }
        DropdownMenuSeparator()
        DropdownMenuItem(onClick = { open = false }) {
            Text("Search")
            DropdownMenuShortcut("⌘K")
        }
        DropdownMenuSub("Share") {
            DropdownMenuItem(onClick = { open = false }) { Text("Email") }
            DropdownMenuItem(onClick = { open = false }) { Text("Message") }
        }
    }
}
