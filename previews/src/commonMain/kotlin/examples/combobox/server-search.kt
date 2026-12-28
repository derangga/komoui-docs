package examples.combobox.server_search

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.ComboBox
import kotlinx.coroutines.delay

private data class Country(val code: String, val name: String)

private val countries = listOf(
    Country("ID", "Indonesia"),
    Country("IN", "India"),
    Country("JP", "Japan"),
    Country("MY", "Malaysia"),
    Country("SG", "Singapore"),
)

// Stands in for a network call.
private suspend fun searchCountries(query: String): List<Country> {
    delay(600)
    return countries.filter { it.name.contains(query, ignoreCase = true) }
}

@Composable
fun Example() {
    var query by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(emptyList<Country>()) }
    var loading by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<Country?>(null) }

    LaunchedEffect(query) {
        loading = true
        delay(300) // Debounce: a newer query cancels this block.
        results = searchCountries(query)
        loading = false
    }

    ComboBox(
        options = results,
        selectedOption = selected,
        onOptionSelected = { selected = it },
        label = { it.name },
        modifier = Modifier.width(280.dp),
        placeholder = "Search a country...",
        onQueryChange = { query = it },
        loading = loading,
    )
}
