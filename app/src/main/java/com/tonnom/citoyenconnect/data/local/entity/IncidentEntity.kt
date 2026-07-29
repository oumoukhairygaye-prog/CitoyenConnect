package com.tonnom.citoyenconnect.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "incidents")
data class IncidentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val description: String,
    val category: String,
    val priority: String,
    val photoPath: String?,
    val latitude: Double,
    val longitude: Double,
    val status: String = "RECU",
    val assignedService: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)