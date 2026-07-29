package com.tonnom.citoyenconnect.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tonnom.citoyenconnect.data.local.dao.CategoryDao
import com.tonnom.citoyenconnect.data.local.dao.IncidentDao
import com.tonnom.citoyenconnect.data.local.entity.CategoryEntity
import com.tonnom.citoyenconnect.data.local.entity.IncidentEntity

@Database(entities = [IncidentEntity::class, CategoryEntity::class], version = 3)
abstract class AppDatabase : RoomDatabase() {
    abstract fun incidentDao(): IncidentDao
    abstract fun categoryDao(): CategoryDao
}