package examples.kbd.group

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Kbd
import com.komoui.components.KbdGroup

@Composable
fun Example() {
    KbdGroup {
        Kbd("Ctrl")
        Text("+")
        Kbd("K")
    }
}
