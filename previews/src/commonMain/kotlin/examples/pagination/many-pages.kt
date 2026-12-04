package examples.pagination.many_pages

import androidx.compose.runtime.Composable
import com.komoui.components.Pagination

@Composable
fun Example() {
    // siblingCount = 0 keeps the row at 7 slots, so it fits a phone.
    Pagination(pageCount = 20, initialPage = 10, siblingCount = 0)
}
