package examples.chart.bar_basic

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
                key = "desktop",
                label = "Desktop",
                color = MaterialTheme.styles.chart1,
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
        chartHeight = 240.dp,
    )
}
