package com.example.data.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.data.local.dataBase.SyncManagerDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {
    @Provides
    @Singleton
    fun provideSyncManagerDatabase(@ApplicationContext context: Context): SyncManagerDatabase {
        return Room.databaseBuilder(
            context,
            SyncManagerDatabase::class.java,
            "sync_manager_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideWorkSpaceDao(database: SyncManagerDatabase) = database.workSpaceDao

    @Provides
    @Singleton
    fun provideOutBoxDao(database: SyncManagerDatabase) = database.outBoxDao

}