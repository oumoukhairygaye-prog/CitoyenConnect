package com.tonnom.citoyenconnect.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IncidentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(incident: IncidentEntity): Long

    @Query("SELECT * FROM incidents WHERE userId = :userId ORDER BY createdAt DESC")
    fun getIncidentsByUser(userId: String): Flow<List<IncidentEntity>>

    @Query("SELECT * FROM incidents WHERE isSynced = 0")
    suspend fun getUnsyncedIncidents(): List<IncidentEntity>

    @Query("SELECT * FROM incidents ORDER BY createdAt DESC")
    fun getAllIncidents(): Flow<List<IncidentEntity>>

    @Query("UPDATE incidents SET status = :status WHERE id = :incidentId")
    suspend fun updateStatus(incidentId: Long, status: String)

    @Query("UPDATE incidents SET assignedService = :service WHERE id = :incidentId")
    suspend fun updateAssignedService(incidentId: Long, service: String)

    @Update
    suspend fun update(incident: IncidentEntity)
}