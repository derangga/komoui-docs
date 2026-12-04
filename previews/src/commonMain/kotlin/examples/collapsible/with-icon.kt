package examples.collapsible.with_icon

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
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
import androidx.compose.ui.draw.rotate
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
    val rotation by animateFloatAsState(targetValue = if (open) 180f else 0f)

    val rows = listOf(
        "@radix-ui/primitives",
        "@radix-ui/colors",
        "@stitches/react",
        "@floating-ui/react",
        "@tanstack/react-query"
    )

    Collapsible(
        open = open, onOpenChange = { open = it }, modifier = Modifier.width(350.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = rows.first(),
                color = styles.foreground,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(radius.md))
                    .border(1.dp, styles.border, RoundedCornerShape(radius.md)).padding(12.dp)
            )

            CollapsibleContent(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    rows.drop(1).forEach { item ->
                        Text(
                            text = item,
                            color = styles.foreground,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(radius.md))
                                .border(1.dp, styles.border, RoundedCornerShape(radius.md))
                                .padding(12.dp)
                        )
                    }
                }
            }

            CollapsibleTrigger(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(radius.md))
                    .background(styles.secondary).padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (open) "Show less" else "Show ${rows.size - 1} more",
                    color = styles.foreground,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation)
                )
            }
        }
    }
}
