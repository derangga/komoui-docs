package examples.input_otp.disabled

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.komoui.components.InputOTP

@Composable
fun Example() {
    val otp = remember { mutableStateOf("123") }

    InputOTP(
        value = otp.value,
        onValueChange = { otp.value = it },
        length = 6,
        enabled = false,
    )
}
