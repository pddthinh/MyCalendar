# MyCalendar

## Overview
MyCalendar is a modern, intuitive calendar application designed to help users manage their schedules efficiently.
It provides a clean view for easy navigation and event management. Users can track important dates, add detailed events (including titles, times, and notes), and receive reminders for upcoming tasks.

## Technical Highlights

### Architecture: MVVM
The project follows the **Model-View-ViewModel (MVVM)** architectural pattern to ensure a clean separation of concerns:
- **Model**: Manages data sources, repository patterns (`DateTimeRepo`), and data entities.
- **View**: Built entirely with **Jetpack Compose**, providing a reactive and declarative UI that stays in sync with the underlying state.
- **ViewModel**: Acts as the bridge between Model and View, managing UI state using **StateFlow** and handling user interactions.

### Modern Android Tech Stack
- **Kotlin**: The entire project is written in Kotlin, utilizing modern features such as Coroutines and Flow for asynchronous operations.
- **Jetpack Compose**: Uses **Material3** design components to provide a modern, beautiful, and accessible user interface.
- **Dagger Hilt**: Implements Dependency Injection (DI) to provide a scalable and maintainable way to manage dependencies across the app.
- **Java Time API**: Leverages the `java.time` library for precise and robust date-time calculations and formatting.
