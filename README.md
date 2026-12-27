# SchoolPool – Android Application Development

## A. Project Overview

SchoolPool is an Android application designed to help parents coordinate school transportation through shared rides. The application aims to reduce individual school trips, traffic congestion, and travel costs while encouraging a more efficient school commute.

The application is being developed using Kotlin, Jetpack Compose, Firebase Authentication, Cloud Firestore, and the Photon Geocoding API.

The project is developed across three milestones, progressing from API integration and Firebase implementation to a complete Android application.

## B. Technologies & Dependencies

The project uses Kotlin DSL and Gradle Version Catalogs (`gradle/libs.versions.toml`) with the following core technologies:

### Jetpack Compose & UI
- Jetpack Compose
- Material 3
- Compose UI, Graphics and Tooling Preview
- Navigation Compose
- Activity Compose

### Networking
- Retrofit
- Gson Converter
- Photon Geocoding API

### Architecture & Coroutines
- Android ViewModel
- Kotlin Coroutines
- StateFlow
- MVVM architecture
- Repository pattern

### Firebase
- Firebase Authentication
- Cloud Firestore
- Firebase BoM
- Google Services Gradle Plugin

## C. Project Structure & Package Breakdown

The application follows a structured package organization under `com.example.schoolpool`.

```text
com.example.schoolpool/
│
├── data/
│   ├── remote/
│   │   ├── api/
│   │   │   ├── RetrofitInstance.kt
│   │   │   └── PhotonApiService.kt
│   │   └── model/
│   │       └── PhotonResponse.kt
│   │
│   ├── firebase/
│   │   └── Parent.kt
│   │
│   └── repository/
│       ├── LocationRepository.kt
│       ├── AuthRepository.kt
│       └── FirestoreRepository.kt
│
├── viewmodel/
│   ├── LocationViewModel.kt
│   ├── AuthViewModel.kt
│   └── FirestoreViewModel.kt
│
└── ui/
    ├── navigation/
    ├── screens/
    ├── components/
    └── theme/
```

### Explanation of Packages

