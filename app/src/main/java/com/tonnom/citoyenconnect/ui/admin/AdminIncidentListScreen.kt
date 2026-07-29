package com.tonnom.citoyenconnect.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.viewmodel.AdminViewModel

val statuts = listOf("RECU", "EN_COURS", "RESOLU", "CLOS")
val services = listOf("Voirie municipale", "Service électricité", "Service assainissement", "Police municipale", "Service espaces verts")

@Composable
fun AdminIncidentListScreen(
    viewModel: AdminViewModel = hiltViewModel(),
    onNavigateToMap: () -> Unit = {},
    onNavigateToCategories: () -> Unit = {},
    onNavigateToStats: () -> Unit = {}
) {
    val incidents by viewModel.allIncidents.collectAsState()

    Column(Modifier.fillMaxSize()) {
        Text(
            "Gestion des incidents",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TextButton(onClick = onNavigateToMap) {
                Text("Carte")
            }
            TextButton(onClick = onNavigateToCategories) {
                Text("Catégories")
            }
            TextButton(onClick = onNavigateToStats) {
                Text("Stats")
            }
        }

        if (incidents.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("Aucun incident signalé pour le moment.")
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(incidents) { incident ->
                    AdminIncidentCard(
                        incident = incident,
                        onStatusChange = { newStatus ->
                            viewModel.changeStatus(incident.id, newStatus)
                        },
                        onServiceChange = { newService ->
                            viewModel.assignService(incident.id, newService)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminIncidentCard(
    incident: IncidentEntity,
    onStatusChange: (String) -> Unit,
    onServiceChange: (String) -> Unit
) {
    var statusExpanded by remember { mutableStateOf(false) }
    var serviceExpanded by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(incident.category, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(incident.description)
            Spacer(Modifier.height(4.dp))
            Text("Priorité : ${incident.priority}", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(12.dp))

            ExposedDropdownMenuBox(
                expanded = statusExpanded,
                onExpandedChange = { statusExpanded = it }
            ) {
                OutlinedTextField(
                    value = incident.status,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Statut") },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = statusExpanded,
                    onDismissRequest = { statusExpanded = false }
                ) {
                    statuts.forEach { statut ->
                        DropdownMenuItem(
                            text = { Text(statut) },
                            onClick = {
                                onStatusChange(statut)
                                statusExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = serviceExpanded,
                onExpandedChange = { serviceExpanded = it }
            ) {
                OutlinedTextField(
                    value = incident.assignedService ?: "Non assigné",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Service compétent") },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = serviceExpanded,
                    onDismissRequest = { serviceExpanded = false }
                ) {
                    services.forEach { service ->
                        DropdownMenuItem(
                            text = { Text(service) },
                            onClick = {
                                onServiceChange(service)
                                serviceExpanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}