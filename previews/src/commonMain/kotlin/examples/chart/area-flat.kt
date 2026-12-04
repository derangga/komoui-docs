package examples.chart.area_flat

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
                key = "signups",
                label = "Signups",
                color = MaterialTheme.styles.chart4,
                points = listOf(
                    AreaPoint("Mon", 12f), AreaPoint("Tue", 19f), AreaPoint("Wed", 14f),
                    AreaPoint("Thu", 22f), AreaPoint("Fri", 28f), AreaPoint("Sat", 9f),
                    AreaPoint("Sun", 11f),
                ),
            ),
        ),
        gradientFill = false,
        fillAlpha = 0.25f,
        chartHeight = 240.dp,
    )
}
