package examples.textarea.default

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Textarea

@Composable
fun Example() {
    var message by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(320.dp)) {
        Textarea(
            value = message,
            onValueChange = { message = it },
            placeholder = "Type your message here.",
        )
    }
}
