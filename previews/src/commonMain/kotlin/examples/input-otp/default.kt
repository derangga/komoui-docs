package examples.input_otp.default

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.komoui.components.InputOTP

@Composable
fun Example() {
    var otp by remember { mutableStateOf("") }

    InputOTP(
        value = otp,
        onValueChange = { otp = it },
    )
}
