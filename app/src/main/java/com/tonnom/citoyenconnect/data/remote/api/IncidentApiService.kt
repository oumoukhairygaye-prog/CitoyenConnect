package com.tonnom.citoyenconnect.data.remote.api

import com.tonnom.citoyenconnect.data.remote.dto.IncidentDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface IncidentApiService {
    @GET("incidents")
    suspend fun getIncidents(): List<IncidentDto>

    @POST("incidents")
    suspend fun createIncident(@Body incident: IncidentDto): IncidentDto

    @PATCH("incidents/{id}")
    suspend fun updateStatus(@Path("id") id: Long, @Body status: Map<String, String>): IncidentDto
}
