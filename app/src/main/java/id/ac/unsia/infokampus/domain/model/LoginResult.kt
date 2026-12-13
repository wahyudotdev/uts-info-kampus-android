package id.ac.unsia.infokampus.domain.model

sealed interface LoginResult {
    data class Success(val session: Session) : LoginResult
    data class Failure(val error: LoginError) : LoginResult
}

enum class LoginError {
    EMPTY_USERNAME,
    EMPTY_PASSWORD,
    ROLE_NOT_SELECTED,
    INVALID_CREDENTIALS,
}
