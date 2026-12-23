package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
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
        val LAST_OPENED_BOOK_ID = stringPreferencesKey("last_opened_book_id")
        val BOOK_READING_SLIDES = stringPreferencesKey("book_reading_slides")
        val SLOW_SPEECH_MODE = booleanPreferencesKey("slow_speech_mode")
    }

    val themeMode: Flow<ThemeMode> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> ThemeMode.fromRaw(prefs[Keys.THEME_MODE]) }

    val speechAccent: Flow<SpeechAccent> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> SpeechAccent.fromRaw(prefs[Keys.SPEECH_ACCENT]) }

    val textSizeMode: Flow<TextSizeMode> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> TextSizeMode.fromRaw(prefs[Keys.TEXT_SIZE_MODE]) }

    val lastOpenedBookId: Flow<String?> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> prefs[Keys.LAST_OPENED_BOOK_ID]?.takeIf { it.isNotBlank() } }

    val bookReadingSlides: Flow<Map<String, Int>> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> parseReadingSlides(prefs[Keys.BOOK_READING_SLIDES]) }

    val slowSpeechMode: Flow<Boolean> = context.applicationContext.wellspokenDataStore.data
        .map { prefs -> prefs[Keys.SLOW_SPEECH_MODE] ?: false }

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

    suspend fun setSlowSpeechMode(slow: Boolean) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            prefs[Keys.SLOW_SPEECH_MODE] = slow
        }
    }

    suspend fun saveBookReadingSlide(bookId: String, slideIndex: Int) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            val current = parseReadingSlides(prefs[Keys.BOOK_READING_SLIDES]).toMutableMap()
            if (slideIndex > 0) {
                current[bookId] = slideIndex
                prefs[Keys.LAST_OPENED_BOOK_ID] = bookId
            } else {
                current.remove(bookId)
            }
            prefs[Keys.BOOK_READING_SLIDES] = serializeReadingSlides(current)
        }
    }

    suspend fun clearBookReadingSlide(bookId: String) {
        context.applicationContext.wellspokenDataStore.edit { prefs ->
            val current = parseReadingSlides(prefs[Keys.BOOK_READING_SLIDES]).toMutableMap()
            current.remove(bookId)
            prefs[Keys.BOOK_READING_SLIDES] = serializeReadingSlides(current)
            if (prefs[Keys.LAST_OPENED_BOOK_ID] == bookId) {
                prefs.remove(Keys.LAST_OPENED_BOOK_ID)
            }
        }
    }

    private fun parseReadingSlides(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return buildMap {
            raw.split('|').forEach { entry ->
                val sep = entry.indexOf('=')
                if (sep > 0 && sep < entry.lastIndex) {
                    val id = entry.substring(0, sep)
                    val slide = entry.substring(sep + 1).toIntOrNull()
                    if (slide != null && slide > 0) {
                        put(id, slide)
                    }
                }
            }
        }
    }

    private fun serializeReadingSlides(map: Map<String, Int>): String =
        map.entries.joinToString("|") { (k, v) -> "$k=$v" }
}
