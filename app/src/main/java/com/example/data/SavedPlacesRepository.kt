package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kashmirPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "kashmir_guide_preferences"
)

class SavedPlacesRepository(private val context: Context) {

    private val savedSiteIdsKey = stringSetPreferencesKey("saved_site_ids")

    val savedSiteIds: Flow<Set<String>> = context.kashmirPrefsDataStore.data.map { prefs ->
        prefs[savedSiteIdsKey] ?: emptySet()
    }

    suspend fun toggleSaved(siteId: String) {
        context.kashmirPrefsDataStore.edit { prefs ->
            val current = prefs[savedSiteIdsKey] ?: emptySet()
            prefs[savedSiteIdsKey] = if (siteId in current) {
                current - siteId
            } else {
                current + siteId
            }
        }
    }
}
