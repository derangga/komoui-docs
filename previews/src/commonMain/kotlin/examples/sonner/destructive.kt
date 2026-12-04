package examples.sonner.destructive

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.komoui.components.Button
import com.komoui.components.sonner.SonnerHost
import com.komoui.components.sonner.SonnerProvider
import com.komoui.components.sonner.rememberSonnerHostState
import kotlinx.coroutines.launch

@Composable
fun Example() {
    val sonnerHostState = rememberSonnerHostState()
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        Button(
            modifier = Modifier.align(Alignment.Center),
            onClick = {
                scope.launch {
                    SonnerProvider.showError(
                        "This is error event",
                        "Something went wrong with your request",
                        withDismissAction = true,
                    )
                }
            }
        ) {
            Text("Open snackbar")
        }
        SonnerHost(
            hostState = sonnerHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
