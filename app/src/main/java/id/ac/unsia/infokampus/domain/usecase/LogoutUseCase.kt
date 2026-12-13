package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.repository.AuthRepository

class LogoutUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke() = authRepository.clearSession()
}
