package examples.chart.line_scrollable

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.LineChart
import com.komoui.components.charts.LinePoint
import com.komoui.components.charts.LineSeries
import com.komoui.themes.styles

private val weeks = (1..24).map { "W$it" }
private val desktop = listOf(
    120f, 145f, 132f, 168f, 192f, 174f, 205f, 188f,
    221f, 240f, 215f, 198f, 230f, 262f, 248f, 271f,
    290f, 275f, 302f, 318f, 295f, 311f, 340f, 358f,
)
private val mobile = listOf(
    60f, 78f, 71f, 90f, 105f, 92f, 118f, 110f,
    132f, 145f, 128f, 119f, 140f, 158f, 149f, 165f,
    178f, 168f, 188f, 196f, 182f, 190f, 210f, 220f,
)

@Composable
fun Example() {
    LineChart(
        series = listOf(
            LineSeries(
                key = "desktop",
                label = "Desktop",
                color = MaterialTheme.styles.chart1,
                points = weeks.zip(desktop).map { (w, v) -> LinePoint(w, v) },
            ),
            LineSeries(
                key = "mobile",
                label = "Mobile",
                color = MaterialTheme.styles.chart2,
                points = weeks.zip(mobile).map { (w, v) -> LinePoint(w, v) },
            ),
        ),
        scrollable = true,
        showLegend = true,
        chartHeight = 240.dp,
    )
}
