package examples.kbd.in_input_group

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.InputGroup
import com.komoui.components.Kbd
import com.komoui.components.KbdGroup

@Composable
fun Example() {
    var query by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(300.dp)) {
        InputGroup(
            value = query,
            onValueChange = { query = it },
            placeholder = "Search",
            trailing = {
                KbdGroup {
                    Kbd("Ctrl")
                    Kbd("K")
                }
            },
        )
    }
}
