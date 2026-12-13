package id.ac.unsia.infokampus.domain.model

/**
 * Every feature on the dashboard and who may open it.
 * Admin can open all of them; User only the ones that list [Role.USER].
 */
enum class Feature(val allowedRoles: Set<Role>) {
    HOME(setOf(Role.ADMIN, Role.USER)),
    ANNOUNCEMENTS(setOf(Role.ADMIN, Role.USER)),
    PROFILE(setOf(Role.ADMIN, Role.USER)),
    USER_MANAGEMENT(setOf(Role.ADMIN)),
    MASTER_DATA(setOf(Role.ADMIN)),
    REPORTS(setOf(Role.ADMIN)),
    SETTINGS(setOf(Role.ADMIN)),
    NOTIFICATIONS(setOf(Role.ADMIN)),
    HELP(setOf(Role.ADMIN)),
}
