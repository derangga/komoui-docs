package examples.switch.custom_colors

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.komoui.components.Switch
import com.komoui.components.SwitchDefaults

@Composable
fun Example() {
    var checked by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = SwitchDefaults.colors {
                copy(
                    checkedTrack = Color(0xFF22C55E),
                    checkedBorder = Color(0xFF22C55E),
                    checkedThumb = Color.White,
                    uncheckedTrack = Color(0xFFE2E8F0),
                    uncheckedBorder = Color(0xFFCBD5E1),
                    uncheckedThumb = Color(0xFF64748B),
                )
            }
        )
        Text(if (checked) "On" else "Off")
    }
}
