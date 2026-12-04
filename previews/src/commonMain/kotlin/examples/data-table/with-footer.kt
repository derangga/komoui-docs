package examples.data_table.with_footer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.komoui.components.Table
import com.komoui.components.TableBody
import com.komoui.components.TableCaption
import com.komoui.components.TableCell
import com.komoui.components.TableFooter
import com.komoui.components.TableHead
import com.komoui.components.TableHeader
import com.komoui.components.TableRow

@Composable
fun Example() {
    Column(
        modifier = Modifier.width(360.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Table {
            TableHeader {
                TableRow {
                    TableHead(modifier = Modifier.width(120.dp)) { Text("Invoice") }
                    TableHead(modifier = Modifier.width(120.dp)) { Text("Status") }
                    TableHead(modifier = Modifier.width(120.dp)) { Text("Amount") }
                }
            }
            TableBody {
                TableRow {
                    TableCell(modifier = Modifier.width(120.dp)) { Text("INV001") }
                    TableCell(modifier = Modifier.width(120.dp)) { Text("Paid") }
                    TableCell(modifier = Modifier.width(120.dp)) { Text("$250.00") }
                }
                TableRow(showBottomBorder = false) {
                    TableCell(modifier = Modifier.width(120.dp)) { Text("INV002") }
                    TableCell(modifier = Modifier.width(120.dp)) { Text("Pending") }
                    TableCell(modifier = Modifier.width(120.dp)) { Text("$150.00") }
                }
            }
            TableFooter {
                TableRow(showBottomBorder = false) {
                    TableCell(modifier = Modifier.width(240.dp)) { Text("Total") }
                    TableCell(modifier = Modifier.width(120.dp)) { Text("$400.00") }
                }
            }
        }
        TableCaption(text = "A list of your recent invoices.")
    }
}
