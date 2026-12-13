package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Test

class GetAccessibleFeaturesUseCaseTest {

    private val getFeatures = GetAccessibleFeaturesUseCase()
    private val user = User("andi", "Andi Pratama")

    @Test
    fun `admin can access every feature`() {
        assertEquals(Feature.entries, getFeatures(Session(user, Role.ADMIN)))
    }

    @Test
    fun `user only gets home, announcements and profile`() {
        assertEquals(
            listOf(Feature.HOME, Feature.ANNOUNCEMENTS, Feature.PROFILE),
            getFeatures(Session(user, Role.USER)),
        )
    }
}
