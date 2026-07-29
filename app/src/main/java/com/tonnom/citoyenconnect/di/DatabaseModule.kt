package com.tonnom.citoyenconnect.di

import android.content.Context
import androidx.room.Room
import com.tonnom.citoyenconnect.data.local.AppDatabase
import com.tonnom.citoyenconnect.data.local.dao.CategoryDao
import com.tonnom.citoyenconnect.data.local.dao.IncidentDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "citoyenconnect_db"
        )
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideIncidentDao(database: AppDatabase): IncidentDao =
        database.incidentDao()

    @Provides
    fun provideCategoryDao(database: AppDatabase): CategoryDao =
        database.categoryDao()
}