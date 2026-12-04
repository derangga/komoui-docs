package examples.input_group.default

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
import com.komoui.components.InputGroupText

@Composable
fun Example() {
    var site by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(300.dp)) {
        InputGroup(
            value = site,
            onValueChange = { site = it },
            placeholder = "komoui",
            leading = { InputGroupText("https://") },
            trailing = { InputGroupText(".com") },
        )
    }
}