1. **data/remote/api/**: Contains Retrofit configuration and API service interfaces.
2. **data/remote/model/**: Contains Kotlin data classes representing API responses.
3. **data/firebase/**: Contains Kotlin data models used for Firebase data.
4. **data/repository/**: Handles communication with external APIs and Firebase services.
5. **viewmodel/**: Manages application logic and exposes data to the UI.
6. **ui/**: Contains Compose screens, navigation, reusable components, and application themes.

## D. Firebase Configuration Instructions

To connect the application to Firebase:

1. Open the [Firebase Console](https://console.firebase.google.com/).
2. Create or select a Firebase project.
3. Register an Android application using the application ID `com.example.schoolpool`.
4. Download the `google-services.json` configuration file.
5. Place the file inside the `app/` module directory.
6. Enable Email/Password authentication in Firebase Authentication.
7. Create a Cloud Firestore database.
8. Sync the project with Gradle.

**Important:** The `google-services.json` file is excluded from this public repository and should not be committed.

## E. Retrofit Starter Configuration

The application uses Retrofit to communicate with the Photon Geocoding API.

To configure the API:

1. Open `RetrofitInstance.kt`.
2. Configure the API base URL.
3. Define API service interfaces and response data classes.
4. Use the Repository to perform API requests.

---

# Milestone 1 – REST API Integration (Photon Geocoding API)

## 1. API Overview

SchoolPool uses the Photon Geocoding API to search for locations and retrieve address information and geographic coordinates.

The API allows users to search for places such as schools, hospitals, streets, and cities. The returned location information will support location selection and carpool matching in future milestones.

- **API:** Photon Geocoding API
- **Base URL:** `https://photon.komoot.io/`
- **Endpoint:** `api/`
- **HTTP Method:** GET

## 2. Technologies Used

- Kotlin
- Retrofit
- Gson Converter
- Kotlin Coroutines
- Android ViewModel
- StateFlow

## 3. Project Structure

The API integration follows the MVVM and Repository architecture.

- **RetrofitInstance.kt:** Configures Retrofit and creates the API service.
- **PhotonApiService.kt:** Defines the API request using the GET method and query parameters.
- **PhotonResponse.kt:** Contains Kotlin data classes representing the API response.
- **LocationRepository.kt:** Communicates with the Photon API through Retrofit.
- **LocationViewModel.kt:** Manages API requests, loading state, errors, and returned location data.

## 4. API Request and Response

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

## 5. Testing and Results

The API was tested using different search queries, including:

- Milton
- Milton District Hospital
- Milton District High School

The API successfully returned location information, including street addresses and geographic coordinates.

An invalid or unrecognized search query returned an empty result list. This was handled by checking whether the response contained any location features.

An API connectivity error was also tested by using an invalid host address. The exception was caught and logged rather than crashing the application.

## 6. Error Handling

The ViewModel uses a try-catch block to handle exceptions during API requests.

The implementation handles:

- Successful API responses.
- Empty search results.
- Network and API request exceptions.

## 7. Milestone 1 Outcome

The Photon Geocoding API was successfully integrated using Retrofit and Gson. Location information was retrieved and parsed into Kotlin data classes.

The API results were verified through Android Studio Logcat. This completes the REST API integration portion of Milestone 1.

---

# Milestone 2 – Firebase Authentication and Cloud Firestore Integration

## 1. Firebase Project Setup

SchoolPool is connected to Firebase using a dedicated Firebase project.

The following Firebase services were configured:

- Firebase Authentication
- Cloud Firestore

Email/Password authentication was enabled and tested successfully.

## 2. Firestore Database Structure

The Cloud Firestore database contains three collections:

### users

Stores parent profile information.

Fields:

- `parentName` (String)
- `email` (String)
- `isOfferingRide` (Boolean)
- `isLookingForRide` (Boolean)

Each parent profile uses the authenticated Firebase user's UID as its Firestore document ID.

### rideOffers

Stores information about available rides.

Fields:

- `driverId` (String)
- `pickupLocation` (String)
- `dropoffLocation` (String)
- `transportationType` (String)
- `availableSeats` (Number)
- `isRecurring` (Boolean)
- `pickupTime` (String)
- `dropoffTime` (String)

### rideRequests

Stores parent ride requests.

Fields:

- `parentId` (String)
- `rideId` (String)
- `requestedTransportation` (String)
- `requestStatus` (String)

## 3. Data Models and Architecture

The Firebase integration follows the MVVM and Repository architecture.

- **Parent.kt:** Kotlin data class representing parent profile information.
- **AuthRepository.kt:** Handles Firebase Email/Password sign-in.
- **AuthViewModel.kt:** Passes authentication requests to the authentication repository.
- **FirestoreRepository.kt:** Handles Firestore document write and read operations.
- **FirestoreViewModel.kt:** Communicates with the Firestore repository.

## 4. Firestore Write and Read Operations

The application successfully performs the following operations:

- Signs in using a Firebase Authentication test account.
- Retrieves the authenticated user's UID.
- Saves parent profile information to the `users` collection using the UID as the document ID.
- Retrieves the signed-in parent's profile using the same UID.
- Logs successful write and read operations in Android Studio Logcat.

The `Parent` data class is used to structure the parent profile information before it is saved to Firestore.

## 5. Firestore Security Rules

Firestore security rules were configured to restrict access to authenticated users.

The rules include:

- Parent profiles can only be read or written by the authenticated user whose UID matches the document ID.
- Signed-in users can read ride offers.
- Ride offer creation, updates, and deletion are restricted based on driver ownership.
- Ride request creation and access are restricted based on parent or associated ride ownership.

These rules help protect parent and ride-related information from unauthorized access.

## 6. Testing and Results

Firebase Authentication was successfully tested using an Email/Password test account.

Firestore write and read operations were also tested successfully.

The application successfully:

- Authenticated the test user.
- Saved the parent profile using the Firebase Authentication UID.
- Retrieved the parent profile from Cloud Firestore.
- Displayed the operation results in Android Studio Logcat.

The saved parent document and its fields were verified in the Firebase Console.

## 7. Milestone 2 Outcome

Firebase Authentication and Cloud Firestore were successfully integrated into SchoolPool.

The application demonstrated successful authentication, UID-based parent profile creation, and Firestore data retrieval through the Repository and ViewModel architecture.

Firestore security rules were also configured to restrict access based on authenticated user ownership.

---

# Milestone 3 – Final Application Development

## Objective

Complete the SchoolPool Android application by integrating the Photon Geocoding API, Firebase Authentication, Cloud Firestore, ViewModels, Repositories, and Jetpack Compose user interface.

### Planned Application Features

- Parent authentication.
- Parent account type selection.
- Find available carpools.
- Offer available rides.
- Manage ride requests.
- View carpool information.

### Planned Screens

1. Home Dashboard
2. Find a Carpool
3. Offer a Ride
4. My Carpool

### Development Requirements

- Implement at least three functional Jetpack Compose screens.
- Provide navigation between screens.
- Integrate Photon API location search.
- Integrate Firebase Authentication.
- Implement Firestore data writing and retrieval through the application.
- Follow MVVM and Repository architecture.
- Include loading indicators, validation, error messages, and empty states.

### Final Project Goal

SchoolPool aims to provide parents with a convenient way to coordinate school transportation, share available rides, and reduce unnecessary individual school trips.

