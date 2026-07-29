package com.tonnom.citoyenconnect.ui.citoyen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.viewmodel.IncidentViewModel
import kotlinx.coroutines.launch

val categories = listOf("Voirie", "Éclairage public", "Ordures", "Inondation", "Réseaux", "Sécurité", "Autre")
val priorites = listOf("Faible", "Moyenne", "Haute", "Urgente")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportIncidentScreen(
    userId: String,
    viewModel: IncidentViewModel = hiltViewModel(),
    onNavigateToHistory: () -> Unit = {}
) {
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(categories.first()) }
    var priorite by remember { mutableStateOf(priorites.first()) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var prioriteExpanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var pendingUri by remember { mutableStateOf<Uri?>(null) }

    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            photoUri = pendingUri
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val (_, uri) = createImageFileUri(context)
            pendingUri = uri
            takePictureLauncher.launch(uri)
        }
    }

    var latitude by remember { mutableStateOf(0.0) }
    var longitude by remember { mutableStateOf(0.0) }
    val coroutineScope = rememberCoroutineScope()

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            coroutineScope.launch {
                val point = getCurrentLocation(context)
                if (point != null) {
                    latitude = point.latitude
                    longitude = point.longitude
                }
            }
        }
    }

    LaunchedEffect(userId) {
        viewModel.setUserId(userId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Signaler un incident", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )
        Spacer(Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = categoryExpanded,
            onExpandedChange = { categoryExpanded = it }
        ) {
            OutlinedTextField(
                value = category,
                onValueChange = {},
                readOnly = true,
                label = { Text("Catégorie") },
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = { categoryExpanded = false }
            ) {
                categories.forEach {
                    DropdownMenuItem(text = { Text(it) }, onClick = {
                        category = it
                        categoryExpanded = false
                    })
                }
            }
        }
        Spacer(Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = prioriteExpanded,
            onExpandedChange = { prioriteExpanded = it }
        ) {
            OutlinedTextField(
                value = priorite,
                onValueChange = {},
                readOnly = true,
                label = { Text("Priorité") },
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = prioriteExpanded,
                onDismissRequest = { prioriteExpanded = false }
            ) {
                priorites.forEach {
                    DropdownMenuItem(text = { Text(it) }, onClick = {
                        priorite = it
                        prioriteExpanded = false
                    })
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        if (photoUri != null) {
            Image(
                painter = rememberAsyncImagePainter(photoUri),
                contentDescription = "Photo de l'incident",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Spacer(Modifier.height(8.dp))
        }

        OutlinedButton(
            onClick = { cameraPermissionLauncher.launch(android.Manifest.permission.CAMERA) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Filled.CameraAlt, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(if (photoUri == null) "Prendre une photo" else "Reprendre la photo")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = { locationPermissionLauncher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (latitude == 0.0 && longitude == 0.0) "Localiser l'incident" else "Position récupérée ✓")
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if (description.isNotBlank()) {
                    viewModel.reportIncident(
                        IncidentEntity(
                            userId = userId,
                            description = description,
                            category = category,
                            priority = priorite,
                            photoPath = photoUri?.toString(),
                            latitude = latitude,
                            longitude = longitude
                        )
                    )
                    description = ""
                    photoUri = null
                    latitude = 0.0
                    longitude = 0.0
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Envoyer le signalement")
        }

        Spacer(Modifier.height(8.dp))
        TextButton(
            onClick = { onNavigateToHistory() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voir mes signalements")
        }
    }
}

@Composable
fun IncidentListScreen(
    userId: String,
    viewModel: IncidentViewModel = hiltViewModel()
) {
    LaunchedEffect(userId) {
        viewModel.setUserId(userId)
    }
    val incidents by viewModel.incidents.collectAsState()

    if (incidents.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Aucun signalement pour le moment.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(incidents) { incident ->
                IncidentCard(incident)
            }
        }
    }
}

@Composable
fun IncidentCard(incident: IncidentEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(incident.category, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(incident.description)
            Spacer(Modifier.height(8.dp))
            AssistChip(onClick = {}, label = { Text(incident.status) })
        }
    }
}