package examples.collapsible.default

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.komoui.components.Collapsible
import com.komoui.themes.radius
import com.komoui.themes.styles

@Composable
fun Example() {
    var open by remember { mutableStateOf(false) }
    val styles = MaterialTheme.styles
    val radius = MaterialTheme.radius

    Collapsible(
        open = open, onOpenChange = { open = it }, modifier = Modifier.width(350.dp)
    ) {
        CollapsibleTrigger(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(radius.md))
                .background(styles.secondary).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (open) "Hide details" else "Show details",
                color = styles.foreground,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            Icon(Icons.Default.UnfoldMore, contentDescription = "")
        }
        CollapsibleContent(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                .clip(RoundedCornerShape(radius.md))
                .border(1.dp, styles.border, RoundedCornerShape(radius.md)).padding(16.dp)
        ) {
            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
                color = styles.foreground,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
