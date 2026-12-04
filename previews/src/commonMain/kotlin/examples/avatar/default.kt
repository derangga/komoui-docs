package examples.avatar.default

import androidx.compose.runtime.Composable
import com.komoui.components.Avatar

@Composable
fun Example() {
    Avatar(
        model = "https://avatars.githubusercontent.com/u/124599?v=4",
        contentDescription = "User avatar",
        fallbackText = "CN",
    )
}
