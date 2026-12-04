package examples.label.disabled

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Input
import com.komoui.components.Label

@Composable
fun Example() {
    Column(
        modifier = Modifier.width(280.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Label(text = "Username", enabled = false)
        Input(
            value = "komoui",
            onValueChange = {},
            enabled = false,
        )
    }
}
