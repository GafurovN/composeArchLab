package uz.ttpu.composearchlab.ui.experiments

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.R

data class News(val title: String, val subtitle: String, val views: Int)

@Composable
private fun Header(news: News) {
    SideEffect { Log.d("Recompose", "Header(news)") }
    HeaderText(news.title, news.subtitle)
}

// Passing only the displayed values lets Compose skip this header when views change.
// Group parameters when they describe one concept and are usually consumed together.
@Composable
private fun Header(title: String, subtitle: String) {
    SideEffect { Log.d("Recompose", "Header(title, subtitle)") }
    HeaderText(title, subtitle)
}

@Composable
fun NewsScreen(modifier: Modifier = Modifier) {
    var news by remember { mutableStateOf(News("Compose is declarative", "State in, UI out", views = 0)) }

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        HeaderPanel(stringResource(R.string.whole_news)) { Header(news) }
        HeaderPanel(stringResource(R.string.title_and_subtitle)) { Header(news.title, news.subtitle) }
        Text(stringResource(R.string.view_count, news.views), style = MaterialTheme.typography.titleMedium)
        Button(onClick = { news = news.copy(views = news.views + 1) }) {
            Text(stringResource(R.string.add_view))
        }
    }
}

@Composable
private fun HeaderPanel(label: String, content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = MaterialTheme.shapes.large,
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(label, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            content()
        }
    }
}

@Composable
private fun HeaderText(title: String, subtitle: String) {
    Column {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
