package examples.badge.secondary

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.komoui.components.Badge
import com.komoui.components.BadgeVariant

@Composable
fun Example() {
    Badge(variant = BadgeVariant.Secondary) {
        Text("Secondary")
    }
}
