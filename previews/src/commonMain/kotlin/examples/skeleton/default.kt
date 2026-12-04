package examples.skeleton.default

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Skeleton

@Composable
fun Example() {
    Row(
        modifier = Modifier.width(350.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Skeleton(
            modifier = Modifier.size(64.dp),
            shape = CircleShape
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Skeleton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
            )
            Skeleton(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(20.dp)
            )
        }
    }
}
