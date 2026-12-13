package id.ac.unsia.infokampus.domain.repository

import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.model.User

interface AuthRepository {

    /** Returns the user when the username and password match, or null. */
    suspend fun findUser(username: String, password: String): User?

    suspend fun saveSession(session: Session)

    suspend fun currentSession(): Session?

    suspend fun clearSession()
}
