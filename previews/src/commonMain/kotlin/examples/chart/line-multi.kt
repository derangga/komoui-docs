package examples.chart.line_multi

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.LineChart
import com.komoui.components.charts.LinePoint
import com.komoui.components.charts.LineSeries
import com.komoui.themes.styles

@Composable
fun Example() {
    LineChart(
        series = listOf(
            LineSeries(
                key = "desktop",
                label = "Desktop",
                color = MaterialTheme.styles.chart1,
                points = listOf(
                    LinePoint("Jan", 186f), LinePoint("Feb", 305f), LinePoint("Mar", 237f),
                    LinePoint("Apr", 273f), LinePoint("May", 209f), LinePoint("Jun", 214f),
                ),
            ),
            LineSeries(
                key = "mobile",
                label = "Mobile",
                color = MaterialTheme.styles.chart2,
                points = listOf(
                    LinePoint("Jan", 80f), LinePoint("Feb", 200f), LinePoint("Mar", 120f),
                    LinePoint("Apr", 190f), LinePoint("May", 130f), LinePoint("Jun", 140f),
                ),
            ),
        ),
        showLegend = true,
        chartHeight = 260.dp,
    )
}
