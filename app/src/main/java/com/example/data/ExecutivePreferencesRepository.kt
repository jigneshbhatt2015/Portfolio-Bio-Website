package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.executiveDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "executive_preferences"
)

class ExecutivePreferencesRepository(private val context: Context) {

    private object Keys {
        val DARK_THEME = booleanPreferencesKey("jb_dark_theme")
        val SAVED_TESTIMONIALS = stringSetPreferencesKey("jb_saved_testimonials")
    }

    val isDarkTheme: Flow<Boolean> = context.executiveDataStore.data.map { preferences ->
        preferences[Keys.DARK_THEME] ?: false
    }

    val savedTestimonialIds: Flow<Set<String>> = context.executiveDataStore.data.map { preferences ->
        preferences[Keys.SAVED_TESTIMONIALS] ?: emptySet()
    }

    suspend fun setDarkTheme(isDark: Boolean) {
        context.executiveDataStore.edit { preferences ->
            preferences[Keys.DARK_THEME] = isDark
        }
    }

    suspend fun toggleSavedTestimonial(id: String) {
        context.executiveDataStore.edit { preferences ->
            val current = preferences[Keys.SAVED_TESTIMONIALS] ?: emptySet()
            preferences[Keys.SAVED_TESTIMONIALS] = if (id in current) {
                current - id
            } else {
                current + id
            }
        }
    }
}
