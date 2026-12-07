package examples.showcase.revenue

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.komoui.components.*
import com.komoui.themes.styles
import com.komoui.components.charts.AreaChart
import com.komoui.components.charts.AreaPoint
import com.komoui.components.charts.AreaSeries

@Composable
fun Example() {
    Card(modifier = Modifier.width(400.dp)) {
        CardHeader {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    CardDescription { Text("Total revenue") }
                    Text("$15,231.89", fontSize = 26.sp, fontWeight = FontWeight.SemiBold)
                }
                Badge(variant = BadgeVariant.Secondary) { Text("+20.1%") }
            }
        }
        CardContent {
            AreaChart(
                series = listOf(
                    AreaSeries(
                        key = "revenue",
                        label = "Revenue",
                        color = MaterialTheme.styles.chart2,
                        points = listOf(
                            AreaPoint("Jan", 4200f), AreaPoint("Feb", 6100f), AreaPoint("Mar", 5300f),
                            AreaPoint("Apr", 8800f), AreaPoint("May", 7600f), AreaPoint("Jun", 11200f),
                        ),
                    ),
                ),
                chartHeight = 180.dp,
            )
        }
        // CardContent has no bottom padding; a CardFooter normally provides it.
        Spacer(Modifier.height(24.dp))
    }
}
