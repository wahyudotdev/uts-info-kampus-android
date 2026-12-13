package id.ac.unsia.infokampus.presentation.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.domain.model.LoginError
import id.ac.unsia.infokampus.domain.model.LoginResult
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.domain.usecase.LoginUseCase
import id.ac.unsia.infokampus.presentation.common.UiText
import id.ac.unsia.infokampus.presentation.common.appContainer
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(private val login: LoginUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _events = Channel<LoginEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun onLoginClicked(username: String, password: String, role: Role?) {
        if (_uiState.value.isSubmitting) return
        _uiState.value = LoginUiState(isSubmitting = true)

        viewModelScope.launch {
            when (val result = login(username, password, role)) {
                is LoginResult.Success -> {
                    _uiState.value = LoginUiState()
                    _events.send(LoginEvent.NavigateToDashboard)
                }
                is LoginResult.Failure -> _uiState.value = result.error.toUiState()
            }
        }
    }

    fun onResetClicked() {
        _uiState.value = LoginUiState()
    }

    fun onUsernameChanged() = _uiState.update { it.copy(usernameError = null, formError = null) }

    fun onPasswordChanged() = _uiState.update { it.copy(passwordError = null, formError = null) }

    fun onStatusChanged() = _uiState.update { it.copy(statusError = null, formError = null) }

    private fun LoginError.toUiState(): LoginUiState = when (this) {
        LoginError.EMPTY_USERNAME -> LoginUiState(usernameError = UiText(R.string.error_username_empty))
        LoginError.EMPTY_PASSWORD -> LoginUiState(passwordError = UiText(R.string.error_password_empty))
        LoginError.ROLE_NOT_SELECTED -> LoginUiState(statusError = UiText(R.string.error_status_empty))
        LoginError.INVALID_CREDENTIALS -> LoginUiState(formError = UiText(R.string.error_invalid_credentials))
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { LoginViewModel(appContainer.loginUseCase) }
        }
    }
}
