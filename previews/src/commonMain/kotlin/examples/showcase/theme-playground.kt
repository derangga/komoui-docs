package examples.showcase.theme_playground

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.komoui.components.*
import com.komoui.themes.DarkStyles
import com.komoui.themes.KomoRadius
import com.komoui.themes.KomoStyles
import com.komoui.themes.KomoTheme
import com.komoui.themes.LightStyles
import com.komoui.themes.isDark
import com.komoui.themes.radius
import com.komoui.themes.styles

private class Palette(val name: String, val light: KomoStyles, val dark: KomoStyles)

// Each value is a primary color, its text color, and a soft tint for secondary and accent surfaces.
private fun tinted(base: KomoStyles, p: Long, onP: Long, soft: Long): KomoStyles = object : KomoStyles by base {
    override val primary = Color(p)
    override val primaryForeground = Color(onP)
    override val secondary = Color(soft)
    override val accent = Color(soft)
    override val ring = Color(p)
}

private val palettes = listOf(
    Palette("Zinc", LightStyles, DarkStyles),
    Palette(
        "Violet",
        tinted(LightStyles, 0xFF7C3AED, 0xFFFAFAFA, 0xFFEDE9FE),
        tinted(DarkStyles, 0xFFA78BFA, 0xFF1E1B2E, 0xFF3B3355),
    ),
    Palette(
        "Rose",
        tinted(LightStyles, 0xFFE11D48, 0xFFFFF1F2, 0xFFFFE4E6),
        tinted(DarkStyles, 0xFFFB7185, 0xFF2A0E16, 0xFF4C1D2A),
    ),
)

// base = 8 matches the built-in Radius.
private class Corners(base: Int) : KomoRadius {
    override val radius = base.dp
    override val sm = (base / 2).dp
    override val md = (base * 3 / 4).dp
    override val lg = base.dp
    override val xl = (base * 3 / 2).dp
    override val xxl = (base * 2).dp
    override val xl3 = (base * 5 / 2).dp
    override val full = 999.dp
}

private val corners = listOf("Sharp" to Corners(0), "Default" to Corners(8), "Round" to Corners(16))

@Composable
private fun Choice(label: String, options: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 12.sp, color = MaterialTheme.styles.mutedForeground, modifier = Modifier.width(60.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            options.forEachIndexed { i, name ->
                Button(
                    onClick = { onSelect(i) },
                    variant = if (i == selected) ButtonVariant.Default else ButtonVariant.Outline,
                    size = ButtonSize.Sm,
                ) { Text(name) }
            }
        }
    }
}

@Composable
fun Example() {
    var palette by remember { mutableStateOf(1) }
    var corner by remember { mutableStateOf(2) }
    var email by remember { mutableStateOf("") }
    // Follows the docs theme; the preview host switches it when the reader toggles the site.
    val dark = MaterialTheme.isDark

    KomoTheme(
        isDarkTheme = dark,
        komoLightColors = palettes[palette].light,
        komoDarkColors = palettes[palette].dark,
        komoRadius = corners[corner].second,
    ) {
        val shape = RoundedCornerShape(MaterialTheme.radius.xl)
        Column(
            modifier = Modifier
                .widthIn(max = 380.dp)
                .fillMaxWidth()
                .background(MaterialTheme.styles.background, shape)
                .border(1.dp, MaterialTheme.styles.border, shape)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Choice("Palette", palettes.map { it.name }, palette) { palette = it }
            Choice("Radius", corners.map { it.first }, corner) { corner = it }

            Card(modifier = Modifier.fillMaxWidth()) {
                CardHeader {
                    CardTitle { Text("Invite your team") }
                    CardDescription { Text("They get access to this workspace.") }
                }
                CardContent {
                    Input(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = "name@company.com",
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                CardFooter {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = {}, variant = ButtonVariant.Outline) { Text("Cancel") }
                        Button(onClick = {}) { Text("Send invite") }
                    }
                }
            }
        }
    }
}
