package examples.textarea.disabled

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Textarea

@Composable
fun Example() {
    Column(modifier = Modifier.width(320.dp)) {
        Textarea(
            value = "This text can't be edited.",
            onValueChange = {},
            enabled = false,
        )
    }
}
