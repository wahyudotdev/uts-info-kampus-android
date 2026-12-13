package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.repository.AnnouncementRepository

/** Only an Admin session may publish; returns false when the input or the role is not valid. */
class PublishAnnouncementUseCase(private val repository: AnnouncementRepository) {

    suspend operator fun invoke(
        session: Session,
        title: String,
        content: String,
        category: AnnouncementCategory,
    ): Boolean {
        if (!session.hasFullAccess) return false
        if (title.isBlank() || content.isBlank()) return false
        repository.addAnnouncement(title.trim(), content.trim(), category)
        return true
    }
}
