package examples.date_picker.range

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.DateRange
import com.komoui.components.DateRangePicker
import com.komoui.themes.styles

@Composable
fun Example() {
    var selectedRange by remember { mutableStateOf<DateRange?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        DateRangePicker(
            selectedRange = selectedRange,
            onRangeSelected = { selectedRange = it },
            modifier = Modifier.width(350.dp),
            placeholder = "Select date range"
        )
        Text(
            text = "From: ${selectedRange?.start ?: "-"}  To: ${selectedRange?.end ?: "-"}",
            color = MaterialTheme.styles.foreground
        )
    }
}
