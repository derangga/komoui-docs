package examples.calendar.future_or_today

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Calendar
import com.komoui.components.DateSelectionMode
import kotlinx.datetime.LocalDate

@Composable
fun Example() {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }

    Calendar(
        selectedDate = selectedDate,
        onDateSelected = { date -> selectedDate = date },
        dateSelectionMode = DateSelectionMode.FutureOrToday
    )
}
