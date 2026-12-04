package examples.breadcrumb.default

import androidx.compose.runtime.Composable
import com.komoui.components.Breadcrumb
import com.komoui.components.BreadcrumbItem

@Composable
fun Example() {
    Breadcrumb(
        items = listOf(
            BreadcrumbItem("Home", onClick = {}),
            BreadcrumbItem("Components", onClick = {}),
            BreadcrumbItem("Breadcrumb"),
        ),
    )
}
