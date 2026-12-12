package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.prankDataStore: DataStore<Preferences> by preferencesDataStore(name = "prankbox_prefs")

class PrankRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    private object Keys {
        val LOGS_JSON = stringPreferencesKey("prank_logs_json")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    }

    val logsFlow: Flow<List<PrankLogEntry>> = context.prankDataStore.data.map { prefs ->
        val raw = prefs[Keys.LOGS_JSON] ?: return@map emptyList()
        runCatching { json.decodeFromString<List<PrankLogEntry>>(raw) }.getOrDefault(emptyList())
    }

    val hapticsEnabledFlow: Flow<Boolean> = context.prankDataStore.data.map { prefs ->
        prefs[Keys.HAPTICS_ENABLED] ?: true
    }

    val soundEnabledFlow: Flow<Boolean> = context.prankDataStore.data.map { prefs ->
        prefs[Keys.SOUND_ENABLED] ?: true
    }

    suspend fun addLog(entry: PrankLogEntry) {
        context.prankDataStore.edit { prefs ->
            val existing = prefs[Keys.LOGS_JSON]?.let { raw ->
                runCatching { json.decodeFromString<List<PrankLogEntry>>(raw) }.getOrDefault(emptyList())
            } ?: emptyList()
            val updated = (listOf(entry) + existing).take(40)
            prefs[Keys.LOGS_JSON] = json.encodeToString(updated)
        }
    }

    suspend fun clearLogs() {
        context.prankDataStore.edit { prefs ->
            prefs.remove(Keys.LOGS_JSON)
        }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.prankDataStore.edit { prefs ->
            prefs[Keys.HAPTICS_ENABLED] = enabled
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.prankDataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }
}
