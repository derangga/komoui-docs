package examples.sheet.right

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import com.komoui.components.Button
import com.komoui.components.DrawerDescription
import com.komoui.components.DrawerTitle
import com.komoui.components.Input
import com.komoui.components.Sheet

@Composable
fun Example() {
    var name by remember { mutableStateOf("") }
    var open by remember { mutableStateOf(false) }

    Button(onClick = { open = true }) { Text("Open Right") }

    Sheet(
        open = open,
        onDismissRequest = { open = false },
        title = { DrawerTitle { Text("Edit profile") } },
        description = { DrawerDescription { Text("Make changes to your profile here.") } },
        footer = {
            Button(onClick = { open = false }) { Text("Save changes") }
        },
    ) {
        Text("Name", fontWeight = FontWeight.SemiBold)
        Input(value = name, onValueChange = { name = it }, placeholder = "Enter your name")
    }
}
