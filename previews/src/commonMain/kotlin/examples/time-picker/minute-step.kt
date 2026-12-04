package examples.time_picker.minute_step

import androidx.compose.foundation.layout.width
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
        minuteStep = 15,
        placeholder = "Pick a meeting time",
        modifier = Modifier.width(240.dp),
    )
}
