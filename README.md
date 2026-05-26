# Odoo Mobile Task Manager 🚀

A sophisticated Android application built with **Jetpack Compose** that integrates with **Odoo ERP** using XML-RPC/JSON-RPC protocols. This project demonstrates advanced handling of Odoo's unique data structures and provides a modern, reactive interface for efficient task management.

---

## 🔐 Testing Credentials
You can use the following credentials to access the live environment for testing:
> **Email:** `test@gw-abdelrahman.com`  
> **Password:** `A123456789`

---

## 🛠 Project Setup Instructions
To run this project locally, please follow these steps:

1. **Prerequisites:**
   - Android Studio **Ladybug** (2024.2.1) or newer.
   - **JDK 17** or higher.
2. **Clone the Repository:**
   ```bash
   git clone [https://github.com/your-username/odoo-mobile-tasks.git](https://github.com/your-username/odoo-mobile-tasks.git)


3-Environment Configuration:

Open the project in Android Studio.

Ensure the BASE_URL and DB_NAME in your configuration file are correctly pointing to your Odoo instance.

Build & Run:

Sync Gradle and wait for dependencies to download.

Run the application on an Emulator or a physical device (Android 8.0 / API 26 or higher).

🏗 Architecture Explanation
The project adheres to Clean Architecture principles combined with the MVVM (Model-View-ViewModel) pattern to ensure scalability, testability, and clear separation of concerns:

Presentation Layer: Built entirely with Jetpack Compose. ViewModels manage the UI State using StateFlow, ensuring a Unidirectional Data Flow (UDF).

Domain Layer: Contains business logic and high-level models (OdooTaskResponse). It remains completely independent of any framework or external library.

Data Layer: Handles raw responses from the Odoo server. It maps complex DTOs (Data Transfer Objects) into clean Domain models before they reach the UI.

The "Odoo Mapper" Logic: A custom Serialization layer was implemented to handle Odoo's Many2one relational fields, safely converting [ID, Name] arrays or false booleans into predictable Kotlin types.

📚 Tech Stack & Libraries (Added Value)
Jetpack Compose: For building a modern, declarative, and reactive UI.

Koin: A lightweight Dependency Injection (DI) framework used to reduce boilerplate and decouple components.

Ktor Client: Selected for its flexibility in handling JSON-RPC requests and its potential for Kotlin Multiplatform (KMP) integration.

KotlinX Serialization: Used for type-safe JSON parsing. Custom KSerializers were implemented to handle Odoo-specific data inconsistencies.

Multiplatform-Settings (Russhwolf): Provides a type-safe, multiplatform wrapper for local settings/preferences. It is used here for secure and clean session management.

Touchlab Kermit: A powerful logging library used to manage logs across the app's architecture, improving debuggability while keeping the codebase clean.

Compose Navigation: For seamless, type-safe navigation between screens.

📝 Assumptions
Connectivity: The app currently requires an active internet connection; Offline synchronization is not implemented in this version.

Data Structure: It is assumed that tasks are linked to a specific Project ID and Stage ID to ensure correct kanban-style rendering.

Permissions: It is assumed the provided user credentials have the necessary read and write access to the project.task and project.task.type models in the Odoo
