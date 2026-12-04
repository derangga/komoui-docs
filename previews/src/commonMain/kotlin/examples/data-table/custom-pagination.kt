package examples.data_table.custom_pagination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Button
import com.komoui.components.ButtonSize
import com.komoui.components.ButtonVariant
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
    DataTable(
        items = payments,
        rowKey = { it.id },
        // The column widths added up, so the table and its pager line up.
        modifier = Modifier.width(500.dp),
        initialPageSize = 2,
        columns = listOf(
            DataTableColumn("status", "Status", 140.dp, cell = { Text(it.status) }),
            DataTableColumn("email", "Email", 240.dp, cell = { Text(it.email) }),
            DataTableColumn("amount", "Amount", 120.dp, cell = { Text("$${it.amount}") }),
        ),
        pagination = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.End),
            ) {
                Button(
                    onClick = { prev() },
                    variant = ButtonVariant.Outline,
                    size = ButtonSize.Sm,
                    enabled = canPrev,
                ) { Text("Prev") }

                (0 until pageCount).forEach { i ->
                    Button(
                        onClick = { goTo(i) },
                        variant = if (i == page) ButtonVariant.Default else ButtonVariant.Outline,
                        size = ButtonSize.Sm,
                    ) { Text("${i + 1}") }
                }

                Button(
                    onClick = { next() },
                    variant = ButtonVariant.Outline,
                    size = ButtonSize.Sm,
                    enabled = canNext,
                ) { Text("Next") }
            }
        },
    )
}
