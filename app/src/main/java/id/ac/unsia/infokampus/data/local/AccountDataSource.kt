package id.ac.unsia.infokampus.data.local

/**
 * The demo account stored in the app. A real app would check this on a server.
 * The role is not stored here: it is picked with the Status spinner when signing in.
 */
class AccountDataSource {

    data class AccountEntity(
        val username: String,
        val password: String,
        val fullName: String,
    )

    private val accounts = listOf(
        AccountEntity(username = "andi", password = "kampus123", fullName = "Andi Pratama"),
    )

    fun findByUsername(username: String): AccountEntity? =
        accounts.firstOrNull { it.username.equals(username, ignoreCase = true) }
}
