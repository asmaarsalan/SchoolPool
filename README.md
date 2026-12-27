# Final Project Starter Template - Android Application Development

## A. Project Overview
This repository serves as the official starter template for students' final Android development projects. It provides a clean, pre-configured foundation using modern Android development practices (Jetpack Compose, Material 3, Architecture Components, Retrofit, and Firebase Firestore) without implementing specific application features or business logic. 

Students will build upon this template across three milestones to implement their approved REST API and Firebase Firestore functionality.

---

## B. Technologies & Dependencies
The project is configured using Kotlin DSL and Gradle Version Catalogs (`gradle/libs.versions.toml`) with the following core libraries:

### Jetpack Compose & UI
- **Compose BOM** (Bill of Materials)
- **Material 3**
- **Jetpack Compose UI, Graphics, & Tooling Preview**
- **Activity Compose**
- **Navigation Compose** (`androidx.navigation:navigation-compose`)

### Networking
- **Retrofit** (`com.squareup.retrofit2:retrofit`)
- **Gson Converter** (`com.squareup.retrofit2:converter-gson`)

### Architecture & Coroutines
- **Lifecycle ViewModel & Runtime** (`androidx.lifecycle:lifecycle-viewmodel-ktx`, `androidx.lifecycle:lifecycle-runtime-ktx`)
- **ViewModel Compose & Runtime Compose** (`androidx.lifecycle:lifecycle-viewmodel-compose`, `androidx.lifecycle:lifecycle-runtime-compose`)
- **Kotlin Coroutines** (`kotlinx-coroutines-core`, `kotlinx-coroutines-android`)

### Firebase
- **Firebase BoM** (`com.google.firebase:firebase-bom`)
- **Firebase Firestore** (`com.google.firebase:firebase-firestore`)
- **Google Services Gradle Plugin** (`com.google.gms.google-services`)

---

## C. Project Structure & Package Breakdown
The project follows a clean and consistent package structure under `com.example.finalproject_fall26/`:

```text
com.example.schoolpool/
│
├── data/
│   ├── remote/
│   │   ├── api/          # Retrofit configuration (RetrofitInstance.kt) & API service interfaces
│   │   └── model/        # REST API response and request data classes
│   ├── firebase/         # Firebase Firestore data models and helper utilities
│   └── repository/       # Repositories coordinating REST API and Firestore data sources
│
├── viewmodel/            # ViewModels holding UI state and business logic
│
└── ui/
    ├── navigation/       # Navigation Compose setup (NavGraph.kt, Screen routes)
    ├── screens/          # Composable screens (HomeScreen.kt, DetailScreen.kt, etc.)
    ├── components/       # Reusable UI components (buttons, cards, list items)
    └── theme/            # Material 3 theme configuration (Color.kt, Theme.kt, Type.kt)
```

### Explanation of Packages:
1. **`data/remote/api/`**: Contains `RetrofitInstance.kt`, configured for making REST API calls using Retrofit and Gson. Students will add their approved API base URL and service interfaces here.
2. **`data/remote/model/`**: Houses data classes representing JSON payloads returned by the REST API.
3. **`data/firebase/`**: Contains data models or helpers for Firebase Firestore interaction.
4. **`data/repository/`**: Repositories act as the single source of truth, fetching data from remote APIs and reading/writing to Firebase Firestore.
5. **`viewmodel/`**: ViewModels manage UI state using `StateFlow`, surviving configuration changes (such as device rotation) and exposing state safely to Compose UI.
6. **`ui/`**: Contains all UI layers, including screen destinations, navigation graph, reusable components, and Material 3 styling.

---

## D. Firebase Configuration Instructions
The starter template compiles and runs out-of-the-box without requiring Firebase credentials. However, before implementing Milestone 2 (Firebase Firestore integration), each student must connect their application to their own Firebase project:

1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Create a new Firebase project (or use an existing one).
3. Add an **Android app** to your Firebase project using the application ID: com.example.schoolpool/.
4. Download the `google-services.json` configuration file.
5. Place the `google-services.json` file directly inside your app module directory (`app/google-services.json`).
6. Sync your project with Gradle. The Google Services plugin will automatically detect the file and enable Firebase services.

> **Important**: Do not commit your personal `google-services.json` file to public version control repositories.

---

## E. Retrofit Starter Configuration
An initial reusable Retrofit instance is provided in `data/remote/api/RetrofitInstance.kt`. 

To connect to your approved REST API:
1. Open `RetrofitInstance.kt`.
2. Update `BASE_URL` with your API's base URL.
3. Create your API service interface and data classes in `data/remote/api/` and `data/remote/model/`.

---

## F. Architecture & Milestones Overview

### Milestone 1: REST API & Repository
- Define data models for your approved REST API.
- Create Retrofit service interfaces.
- Implement API fetching in your Repository.
- Build ViewModels to expose API data via `StateFlow`.
- Create Jetpack Compose screens to display the API data.

