package examples.checkbox.custom_styles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.komoui.components.Checkbox
import com.komoui.components.CheckboxDefaults
import com.komoui.themes.styles

@Composable
fun Example() {
    var checked by remember { mutableStateOf(false) }

    val accentColor = Color(0xFF6366F1)
    val borderColor = if (checked) accentColor else MaterialTheme.styles.border
    val bgColor = if (checked) accentColor.copy(alpha = 0.05f) else MaterialTheme.styles.background

    Box(
        modifier = Modifier
            .border(1.dp, borderColor, MaterialTheme.shapes.small)
            .background(bgColor, MaterialTheme.shapes.small)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(12.dp),
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it },
                colors = CheckboxDefaults.colors {
                    copy(
                        checkedColor = accentColor,
                        checkedBorderColor = accentColor,
                    )
                },
            )
            Column {
                Text("Enable notifications")
                Text(
                    "You can enable or disable anytime",
                    color = MaterialTheme.styles.mutedForeground,
                )
            }
        }
    }
}
