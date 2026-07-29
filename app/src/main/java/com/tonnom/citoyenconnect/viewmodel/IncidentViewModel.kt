package com.tonnom.citoyenconnect.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.data.repository.IncidentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IncidentViewModel @Inject constructor(
    private val repository: IncidentRepository
) : ViewModel() {

    // A définir juste après le login (ex: dans l'écran d'accueil, via setUserId)
    private val userId = MutableStateFlow<String?>(null)

    val incidents: StateFlow<List<IncidentEntity>> = userId
        .flatMapLatest { id ->
            if (id == null) MutableStateFlow(emptyList())
            else repository.getUserIncidents(id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setUserId(id: String) {
        userId.value = id
    }

    fun reportIncident(incident: IncidentEntity) {
        viewModelScope.launch {
            repository.reportIncident(incident)
        }
    }
}
