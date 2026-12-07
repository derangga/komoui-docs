package examples.showcase.upload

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

@Composable
fun Example() {
    val files = listOf(
        Triple("design-system.fig", "24.8 MB", 1f),
        Triple("hero-video.mp4", "118 MB", 0.62f),
        Triple("brand-guide.pdf", "6.1 MB", 0.18f),
    )

    Card(modifier = Modifier.width(360.dp)) {
        CardHeader {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                CardTitle { Text("Uploading 3 files") }
                Spinner()
            }
            CardDescription { Text("Keep this tab open until they finish.") }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                files.forEach { (name, size, progress) ->
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(name, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text(if (progress >= 1f) "Done" else "${(progress * 100).toInt()}% of $size", fontSize = 12.sp, color = MaterialTheme.styles.mutedForeground)
                        }
                        Progress(progress = progress)
                    }
                }
            }
        }
    }
}
