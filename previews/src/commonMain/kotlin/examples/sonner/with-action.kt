package examples.sonner.with_action

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.sonner.SonnerAction
import com.komoui.components.sonner.SonnerHost
import com.komoui.components.sonner.SonnerProvider
import com.komoui.components.sonner.rememberSonnerHostState
import kotlinx.coroutines.launch

@Composable
fun Example() {
    val sonnerHostState = rememberSonnerHostState()
    val scope = rememberCoroutineScope()
    var actionClicked by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    actionClicked = false
                    scope.launch {
                        SonnerProvider.showMessage(
                            "This is a snackbar",
                            "Something important just happened.",
                            action = SonnerAction("Action") {
                                actionClicked = true
                            }
                        )
                    }
                }
            ) {
                Text("Open snackbar with action")
            }
            if (actionClicked) Text("Action clicked")
        }
        SonnerHost(
            hostState = sonnerHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