### Milestone 2: Firebase Firestore Integration
- Configure `google-services.json` in the `app/` directory.
- Implement Firestore write operations (saving user data or items to Firestore).
- Implement Firestore read operations (retrieving and listening to collection updates).
- Update ViewModels and UI to support saving and displaying Firestore data.

### Milestone 3: Polish, Navigation & Final Presentation
- Expand Navigation Compose with additional screens and arguments.
- Polish Material 3 UI design, error handling, and loading states.
- Final testing and documentation.

## Milestone 1 – REST API Integration (Photon Geocoding API)

### 1. API Overview

SchoolPool uses the Photon Geocoding API to search for locations and retrieve address information and geographic coordinates.

The API allows users to search for places such as schools, hospitals, streets, and cities. The returned location information will support location selection and carpool matching in future milestones.

**API:** Photon Geocoding API  
**Base URL:** `https://photon.komoot.io/`  
**Endpoint:** `api/`  
**HTTP Method:** GET

### 2. Technologies Used

- Kotlin
- Retrofit
- Gson Converter
- Kotlin Coroutines
- Android ViewModel
- StateFlow

### 3. Project Structure

The API integration follows the MVVM and Repository architecture.

- **RetrofitInstance.kt:** Configures Retrofit and creates the API service.
- **PhotonApiService.kt:** Defines the API request using the GET method and query parameters.
- **PhotonResponse.kt:** Contains Kotlin data classes representing the API response.
- **LocationRepository.kt:** Communicates with the Photon API through Retrofit.
- **LocationViewModel.kt:** Manages API requests, loading state, errors, and returned location data.

### 4. API Request and Response

The API accepts a location search query through the `q` parameter. The `limit` parameter controls the maximum number of returned results.

Example request:

`https://photon.komoot.io/api/?q=Milton&limit=5`

The response contains location features with information such as:

- Location name
- Street name
- House number
- City
- Province or state
- Country
- Longitude
- Latitude

### 5. Testing and Results

The API was tested using different search queries, including:

- Milton
- Milton District Hospital
- Milton District High School

The API successfully returned location information, including street addresses and geographic coordinates.

An invalid or unrecognized search query returned an empty result list. This was handled by checking whether the response contained any location features.

An API connectivity error was also tested by using an invalid host address. The exception was caught and logged rather than crashing the application.

### 6. Error Handling

The ViewModel uses a try-catch block to handle exceptions during API requests.

The implementation handles:
- Successful API responses.
- Empty search results.
- Network and API request exceptions.

### 7. Milestone 1 Outcome

The Photon Geocoding API was successfully integrated using Retrofit and Gson. Location information was retrieved and parsed into Kotlin data classes.

The API results were verified through Android Studio Logcat. This completes the REST API integration portion of Milestone 1.

---

## Milestone 2 – Firebase Authentication and Cloud Firestore Integration

### 1. Firebase Project Setup

SchoolPool is connected to Firebase using the Firebase project created specifically for this application.

The following Firebase services were configured:

- Firebase Authentication
- Cloud Firestore

Email/Password authentication was enabled for testing.

### 2. Firestore Database Structure

The Cloud Firestore database contains three collections:

**users**
- parentName (String)
- email (String)
- isOfferingRide (Boolean)
- isLookingForRide (Boolean)

**rideOffers**
- driverId (String)
- pickupLocation (String)
- dropoffLocation (String)
- transportationType (String)
- availableSeats (Number)
- isRecurring (Boolean)
- pickupTime (String)
- dropoffTime (String)

**rideRequests**
- parentId (String)
- rideId (String)
- requestedTransportation (String)
- requestStatus (String)

### 3. Project Structure

The Firebase integration follows the MVVM and Repository architecture.

- **AuthRepository.kt:** Handles Firebase email/password sign-in.
- **AuthViewModel.kt:** Passes authentication requests to the repository.
- **FirestoreRepository.kt:** Handles Firestore document write and read operations.
- **FirestoreViewModel.kt:** Connects Firestore operations to the application layer.

### 4. Firestore Write and Read Operations

The application successfully performed the following operations:

- Signed in using a Firebase Authentication test account.
- Added a test parent document to the `users` collection.
- Retrieved parent documents from the `users` collection.
- Logged the operation results in Android Studio Logcat.

### 5. Testing and Results

Firebase Authentication was tested successfully.

Firestore write and read operations were also tested successfully. The newly created Test Parent document was verified in the Firebase Console.

The test results were confirmed through Android Studio Logcat and the Cloud Firestore database.

### 6. Milestone 2 Outcome

Firebase Authentication and Cloud Firestore were successfully configured and integrated into SchoolPool.

The application demonstrated successful authentication, Firestore data writing, and Firestore data retrieval using Kotlin, ViewModels, and Repositories.