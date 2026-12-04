package examples.kbd.in_button

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.Kbd
import com.komoui.components.KbdGroup

@Composable
fun Example() {
    Button(onClick = {}, variant = ButtonVariant.Outline) {
        Text("Search")
        Spacer(Modifier.width(8.dp))
        KbdGroup {
            Kbd("Ctrl")
            Kbd("K")
        }
    }
}
