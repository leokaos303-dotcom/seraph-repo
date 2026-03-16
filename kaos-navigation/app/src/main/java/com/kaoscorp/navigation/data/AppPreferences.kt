package com.kaoscorp.navigation.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "kaos_nav_prefs")

class AppPreferences(private val context: Context) {
    companion object {
        val AGREEMENT_ACCEPTED = booleanPreferencesKey("agreement_accepted")
        val AVOID_TOLLS = booleanPreferencesKey("avoid_tolls")
        val AVOID_HIGHWAYS = booleanPreferencesKey("avoid_highways")
        val VOICE_ENABLED = booleanPreferencesKey("voice_enabled")
        val VOICE_SELECTION = stringPreferencesKey("voice_selection")
        val MAP_THEME = stringPreferencesKey("map_theme")
        val HAZARD_ALERTS = booleanPreferencesKey("hazard_alerts")
    }

    val agreementAccepted: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[AGREEMENT_ACCEPTED] ?: false
    }

    suspend fun acceptAgreement() {
        context.dataStore.edit { it[AGREEMENT_ACCEPTED] = true }
    }

    val avoidTolls: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[AVOID_TOLLS] ?: false
    }

    val avoidHighways: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[AVOID_HIGHWAYS] ?: false
    }

    suspend fun setAvoidTolls(value: Boolean) {
        context.dataStore.edit { it[AVOID_TOLLS] = value }
    }

    suspend fun setAvoidHighways(value: Boolean) {
        context.dataStore.edit { it[AVOID_HIGHWAYS] = value }
    }

    val voiceEnabled: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[VOICE_ENABLED] ?: true
    }

    suspend fun setVoiceEnabled(value: Boolean) {
        context.dataStore.edit { it[VOICE_ENABLED] = value }
    }

    val hazardAlerts: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[HAZARD_ALERTS] ?: true
    }

    suspend fun setHazardAlerts(value: Boolean) {
        context.dataStore.edit { it[HAZARD_ALERTS] = value }
    }
}
