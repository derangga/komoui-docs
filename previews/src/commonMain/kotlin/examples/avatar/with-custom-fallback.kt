package examples.avatar.with_custom_fallback

import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.runtime.Composable
import com.komoui.components.Avatar

@Composable
fun Example() {
    Avatar(
        model = "https://invalid-image-url.com/nonexistent.png",
        contentDescription = "Broken image",
        fallbackText = "ERR",
        errorContent = {
            Icon(Icons.Outlined.BrokenImage, contentDescription = null)
        },
    )
}
