package examples.field.required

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
    var email by remember { mutableStateOf("") }

    Field(
        label = "Email",
        description = "We'll only use it to send receipts.",
        required = true,
        modifier = Modifier.width(300.dp),
    ) {
        Input(
            value = email,
            onValueChange = { email = it },
            placeholder = "you@example.com",
        )
    }
}
