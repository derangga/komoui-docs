package examples.textarea.with_error

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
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
    var bio by remember { mutableStateOf("Hi") }
    val isError = bio.length < 10

    Column(modifier = Modifier.width(320.dp)) {
        Textarea(
            value = bio,
            onValueChange = { bio = it },
            placeholder = "Tell us about yourself",
            isError = isError,
            supportingText = {
                Text(if (isError) "Write at least 10 characters." else "Looks good.")
            },
        )
    }
}
