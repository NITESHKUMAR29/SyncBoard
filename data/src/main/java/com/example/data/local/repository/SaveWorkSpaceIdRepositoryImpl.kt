package com.example.data.local.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.repository.SaveWorkSpaceIdRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(
    name = "work_space_id"
)

class SaveWorkSpaceIdRepositoryImpl @Inject constructor(@ApplicationContext private val context: Context) :
    SaveWorkSpaceIdRepository {

    companion object {
        private val WORK_SPACE_ID =
            stringPreferencesKey("work_space_id")
    }

    override suspend fun saveWorkSpaceId(workSpaceId: String) {
        context.dataStore.edit { preferences ->
            preferences[WORK_SPACE_ID] = workSpaceId
        }
    }

    override suspend fun getWorkSpaceId(): String? {
        val preferences = context.dataStore.data.first()
        return preferences[WORK_SPACE_ID]

    }
}