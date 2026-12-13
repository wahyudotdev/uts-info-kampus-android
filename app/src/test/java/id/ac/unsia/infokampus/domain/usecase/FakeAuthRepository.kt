package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.model.User
import id.ac.unsia.infokampus.domain.repository.AuthRepository

class FakeAuthRepository : AuthRepository {

    var savedSession: Session? = null
        private set

    private val user = User("andi", "Andi Pratama")

    override suspend fun findUser(username: String, password: String): User? =
        user.takeIf { username == "andi" && password == "kampus123" }

    override suspend fun saveSession(session: Session) {
        savedSession = session
    }

    override suspend fun currentSession(): Session? = savedSession

    override suspend fun clearSession() {
        savedSession = null
    }
}
