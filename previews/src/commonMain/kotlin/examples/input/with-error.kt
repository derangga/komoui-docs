package examples.input.with_error

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Input

@Composable
fun Example() {
    var text by remember { mutableStateOf("Input with error") }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = text,
            onValueChange = { text = it },
            isError = true,
            supportingText = { Text("Invalid input", color = MaterialTheme.colorScheme.error) }
        )
    }
}
