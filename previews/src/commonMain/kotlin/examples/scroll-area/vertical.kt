package examples.scroll_area.vertical

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.komoui.components.ScrollArea
import com.komoui.themes.styles

@Composable
fun Example() {
    ScrollArea(
        modifier = Modifier
            .width(240.dp)
            .height(200.dp)
            .border(1.dp, MaterialTheme.styles.border, RoundedCornerShape(8.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Releases", fontWeight = FontWeight.SemiBold)
            for (i in 1..30) {
                Text("v1.0.$i", modifier = Modifier.padding(vertical = 6.dp))
            }
        }
    }
}
