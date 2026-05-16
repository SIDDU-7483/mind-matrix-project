package com.grameenlight.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.grameenlight.domain.repository.ThemeRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class ThemeRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ThemeRepository {

    private val darkModeKey = booleanPreferencesKey("dark_mode")

    override fun isDarkMode(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[darkModeKey] ?: false
        }
    }

    override suspend fun toggleTheme() {
        context.dataStore.edit { preferences ->
            val current = preferences[darkModeKey] ?: false
            preferences[darkModeKey] = !current
        }
    }
}
