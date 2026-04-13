package com.csci448.rgarcia1.semesterproject.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.csci448.rgarcia1.semesterproject.R
import com.csci448.rgarcia1.semesterproject.ui.components.NavButton
import com.csci448.rgarcia1.semesterproject.ui.components.PalBanner

@Composable
fun LoginScreen(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf("") }
    var showSignupDialog by remember { mutableStateOf(false) }

    val accounts = remember {
        mutableStateMapOf(
            "trainer1" to "Password1"
        )
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        PalBanner()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Welcome Trainer",
                fontSize = 26.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = R.drawable.clodsire),
                contentDescription = "Clodsire",
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Username",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = username,
                onValueChange = {
                    username = it
                    loginError = ""
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Password",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    loginError = ""
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (loginError.isNotEmpty()) {
                Text(
                    text = loginError,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            NavButton(
                "LOGIN",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    when {
                        username.isBlank() || password.isBlank() -> {
                            loginError = "Please enter both a username and password"
                        }
                        !accounts.containsKey(username) -> {
                            loginError = "Account does not exist"
                        }
                        accounts[username] != password -> {
                            loginError = "Incorrect password"
                        }
                        else -> {
                            loginError = ""
                            navController.navigate("team_select")
                        }
                    }
                },
                enabled = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Don't have an account? Click here",
                color = Color.Blue,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.clickable {
                    showSignupDialog = true
                }
            )
        }
    }

    if (showSignupDialog) {
        SignupDialog(
            accounts = accounts,
            onDismiss = { showSignupDialog = false },
            onSignupSuccess = { newUsername, newPassword ->
                username = newUsername
                password = newPassword
                loginError = ""
                showSignupDialog = false
            }
        )
    }
}

@Composable
fun SignupDialog(
    accounts: MutableMap<String, String>,
    onDismiss: () -> Unit,
    onSignupSuccess: (String, String) -> Unit
) {
    var newUsername by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var signupError by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create Account") },
        text = {
            Column {
                OutlinedTextField(
                    value = newUsername,
                    onValueChange = {
                        newUsername = it
                        signupError = ""
                    },
                    label = { Text("Username") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = newPassword,
                    onValueChange = {
                        newPassword = it
                        signupError = ""
                    },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        signupError = ""
                    },
                    label = { Text("Confirm Password") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation()
                )

                if (signupError.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = signupError,
                        color = Color.Red,
                        fontSize = 13.sp
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                when {
                    newUsername.length < 4 -> {
                        signupError = "Username must be at least 4 characters"
                    }
                    accounts.containsKey(newUsername) -> {
                        signupError = "Username already exists"
                    }
                    !isValidPassword(newPassword) -> {
                        signupError = "Password must be 8 chars with upper, lower, number"
                    }
                    newPassword != confirmPassword -> {
                        signupError = "Passwords do not match"
                    }
                    else -> {
                        accounts[newUsername] = newPassword
                        onSignupSuccess(newUsername, newPassword)
                    }
                }
            }) {
                Text("SIGN UP")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("CANCEL")
            }
        }
    )
}

fun isValidPassword(password: String): Boolean {
    val hasMinLength = password.length >= 8
    val hasUppercase = password.any { it.isUpperCase() }
    val hasLowercase = password.any { it.isLowerCase() }
    val hasDigit = password.any { it.isDigit() }

    return hasMinLength && hasUppercase && hasLowercase && hasDigit
}