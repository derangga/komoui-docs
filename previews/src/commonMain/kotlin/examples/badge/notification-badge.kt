package examples.badge.notification_badge

import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.runtime.Composable
import com.komoui.components.Badge
import com.komoui.components.BadgeVariant
import com.komoui.components.Button
import com.komoui.components.ButtonSize

@Composable
fun Example() {
    BadgedBox(
        badge = {
            Badge(variant = BadgeVariant.Destructive) {
                Text("8")
            }
        }
    ) {
        Button(size = ButtonSize.Icon, onClick = {}) {
            Icon(Icons.Outlined.Notifications, contentDescription = "Notifications")
        }
    }
}
