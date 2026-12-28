package examples.command.dialog

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.CommandDialog
import com.komoui.components.CommandItem

@Composable
fun Example() {
    var open by remember { mutableStateOf(false) }

    Button(onClick = { open = true }, variant = ButtonVariant.Outline) {
        Text("Search commands")
    }
    CommandDialog(
        open = open,
        onDismissRequest = { open = false },
        items = listOf(
            CommandItem("New file", onSelect = {}, group = "File", shortcut = "⌘N", keywords = listOf("create")),
            CommandItem("Save", onSelect = {}, group = "File", shortcut = "⌘S"),
            CommandItem("Toggle theme", onSelect = {}, group = "View"),
        ),
    )
}
