package examples.empty.outline

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.Empty
import com.komoui.components.EmptyContent
import com.komoui.components.EmptyDescription
import com.komoui.components.EmptyHeader
import com.komoui.components.EmptyMedia
import com.komoui.components.EmptyMediaVariant
import com.komoui.components.EmptyTitle
import com.komoui.themes.styles

@Composable
fun Example() {
    Column(
        Modifier
            .width(350.dp)
            .border(1.dp, MaterialTheme.styles.border, RoundedCornerShape(12.dp))
    ) {
        Empty {
            EmptyHeader {
                EmptyMedia(variant = EmptyMediaVariant.Icon) {
                    Icon(Icons.Default.Favorite, contentDescription = null)
                }
                EmptyTitle { Text("No favorites") }
                EmptyDescription { Text("Items you favorite show up here.") }
            }
            EmptyContent {
                Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Browse items") }
            }
        }
    }
}
