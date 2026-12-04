package examples.dropdown_menu.default

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Button
import com.komoui.components.DropdownMenu
import com.komoui.components.DropdownMenuItem
import com.komoui.components.DropdownMenuSeparator

@Composable
fun Example() {
    var showDropdown by remember { mutableStateOf(false) }

    DropdownMenu(
        expanded = showDropdown,
        onDismissRequest = { showDropdown = false },
        trigger = {
            Button(onClick = { showDropdown = !showDropdown }) {
                Text("Open Menu")
            }
        }
    ) {
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("New Team")
        }
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("Settings")
        }
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("Keyboard shortcuts")
        }
        DropdownMenuSeparator()
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("GitHub")
        }
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("Support")
        }
        DropdownMenuItem(onClick = { }, enabled = false) {
            Text("API (Disabled)")
        }
        DropdownMenuSeparator()
        DropdownMenuItem(onClick = { showDropdown = false }) {
            Text("Log out")
        }
    }
}
