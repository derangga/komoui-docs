package examples.empty.default_media

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.Empty
import com.komoui.components.EmptyContent
import com.komoui.components.EmptyDescription
import com.komoui.components.EmptyHeader
import com.komoui.components.EmptyMedia
import com.komoui.components.EmptyTitle
import com.komoui.themes.styles

@Composable
fun Example() {
    val styles = MaterialTheme.styles

    Column(Modifier.width(350.dp)) {
        Empty {
            EmptyHeader {
                EmptyMedia {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(styles.muted, styles.secondary, styles.border).forEach { color ->
                            Box(Modifier.size(40.dp).background(color, CircleShape))
                        }
                    }
                }
                EmptyTitle { Text("No team members") }
                EmptyDescription { Text("Invite people to start collaborating.") }
            }
            EmptyContent {
                Button(onClick = {}) { Text("Invite members") }
            }
        }
    }
}
