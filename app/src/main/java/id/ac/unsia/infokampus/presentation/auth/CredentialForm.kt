package id.ac.unsia.infokampus.presentation.auth

import android.view.View
import android.widget.AdapterView
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.textfield.TextInputLayout
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.LayoutCredentialFormBinding
import id.ac.unsia.infokampus.domain.model.Role

/** Wraps the username / password / status fields used by both Login and Register. */
class CredentialForm(private val binding: LayoutCredentialFormBinding) {

    private val statusAdapter = StatusSpinnerAdapter(binding.root.context)

    val username: String get() = binding.inputUsername.text?.toString().orEmpty()
    val password: String get() = binding.inputPassword.text?.toString().orEmpty()
    val selectedRole: Role? get() = statusAdapter.roleAt(binding.spinnerStatus.selectedItemPosition)

    init {
        binding.spinnerStatus.adapter = statusAdapter
    }

    /** Calls the matching callback when the user edits a field, so its error can be cleared. */
    fun onFieldsChanged(
        onUsernameChanged: () -> Unit,
        onPasswordChanged: () -> Unit,
        onStatusChanged: () -> Unit,
    ) {
        binding.inputUsername.doAfterTextChanged { onUsernameChanged() }
        binding.inputPassword.doAfterTextChanged { onPasswordChanged() }
        binding.spinnerStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position != StatusSpinnerAdapter.PLACEHOLDER_POSITION) onStatusChanged()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
    }

    fun showErrors(username: String?, password: String?, status: String?) {
        binding.layoutUsername.showError(username)
        binding.layoutPassword.showError(password)
        binding.textStatusError.text = status
        binding.textStatusError.isVisible = status != null
        binding.fieldStatus.setBackgroundResource(
            if (status != null) R.drawable.bg_field_error else R.drawable.bg_field,
        )
    }

    /** Disabling the error too removes the empty space it reserves under the field. */
    private fun TextInputLayout.showError(message: String?) {
        error = message
        isErrorEnabled = message != null
    }

    fun clear() {
        binding.inputUsername.text = null
        binding.inputPassword.text = null
        binding.spinnerStatus.setSelection(StatusSpinnerAdapter.PLACEHOLDER_POSITION)
        showErrors(null, null, null)
        binding.inputUsername.clearFocus()
        binding.inputPassword.clearFocus()
    }
}
