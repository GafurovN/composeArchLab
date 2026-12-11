package uz.ttpu.composearchlab.ui.signin

// A sealed type gives each case its own data. Error carries a message and SignedIn carries an email.
sealed interface SignInUiState {
    data object SignedOut : SignInUiState
    data object InProgress : SignInUiState
    data class Error(val message: String) : SignInUiState
    data class SignedIn(val email: String) : SignInUiState
}
