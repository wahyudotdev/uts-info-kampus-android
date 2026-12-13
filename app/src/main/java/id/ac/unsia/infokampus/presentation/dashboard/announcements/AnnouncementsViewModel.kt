package id.ac.unsia.infokampus.presentation.dashboard.announcements

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import id.ac.unsia.infokampus.domain.model.Announcement
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.usecase.GetCurrentSessionUseCase
import id.ac.unsia.infokampus.domain.usecase.ObserveAnnouncementsUseCase
import id.ac.unsia.infokampus.domain.usecase.PublishAnnouncementUseCase
import id.ac.unsia.infokampus.presentation.common.appContainer
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AnnouncementsUiState(
    val announcements: List<Announcement> = emptyList(),
    /** Only Admin may publish; User gets a read-only list. */
    val canPublish: Boolean = false,
)

sealed interface AnnouncementsEvent {
    data object Published : AnnouncementsEvent
    data object InvalidInput : AnnouncementsEvent
}

class AnnouncementsViewModel(
    observeAnnouncements: ObserveAnnouncementsUseCase,
    private val getCurrentSession: GetCurrentSessionUseCase,
    private val publishAnnouncement: PublishAnnouncementUseCase,
) : ViewModel() {

    private val session = MutableStateFlow<Session?>(null)

    val uiState: StateFlow<AnnouncementsUiState> =
        combine(observeAnnouncements(), session) { announcements, session ->
            AnnouncementsUiState(announcements, canPublish = session?.hasFullAccess == true)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AnnouncementsUiState())

    private val _events = Channel<AnnouncementsEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        viewModelScope.launch { session.value = getCurrentSession() }
    }

    fun publish(title: String, content: String, category: AnnouncementCategory) {
        val current = session.value ?: return
        viewModelScope.launch {
            val published = publishAnnouncement(current, title, content, category)
            _events.send(if (published) AnnouncementsEvent.Published else AnnouncementsEvent.InvalidInput)
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                AnnouncementsViewModel(
                    appContainer.observeAnnouncementsUseCase,
                    appContainer.getCurrentSessionUseCase,
                    appContainer.publishAnnouncementUseCase,
                )
            }
        }
    }
}
