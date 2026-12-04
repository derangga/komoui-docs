package examples.input.read_only

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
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
    var readOnly by remember { mutableStateOf("Read-only input") }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = readOnly,
            onValueChange = { },
            readOnly = true
        )
    }
}
