package com.tonnom.citoyenconnect.data
import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.tonnom.citoyenconnect.data.local.dao.IncidentDao
import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val dao: IncidentDao,
    private val api: IncidentApiService
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val unsynced = dao.getUnsyncedIncidents()
            for (incident in unsynced) {
                try {
                    api.createIncident(incident.toDto())
                    dao.update(incident.copy(isSynced = true))
                } catch (e: Exception) {
                    // Cet incident échoue, on continue avec les autres,
                    // il sera retenté à la prochaine synchronisation.
                }
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}