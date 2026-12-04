package examples.breadcrumb.collapsed

import androidx.compose.runtime.Composable
import com.komoui.components.Breadcrumb
import com.komoui.components.BreadcrumbItem

@Composable
fun Example() {
    Breadcrumb(
        items = listOf(
            BreadcrumbItem("Home", onClick = {}),
            BreadcrumbItem("Docs", onClick = {}),
            BreadcrumbItem("Components", onClick = {}),
            BreadcrumbItem("Forms", onClick = {}),
            BreadcrumbItem("Breadcrumb"),
        ),
        maxVisibleItems = 3,
    )
}
