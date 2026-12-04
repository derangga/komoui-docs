package examples.field.default

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Field
import com.komoui.components.Input

@Composable
fun Example() {
    var username by remember { mutableStateOf("") }

    Field(
        label = "Username",
        description = "This is your public display name.",
        modifier = Modifier.width(300.dp),
    ) {
        Input(
            value = username,
            onValueChange = { username = it },
            placeholder = "komoui",
        )
    }
}
