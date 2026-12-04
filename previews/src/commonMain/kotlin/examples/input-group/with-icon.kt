package examples.input_group.with_icon

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.InputGroup
import com.komoui.components.InputGroupButton

@Composable
fun Example() {
    var query by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(300.dp)) {
        InputGroup(
            value = query,
            onValueChange = { query = it },
            placeholder = "Search components",
            leading = { Icon(Icons.Default.Search, contentDescription = null) },
            trailing = {
                if (query.isNotEmpty()) {
                    InputGroupButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear")
                    }
                }
            },
        )
    }
}
