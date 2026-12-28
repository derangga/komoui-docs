package examples.slider.range

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.RangeSlider
import kotlin.math.roundToInt

@Composable
fun Example() {
    var price by remember { mutableStateOf(50f..200f) }

    Column(Modifier.width(300.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("$${price.start.roundToInt()} to $${price.endInclusive.roundToInt()}")
        RangeSlider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..500f,
        )
    }
}
