package id.ac.unsia.infokampus.presentation.dashboard

import androidx.annotation.IdRes
import androidx.annotation.StringRes
import androidx.fragment.app.Fragment
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.presentation.dashboard.announcements.AnnouncementsFragment
import id.ac.unsia.infokampus.presentation.dashboard.home.HomeFragment
import id.ac.unsia.infokampus.presentation.dashboard.profile.ProfileFragment

/** The three bottom-navigation menus, each backed by a Fragment. */
enum class DashboardTab(
    @IdRes val menuItemId: Int,
    @StringRes val titleRes: Int,
    val createFragment: () -> Fragment,
) {
    HOME(R.id.nav_home, R.string.title_dashboard, ::HomeFragment),
    ANNOUNCEMENTS(R.id.nav_announcements, R.string.title_announcements, ::AnnouncementsFragment),
    PROFILE(R.id.nav_profile, R.string.title_profile, ::ProfileFragment),
    ;

    companion object {
        fun fromMenuItem(@IdRes id: Int): DashboardTab? = entries.firstOrNull { it.menuItemId == id }
    }
}

/** Dashboard features that simply open one of the tabs. */
val Feature.tab: DashboardTab?
    get() = when (this) {
        Feature.HOME -> DashboardTab.HOME
        Feature.ANNOUNCEMENTS -> DashboardTab.ANNOUNCEMENTS
        Feature.PROFILE -> DashboardTab.PROFILE
        else -> null
    }
