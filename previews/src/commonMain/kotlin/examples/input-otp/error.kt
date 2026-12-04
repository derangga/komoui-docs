package examples.input_otp.error

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.komoui.components.InputOTP
import com.komoui.themes.styles

@Composable
fun Example() {
    var otp by remember { mutableStateOf("123") }
    val isError = otp.length < 6

    Column {
        InputOTP(
            value = otp,
            onValueChange = { otp = it },
            length = 6,
            isError = isError,
        )

        if (isError) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Please enter the full 6-digit code.",
                color = MaterialTheme.styles.destructive,
                fontSize = 12.sp,
            )
        }
    }
}
