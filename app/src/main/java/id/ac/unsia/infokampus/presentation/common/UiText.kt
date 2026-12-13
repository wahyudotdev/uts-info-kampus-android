package id.ac.unsia.infokampus.presentation.common

import android.content.Context
import androidx.annotation.StringRes

/** A string resource plus its arguments, so ViewModels never need a Context. */
data class UiText(@StringRes val resId: Int, val args: List<Any> = emptyList()) {

    fun resolve(context: Context): String {
        val resolvedArgs = args.map { if (it is UiText) it.resolve(context) else it }
        return context.getString(resId, *resolvedArgs.toTypedArray())
    }
}
