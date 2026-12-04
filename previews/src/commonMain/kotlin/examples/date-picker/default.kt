package examples.date_picker.default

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
import com.komoui.components.DatePicker
import com.komoui.themes.styles
import kotlinx.datetime.LocalDate

@Composable
fun Example() {
    var selectedDate by remember { mutableStateOf<LocalDate?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        DatePicker(
            selectedDate = selectedDate,
            onDateSelected = { selectedDate = it },
            modifier = Modifier.width(280.dp)
        )
        Text(
            text = "Selected: ${selectedDate ?: "None"}",
            color = MaterialTheme.styles.foreground
        )
    }
}
