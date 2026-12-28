package examples.data_table.server

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.DataTable
import com.komoui.components.DataTableColumn
import com.komoui.components.SortDirection
import com.komoui.components.SortState
import kotlinx.coroutines.delay

private data class User(val id: Int, val email: String)

private data class UserPage(val users: List<User>, val total: Int)

private val allUsers = List(23) { User(it + 1, "user${it + 1}@example.com") }

// Stands in for a server that sorts and pages.
private suspend fun fetchUsers(page: Int, size: Int, sort: SortState): UserPage {
    delay(600)
    val sorted = if (sort.direction == SortDirection.DESC) allUsers.asReversed() else allUsers
    return UserPage(sorted.drop(page * size).take(size), total = allUsers.size)
}

@Composable
fun Example() {
    var page by remember { mutableStateOf(0) }
    var sort by remember { mutableStateOf(SortState()) }
    var result by remember { mutableStateOf(UserPage(emptyList(), total = 0)) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(page, sort) {
        loading = true
        result = fetchUsers(page, size = 5, sort)
        loading = false
    }

    val columns = remember {
        listOf(
            // No comparator: the server sorts.
            DataTableColumn<User>(id = "id", header = "ID", width = 100.dp, sortable = true, cell = { Text("${it.id}") }),
            DataTableColumn<User>(id = "email", header = "Email", width = 200.dp, weight = 1f, cell = { Text(it.email) }),
        )
    }

    DataTable(
        items = result.users,
        columns = columns,
        rowKey = { it.id },
        modifier = Modifier.width(440.dp),
        pageSize = 5,
        pageIndex = page,
        onPageIndexChange = { page = it },
        sort = sort,
        onSortChange = {
            sort = it
            page = 0
        },
        totalItems = result.total,
        loading = loading,
    )
}
