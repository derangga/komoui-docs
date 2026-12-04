package examples.collapsible.disabled

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.komoui.components.Collapsible
import com.komoui.themes.styles

@Composable
fun Example() {
    var open by remember { mutableStateOf(false) }

    Collapsible(
        open = open,
        onOpenChange = { open = it },
        enabled = false,
        modifier = Modifier.width(350.dp).padding(16.dp),
    ) {
        CollapsibleTrigger(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Disabled section",
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.styles.mutedForeground,
            )
            Text("Locked", color = MaterialTheme.styles.mutedForeground)
        }

        CollapsibleContent(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Text(
                text = "This content cannot be revealed because the trigger is disabled.",
                color = MaterialTheme.styles.mutedForeground,
            )
        }
    }
}
