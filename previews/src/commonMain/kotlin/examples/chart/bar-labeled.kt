package examples.chart.bar_labeled

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.BarChart
import com.komoui.components.charts.BarPoint
import com.komoui.components.charts.BarSeries
import com.komoui.themes.styles

@Composable
fun Example() {
    BarChart(
        series = listOf(
            BarSeries(
                key = "visitors",
                label = "Visitors",
                color = MaterialTheme.styles.chart3,
                points = listOf(
                    BarPoint("Jan", 186f),
                    BarPoint("Feb", 305f),
                    BarPoint("Mar", 237f),
                    BarPoint("Apr", 273f),
                    BarPoint("May", 209f),
                    BarPoint("Jun", 214f),
                ),
            ),
        ),
        showValueLabels = true,
        chartHeight = 240.dp,
    )
}
