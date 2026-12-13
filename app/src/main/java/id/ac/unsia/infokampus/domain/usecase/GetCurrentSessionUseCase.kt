package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.repository.AuthRepository

class GetCurrentSessionUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(): Session? = authRepository.currentSession()
}
