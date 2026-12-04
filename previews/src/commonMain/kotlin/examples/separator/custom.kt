package examples.separator.custom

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
        Text("Overview")
        Separator(
            modifier = Modifier.padding(vertical = 12.dp),
            color = MaterialTheme.styles.primary,
            thickness = 4.dp,
        )
        Text("Details")
    }
}
