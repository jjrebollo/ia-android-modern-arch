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

<!-- SVG diagram: use this when Mermaid preview isn't available in the editor -->
<div align="center">
	<svg width="760" height="220" viewBox="0 0 760 220" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Architecture diagram">
		<title>ModernArchApp high-level architecture</title>
		<defs>
			<marker id="arrow" markerWidth="10" markerHeight="10" refX="10" refY="5" orient="auto">
				<path d="M0,0 L10,5 L0,10 z" fill="#111827" />
			</marker>
		</defs>

		<!-- Nodes -->
		<rect x="28" y="20" rx="8" ry="8" width="180" height="56" fill="#f3f4f6" stroke="#111827" />
		<text x="118" y="40" font-family="sans-serif" font-size="12" fill="#111827" text-anchor="middle">Presentation</text>
		<text x="118" y="56" font-family="sans-serif" font-size="11" fill="#111827" text-anchor="middle">Compose + ViewModels</text>

		<rect x="260" y="20" rx="8" ry="8" width="180" height="56" fill="#f3f4f6" stroke="#111827" />
		<text x="350" y="40" font-family="sans-serif" font-size="12" fill="#111827" text-anchor="middle">Domain</text>
		<text x="350" y="56" font-family="sans-serif" font-size="11" fill="#111827" text-anchor="middle">UseCases</text>

		<rect x="492" y="20" rx="8" ry="8" width="180" height="56" fill="#f3f4f6" stroke="#111827" />
		<text x="582" y="40" font-family="sans-serif" font-size="12" fill="#111827" text-anchor="middle">Data Layer</text>
		<text x="582" y="56" font-family="sans-serif" font-size="11" fill="#111827" text-anchor="middle">Room + Repos</text>

		<!-- Hilt and WorkManager boxes -->
		<rect x="150" y="120" rx="8" ry="8" width="180" height="56" fill="#e6eef8" stroke="#1f6feb" />
		<text x="240" y="142" font-family="sans-serif" font-size="12" fill="#0b3d91" text-anchor="middle">WorkManager</text>
		<text x="240" y="158" font-family="sans-serif" font-size="11" fill="#0b3d91" text-anchor="middle">HiltWorkerFactory</text>

		<rect x="430" y="120" rx="8" ry="8" width="180" height="56" fill="#fff4e6" stroke="#b85c00" />
		<text x="520" y="142" font-family="sans-serif" font-size="12" fill="#6b3c00" text-anchor="middle">Hilt</text>
		<text x="520" y="158" font-family="sans-serif" font-size="11" fill="#6b3c00" text-anchor="middle">DI provider</text>

		<!-- Arrows -->
		<line x1="208" y1="48" x2="260" y2="48" stroke="#111827" stroke-width="1.5" marker-end="url(#arrow)" />
		<line x1="440" y1="48" x2="492" y2="48" stroke="#111827" stroke-width="1.5" marker-end="url(#arrow)" />
		<line x1="320" y1="76" x2="320" y2="120" stroke="#111827" stroke-width="1.2" marker-end="url(#arrow)" />
		<line x1="240" y1="76" x2="240" y2="120" stroke="#111827" stroke-width="1.2" marker-end="url(#arrow)" />
		<line x1="350" y1="142" x2="430" y2="142" stroke="#111827" stroke-width="1.2" marker-end="url(#arrow)" />
		<line x1="350" y1="142" x2="240" y2="120" stroke="#111827" stroke-width="1.2" marker-end="url(#arrow)" />

		<!-- UI enqueues Work -->
		<line x1="118" y1="76" x2="240" y2="120" stroke="#111827" stroke-width="1.2" marker-end="url(#arrow)" />

	</svg>
</div>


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
	+----------------+             |  |                  +----------------+
	|   WorkManager  |-------------+  +------------------|      Hilt      |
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
