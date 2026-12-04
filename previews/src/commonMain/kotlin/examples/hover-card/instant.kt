package examples.hover_card.instant

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.HoverCard

@Composable
fun Example() {
    HoverCard(
        card = {
            Text("KomoUI", fontWeight = FontWeight.SemiBold)
            Text("A Compose Multiplatform UI library inspired by shadcn/ui.")
        },
        openDelayMillis = 0,
        closeDelayMillis = 100,
    ) {
        Button(onClick = {}, variant = ButtonVariant.Link) { Text("@komoui") }
    }
}
