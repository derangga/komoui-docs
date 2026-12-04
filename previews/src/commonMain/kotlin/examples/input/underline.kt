package examples.input.underline

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.komoui.components.Input
import com.komoui.components.InputVariant

@Composable
fun Example() {
    var multiLineText by remember {
        mutableStateOf("This is a multi-line text field example.\nIt can expand to show more content.")
    }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = multiLineText,
            onValueChange = { multiLineText = it },
            placeholder = "Enter multi-line text",
            singleLine = false,
            maxLines = 5,
            variant = InputVariant.Underlined,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Default)
        )
    }
}
