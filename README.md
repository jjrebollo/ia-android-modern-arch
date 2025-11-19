ModernArchApp
=============

**Project**
- **Description:** Kotlin + Jetpack Compose Android sample demonstrating a modern mobile architecture combining Clean Architecture, MVVM (ViewModel), and a simple Coordinator-style navigation using Navigation Compose.
- **Purpose:** A compact, opinionated scaffold you can open in Android Studio to explore Compose, ViewModels, Hilt-based DI (already integrated), Room persistence, and WorkManager background tasks.

**Architecture**
- **Presentation:** Jetpack Compose UI + `ViewModel`s. Screens live under the `presentation` package and are composed into a basic navigation graph (`MainActivity` hosts the nav graph).
- **Domain:** Small, focused use-cases (e.g. `LoginUseCase`, `SyncUseCase`) encapsulate business logic and are easy to unit-test.
- **Data:** A Room-based local data layer (DAOs / `AppDatabase`) with a simple `UserRepository` implementation. Hilt provides the DB and DAOs via `AppModule`.
- **DI & Workers:** Hilt is used for dependency injection. WorkManager workers (e.g. `SyncWorker`) are injected using Hilt's `@HiltWorker` + `@AssistedInject` and the app registers `HiltWorkerFactory` via `ModernArchApplication`.

**Architecture Diagram**
- The diagram below shows the high-level data and dependency flow (Mermaid for rendered preview; an ASCII fallback is provided for environments without Mermaid support).

```mermaid
flowchart LR
		UI[Presentation\nCompose + ViewModels]
		Domain[Domain\nUseCases]
		Data[Data Layer\nRoom + Repos]
		Hilt[DI \nHilt]
		Work[WorkManager\nHiltWorkerFactory]

		UI -->|calls| Domain
		Domain -->|reads/writes| Data
		Hilt -->|provides| Data
		Hilt -->|injects| UI
		Hilt -->|injects| Domain
		Hilt -->|provides| Work
		Work -->|invokes| Domain
		UI -->|enqueues| Work

	classDef layer fill:#f3f4f6,stroke:#111827,stroke-width:1px;
	class UI,Domain,Data,Hilt,Work layer;
```

If your Markdown renderer doesn't support Mermaid, here's a plain-text fallback:

```
+----------------+        +----------------+        +----------------+
| Presentation   |  --->  |    Domain      |  --->  |     Data       |
| (Compose + VM) |        | (UseCases)     |        | (Room + Repos) |
+----------------+        +----------------+        +----------------+
			 |  \                      ^  ^                       ^
			 |   \                     |  |                       |
			 |    \                    |  |                       |
			 v     \                   |  |                       |
	+----------------+                 |  |              +----------------+
	|   WorkManager  |-----------------+  +--------------|      Hilt      |
	| (HiltWorker)   | enqueues/invokes                  | (DI provider)  |
	+----------------+                                   +----------------+

```

**Features**
- **Login screen:** Mock login flow — any non-empty username/password signs in and navigates to the home screen.
- **Home screen:** Displays the persisted username (saved via repository/Room in the mock flow).
- **Background sync:** `SyncWorker` demonstrates Hilt + WorkManager integration; the worker delegates to `SyncUseCase` for business logic.
- **Tests:** Includes JVM unit tests for domain logic and an example Compose instrumentation test for the login UI. WorkManager test scaffolding was added for worker integration.

**Getting Started**
- **Prerequisites:** Android Studio (or command line SDK), JDK 17, Android SDK with an emulator image matching `minSdk`/`targetSdk`.
- **Open project:** Open the project directory in Android Studio and let the IDE sync Gradle.
- **Build from command line:**
	- To assemble a debug build:
		```bash
		./gradlew assembleDebug
		```
	- To run unit tests:
		```bash
		./gradlew testDebugUnitTest
		```
	- To run instrumentation tests (requires a connected emulator/device):
		```bash
		./gradlew connectedAndroidTest
		```

**WorkManager & Hilt notes**
- `ModernArchApplication` implements `Configuration.Provider` and installs the injected `HiltWorkerFactory` so `@HiltWorker` workers receive constructor-injected dependencies.
- `SyncWorker` does not access the database singleton directly — it receives a `SyncUseCase` (which itself uses `UserDao`) via Hilt. This pattern keeps worker logic testable and DI-friendly.

**Project structure (high level)**
- `app/src/main/java/com/example/modernarch/presentation` — Compose screens and ViewModels (UI layer).
- `app/src/main/java/com/example/modernarch/domain` — Use-cases (business logic): `LoginUseCase`, `SyncUseCase`.
- `app/src/main/java/com/example/modernarch/data` — Room entities, DAOs, repository implementations, and `AppDatabase`.
- `app/src/main/java/com/example/modernarch/worker` — WorkManager workers (e.g. `SyncWorker`).
- `app/src/androidTest` / `app/src/test` — Instrumentation and JVM tests added for the project.

**Testing guidance**
- **Unit tests:** Domain logic is covered with JVM tests (fast and deterministic). Run with `./gradlew testDebugUnitTest`.
- **Compose UI tests:** There is a Compose instrumentation test that exercises the `LoginScreen` using `createAndroidComposeRule<MainActivity>()`. Run on an emulator with `./gradlew connectedAndroidTest`.
- **Worker tests:** A WorkManager + Hilt test scaffold exists (androidTest). Note: Hilt instrumentation tests require the Hilt test runner or a `HiltTestApplication` (see `app/src/androidTest/AndroidManifest.xml`). If you prefer faster CI-friendly checks, consider using `TestListenableWorkerBuilder` with a test factory to validate worker wiring without full Hilt instrumentation.

**Notes & Next Steps**
- `SyncUseCase.execute()` currently simulates network latency with a `delay(500)` and always returns success — consider adding real network logic, error handling, and a dispatcher injection for testability.
- Lint and resource cleanup remain on the TODO list — run Android Lint and address high-priority warnings before production use.
- If you want CI for instrumentation tests, I can add a `GitHub Actions` workflow that boots an emulator and runs `connectedAndroidTest`.

**Contact / Contributing**
- This scaffold is intended as a developer learning / experimentation project. If you want features, tests, or architecture changes (KSP migration, Kotlin 2.x exploration, CI setup), open an issue or request a change.

---

File references
- `AppModule.kt` — Hilt providers for `AppDatabase`, DAOs, and `SyncUseCase`.
- `SyncWorker.kt` — Example `@HiltWorker` showing Worker injection and `doWork()` wiring.
- `SyncUseCase.kt` — Domain-level sync logic (unit-tested).
- `LoginScreen.kt` — Demonstrates enqueueing a `OneTimeWorkRequest` for `SyncWorker` after login.

Enjoy exploring the project — tell me if you want the README adjusted (shorter/longer), or to add a small getting-started demo script.
