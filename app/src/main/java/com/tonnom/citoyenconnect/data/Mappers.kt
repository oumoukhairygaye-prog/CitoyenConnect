package com.tonnom.citoyenconnect.data

import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity
import com.tonnom.citoyenconnect.data.remote.dto.IncidentDto

fun IncidentEntity.toDto(): IncidentDto = IncidentDto(
    id = if (id == 0L) null else id,
    userId = userId,
    description = description,
    category = category,
    priority = priority,
    photoUrl = photoPath,
    latitude = latitude,
    longitude = longitude,
    status = status
)

fun IncidentDto.toEntity(isSynced: Boolean = true): IncidentEntity = IncidentEntity(
    id = id ?: 0,
    userId = userId,
    description = description,
    category = category,
    priority = priority,
    photoPath = photoUrl,
    latitude = latitude,
    longitude = longitude,
    status = status,
    isSynced = isSynced
)
