# Project Copilot Instructions

## General Guidelines
- Use Kotlin for all Android code
- Follow Android Modern Architecture (MVVM with Clean Architecture)
- Use Jetpack Compose for UI components
- Prefer immutable data structures

## Code Style
- Use meaningful variable names (no single letters except for loop indices)
- Add KDoc comments for all public functions and classes
- Maximum line length: 120 characters
- Use trailing commas in multi-line declarations

## Architecture Patterns
- ViewModels should use StateFlow for UI state
- Use Hilt for dependency injection
- Repository pattern for data access
- UseCases should be single-responsibility

## Testing
- Write unit tests for all ViewModels and UseCases
- Use MockK for mocking in tests
- Test naming: `functionName_condition_expectedResult`

## Compose UI
- Use Material 3 components
- Extract composables when they exceed 50 lines
- Always provide content descriptions for accessibility
- Use preview annotations for all composables
