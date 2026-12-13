package id.ac.unsia.infokampus.presentation.common

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.domain.model.Feature

/** How each domain [Feature] looks on screen. */
data class FeatureUi(
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val iconRes: Int,
)

val Feature.ui: FeatureUi
    get() = when (this) {
        Feature.HOME -> FeatureUi(R.string.feature_home, R.string.feature_home_desc, R.drawable.ic_home)
        Feature.ANNOUNCEMENTS -> FeatureUi(R.string.feature_announcements, R.string.feature_announcements_desc, R.drawable.ic_campaign)
        Feature.PROFILE -> FeatureUi(R.string.feature_profile, R.string.feature_profile_desc, R.drawable.ic_person)
        Feature.USER_MANAGEMENT -> FeatureUi(R.string.feature_user_management, R.string.feature_user_management_desc, R.drawable.ic_group)
        Feature.MASTER_DATA -> FeatureUi(R.string.feature_master_data, R.string.feature_master_data_desc, R.drawable.ic_description)
        Feature.REPORTS -> FeatureUi(R.string.feature_reports, R.string.feature_reports_desc, R.drawable.ic_bar_chart)
        Feature.SETTINGS -> FeatureUi(R.string.feature_settings, R.string.feature_settings_desc, R.drawable.ic_settings)
        Feature.NOTIFICATIONS -> FeatureUi(R.string.feature_notifications, R.string.feature_notifications_desc, R.drawable.ic_notifications)
        Feature.HELP -> FeatureUi(R.string.feature_help, R.string.feature_help_desc, R.drawable.ic_help)
    }
