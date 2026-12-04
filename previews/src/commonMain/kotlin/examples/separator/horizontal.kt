package examples.separator.horizontal

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Separator
import com.komoui.themes.styles

@Composable
fun Example() {
    Column(modifier = Modifier.width(280.dp)) {
        Text("KomoUI")
        Text("Compose components inspired by shadcn/ui.", color = MaterialTheme.styles.mutedForeground)
        Separator(modifier = Modifier.padding(vertical = 16.dp))
        Text("Docs, components and themes.")
    }
}
