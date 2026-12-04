package examples.avatar.with_loading

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Avatar

@Composable
fun Example() {
    Avatar(
        model = "https://picsum.photos/200/300",
        contentDescription = "Random image",
        fallbackText = "RI",
        loadingContent = {
            CircularProgressIndicator(modifier = Modifier.size(20.dp))
        },
    )
}
