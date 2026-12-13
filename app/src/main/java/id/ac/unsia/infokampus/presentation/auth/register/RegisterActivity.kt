package id.ac.unsia.infokampus.presentation.auth.register

import android.content.Context
import android.content.Intent
import android.os.Bundle
import id.ac.unsia.infokampus.presentation.common.enableLightEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import id.ac.unsia.infokampus.databinding.ActivityRegisterBinding
import id.ac.unsia.infokampus.presentation.auth.CredentialForm
import id.ac.unsia.infokampus.presentation.common.applySystemBarsPadding

/**
 * Register screen. As the exam asks, the Register button has no action, so this screen holds
 * no state and needs no ViewModel. Reset clears the fields; "Masuk disini" goes back to Login.
 */
class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        val form = CredentialForm(binding.form)
        binding.buttonReset.setOnClickListener { form.clear() }
        binding.textGoLogin.setOnClickListener { finish() }
    }

    companion object {
        fun newIntent(context: Context) = Intent(context, RegisterActivity::class.java)
    }
}
