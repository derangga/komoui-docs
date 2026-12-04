package examples.calendar.range_calendar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Calendar
import com.komoui.components.CalendarSelectionMode
import com.komoui.components.DateRange

@Composable
fun Example() {
    var selectedRange by remember { mutableStateOf<DateRange?>(null) }

    Calendar(
        selectionMode = CalendarSelectionMode.Range(
            selectedRange = selectedRange,
            onRangeSelected = { range -> selectedRange = range }
        )
    )
}
