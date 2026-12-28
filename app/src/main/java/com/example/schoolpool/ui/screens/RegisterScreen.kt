
package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import com.example.schoolpool.viewmodel.AuthViewModel
import com.example.schoolpool.viewmodel.FirestoreViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel,
    firestoreViewModel: FirestoreViewModel,
    onRegistrationSuccess: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "SchoolPool",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Create Parent Account",
            style = MaterialTheme.typography.titleLarge
        )

        Text("Parent Information")


        var firstName by remember { mutableStateOf("") }
        var lastName by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        var confirmPasswordVisible by remember { mutableStateOf(false) }
        var errorMessage by remember { mutableStateOf("") }
        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("First Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Last Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (passwordVisible)
                androidx.compose.ui.text.input.VisualTransformation.None
            else
                androidx.compose.ui.text.input.PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = {
                    passwordVisible = !passwordVisible
                }) {
                    Text(
                        text = if (passwordVisible) "Hide"
                               else "Show"
                                               )
                }
            }
        )


        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (confirmPasswordVisible)
                androidx.compose.ui.text.input.VisualTransformation.None
            else
                androidx.compose.ui.text.input.PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(
                    onClick = {
                        confirmPasswordVisible = !confirmPasswordVisible
                    }
                ) {
                    Text(
                        text = if (confirmPasswordVisible) "Hide" else "Show"
                    )
                }
            }
        )


        HorizontalDivider()

        Text("Student Information")


        var studentName by remember { mutableStateOf("") }
        var studentId by remember { mutableStateOf("") }
        var schoolName by remember { mutableStateOf("") }
        var relationship by remember { mutableStateOf("Mother") }

        OutlinedTextField(
            value = studentName,
            onValueChange = { studentName = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = studentId,
            onValueChange = { studentId = it },
            label = { Text("Student ID (Fictional)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = schoolName,
            onValueChange = { schoolName = it },
            label = { Text("School Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Parent Relationship")

        var relationshipExpanded by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = relationshipExpanded,
            onExpandedChange = {
                relationshipExpanded = !relationshipExpanded
            }
        ) {
            OutlinedTextField(
                value = relationship,
                onValueChange = {},
                readOnly = true,
                label = { Text("Relationship") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = relationshipExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = relationshipExpanded,
                onDismissRequest = {
                    relationshipExpanded = false
                }
            ) {
                listOf("Mother", "Father", "Guardian").forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            relationship = option
                            relationshipExpanded = false
                        }
                    )
                }
            }
        }

        HorizontalDivider()

        Text("Choose Account Type")


        var accountType by remember { mutableStateOf("Ride Seeker") }

        Text(
            text = "Choose your account type",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = accountType == "Ride Provider",
                onClick = { accountType = "Ride Provider" }
            )
            Text("Ride Provider")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = accountType == "Ride Seeker",
                onClick = { accountType = "Ride Seeker" }
            )
            Text("Ride Seeker")
        }

        Button(
            onClick = {
                errorMessage = ""

                when {
                    firstName.isBlank() ||
                            lastName.isBlank() ||
                            email.isBlank() ||
                            password.isBlank() ||
                            confirmPassword.isBlank() ||
                            studentName.isBlank() ||
                            studentId.isBlank() ||
                            schoolName.isBlank() -> {
                        errorMessage = "Please fill in all required fields."
                    }

                    !android.util.Patterns.EMAIL_ADDRESS
                        .matcher(email)
                        .matches() -> {
                        errorMessage = "Please enter a valid email address."
                    }

                    password.length < 8 -> {
                        errorMessage = "Password must be at least 8 characters."
                    }

                    password != confirmPassword -> {
                        errorMessage = "Passwords do not match."
                    }


                    else -> {
                            authViewModel.register(
                            email = email.trim(),
                            password = password,
                            onSuccess = {
                                val parent = com.example.schoolpool.data.firebase.Parent(
                                    firstName = firstName.trim(),
                                    lastName = lastName.trim(),
                                    email = email.trim(),
                                    studentName = studentName.trim(),
                                    studentId = studentId.trim(),
                                    schoolName = schoolName.trim(),
                                    relationship = relationship,
                                    isOfferingRide = accountType == "Ride Provider",
                                    isLookingForRide = accountType == "Ride Seeker",
                                    verificationStatus = "Pending"
                                )

                                firestoreViewModel.addParent(
                                    parent = parent,
                                    onSuccess = {
                                        onRegistrationSuccess()
                                    },
                                    onFailure = { exception ->
                                        errorMessage =
                                            "Account created, but profile could not be saved: ${exception.message}"
                                    }
                                )
                            },
                            onFailure = { exception ->
                                errorMessage = exception.message
                                    ?: "Registration failed. Please try again."
                            }
                        )
                    }

                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Account")
        }
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

    }
}
