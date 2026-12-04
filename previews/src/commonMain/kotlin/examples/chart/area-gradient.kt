package examples.chart.area_gradient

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
                key = "visitors",
                label = "Visitors",
                color = MaterialTheme.styles.chart1,
                points = listOf(
                    AreaPoint("Jan", 186f),
                    AreaPoint("Feb", 305f),
                    AreaPoint("Mar", 237f),
                    AreaPoint("Apr", 273f),
                    AreaPoint("May", 209f),
                    AreaPoint("Jun", 214f),
                ),
            ),
        ),
        chartHeight = 240.dp,
    )
}
