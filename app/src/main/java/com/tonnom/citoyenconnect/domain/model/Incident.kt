package com.tonnom.citoyenconnect.domain.model

data class Incident(
    val id: Long,
    val userId: String,
    val description: String,
    val category: String,
    val priority: String,
    val photoPath: String?,
    val latitude: Double,
    val longitude: Double,
    val status: String,
    val createdAt: Long
)
