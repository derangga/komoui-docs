package examples.data_table.with_selection

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.DataTable
import com.komoui.components.DataTableColumn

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
    // Row keys, not items: whatever rowKey returns (here the String id).
    var selected by remember { mutableStateOf<Set<Any>>(emptySet()) }
    DataTable(
        items = payments,
        rowKey = { it.id },
        // The column widths added up, including the 48.dp selection column.
        modifier = Modifier.width(548.dp),
        enableSelection = true,
        selectedKeys = selected,
        onSelectionChange = { selected = it },
        onRowClick = { /* navigate to details */ },
        caption = "Click a row to view details.",
        columns = listOf(
            DataTableColumn(
                id = "status",
                header = "Status",
                width = 140.dp,
                cell = { Text(it.status) },
            ),
            DataTableColumn(
                id = "email",
                header = "Email",
                width = 240.dp,
                cell = { Text(it.email) },
            ),
            DataTableColumn(
                id = "amount",
                header = "Amount",
                width = 120.dp,
                cell = { Text("$${it.amount}") },
            ),
        ),
    )
}
