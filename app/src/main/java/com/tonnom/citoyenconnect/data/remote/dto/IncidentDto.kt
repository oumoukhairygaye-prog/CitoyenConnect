package com.tonnom.citoyenconnect.data.remote.dto

data class IncidentDto(
    val id: Long?,
    val userId: String,
    val description: String,
    val category: String,
    val priority: String,
    val photoUrl: String?,
    val latitude: Double,
    val longitude: Double,
    val status: String
)
