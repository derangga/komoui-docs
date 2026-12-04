package examples.aspect_ratio.portrait

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.komoui.components.AspectRatio
import com.komoui.themes.styles

@Composable
fun Example() {
    AspectRatio(
        ratio = 3f / 4f,
        modifier = Modifier
            .width(150.dp)
            .clip(RoundedCornerShape(8.dp)),
    ) {
        Box(
            modifier = Modifier.background(MaterialTheme.styles.muted),
            contentAlignment = Alignment.Center,
        ) {
            Text("3:4", color = MaterialTheme.styles.mutedForeground)
        }
    }
}
