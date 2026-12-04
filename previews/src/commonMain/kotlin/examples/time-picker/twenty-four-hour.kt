package examples.time_picker.twenty_four_hour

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
    var time by remember { mutableStateOf<LocalTime?>(LocalTime(14, 30)) }

    TimePicker(
        selectedTime = time,
        onTimeSelected = { time = it },
        is24Hour = true,
        modifier = Modifier.width(240.dp),
    )
}
