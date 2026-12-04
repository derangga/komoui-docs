package examples.carousel.customize_width

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PageSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.komoui.components.Card
import com.komoui.components.Carousel

private val images = listOf(
    "https://picsum.photos/seed/a/600/300",
    "https://picsum.photos/seed/b/600/300",
    "https://picsum.photos/seed/c/600/300",
)

@Composable
fun Example() {
    Carousel(
        itemCount = images.size,
        containerModifier = Modifier.width(350.dp),
        showIndicator = true,
        pageSize = PageSize.Fixed(220.dp),
        itemSpacing = 12.dp,
    ) { position ->
        Card {
            AsyncImage(
                model = images[position],
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(160.dp),
                contentScale = ContentScale.Crop,
            )
        }
    }
}
