package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.LoginError
import id.ac.unsia.infokampus.domain.model.LoginResult
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.repository.AuthRepository

/**
 * Signs in with username, password and the status picked on the login screen.
 * The picked status decides the access: Admin gets every feature, User only some.
 */
class LoginUseCase(private val authRepository: AuthRepository) {

    suspend operator fun invoke(username: String, password: String, role: Role?): LoginResult {
        val trimmedUsername = username.trim()
        when {
            trimmedUsername.isEmpty() -> return failure(LoginError.EMPTY_USERNAME)
            password.isEmpty() -> return failure(LoginError.EMPTY_PASSWORD)
            role == null -> return failure(LoginError.ROLE_NOT_SELECTED)
        }

        val user = authRepository.findUser(trimmedUsername, password)
            ?: return failure(LoginError.INVALID_CREDENTIALS)

        val session = Session(user, role)
        authRepository.saveSession(session)
        return LoginResult.Success(session)
    }

    private fun failure(error: LoginError) = LoginResult.Failure(error)
}
