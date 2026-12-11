package uz.ttpu.composearchlab

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import uz.ttpu.composearchlab.ui.experiments.NameScreen
import uz.ttpu.composearchlab.ui.experiments.NewsScreen
import uz.ttpu.composearchlab.ui.signin.SignInRoute
import uz.ttpu.composearchlab.ui.taste.TastePickerRoute
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            ComposeArchLabTheme {
                Surface(Modifier.fillMaxSize()) { LabScreen() }
            }
        }
    }
}

private enum class LabPage(@StringRes val label: Int) {
    Taste(R.string.tab_taste),
    SignIn(R.string.sign_in),
    Name(R.string.name),
    News(R.string.tab_news),
}

@Composable
private fun LabScreen() {
    var page by rememberSaveable { mutableStateOf(LabPage.Taste) }
    val pageStates = rememberSaveableStateHolder()

    Column(
        Modifier.fillMaxSize().windowInsetsPadding(
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
        ),
    ) {
        TabRow(
            selectedTabIndex = page.ordinal,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
        ) {
            LabPage.entries.forEach { option ->
                Tab(
                    selected = page == option,
                    onClick = { page = option },
                    text = { Text(stringResource(option.label)) },
                )
            }
        }
        Box(Modifier.weight(1f).fillMaxSize()) {
            pageStates.SaveableStateProvider(page.name) {
                when (page) {
                    LabPage.Taste -> TastePickerRoute()
                    LabPage.SignIn -> SignInRoute()
                    LabPage.Name -> NameScreen(Modifier.fillMaxSize())
                    LabPage.News -> NewsScreen(Modifier.fillMaxSize())
                }
            }
        }
    }
}
