package examples.chart.bar_grouped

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
                    BarPoint("Jan", 186f), BarPoint("Feb", 305f), BarPoint("Mar", 237f),
                    BarPoint("Apr", 273f), BarPoint("May", 209f), BarPoint("Jun", 214f),
                ),
            ),
            BarSeries(
                key = "mobile",
                label = "Mobile",
                color = MaterialTheme.styles.chart2,
                points = listOf(
                    BarPoint("Jan", 80f), BarPoint("Feb", 200f), BarPoint("Mar", 120f),
                    BarPoint("Apr", 190f), BarPoint("May", 130f), BarPoint("Jun", 140f),
                ),
            ),
        ),
        showLegend = true,
        chartHeight = 260.dp,
    )
}
