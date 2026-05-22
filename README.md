# AppTest — GitHub Users Browser

Android application that displays a list of GitHub users and their profile details, built with modular Clean Architecture + MVI.

---

## Tech Stack

| Layer | Library |
|---|---|
| Language | Kotlin 2.3 |
| UI | Jetpack Compose + Material3 |
| Navigation | Navigation3 (`androidx.navigation3`) |
| DI | Hilt 2.57 |
| Networking | Retrofit + OkHttp + Kotlinx Serialization |
| Local cache | Room |
| Image loading | Coil3 |
| Async | Kotlin Coroutines + Flow |
| Testing | JUnit4, MockK, Turbine, Compose UI Test |

---

## Architecture

The project follows **Clean Architecture** layered into three tiers, combined with **MVI (Model–View–Intent)** in the presentation layer.

```
┌────────────────────────────────────────────┐
│           Presentation  (MVI)              │
│   Screen  ←  ViewModel  ←  UseCase        │
│   State / Intent / Effect                  │
├────────────────────────────────────────────┤
│                 Domain                     │
│   Model  │  Repository (interface)         │
│   UseCase                                  │
├────────────────────────────────────────────┤
│                  Data                      │
│   RepositoryImpl  │  Remote (Retrofit DTO) │
│   Local (Room Entity + DAO)  │  Mapper     │
└────────────────────────────────────────────┘
```

### MVI Contract pattern

Each screen defines a `Contract` object with three nested types:

```kotlin
object UserListContract {
    data class State(...)        // immutable UI state snapshot
    sealed class Intent(...)     // actions dispatched to ViewModel
    sealed class Effect(...)     // one-shot side effects (navigation, toast)
}
```


---

## Module Dependency Graph

```
:app
 ├── :modules:feed:api
 └── :modules:network          (transitive via :feed:impl)

:modules:feed:impl
 ├── :modules:feed:api
 └── :modules:network

:modules:network               (no local deps)
```

> `:app` depends only on `:feed:api` and never imports `:feed:impl` directly, preserving encapsulation.

---

## Project Structure

```
AppTest/
├── app/
│   └── src/main/java/com/vn/test/
│       ├── MainApplication.kt          @HiltAndroidApp
│       ├── SplashActivity.kt           Launches Feed via deep link URI
│       └── di/
│           └── AppModule.kt            Provides NetworkConfig, TokenProvider
│
└── modules/
    │
    ├── network/                        Shared networking SDK
    │   └── src/main/java/com/vn/network/
    │       ├── config/
    │       │   └── NetworkConfig.kt    interface — baseUrl, timeouts
    │       ├── interceptor/
    │       │   ├── TokenProvider.kt    interface — supplies auth token
    │       │   ├── HeaderInterceptor.kt  injects common headers
    │       │   └── AuthInterceptor.kt    injects Bearer token
    │       ├── di/
    │       │   └── NetworkModule.kt    Hilt: OkHttpClient + Retrofit
    │       ├── repository/
    │       │   └── BaseNetworkRepository.kt  safeApiCall() wrapper
    │       └── result/
    │           └── ApiResult.kt        sealed: Success / Error subtypes
    │
    └── feed/
        │
        ├── api/                        Public contract (no impl details)
        │   └── src/main/java/com/vn/text/feed/api/
        │       ├── FeedProvider.kt     service-locator interface
        │       └── router/
        │           └── FeedDeepLink.kt deep link URI constant
        │
        └── impl/                       Feature implementation
            └── src/
                ├── main/java/com/vn/text/feed/impl/
                │   │
                │   ├── data/
                │   │   ├── local/
                │   │   │   ├── dao/
                │   │   │   │   └── UserDao.kt           Room queries
                │   │   │   ├── db/
                │   │   │   │   └── UserDatabase.kt      @Database
                │   │   │   └── entity/
                │   │   │       └── UserEntity.kt        @Entity
                │   │   ├── mapper/
                │   │   │   └── UserMapper.kt            DTO/Entity ↔ Domain
                │   │   ├── remote/
                │   │   │   ├── dto/
                │   │   │   │   ├── UserDto.kt
                │   │   │   │   └── UserDetailDto.kt
                │   │   │   └── service/
                │   │   │       └── GitHubApiService.kt  Retrofit interface
                │   │   └── repository/
                │   │       └── UserRepositoryImpl.kt    Offline-first impl
                │   │
                │   ├── domain/
                │   │   ├── model/
                │   │   │   ├── User.kt
                │   │   │   └── UserDetail.kt
                │   │   ├── repository/
                │   │   │   └── UserRepository.kt        interface
                │   │   └── usecase/
                │   │       ├── GetUsersUseCase.kt        observe local DB Flow
                │   │       ├── FetchMoreUsersUseCase.kt  fetch page from API
                │   │       └── GetUserDetailUseCase.kt   fetch user detail
                │   │
                │   └── presentation/
                │       ├── FeedActivity.kt              @AndroidEntryPoint
                │       ├── FeedProviderImpl.kt
                │       ├── common/
                │       │   └── ErrorView.kt             shared error composable
                │       ├── di/
                │       │   ├── AppModule.kt
                │       │   ├── DataModule.kt            Room, Retrofit, Repo
                │       │   └── DomainModule.kt          UseCases
                │       ├── list/
                │       │   ├── UserListContract.kt      State / Intent / Effect
                │       │   ├── UserListViewModel.kt
                │       │   └── UserListScreen.kt
                │       ├── detail/
                │       │   ├── UserDetailContract.kt    State / Intent / Effect
                │       │   ├── UserDetailViewModel.kt
                │       │   └── UserDetailScreen.kt
                │       └── navigation/
                │           ├── FeedRoute.kt             @Serializable NavKey
                │           └── FeedNavGraph.kt          Nav3 entryProvider DSL
                │
                ├── test/                                Unit tests (JVM)
                │   └── .../feed/impl/
                │       ├── util/MainDispatcherRule.kt
                │       ├── data/mapper/UserMapperTest.kt
                │       └── presentation/
                │           ├── list/UserListViewModelTest.kt
                │           └── detail/UserDetailViewModelTest.kt
                │
                └── androidTest/                         Instrumented / UI tests
                    └── .../feed/impl/presentation/
                        ├── common/ErrorViewTest.kt
                        ├── list/UserListScreenTest.kt
                        └── detail/UserDetailScreenTest.kt
```

---

## Build & Run

```bash
# Debug build
./gradlew assembleDebug

# Unit tests
./gradlew :modules:feed:impl:testDebugUnitTest

# UI / Instrumented tests (requires connected device or emulator)
./gradlew :modules:feed:impl:connectedDebugAndroidTest
```
