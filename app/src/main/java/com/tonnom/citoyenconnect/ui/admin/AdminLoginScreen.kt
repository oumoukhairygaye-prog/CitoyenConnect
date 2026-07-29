package com.tonnom.citoyenconnect.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonnom.citoyenconnect.ui.auth.AuthState
import com.tonnom.citoyenconnect.ui.auth.AuthViewModel

const val ADMIN_EMAIL = "admin@citoyenconnect.sn"

@Composable
fun AdminLoginScreen(
    viewModel: AuthViewModel = hiltViewModel(),
    onAdminLoginSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var accessDenied by remember { mutableStateOf(false) }

    val state = viewModel.authState

    LaunchedEffect(state) {
        if (state is AuthState.Success) {
            if (state.email == ADMIN_EMAIL) {
                onAdminLoginSuccess()
            } else {
                accessDenied = true
                viewModel.resetState()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Connexion Administrateur", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email administrateur") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Mot de passe") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(24.dp))

        if (state is AuthState.Loading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { viewModel.login(email, password) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Se connecter")
            }
        }

        if (state is AuthState.Error) {
            Spacer(Modifier.height(8.dp))
            Text(state.message, color = MaterialTheme.colorScheme.error)
        }
        if (accessDenied) {
            Spacer(Modifier.height(8.dp))
            Text("Ce compte n'est pas administrateur.", color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        TextButton(onClick = onBack) {
            Text("Retour à l'accueil")
        }
    }
}
