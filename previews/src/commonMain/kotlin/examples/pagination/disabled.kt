package examples.pagination.disabled

import androidx.compose.runtime.Composable
import com.komoui.components.Pagination

@Composable
fun Example() {
    Pagination(pageCount = 5, initialPage = 3, enabled = false)
}
