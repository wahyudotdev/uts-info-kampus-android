package id.ac.unsia.infokampus.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import id.ac.unsia.infokampus.domain.usecase.GetCurrentSessionUseCase
import id.ac.unsia.infokampus.presentation.common.appContainer
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

enum class SplashDestination { LOGIN, DASHBOARD }

class SplashViewModel(
    private val getCurrentSession: GetCurrentSessionUseCase,
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination?>(null)

    /** Null while the splash is showing, then where to go next. */
    val destination: StateFlow<SplashDestination?> = _destination.asStateFlow()

    init {
        // Runs in the ViewModel, so rotating the screen does not restart the 3 seconds.
        viewModelScope.launch {
            delay(SPLASH_DURATION_MS.milliseconds)
            _destination.value =
                if (getCurrentSession() != null) SplashDestination.DASHBOARD else SplashDestination.LOGIN
        }
    }

    companion object {
        const val SPLASH_DURATION_MS = 3_000L

        val Factory = viewModelFactory {
            initializer { SplashViewModel(appContainer.getCurrentSessionUseCase) }
        }
    }
}
