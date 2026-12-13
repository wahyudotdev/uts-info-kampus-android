package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.data.repository.InMemoryAnnouncementRepository
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.model.User
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

class PublishAnnouncementUseCaseTest {

    private val clock = Clock.fixed(Instant.parse("2026-12-12T03:00:00Z"), ZoneOffset.UTC)
    private val repository = InMemoryAnnouncementRepository(clock)
    private val publish = PublishAnnouncementUseCase(repository)
    private val user = User("andi", "Andi Pratama")

    @Test
    fun `admin publishes a new announcement on top`() = runTest {
        val published = publish(Session(user, Role.ADMIN), " Libur ", " Kampus libur. ", AnnouncementCategory.EVENT)

        assertTrue(published)
        val newest = repository.observeAnnouncements().first().first()
        assertEquals("Libur", newest.title)
        assertEquals("Kampus libur.", newest.content)
        assertEquals(LocalDate.of(2026, 12, 12), newest.publishedOn)
    }

    @Test
    fun `user cannot publish`() = runTest {
        val before = repository.observeAnnouncements().first().size

        assertFalse(publish(Session(user, Role.USER), "Judul", "Isi", AnnouncementCategory.ACADEMIC))
        assertEquals(before, repository.observeAnnouncements().first().size)
    }

    @Test
    fun `blank title is rejected`() = runTest {
        assertFalse(publish(Session(user, Role.ADMIN), " ", "Isi", AnnouncementCategory.ACADEMIC))
    }
}
