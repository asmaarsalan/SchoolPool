
package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.schoolpool.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onRegisterClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "SchoolPool",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Parent Login",
            style = MaterialTheme.typography.titleLarge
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
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Text(if (passwordVisible) "Hide" else "Show")
                }
            }
        )

        Button(
            onClick = {
                errorMessage = ""

                if (email.isBlank() || password.isBlank()) {
                    errorMessage = "Please enter your email and password."
                } else {
                    authViewModel.signIn(
                        email = email.trim(),
                        password = password,
                        onSuccess = {
                            authViewModel.reloadUser(
                                onSuccess = {
                                    if (authViewModel.isEmailVerified()) {
                                        onLoginSuccess()
                                    } else {
                                        errorMessage =
                                            "Please verify your email before logging in."
                                    }
                                },
                                onFailure = { exception ->
                                    errorMessage = exception.message
                                        ?: "Unable to refresh account status."
                                }
                            )
                        },
                        onFailure = { exception ->
                            errorMessage = exception.message
                                ?: "Login failed. Please try again."
                        }
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
        TextButton(
            onClick = {
                errorMessage = ""

                authViewModel.sendVerificationEmail(
                    onSuccess = {
                        errorMessage =
                            "Verification email sent. Please check your inbox."
                    },
                    onFailure = { exception ->
                        errorMessage = exception.message
                            ?: "Unable to send verification email."
                    }
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Resend Verification Email")
        }
        TextButton(
            onClick = onRegisterClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create a Parent Account")
        }
    }
}
