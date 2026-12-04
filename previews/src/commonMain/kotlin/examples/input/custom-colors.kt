package examples.input.custom_colors

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.komoui.components.Input
import com.komoui.components.InputDefaults

@Composable
fun Example() {
    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = text,
            onValueChange = { text = it },
            placeholder = "Custom border color",
            colors = InputDefaults.colors {
                copy(
                    border = border.copy(
                        focus = Color(0xFF6366F1)
                    )
                )
            }
        )
    }
}
