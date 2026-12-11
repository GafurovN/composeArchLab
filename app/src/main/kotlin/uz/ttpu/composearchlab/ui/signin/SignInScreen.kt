package uz.ttpu.composearchlab.ui.signin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import uz.ttpu.composearchlab.R
import uz.ttpu.composearchlab.ui.theme.LabPreview

@Composable
fun SignInRoute(viewModel: SignInViewModel = viewModel()) {
    val uiState by viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    // The ViewModel can retain an Error across rotation. Acknowledging it when
    // the Snackbar ends or the composition leaves prevents the message replaying.
    LaunchedEffect(uiState) {
        val error = uiState as? SignInUiState.Error ?: return@LaunchedEffect
        try {
            snackbarHostState.showSnackbar(error.message)
        } finally {
            if (viewModel.uiState.value === error) viewModel.onErrorShown()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { innerPadding ->
        SignInScreen(
            uiState,
            viewModel::onSignIn,
            Modifier.padding(innerPadding).consumeWindowInsets(innerPadding),
        )
    }
}

@Composable
fun SignInScreen(
    uiState: SignInUiState,
    onSignIn: (email: String, password: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val running = uiState == SignInUiState.InProgress
    val submit = {
        if (!running) {
            focusManager.clearFocus()
            onSignIn(email, password)
        }
    }

    Box(
        modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState()).padding(24.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        when (uiState) {
            is SignInUiState.SignedIn -> Text(
                text = stringResource(R.string.welcome_email, uiState.email),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 24.dp),
            )

            SignInUiState.SignedOut, SignInUiState.InProgress, is SignInUiState.Error -> {
                Column(
                    modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(
                        stringResource(R.string.sign_in),
                        style = MaterialTheme.typography.headlineLarge,
                        modifier = Modifier.padding(bottom = 4.dp),
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(stringResource(R.string.email)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        enabled = !running,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next,
                        ),
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text(stringResource(R.string.password)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        enabled = !running,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done,
                        ),
                        keyboardActions = KeyboardActions(onDone = { submit() }),
                    )
                    Button(onClick = submit, enabled = !running, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.sign_in))
                    }
                    if (running) {
                        CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                    }
                }
            }
        }
    }
}

@Preview(name = "Signed out", widthDp = 360, heightDp = 480)
@Composable
private fun SignedOutPreview() = PreviewSignIn(SignInUiState.SignedOut)

@Preview(name = "Signing in", widthDp = 360, heightDp = 480)
@Composable
private fun InProgressPreview() = PreviewSignIn(SignInUiState.InProgress)

@Preview(name = "Error", widthDp = 360, heightDp = 480)
@Composable
private fun SignInErrorPreview() = PreviewSignIn(SignInUiState.Error("Wrong email or password"))

@Preview(name = "Signed in", widthDp = 360, heightDp = 480)
@Composable
private fun SignedInPreview() = PreviewSignIn(SignInUiState.SignedIn("amin@example.com"))

@Composable
private fun PreviewSignIn(state: SignInUiState) {
    LabPreview { SignInScreen(state, { _, _ -> }) }
}
