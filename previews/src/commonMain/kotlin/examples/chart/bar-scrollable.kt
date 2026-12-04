package examples.chart.bar_scrollable

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.komoui.components.charts.BarChart
import com.komoui.components.charts.BarPoint
import com.komoui.components.charts.BarSeries
import com.komoui.themes.styles

private val weeks = (1..24).map { "W$it" }
private val visits = listOf(
    120f, 145f, 132f, 168f, 192f, 174f, 205f, 188f,
    221f, 240f, 215f, 198f, 230f, 262f, 248f, 271f,
    290f, 275f, 302f, 318f, 295f, 311f, 340f, 358f,
)

@Composable
fun Example() {
    BarChart(
        series = listOf(
            BarSeries(
                key = "visits",
                label = "Visits",
                color = MaterialTheme.styles.chart2,
                points = weeks.zip(visits).map { (w, v) -> BarPoint(w, v) },
            ),
        ),
        scrollable = true,
        chartHeight = 240.dp,
    )
}
