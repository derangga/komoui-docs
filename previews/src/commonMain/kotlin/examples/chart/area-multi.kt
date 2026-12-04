package examples.chart.area_multi

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.AreaChart
import com.komoui.components.charts.AreaPoint
import com.komoui.components.charts.AreaSeries
import com.komoui.themes.styles

@Composable
fun Example() {
    AreaChart(
        series = listOf(
            AreaSeries(
                key = "desktop",
                label = "Desktop",
                color = MaterialTheme.styles.chart1,
                points = listOf(
                    AreaPoint("Jan", 186f), AreaPoint("Feb", 305f), AreaPoint("Mar", 237f),
                    AreaPoint("Apr", 273f), AreaPoint("May", 209f), AreaPoint("Jun", 214f),
                ),
            ),
            AreaSeries(
                key = "mobile",
                label = "Mobile",
                color = MaterialTheme.styles.chart2,
                points = listOf(
                    AreaPoint("Jan", 80f), AreaPoint("Feb", 200f), AreaPoint("Mar", 120f),
                    AreaPoint("Apr", 190f), AreaPoint("May", 130f), AreaPoint("Jun", 140f),
                ),
            ),
        ),
        showLegend = true,
        chartHeight = 260.dp,
    )
}
