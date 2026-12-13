package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.Announcement
import id.ac.unsia.infokampus.domain.repository.AnnouncementRepository
import kotlinx.coroutines.flow.Flow

class ObserveAnnouncementsUseCase(private val repository: AnnouncementRepository) {
    operator fun invoke(): Flow<List<Announcement>> = repository.observeAnnouncements()
}
