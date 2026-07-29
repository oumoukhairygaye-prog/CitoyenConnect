package com.tonnom.citoyenconnect.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToCitoyen: () -> Unit,
    onNavigateToAdmin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("CitoyenConnect", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            "Plateforme de participation citoyenne",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(48.dp))

        Button(
            onClick = onNavigateToCitoyen,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ESPACE CITOYEN")
        }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = onNavigateToAdmin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ESPACE ADMINISTRATEUR")
        }
    }
}