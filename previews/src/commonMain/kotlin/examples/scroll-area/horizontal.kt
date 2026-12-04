package examples.scroll_area.horizontal

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.ScrollArea
import com.komoui.components.ScrollAreaOrientation
import com.komoui.themes.styles

@Composable
fun Example() {
    ScrollArea(
        orientation = ScrollAreaOrientation.Horizontal,
        modifier = Modifier
            .width(300.dp)
            .border(1.dp, MaterialTheme.styles.border, RoundedCornerShape(8.dp)),
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            for (i in 1..10) {
                Box(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(width = 120.dp, height = 80.dp)
                        .background(MaterialTheme.styles.muted, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Item $i")
                }
            }
        }
    }
}
