package examples.avatar.with_text_fallback

import androidx.compose.runtime.Composable
import com.komoui.components.Avatar

@Composable
fun Example() {
    Avatar(
        model = null,
        fallbackText = "CN",
    )
}
