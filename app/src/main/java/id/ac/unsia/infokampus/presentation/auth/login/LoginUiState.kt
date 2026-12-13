package id.ac.unsia.infokampus.presentation.auth.login

import id.ac.unsia.infokampus.presentation.common.UiText

data class LoginUiState(
    val usernameError: UiText? = null,
    val passwordError: UiText? = null,
    val statusError: UiText? = null,
    val formError: UiText? = null,
    val isSubmitting: Boolean = false,
)

sealed interface LoginEvent {
    data object NavigateToDashboard : LoginEvent
}
