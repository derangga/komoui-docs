package examples.command.default

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Command
import com.komoui.components.CommandItem
import com.komoui.themes.styles

@Composable
fun Example() {
    var last by remember { mutableStateOf("None") }
    val items = remember {
        listOf(
            CommandItem("Calendar", onSelect = { last = "Calendar" }, icon = Icons.Default.DateRange, group = "Suggestions"),
            CommandItem("Profile", onSelect = { last = "Profile" }, icon = Icons.Default.Person, group = "Settings", shortcut = "⌘P"),
            CommandItem("Preferences", onSelect = { last = "Preferences" }, icon = Icons.Default.Settings, group = "Settings", keywords = listOf("options")),
            CommandItem("Billing", onSelect = {}, group = "Settings", enabled = false),
        )
    }

    Column(Modifier.width(320.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Command(items = items, maxHeight = 220.dp)
        Text("Last action: $last", color = MaterialTheme.styles.mutedForeground)
    }
}
