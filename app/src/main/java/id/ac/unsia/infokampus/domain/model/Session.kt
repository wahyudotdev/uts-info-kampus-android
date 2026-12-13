package id.ac.unsia.infokampus.domain.model

/** The signed-in user together with the role they signed in as. */
data class Session(
    val user: User,
    val role: Role,
) {
    val hasFullAccess: Boolean get() = role == Role.ADMIN

    fun canAccess(feature: Feature): Boolean = role in feature.allowedRoles
}
