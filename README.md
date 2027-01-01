# SchoolPool – Android School Carpooling Application

**SchoolPool** is an Android application that helps parents coordinate school transportation through shared rides. Parents can offer available seats or search for rides and submit requests. The goal is to make school commutes more convenient while helping reduce unnecessary individual trips and traffic around schools.

This project was developed in Kotlin using Jetpack Compose, Firebase Authentication, Cloud Firestore, the Photon Geocoding API, and an MVVM-style Repository architecture.

## Features

### Parent accounts and authentication
- Register a parent account with parent and student information.
- Sign in using Firebase Email/Password Authentication.
- Select a parent account type: Ride Provider or Ride Seeker.
- Display dashboard actions based on the selected account type.
- Log out and return to the public welcome screen.

### Ride Provider
- Publish a ride offer with morning and/or afternoon availability.
- Enter pickup and drop-off locations.
- Use Photon-powered location suggestions while entering locations.
- Set available seats and operating weekdays.
- View published ride offers in **My Carpool**.
- Browse incoming ride requests and accept pending requests.
- View accepted requests separately from published ride offers.

### Ride Seeker
- Browse ride offers retrieved from Cloud Firestore.
- Select a ride and submit a request.
- Choose the commute type, locations, number of seats, and required weekdays.
- View request status in **My Carpool**, including Pending and Accepted.

### Validation and feedback
- Required-field validation during registration.
- Password confirmation validation.
- Login input validation and authentication error feedback.
- Confirmation feedback when ride offers and ride requests are submitted.
- Empty-state messaging when no pending ride requests are available.

## Technologies Used

| Area | Technologies |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Networking | Retrofit, Gson |
| External API | Photon Geocoding API |
| Backend services | Firebase Authentication, Cloud Firestore |
| Architecture | MVVM, Repository pattern |
| Asynchronous operations | Kotlin Coroutines, StateFlow |
| Build system | Gradle, Kotlin DSL |

## External API: Photon Geocoding API

SchoolPool uses the Photon Geocoding API to search for places and addresses and provide location suggestions in the ride offer form.

- **Base URL:** `https://photon.komoot.io/`
- **Endpoint:** `api/`
- **HTTP method:** `GET`
- **Search parameter:** `q`

Example request:

```text
https://photon.komoot.io/api/?q=Milton&limit=5
```

The application uses Retrofit to make requests and Gson to parse the JSON response into Kotlin data classes. Location suggestions are displayed as the parent enters a pickup or drop-off location.

## Firebase Services

### Firebase Authentication

Email/Password Authentication is used to register and authenticate parent accounts.

### Cloud Firestore

SchoolPool uses Cloud Firestore to store and retrieve parent profiles, ride offers, and ride requests.

The main collections are:

- **`users`** – parent profile and student-related information, including the account's ride-provider or ride-seeker role.
- **`rideOffers`** – ride provider ID, commute availability, pickup and drop-off locations, available seats, operating days, and verification status.
- **`rideRequests`** – requester and driver IDs, associated ride information, commute type, pickup and drop-off locations, required seats and days, request status, and acceptance information.

The exact fields may vary by document according to the data required for the ride or request.

## Application Architecture

The project follows an MVVM and Repository approach:

- **UI (Jetpack Compose):** Displays the application screens and collects user input.
- **ViewModels:** Manage screen state and coordinate application operations for the UI.
- **Repositories:** Encapsulate communication with the Photon API and Firebase services.
- **Data models:** Represent API responses and application data stored in Firestore.

The UI works through ViewModels, while repositories handle data operations with the external API and Firebase.

## Project Structure

The application package is `com.example.schoolpool`.

The project is organized into data, ViewModel, and UI areas. Key components include:

```text
com.example.schoolpool/
├── data/
│   ├── model/
│   │   ├── RideOffer.kt
│   │   └── RideRequest.kt
│   ├── remote/
│   │   └── api/
│   │       └── PhotonApiService.kt
│   └── repository/
│       └── FirestoreRepository.kt
├── viewmodel/
└── ui/
    ├── navigation/
    ├── screens/
    ├── components/
    └── theme/
```

Other project files and supporting classes are included in the repository.

## Setup and Running the Application

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Register an Android app in your own Firebase project using the application ID `com.example.schoolpool`.
4. Enable **Email/Password** under Firebase Authentication.
5. Create a Cloud Firestore database and configure its security rules.
6. Download your Firebase configuration file, `google-services.json`, and place it in the project's `app/` directory.
7. Sync the project with Gradle.
8. Run the application on an Android emulator or compatible Android device.

**Firebase configuration:** `google-services.json` is intentionally excluded from this public repository. Each developer must provide their own Firebase configuration file. Do not commit private credentials or secrets to version control.

The Photon Geocoding API is accessed through its public endpoint; no private API key is included in this project.

## Testing and Results

The following application flows were tested:

- Parent registration and successful navigation to the appropriate dashboard.
- Login using registered parent accounts.
- Registration validation for missing required fields and mismatched passwords.
- Login validation for empty fields and invalid credentials.
- Photon location suggestions for pickup and drop-off fields.
- Publishing a ride offer and verifying its document in the Firestore `rideOffers` collection.
- Retrieving available ride offers in the Ride Seeker account.
- Submitting a ride request and viewing its Pending status.
- Viewing the pending request in the Ride Provider account.
- Accepting the request and verifying the Accepted status and `acceptedBy` value in Firestore.
- Confirming the accepted request is visible in both parents' My Carpool screens.
- Logging out and confirming the public welcome screen is displayed after reopening the app.

The final Android Studio Gradle build completed successfully (`BUILD SUCCESSFUL`).

## Firestore Security Rules and Limitations

Firestore security rules provide authenticated access controls for the `users`, `rideOffers`, and `rideRequests` collections. Parent profile access is restricted to the authenticated user's own profile document. Ride-offer creation and management are checked against the driver's user ID. Ride-request creation is restricted to the authenticated requester and new requests must have a Pending status. Acceptance is restricted to the associated ride provider and the update is limited to the request status and accepted-by fields.

**Current security limitation:** authenticated users can read ride-request documents. Additional read restrictions and stronger validation that a request references a ride offer owned by the specified driver would be useful future improvements. The current rules should not be described as providing private, requester/provider-only read access.

**Ride request cancellation:** the current application UI does not provide an in-app cancellation or deletion option. A controlled cancellation workflow, with status updates and appropriate communication to both parents, is a possible future enhancement.

## Future Enhancements

- Add a controlled ride-request cancellation workflow.
- Improve Firestore read restrictions and validation of ride-offer ownership.
- Extend parent and school verification workflows.
- Add further ride coordination and communication features.

## Project Milestones

- **Milestone 1 – REST API Integration:** Integrated the Photon Geocoding API using Retrofit and Gson and verified location search responses.
- **Milestone 2 – Firebase Integration:** Configured Firebase Authentication and Cloud Firestore and demonstrated parent profile write and read operations.
- **Milestone 3 – Final Application:** Integrated the API, Firebase services, Jetpack Compose screens, parent ride-provider and ride-seeker workflows, and end-to-end ride request acceptance.

---

**Project:** SchoolPool  
**Platform:** Android  
**Package:** `com.example.schoolpool`  
**Developer:** Asma Arsalan
