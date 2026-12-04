package examples.input_group.disabled

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.InputGroup
import com.komoui.components.InputGroupText

@Composable
fun Example() {
    Column(modifier = Modifier.width(300.dp)) {
        InputGroup(
            value = "100",
            onValueChange = {},
            enabled = false,
            leading = { InputGroupText("$") },
            trailing = { InputGroupText("USD") },
        )
    }
}
