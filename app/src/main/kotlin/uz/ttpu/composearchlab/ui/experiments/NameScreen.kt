package uz.ttpu.composearchlab.ui.experiments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.R
import uz.ttpu.composearchlab.ui.theme.LabPreview

@Composable
fun NameScreen(modifier: Modifier = Modifier) {
    // rememberSaveable restores the text from saved instance state after rotation.
    var name by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier.imePadding().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        NameField(name, { name = it }, Modifier.widthIn(max = 420.dp).fillMaxWidth())
        Text(stringResource(R.string.greeting, name), style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun NameField(name: String, onNameChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text(stringResource(R.string.name)) },
        modifier = modifier,
        singleLine = true,
    )
}

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun NameFieldPreview() {
    LabPreview { NameField("Amin", {}, Modifier.padding(16.dp)) }
}
