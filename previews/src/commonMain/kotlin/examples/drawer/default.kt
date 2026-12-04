package examples.drawer.default

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.Drawer
import com.komoui.components.DrawerAction
import com.komoui.components.DrawerCancel
import com.komoui.components.DrawerDescription
import com.komoui.components.DrawerTitle
import com.komoui.components.Input

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Example() {
    var showDrawer by remember { mutableStateOf(false) }
    var nameTxt by remember { mutableStateOf("") }
    var userTxt by remember { mutableStateOf("") }
    val sheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden)

    Button(onClick = { showDrawer = true }) {
        Text("Open Drawer")
    }

    Drawer(
        open = showDrawer,
        onDismissRequest = { showDrawer = false },
        sheetState = sheetState,
        title = { DrawerTitle { Text("Edit Profile") } },
        description = {
            DrawerDescription {
                Text("Make changes to your profile here. Click save when you're done.")
            }
        },
        content = {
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
            DrawerCancel(onClick = { showDrawer = false }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            DrawerAction(onClick = { showDrawer = false }) {
                Text("Save changes")
            }
        }
    )
}
