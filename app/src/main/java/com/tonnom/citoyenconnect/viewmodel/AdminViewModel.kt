package com.tonnom.citoyenconnect.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.data.repository.IncidentRepository
import com.tonnom.citoyenconnect.data.showNotification
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val repository: IncidentRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    val allIncidents: StateFlow<List<IncidentEntity>> = repository
        .getAllIncidents()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun changeStatus(incidentId: Long, status: String) {
        viewModelScope.launch {
            repository.changeStatus(incidentId, status)
            showNotification(
                context,
                "Signalement mis à jour",
                "Le statut de votre signalement est passé à : $status"
            )
        }
    }

    fun assignService(incidentId: Long, service: String) {
        viewModelScope.launch {
            repository.assignService(incidentId, service)
        }
    }
}