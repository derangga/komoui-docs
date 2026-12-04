package examples.calendar.initial_month

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Calendar
import com.komoui.components.YearMonth
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month

@Composable
fun Example() {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }

    Calendar(
        selectedDate = selectedDate,
        onDateSelected = { date -> selectedDate = date },
        initialMonth = YearMonth(2025, Month.JANUARY)
    )
}
