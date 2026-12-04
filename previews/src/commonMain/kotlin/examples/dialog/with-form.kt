package examples.dialog.with_form

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.Dialog
import com.komoui.components.DialogAction
import com.komoui.components.DialogCancel
import com.komoui.components.DialogDescription
import com.komoui.components.DialogTitle
import com.komoui.components.Input

@Composable
fun Example() {
    var showDialog by remember { mutableStateOf(false) }
    var nameTxt by remember { mutableStateOf("John Doe") }
    var userTxt by remember { mutableStateOf("johndoe") }

    Button(onClick = { showDialog = true }) {
        Text("Edit Profile")
    }

    Dialog(
        open = showDialog,
        onDismissRequest = { showDialog = false },
        header = {
            DialogTitle { Text("Edit Profile") }
            DialogDescription {
                Text("Make changes to your profile here. Click save when you're done.")
            }
        },
        body = {
            Text(
                text = "Name",
                fontWeight = FontWeight.SemiBold,
            )
            Input(
                value = nameTxt,
                onValueChange = { nameTxt = it },
                placeholder = "Enter your name",
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Username",
                fontWeight = FontWeight.SemiBold,
            )
            Input(
                value = userTxt,
                onValueChange = { userTxt = it },
                placeholder = "Enter your username",
                singleLine = true
            )
        },
        footer = {
            DialogCancel(onClick = { showDialog = false }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            DialogAction(onClick = { showDialog = false }) {
                Text("Save changes")
            }
        }
    )
}
