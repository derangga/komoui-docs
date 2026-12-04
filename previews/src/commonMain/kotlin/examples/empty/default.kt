package examples.empty.default

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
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
import com.komoui.components.EmptyMediaVariant
import com.komoui.components.EmptyTitle

@Composable
fun Example() {
    Column(Modifier.width(350.dp)) {
        Empty {
            EmptyHeader {
                EmptyMedia(variant = EmptyMediaVariant.Icon) {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
                EmptyTitle { Text("No results found") }
                EmptyDescription { Text("Try adjusting your search or filters.") }
            }
            EmptyContent {
                Button(onClick = {}) { Text("Clear filters") }
            }
        }
    }
}
