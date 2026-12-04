package examples.data_table.sortable

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.DataTable
import com.komoui.components.DataTableColumn
import com.komoui.components.SortDirection
import com.komoui.components.SortState

private data class Payment(
    val id: String,
    val amount: Double,
    val status: String,
    val email: String,
)

private val payments = listOf(
    Payment("728ed52f", 100.0, "Pending", "m@example.com"),
    Payment("489e1d42", 125.0, "Processing", "example@gmail.com"),
    Payment("a1b2c3d4", 200.0, "Success", "ada@lovelace.io"),
    Payment("e5f6g7h8", 75.0, "Failed", "carl@friedrich.de"),
)

@Composable
fun Example() {
    DataTable(
        items = payments,
        rowKey = { it.id },
        // The column widths added up, so the table and its pager line up.
        modifier = Modifier.width(500.dp),
        initialSort = SortState(columnId = "amount", direction = SortDirection.DESC),
        onSortChange = { state -> /* analytics, persistence, ... */ },
        columns = listOf(
            DataTableColumn(
                id = "status",
                header = "Status",
                width = 140.dp,
                sortable = true,
                comparator = compareBy { it.status },
                cell = { Text(it.status) },
            ),
            DataTableColumn(
                id = "email",
                header = "Email",
                width = 240.dp,
                sortable = true,
                comparator = compareBy { it.email },
                cell = { Text(it.email) },
            ),
            DataTableColumn(
                id = "amount",
                header = "Amount",
                width = 120.dp,
                sortable = true,
                comparator = compareBy { it.amount },
                cell = { Text("$${it.amount}") },
            ),
        ),
    )
}
