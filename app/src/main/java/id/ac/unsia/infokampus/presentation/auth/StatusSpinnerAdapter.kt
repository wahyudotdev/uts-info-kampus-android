package id.ac.unsia.infokampus.presentation.auth

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.presentation.common.labelRes

/**
 * Items for the Status spinner: a "Pilih status" placeholder, then Admin and User.
 * The placeholder is shown grey and cannot be picked from the dropdown.
 */
class StatusSpinnerAdapter(context: Context) : ArrayAdapter<String>(
    context,
    R.layout.item_status_spinner,
    listOf(context.getString(R.string.hint_status)) + ROLES.map { context.getString(it.labelRes) },
) {

    init {
        setDropDownViewResource(R.layout.item_status_dropdown)
    }

    fun roleAt(position: Int): Role? = ROLES.getOrNull(position - 1)

    override fun isEnabled(position: Int): Boolean = position != PLACEHOLDER_POSITION

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View =
        super.getView(position, convertView, parent).also { tint(it as TextView, position) }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View =
        super.getDropDownView(position, convertView, parent).also { tint(it as TextView, position) }

    private fun tint(view: TextView, position: Int) {
        val color = if (position == PLACEHOLDER_POSITION) R.color.ink_muted else R.color.ink
        view.setTextColor(ContextCompat.getColor(context, color))
    }

    companion object {
        const val PLACEHOLDER_POSITION = 0
        private val ROLES = listOf(Role.ADMIN, Role.USER)
    }
}
