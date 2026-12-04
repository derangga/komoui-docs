package examples.carousel.auto_scroll

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.komoui.components.Card
import com.komoui.components.Carousel

private val images = listOf(
    "https://picsum.photos/seed/a/800/400",
    "https://picsum.photos/seed/b/800/400",
    "https://picsum.photos/seed/c/800/400",
)

@Composable
fun Example() {
    Carousel(
        itemCount = images.size,
        containerModifier = Modifier.width(350.dp),
        showIndicator = true,
        autoScroll = true,
        autoScrollDelayMillis = 2000L,
    ) { position ->
        Card {
            AsyncImage(
                model = images[position],
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentScale = ContentScale.Crop,
            )
        }
    }
}
