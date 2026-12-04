package examples.field.disabled

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Field
import com.komoui.components.Input

@Composable
fun Example() {
    Field(
        label = "Organization",
        description = "Only an owner can change this.",
        enabled = false,
        modifier = Modifier.width(300.dp),
    ) {
        // Field does not pass enabled to the control, so set it here too.
        Input(
            value = "KomoUI",
            onValueChange = {},
            enabled = false,
        )
    }
}
