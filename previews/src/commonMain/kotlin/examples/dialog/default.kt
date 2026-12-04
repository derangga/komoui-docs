package examples.dialog.default

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.Dialog
import com.komoui.components.DialogAction
import com.komoui.components.DialogCancel
import com.komoui.components.DialogDescription
import com.komoui.components.DialogTitle

@Composable
fun Example() {
    var showDialog by remember { mutableStateOf(false) }

    Button(onClick = { showDialog = true }) {
        Text("Open Dialog")
    }

    Dialog(
        open = showDialog,
        onDismissRequest = { showDialog = false },
        header = {
            DialogTitle { Text("Exit application") }
            DialogDescription {
                Text("Are you sure you want to close the application?")
            }
        },
        footer = {
            DialogCancel(onClick = { showDialog = false }) {
                Text("No")
            }
            Spacer(modifier = Modifier.width(8.dp))
            DialogAction(onClick = { showDialog = false }) {
                Text("Yes")
            }
        }
    )
}
