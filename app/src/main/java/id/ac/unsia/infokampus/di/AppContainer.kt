package id.ac.unsia.infokampus.di

import android.content.Context
import id.ac.unsia.infokampus.data.local.AccountDataSource
import id.ac.unsia.infokampus.data.local.SessionStorage
import id.ac.unsia.infokampus.data.repository.AuthRepositoryImpl
import id.ac.unsia.infokampus.data.repository.InMemoryAnnouncementRepository
import id.ac.unsia.infokampus.domain.repository.AnnouncementRepository
import id.ac.unsia.infokampus.domain.repository.AuthRepository
import id.ac.unsia.infokampus.domain.usecase.GetAccessibleFeaturesUseCase
import id.ac.unsia.infokampus.domain.usecase.GetCurrentSessionUseCase
import id.ac.unsia.infokampus.domain.usecase.LoginUseCase
import id.ac.unsia.infokampus.domain.usecase.LogoutUseCase
import id.ac.unsia.infokampus.domain.usecase.ObserveAnnouncementsUseCase
import id.ac.unsia.infokampus.domain.usecase.PublishAnnouncementUseCase
import kotlinx.coroutines.Dispatchers

/** Manual dependency injection: builds every dependency once for the whole app. */
class AppContainer(context: Context) {

    private val authRepository: AuthRepository = AuthRepositoryImpl(
        accountDataSource = AccountDataSource(),
        sessionStorage = SessionStorage(context),
        ioDispatcher = Dispatchers.IO,
    )

    private val announcementRepository: AnnouncementRepository = InMemoryAnnouncementRepository()

    val loginUseCase = LoginUseCase(authRepository)
    val getCurrentSessionUseCase = GetCurrentSessionUseCase(authRepository)
    val logoutUseCase = LogoutUseCase(authRepository)
    val getAccessibleFeaturesUseCase = GetAccessibleFeaturesUseCase()
    val observeAnnouncementsUseCase = ObserveAnnouncementsUseCase(announcementRepository)
    val publishAnnouncementUseCase = PublishAnnouncementUseCase(announcementRepository)
}
