package id.ac.unsia.infokampus.data.local

import android.content.Context
import androidx.core.content.edit
import id.ac.unsia.infokampus.domain.model.Role

/** Keeps the signed-in session in SharedPreferences so it survives an app restart. */
class SessionStorage(context: Context) {

    data class StoredSession(val username: String, val fullName: String, val role: Role)

    private val preferences =
        context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun save(session: StoredSession) = preferences.edit {
        putString(KEY_USERNAME, session.username)
        putString(KEY_FULL_NAME, session.fullName)
        putString(KEY_ROLE, session.role.name)
    }

    fun read(): StoredSession? {
        val username = preferences.getString(KEY_USERNAME, null) ?: return null
        val fullName = preferences.getString(KEY_FULL_NAME, null) ?: return null
        val role = preferences.getString(KEY_ROLE, null)
            ?.let { name -> Role.entries.firstOrNull { it.name == name } }
            ?: return null
        return StoredSession(username, fullName, role)
    }

    fun clear() = preferences.edit { clear() }

    private companion object {
        const val FILE_NAME = "session"
        const val KEY_USERNAME = "username"
        const val KEY_FULL_NAME = "full_name"
        const val KEY_ROLE = "role"
    }
}
