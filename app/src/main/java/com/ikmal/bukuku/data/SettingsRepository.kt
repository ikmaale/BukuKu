package com.ikmal.bukuku.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Satu instance DataStore per aplikasi (harus di level atas file).
private val Context.dataStore by preferencesDataStore(name = "pengaturan")

/** Menyimpan preferensi "Mode tampilan ringkas" agar bertahan setelah aplikasi ditutup. */
class SettingsRepository(private val context: Context) {
    private val kunciModeRingkas = booleanPreferencesKey("mode_ringkas")

    val modeRingkas: Flow<Boolean> =
        context.dataStore.data.map { it[kunciModeRingkas] ?: false }

    suspend fun setModeRingkas(aktif: Boolean) {
        context.dataStore.edit { it[kunciModeRingkas] = aktif }
    }
}
