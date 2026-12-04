package examples.progress.default

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Progress
import kotlinx.coroutines.delay

@Composable
fun Example() {
    var progress by remember { mutableFloatStateOf(0.0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            progress = (progress + 0.1f) % 1.1f
        }
    }

    Column(
        modifier = Modifier.width(350.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Progress: ${(progress * 100).toInt()}%")
        Progress(progress = progress)
    }
}
