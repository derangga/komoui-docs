package examples.alert_dialog.default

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
import com.komoui.components.AlertDialog
import com.komoui.components.AlertDialogAction
import com.komoui.components.AlertDialogCancel
import com.komoui.components.AlertDialogDescription
import com.komoui.components.AlertDialogTitle
import com.komoui.components.Button

@Composable
fun Example() {
    var showDialog by remember { mutableStateOf(false) }

    Button(onClick = { showDialog = true }) {
        Text("Open Alert Dialog")
    }

    AlertDialog(
        open = showDialog,
        onDismissRequest = { showDialog = false },
        title = {
            AlertDialogTitle {
                Text("Are you absolutely sure?")
            }
        },
        description = {
            AlertDialogDescription {
                Text("This action cannot be undone. This will permanently delete your account and remove your data from our servers.")
            }
        },
        actions = {
            AlertDialogCancel(onClick = { showDialog = false }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            AlertDialogAction(onClick = { showDialog = false }) {
                Text("Continue")
            }
        },
    )
}
