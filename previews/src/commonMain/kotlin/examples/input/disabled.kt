package examples.input.disabled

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
    var disabledText by remember { mutableStateOf("Disabled input") }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = disabledText,
            onValueChange = { },
            enabled = false
        )
    }
}
