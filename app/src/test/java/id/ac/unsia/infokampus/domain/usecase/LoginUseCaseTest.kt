package id.ac.unsia.infokampus.domain.usecase

import id.ac.unsia.infokampus.domain.model.LoginError
import id.ac.unsia.infokampus.domain.model.LoginResult
import id.ac.unsia.infokampus.domain.model.Role
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var repository: FakeAuthRepository
    private lateinit var login: LoginUseCase

    @Before
    fun setUp() {
        repository = FakeAuthRepository()
        login = LoginUseCase(repository)
    }

    @Test
    fun `empty username is rejected first`() = runTest {
        assertFailure(LoginError.EMPTY_USERNAME, login("  ", "", null))
    }

    @Test
    fun `empty password is rejected`() = runTest {
        assertFailure(LoginError.EMPTY_PASSWORD, login("andi", "", Role.ADMIN))
    }

    @Test
    fun `status must be selected`() = runTest {
        assertFailure(LoginError.ROLE_NOT_SELECTED, login("andi", "kampus123", null))
    }

    @Test
    fun `wrong password is rejected and no session is saved`() = runTest {
        assertFailure(LoginError.INVALID_CREDENTIALS, login("andi", "salah", Role.ADMIN))
        assertNull(repository.savedSession)
    }

    @Test
    fun `valid login as admin saves an admin session`() = runTest {
        val result = login(" andi ", "kampus123", Role.ADMIN)

        assertTrue(result is LoginResult.Success)
        val session = (result as LoginResult.Success).session
        assertEquals("Andi Pratama", session.user.fullName)
        assertEquals(Role.ADMIN, session.role)
        assertEquals(session, repository.savedSession)
    }

    @Test
    fun `same account can sign in as user`() = runTest {
        val result = login("andi", "kampus123", Role.USER)

        assertEquals(Role.USER, (result as LoginResult.Success).session.role)
    }

    private fun assertFailure(expected: LoginError, result: LoginResult) {
        assertEquals(LoginResult.Failure(expected), result)
    }
}
