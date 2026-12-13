package id.ac.unsia.infokampus.presentation.common

import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.domain.model.Role

@get:StringRes
val Role.labelRes: Int
    get() = when (this) {
        Role.ADMIN -> R.string.role_admin
        Role.USER -> R.string.role_user
    }

@get:DrawableRes
val Role.iconRes: Int
    get() = when (this) {
        Role.ADMIN -> R.drawable.ic_verified_user
        Role.USER -> R.drawable.ic_group
    }

/** "Akses Penuh" (grey) for Admin, "Akses Terbatas" (amber) for User, as in the mockups. */
fun TextView.bindAccessBadge(role: Role) {
    val (textRes, backgroundRes, colorRes) = when (role) {
        Role.ADMIN -> Triple(R.string.badge_full_access, R.drawable.bg_badge_full, R.color.badge_full_text)
        Role.USER -> Triple(R.string.badge_limited_access, R.drawable.bg_badge_limited, R.color.badge_limited_text)
    }
    setText(textRes)
    setBackgroundResource(backgroundRes)
    setTextColor(ContextCompat.getColor(context, colorRes))
}
