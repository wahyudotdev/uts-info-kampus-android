package id.ac.unsia.infokampus.domain.model

import java.time.LocalDate

data class Announcement(
    val id: Long,
    val title: String,
    val content: String,
    val category: AnnouncementCategory,
    val publishedOn: LocalDate,
)

enum class AnnouncementCategory {
    ACADEMIC,
    EVENT,
    FINANCE,
}
