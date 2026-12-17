package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.SpeechAccent
import com.example.model.TextSizeMode
import com.example.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.wellspokenDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "wellspoken_preferences"
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SPEECH_ACCENT = stringPreferencesKey("speech_accent")
        val TEXT_SIZE_MODE = stringPreferencesKey("text_size_mode")
    }

    val themeMode: Flow<ThemeMode> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> ThemeMode.fromRaw(prefs[Keys.THEME_MODE]) }

    val speechAccent: Flow<SpeechAccent> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> SpeechAccent.fromRaw(prefs[Keys.SPEECH_ACCENT]) }

    val textSizeMode: Flow<TextSizeMode> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> TextSizeMode.fromRaw(prefs[Keys.TEXT_SIZE_MODE]) }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun setSpeechAccent(accent: SpeechAccent) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            prefs[Keys.SPEECH_ACCENT] = accent.name
        }
    }

    suspend fun setTextSizeMode(mode: TextSizeMode) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            prefs[Keys.TEXT_SIZE_MODE] = mode.name
        }
    }
}
