package com.tonnom.citoyenconnect.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonnom.citoyenconnect.data.repository.IncidentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class IncidentStats(
    val total: Int = 0,
    val byStatus: Map<String, Int> = emptyMap(),
    val byCategory: Map<String, Int> = emptyMap()
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    repository: IncidentRepository
) : ViewModel() {

    val stats: StateFlow<IncidentStats> = repository
        .getAllIncidents()
        .map { incidents ->
            IncidentStats(
                total = incidents.size,
                byStatus = incidents.groupingBy { it.status }.eachCount(),
                byCategory = incidents.groupingBy { it.category }.eachCount()
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), IncidentStats())
}

