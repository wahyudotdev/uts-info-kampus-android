package id.ac.unsia.infokampus.domain.repository

import id.ac.unsia.infokampus.domain.model.Announcement
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import kotlinx.coroutines.flow.Flow

interface AnnouncementRepository {

    /** Newest first. */
    fun observeAnnouncements(): Flow<List<Announcement>>

    suspend fun addAnnouncement(title: String, content: String, category: AnnouncementCategory)
}
