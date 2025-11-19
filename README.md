ModernArchApp
===============

Kotlin + Jetpack Compose Android sample app demonstrating a modern MVVM-C architecture with Clean Architecture principles.

What you get
- A simple login screen (mock success when username and password are non-empty)
- A home/landing screen showing the username
- Jetpack Compose UI, Material3 theme
- Simple navigation using Navigation Compose (serves as the Coordinator)
- Clear separation: presentation (Compose + ViewModels), domain (use-cases), data (mock repository placeholder)

Open and run
1. Open the project folder in Android Studio.
2. Let Android Studio sync Gradle and install any missing SDK components.
3. Run the app on an emulator or device.

Notes and next steps
- This is a minimal scaffold intended to be opened in Android Studio. Versions are pinned conservatively but may be updated by Android Studio.
- To add Dependency Injection (Hilt), tests, and a real data layer, follow-up tasks are suggested in the todo list.
