package examples.calendar.single_selection

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Calendar
import com.komoui.components.CalendarSelectionMode
import kotlinx.datetime.LocalDate

@Composable
fun Example() {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }

    Calendar(
        selectionMode = CalendarSelectionMode.Single(
            selectedDate = selectedDate,
            onDateSelected = { date -> selectedDate = date }
        )
    )
}
