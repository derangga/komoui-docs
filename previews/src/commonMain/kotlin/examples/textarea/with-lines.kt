package examples.textarea.with_lines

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
    var notes by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(320.dp)) {
        Textarea(
            value = notes,
            onValueChange = { notes = it },
            placeholder = "Starts at 5 lines, scrolls after 8.",
            minLines = 5,
            maxLines = 8,
        )
    }
}
