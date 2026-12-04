package examples.card.with_background_image

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.komoui.components.Card

@Composable
fun Example() {
    Card {
        AsyncImage(
            model = "https://picsum.photos/seed/card/400/400",
            contentDescription = null,
            modifier = Modifier.size(200.dp),
        )
    }
}
