# Info Kampus

Aplikasi Android informasi kampus untuk UTS mata kuliah Pemrograman Bergerak (IF702),
Universitas Siber Asia, semester ganjil 2026/2027.

- Bahasa: Kotlin, layout XML (View system, View Binding)
- Arsitektur: Clean Architecture (domain / data / presentation) + MVVM
- minSdk 26, targetSdk 36, AndroidX, Material Components

## Akun demo

Username `andi`, password `kampus123` (Andi Pratama). Pilih status di Spinner:

- **Admin**: semua fitur terbuka (9 fitur).
- **User**: hanya Beranda, Pengumuman, dan Profil; fitur lain terkunci.

## Pemenuhan soal

| No | Soal | Implementasi |
|---|---|---|
| 1 | SplashScreen 3 detik | `SplashActivity` + `SplashViewModel` (`delay(3_000)`), logo, teks, animasi titik "Memuat…" |
| 2 | Login dan Register saling berpindah, tombol Register tanpa aksi | `LoginActivity` ("Buat disini") dan `RegisterActivity` ("Masuk disini"). Tombol Register sengaja tidak diberi listener |
| 3 | Login: username, password, status (Spinner Admin/User) | `layout_credential_form.xml`, `StatusSpinnerAdapter`, validasi di `LoginUseCase` |
| 4 | Dashboard: nama dan status, 3 menu bottom navigation berbasis Fragment | `DashboardActivity` + `BottomNavigationView` dengan `HomeFragment`, `AnnouncementsFragment`, `ProfileFragment` |
| 5 | Tombol Logout ke halaman login | Tombol "Logout" di top bar, konfirmasi dialog, `LogoutUseCase` menghapus sesi |

Perbedaan akses Admin dan User:

- Beranda: Admin melihat 9 fitur dan badge "Akses Penuh"; User melihat 3 fitur dan badge "Akses Terbatas".
- Pengumuman: Admin dapat membuat pengumuman baru; User hanya membaca.
- Profil: daftar hak akses dengan ikon centang (bisa) atau gembok (terkunci).

## Struktur kode

```
app/src/main/java/id/ac/unsia/infokampus/
├── InfoKampusApp.kt              Application, membuat AppContainer
├── di/AppContainer.kt            Dependency injection manual
├── domain/                       Kotlin murni, tanpa Android
│   ├── model/                    Role, User, Session, Feature, Announcement, LoginResult
│   ├── repository/               Interface AuthRepository, AnnouncementRepository
│   └── usecase/                  Login, Logout, GetCurrentSession, GetAccessibleFeatures,
│                                 ObserveAnnouncements, PublishAnnouncement
├── data/
│   ├── local/                    AccountDataSource (akun demo), SessionStorage (SharedPreferences)
│   └── repository/               AuthRepositoryImpl, InMemoryAnnouncementRepository
└── presentation/
    ├── common/                   Ekstensi Flow, insets, UiText, mapping Role/Feature ke resource
    ├── splash/                   SplashActivity, SplashViewModel
    ├── auth/                     CredentialForm, StatusSpinnerAdapter
    │   ├── login/                LoginActivity, LoginViewModel, LoginUiState
    │   └── register/             RegisterActivity
    └── dashboard/                DashboardActivity, DashboardViewModel, DashboardTab
        ├── home/                 HomeFragment, FeatureAdapter
        ├── announcements/        AnnouncementsFragment, AnnouncementsViewModel, AnnouncementAdapter
        └── profile/              ProfileFragment
```

Alur data: View (Activity/Fragment) memanggil ViewModel, ViewModel memanggil use case,
use case memakai interface repository, implementasinya ada di layer data. ViewModel
mengirim `StateFlow` (state layar) dan `Channel` (event sekali jalan seperti navigasi),
dan View mengamatinya dengan `repeatOnLifecycle`.

Sesi login disimpan di SharedPreferences, jadi setelah login aplikasi langsung membuka
Dashboard saat dibuka lagi sampai pengguna menekan Logout.

## Menjalankan

```
./gradlew assembleDebug        # build APK debug
./gradlew testDebugUnitTest    # unit test untuk use case
```

Atau buka folder ini di Android Studio lalu Run.

## Screenshot

| Splash | Login | Pilih Status | Register |
|---|---|---|---|
| ![](docs/screenshots/01-splash.png) | ![](docs/screenshots/02-login.png) | ![](docs/screenshots/04-login-status-spinner.png) | ![](docs/screenshots/05-register.png) |

| Dashboard Admin | Pengumuman Admin | Buat Pengumuman | Profil Admin |
|---|---|---|---|
| ![](docs/screenshots/06-dashboard-admin.png) | ![](docs/screenshots/07-announcements-admin.png) | ![](docs/screenshots/08-new-announcement.png) | ![](docs/screenshots/09-profile-admin.png) |

| Dashboard User | Pengumuman User | Profil User | Logout |
|---|---|---|---|
| ![](docs/screenshots/10-dashboard-user.png) | ![](docs/screenshots/11-announcements-user.png) | ![](docs/screenshots/12-profile-user.png) | ![](docs/screenshots/13-logout.png) |
