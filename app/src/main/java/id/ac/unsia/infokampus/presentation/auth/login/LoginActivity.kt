package id.ac.unsia.infokampus.presentation.auth.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.autofill.AutofillManager
import id.ac.unsia.infokampus.presentation.common.enableLightEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import id.ac.unsia.infokampus.databinding.ActivityLoginBinding
import id.ac.unsia.infokampus.presentation.auth.CredentialForm
import id.ac.unsia.infokampus.presentation.auth.register.RegisterActivity
import id.ac.unsia.infokampus.presentation.common.applySystemBarsPadding
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted
import id.ac.unsia.infokampus.presentation.dashboard.DashboardActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var form: CredentialForm
    private val viewModel: LoginViewModel by viewModels { LoginViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        form = CredentialForm(binding.form)
        form.onFieldsChanged(
            onUsernameChanged = viewModel::onUsernameChanged,
            onPasswordChanged = viewModel::onPasswordChanged,
            onStatusChanged = viewModel::onStatusChanged,
        )

        binding.buttonLogin.setOnClickListener {
            viewModel.onLoginClicked(form.username, form.password, form.selectedRole)
        }
        binding.buttonReset.setOnClickListener {
            form.clear()
            viewModel.onResetClicked()
        }
        binding.textGoRegister.setOnClickListener {
            startActivity(RegisterActivity.newIntent(this))
        }

        collectWhenStarted(viewModel.uiState, ::render)
        collectWhenStarted(viewModel.events) { event ->
            when (event) {
                LoginEvent.NavigateToDashboard -> {
                    // Demo accounts: skip the system "save password?" prompt.
                    getSystemService(AutofillManager::class.java)?.cancel()
                    startActivity(DashboardActivity.newIntent(this))
                    finish()
                }
            }
        }
    }

    private fun render(state: LoginUiState) {
        form.showErrors(
            username = state.usernameError?.resolve(this),
            password = state.passwordError?.resolve(this),
            status = state.statusError?.resolve(this),
        )
        binding.textFormError.text = state.formError?.resolve(this)
        binding.textFormError.isVisible = state.formError != null
        binding.buttonLogin.isEnabled = !state.isSubmitting
    }

    companion object {
        /** Opens Login as the only screen in the back stack (used after splash and logout). */
        fun newIntent(context: Context) = Intent(context, LoginActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
    }
}
