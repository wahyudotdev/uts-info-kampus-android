package id.ac.unsia.infokampus.data.repository

import id.ac.unsia.infokampus.data.local.AccountDataSource
import id.ac.unsia.infokampus.data.local.SessionStorage
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.model.User
import id.ac.unsia.infokampus.domain.repository.AuthRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class AuthRepositoryImpl(
    private val accountDataSource: AccountDataSource,
    private val sessionStorage: SessionStorage,
    private val ioDispatcher: CoroutineDispatcher,
) : AuthRepository {

    override suspend fun findUser(username: String, password: String): User? {
        val account = accountDataSource.findByUsername(username) ?: return null
        return if (account.password == password) User(account.username, account.fullName) else null
    }

    override suspend fun saveSession(session: Session) = withContext(ioDispatcher) {
        sessionStorage.save(
            SessionStorage.StoredSession(session.user.username, session.user.fullName, session.role),
        )
    }

    override suspend fun currentSession(): Session? = withContext(ioDispatcher) {
        sessionStorage.read()?.let { Session(User(it.username, it.fullName), it.role) }
    }

    override suspend fun clearSession() = withContext(ioDispatcher) {
        sessionStorage.clear()
    }
}
