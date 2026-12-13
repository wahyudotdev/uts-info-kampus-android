package id.ac.unsia.infokampus.presentation.common

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

/**
 * Apps targeting Android 15+ draw behind the status and navigation bars.
 * This keeps the view's own padding and adds the bar (or keyboard) size on top of it.
 */
fun View.applySystemBarsPadding(top: Boolean = true, bottom: Boolean = true) {
    val initialTop = paddingTop
    val initialBottom = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
        val bars = insets.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
        )
        val keyboard = insets.getInsets(WindowInsetsCompat.Type.ime())
        view.updatePadding(
            top = if (top) initialTop + bars.top else initialTop,
            bottom = if (bottom) initialBottom + maxOf(bars.bottom, keyboard.bottom) else initialBottom,
        )
        insets
    }
}
