package examples.toggle.with_icon

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Toggle

@Composable
fun Example() {
    Toggle {
        Icon(Icons.Default.Favorite, contentDescription = null)
        Text("Like")
    }
}
