package examples.label.required

import androidx.compose.foundation.layout.Arrangement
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
import com.komoui.components.Label

@Composable
fun Example() {
    var name by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.width(280.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Label(text = "Full name", required = true)
        Input(
            value = name,
            onValueChange = { name = it },
            placeholder = "Ada Lovelace",
        )
    }
}
