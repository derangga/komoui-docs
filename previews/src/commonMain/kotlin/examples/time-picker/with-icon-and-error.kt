package examples.time_picker.with_icon_and_error

import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.TimePicker
import kotlinx.datetime.LocalTime

@Composable
fun Example() {
    var time by remember { mutableStateOf<LocalTime?>(null) }

    TimePicker(
        selectedTime = time,
        onTimeSelected = { time = it },
        leadingIcon = { Icon(Icons.Default.AccessTime, contentDescription = null) },
        isError = time == null,
        supportingText = if (time == null) "Pick a time to continue." else null,
        modifier = Modifier.width(280.dp),
    )
}
