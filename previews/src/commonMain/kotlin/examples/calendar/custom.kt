package examples.calendar.custom

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.Calendar
import com.komoui.components.CalendarDefaults
import com.komoui.themes.styles
import kotlinx.datetime.LocalDate

@Composable
fun Example() {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }
    val chart3 = MaterialTheme.styles.chart3
    val chart4 = MaterialTheme.styles.chart4

    Calendar(
        selectedDate = selectedDate,
        onDateSelected = { date -> selectedDate = date },
        colors = CalendarDefaults.colors {
            copy(
                rightIconTint = chart4,
                leftIconTint = chart4,
                monthText = chart4,
                yearText = chart4,
                weekDaysText = chart4,
                dateCellBgStyle = dateCellBgStyle.copy(
                    selectedDate = chart3,
                    todayUnselectedBg = chart3.copy(alpha = 0.1f),
                ),
                dateCellTextStyle = dateCellTextStyle.copy(
                    todayUnselected = chart3,
                    currentMonthUnselected = chart3,
                    previousAndNextDateMonth = chart3.copy(alpha = 0.3f),
                )
            )
        }
    )
}
