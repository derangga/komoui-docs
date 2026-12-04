package examples.tabs.default

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.komoui.components.Button
import com.komoui.components.Input
import com.komoui.components.Tabs
import com.komoui.components.TabsContent
import com.komoui.themes.styles

@Composable
fun Example() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Account", "Password", "Settings")
    // Hoisted above Tabs: state remembered inside `content` is lost when the tab changes.
    var nameTxt by remember { mutableStateOf("John Doe") }
    var userNameTxt by remember { mutableStateOf("johndoe") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp),
    ) {
        Tabs(
            selectedTabIndex = selectedTab,
            onTabSelected = { selectedTab = it },
            tabs = tabs,
            modifier = Modifier.fillMaxWidth()
        ) { tabIndex ->
            TabsContent {
                when (tabIndex) {
                    0 -> AccountTab(
                        name = nameTxt,
                        onNameChange = { nameTxt = it },
                        userName = userNameTxt,
                        onUserNameChange = { userNameTxt = it },
                    )
                    1 -> PasswordTab()
                    2 -> SettingsTab()
                }
            }
        }
    }
}

@Composable
fun AccountTab(
    name: String,
    onNameChange: (String) -> Unit,
    userName: String,
    onUserNameChange: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Account",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Make changes to your account here. Click save when you're done.",
            fontSize = 14.sp,
            color = MaterialTheme.styles.mutedForeground
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Name", fontWeight = FontWeight.SemiBold)
        Input(
            value = name,
            onValueChange = onNameChange,
            placeholder = "Enter your name",
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Username", fontWeight = FontWeight.SemiBold)
        Input(
            value = userName,
            onValueChange = onUserNameChange,
            placeholder = "Enter your username",
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = {}) { Text("Save changes") }
    }
}

@Composable
fun PasswordTab() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "Password", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Change your password here. After saving, you'll be logged out.",
            fontSize = 14.sp,
            color = MaterialTheme.styles.mutedForeground
        )
    }
}

@Composable
fun SettingsTab() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "Settings", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Manage your account settings and preferences.",
            fontSize = 14.sp,
            color = MaterialTheme.styles.mutedForeground
        )
    }
}
