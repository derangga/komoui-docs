package examples.chart.line_straight

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.LineChart
import com.komoui.components.charts.LinePoint
import com.komoui.components.charts.LineSeries
import com.komoui.themes.styles

@Composable
fun Example() {
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")

    LineChart(
        modifier = Modifier.fillMaxWidth(),
        chartHeight = 240.dp,
        series = listOf(
            LineSeries(
                key = "visitors",
                label = "Visitors",
                color = MaterialTheme.styles.chart1,
                points = months.zip(listOf(186f, 305f, 237f, 273f, 209f, 214f))
                    .map { (m, v) -> LinePoint(m, v) },
            ),
        ),
    )
}
