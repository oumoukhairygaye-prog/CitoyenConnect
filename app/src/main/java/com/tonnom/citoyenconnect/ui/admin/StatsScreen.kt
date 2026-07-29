package com.tonnom.citoyenconnect.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tonnom.citoyenconnect.viewmodel.StatsViewModel

@Composable
fun StatsScreen(
    viewModel: StatsViewModel = hiltViewModel()
) {
    val stats by viewModel.stats.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Statistiques", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Total des incidents", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text("${stats.total}", style = MaterialTheme.typography.titleLarge)
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Par statut", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        stats.byStatus.forEach { (status, count) ->
            StatRow(label = status, value = count)
        }

        Spacer(Modifier.height(16.dp))
        Text("Par catégorie", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        stats.byCategory.forEach { (category, count) ->
            StatRow(label = category, value = count)
        }
    }
}

@Composable
fun StatRow(label: String, value: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text("$value", style = MaterialTheme.typography.titleMedium)
    }
}

