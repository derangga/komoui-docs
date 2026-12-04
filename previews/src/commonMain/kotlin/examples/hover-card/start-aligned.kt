package examples.hover_card.start_aligned

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.komoui.components.Button
import com.komoui.components.ButtonVariant
import com.komoui.components.HoverCard
import com.komoui.utils.PopupAlignment

@Composable
fun Example() {
    HoverCard(
        card = {
            Text("KomoUI", fontWeight = FontWeight.SemiBold)
            Text("A Compose Multiplatform UI library inspired by shadcn/ui.")
        },
        alignment = PopupAlignment.Start,
    ) {
        Button(onClick = {}, variant = ButtonVariant.Link) { Text("@komoui") }
    }
}
