package id.ac.unsia.infokampus.data.repository

import id.ac.unsia.infokampus.domain.model.Announcement
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import id.ac.unsia.infokampus.domain.repository.AnnouncementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.Clock
import java.time.LocalDate

/** Announcements kept in memory for the lifetime of the app process. */
class InMemoryAnnouncementRepository(
    private val clock: Clock = Clock.systemDefaultZone(),
) : AnnouncementRepository {

    private val announcements = MutableStateFlow(seed())

    override fun observeAnnouncements(): Flow<List<Announcement>> = announcements.asStateFlow()

    override suspend fun addAnnouncement(
        title: String,
        content: String,
        category: AnnouncementCategory,
    ) {
        announcements.update { current ->
            val nextId = (current.maxOfOrNull { it.id } ?: 0L) + 1
            listOf(Announcement(nextId, title, content, category, LocalDate.now(clock))) + current
        }
    }

    private fun seed() = listOf(
        Announcement(
            id = 4,
            title = "Jadwal UTS Semester Ganjil",
            content = "UTS berlangsung 7 sampai 20 Desember 2026. Periksa jadwal tiap mata kuliah di LMS.",
            category = AnnouncementCategory.ACADEMIC,
            publishedOn = LocalDate.of(2026, 12, 5),
        ),
        Announcement(
            id = 3,
            title = "Batas Pembayaran UKT",
            content = "Pembayaran UKT semester genap dibuka sampai 15 Januari 2027 melalui virtual account.",
            category = AnnouncementCategory.FINANCE,
            publishedOn = LocalDate.of(2026, 12, 2),
        ),
        Announcement(
            id = 2,
            title = "Webinar Karier Teknologi",
            content = "Sesi berbagi bersama alumni tentang karier di bidang mobile development, Sabtu pukul 09.00 WIB.",
            category = AnnouncementCategory.EVENT,
            publishedOn = LocalDate.of(2026, 11, 28),
        ),
        Announcement(
            id = 1,
            title = "Pengisian KRS Dibuka",
            content = "Mahasiswa dapat mengisi KRS semester genap mulai 4 Januari 2027. Konsultasikan dengan dosen wali.",
            category = AnnouncementCategory.ACADEMIC,
            publishedOn = LocalDate.of(2026, 11, 20),
        ),
    )
}
