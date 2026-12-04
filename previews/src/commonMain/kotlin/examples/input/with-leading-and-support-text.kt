package examples.input.with_leading_and_support_text

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Input
import com.komoui.components.InputVariant

@Composable
fun Example() {
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.width(350.dp)) {
        Input(
            value = email,
            onValueChange = { email = it },
            placeholder = "Enter your email",
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email icon") },
            variant = InputVariant.Outlined,
            supportingText = { Text("This is a helpful supporting text.") }
        )
    }
}
