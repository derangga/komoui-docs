package examples.field.with_error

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
    var email by remember { mutableStateOf("not-an-email") }
    val invalid = "@" !in email

    Field(
        label = "Email",
        description = "We'll only use it to send receipts.",
        error = if (invalid) "Enter a valid email address." else null,
        required = true,
        modifier = Modifier.width(300.dp),
    ) {
        // Field does not pass the error to the control, so set isError here too.
        Input(
            value = email,
            onValueChange = { email = it },
            isError = invalid,
        )
    }
}
