package id.ac.unsia.infokampus.presentation.splash

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import id.ac.unsia.infokampus.presentation.common.enableLightEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import id.ac.unsia.infokampus.databinding.ActivitySplashBinding
import id.ac.unsia.infokampus.presentation.auth.login.LoginActivity
import id.ac.unsia.infokampus.presentation.common.applySystemBarsPadding
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted
import id.ac.unsia.infokampus.presentation.dashboard.DashboardActivity

@SuppressLint("CustomSplashScreen") // The exam asks for a dedicated SplashScreen activity.
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: SplashViewModel by viewModels { SplashViewModel.Factory }
    private val dotAnimators = mutableListOf<ValueAnimator>()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        animateLoadingDots(binding.dotFirst, binding.dotSecond, binding.dotThird)

        collectWhenStarted(viewModel.destination) { destination ->
            when (destination) {
                SplashDestination.LOGIN -> startActivity(LoginActivity.newIntent(this))
                SplashDestination.DASHBOARD -> startActivity(DashboardActivity.newIntent(this))
                null -> return@collectWhenStarted
            }
            finish()
        }
    }

    private fun animateLoadingDots(vararg dots: View) {
        dots.forEachIndexed { index, dot ->
            dotAnimators += ObjectAnimator.ofFloat(dot, View.ALPHA, 0.25f, 1f).apply {
                duration = 450
                startDelay = index * 150L
                repeatMode = ValueAnimator.REVERSE
                repeatCount = ValueAnimator.INFINITE
                start()
            }
        }
    }

    override fun onDestroy() {
        dotAnimators.forEach(ValueAnimator::cancel)
        super.onDestroy()
    }
}
