package id.ac.unsia.infokampus.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.usecase.GetAccessibleFeaturesUseCase
import id.ac.unsia.infokampus.domain.usecase.GetCurrentSessionUseCase
import id.ac.unsia.infokampus.domain.usecase.LogoutUseCase
import id.ac.unsia.infokampus.presentation.common.appContainer
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardUiState(
    val session: Session? = null,
    val features: List<Feature> = emptyList(),
    val selectedTab: DashboardTab = DashboardTab.HOME,
)

sealed interface DashboardEvent {
    /** Logged out, or no saved session: go back to Login. */
    data object NavigateToLogin : DashboardEvent
}

/** Shared by DashboardActivity and its three fragments (via activityViewModels). */
class DashboardViewModel(
    private val getCurrentSession: GetCurrentSessionUseCase,
    private val getAccessibleFeatures: GetAccessibleFeaturesUseCase,
    private val logout: LogoutUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    private val _events = Channel<DashboardEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        viewModelScope.launch {
            val session = getCurrentSession()
            if (session == null) {
                _events.send(DashboardEvent.NavigateToLogin)
            } else {
                _uiState.update { it.copy(session = session, features = getAccessibleFeatures(session)) }
            }
        }
    }

    fun selectTab(tab: DashboardTab) = _uiState.update { it.copy(selectedTab = tab) }

    fun onLogoutConfirmed() {
        viewModelScope.launch {
            logout()
            _events.send(DashboardEvent.NavigateToLogin)
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                DashboardViewModel(
                    appContainer.getCurrentSessionUseCase,
                    appContainer.getAccessibleFeaturesUseCase,
                    appContainer.logoutUseCase,
                )
            }
        }
    }
}
