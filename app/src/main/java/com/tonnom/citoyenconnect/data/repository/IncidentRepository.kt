package com.tonnom.citoyenconnect.data.repository

import com.tonnom.citoyenconnect.data.toDto
import com.tonnom.citoyenconnect.data.local.dao.IncidentDao
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IncidentRepository @Inject constructor(
    private val dao: IncidentDao,
    private val api: IncidentApiService
) {
    fun getUserIncidents(userId: String): Flow<List<IncidentEntity>> =
        dao.getIncidentsByUser(userId)

    suspend fun reportIncident(incident: IncidentEntity) {
        dao.insert(incident)
        try {
            api.createIncident(incident.toDto())
        } catch (e: Exception) {
            // pas de réseau -> restera isSynced = false, sync plus tard
        }
    }

    fun getAllIncidents(): Flow<List<IncidentEntity>> = dao.getAllIncidents()

    suspend fun changeStatus(incidentId: Long, status: String) {
        dao.updateStatus(incidentId, status)
        try {
            api.updateStatus(incidentId, mapOf("status" to status))
        } catch (e: Exception) {
            // pas de réseau -> la mise à jour restera locale pour l'instant
        }
    }

    suspend fun assignService(incidentId: Long, service: String) {
        dao.updateAssignedService(incidentId, service)
    }
}