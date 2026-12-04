@file:OptIn(ExperimentalWasmJsInterop::class)

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import com.komoui.themes.KomoTheme
import com.komoui.themes.styles
import kotlin.js.ExperimentalWasmJsInterop

private fun readId(): String = js("new URLSearchParams(window.location.search).get('id') || ''")

private fun readDarkTheme(): Boolean = js("window.location.hash === '#dark'")

private fun onHashChange(callback: () -> Unit): Unit = js("window.addEventListener('hashchange', () => callback())")

private fun notifyReady(): Unit = js("window.parent.postMessage('komo-preview-ready', window.location.origin)")

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val id = readId()
    var isDarkTheme by mutableStateOf(readDarkTheme())
    onHashChange { isDarkTheme = readDarkTheme() }
    ComposeViewport {
        PreviewHost(id, isDarkTheme)
    }
}

@Composable
private fun PreviewHost(id: String, isDarkTheme: Boolean) {
    KomoTheme(isDarkTheme = isDarkTheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.styles.background,
            contentColor = MaterialTheme.styles.foreground,
        ) {
            // Centered here, so example files don't need a layout wrapper in the docs code.
            Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                val example = registry[id]
                if (example != null) example() else UnknownId(id)
            }
        }
    }
    LaunchedEffect(Unit) {
        // The first callback runs before frame one is drawn, the second after it.
        withFrameNanos {}
        withFrameNanos {}
        notifyReady()
    }
}

@Composable
private fun UnknownId(id: String) {
    Text("Unknown preview id: \"$id\"", Modifier.padding(16.dp))
}
