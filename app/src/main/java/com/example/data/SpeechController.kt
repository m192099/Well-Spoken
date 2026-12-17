package com.example.data

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import com.example.model.SpeechAccent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class SpeechController(context: Context) {

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeUtteranceKey = MutableStateFlow<String?>(null)
    val activeUtteranceKey: StateFlow<String?> = _activeUtteranceKey.asStateFlow()

    private var currentAccent: SpeechAccent = SpeechAccent.US
    private var tts: TextToSpeech? = null
    private var usingDedicatedMaleVoice: Boolean = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                applyMaleVoiceForAccent(currentAccent)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                        _activeUtteranceKey.value = null
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _activeUtteranceKey.value = null
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                        _activeUtteranceKey.value = null
                    }
                })
                _isReady.value = true
            } else {
                Log.w(TAG, "TextToSpeech initialization returned status=$status")
                _isReady.value = false
            }
        }
    }

    fun setAccent(accent: SpeechAccent) {
        currentAccent = accent
        if (_isReady.value) {
            applyMaleVoiceForAccent(accent)
        }
    }

    private fun applyMaleVoiceForAccent(accent: SpeechAccent) {
        val engine = tts ?: return
        val targetLocale = when (accent) {
            SpeechAccent.US -> Locale.US
            SpeechAccent.UK -> Locale.UK
        }

        val langResult = engine.setLanguage(targetLocale)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.ENGLISH)
        }

        val maleVoice = selectBestMaleVoice(engine, targetLocale)
        if (maleVoice != null) {
            val voiceResult = runCatching { engine.setVoice(maleVoice) }.getOrDefault(TextToSpeech.ERROR)
            usingDedicatedMaleVoice = voiceResult == TextToSpeech.SUCCESS
        } else {
            usingDedicatedMaleVoice = false
        }
    }

    private fun selectBestMaleVoice(engine: TextToSpeech, targetLocale: Locale): Voice? {
        val voices = runCatching { engine.voices }.getOrNull().orEmpty()
        if (voices.isEmpty()) return null

        val englishVoices = voices.filter { voice ->
            voice.locale?.language.equals("en", ignoreCase = true)
        }
        if (englishVoices.isEmpty()) return null

        val targetCountry = targetLocale.country
        val scored = englishVoices.mapNotNull { voice ->
            val score = scoreMaleVoice(voice, targetCountry)
            if (score > 0) voice to score else null
        }

        return scored.maxByOrNull { it.second }?.first
    }

    private fun scoreMaleVoice(voice: Voice, targetCountry: String): Int {
        val name = voice.name.lowercase(Locale.ROOT)
        val features = runCatching { voice.features }.getOrNull().orEmpty()
            .joinToString(" ")
            .lowercase(Locale.ROOT)
        val combined = "$name $features"

        // Reject known female markers explicitly
        if (FEMALE_MARKERS.any { marker -> combined.contains(marker) }) {
            return -1
        }

        val hasExplicitMaleMarker = MALE_MARKERS.any { marker -> combined.contains(marker) } ||
            hasStandaloneMaleToken(combined)

        if (!hasExplicitMaleMarker) {
            return 0
        }

        var score = 100
        // Strongly prefer matching US or UK accent
        if (voice.locale?.country.equals(targetCountry, ignoreCase = true)) {
            score += 50
        }
        // Prefer offline / local voices so playback is instant with zero network latency
        if (!voice.isNetworkConnectionRequired) {
            score += 40
        }
        // Prefer higher TTS quality ratings
        if (voice.quality >= Voice.QUALITY_HIGH) {
            score += 20
        } else if (voice.quality >= Voice.QUALITY_NORMAL) {
            score += 10
        }
        return score
    }

    private fun hasStandaloneMaleToken(text: String): Boolean {
        val tokens = text.split('-', '_', '#', ' ', '.', '=')
        return tokens.any { token ->
            token == "male" || token == "man" || token == "guy"
        }
    }

    fun speak(text: String, slow: Boolean = false, key: String? = null) {
        val cleanText = text.trim()
        if (cleanText.isEmpty() || !_isReady.value) return
        val engine = tts ?: return
        applyMaleVoiceForAccent(currentAccent)
        engine.setSpeechRate(if (slow) 0.72f else 0.96f)
        // Use natural warm pitch for native male voices, or deep male fallback pitch
        // if the device only ships a default female voice.
        engine.setPitch(if (usingDedicatedMaleVoice) 0.94f else 0.72f)
        _activeUtteranceKey.value = key ?: cleanText
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
        _activeUtteranceKey.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        _isReady.value = false
        _isSpeaking.value = false
        _activeUtteranceKey.value = null
    }

    private companion object {
        const val TAG = "SpeechController"

        // Known Google TTS / Android / Samsung male voice identifiers
        val MALE_MARKERS = listOf(
            "-tpd", "-iom", "-iob", "-iol", "-gbd", "-rjs", "-aud", "-aub",
            "gender=male", "voice_male", "daniel", "oliver", "arthur",
            "brian", "james", "david", "matthew", "george", "ryan", "chris"
        )

        // Known Google TTS / Android female voice identifiers to skip
        val FEMALE_MARKERS = listOf(
            "female", "-sfg", "-tpc", "-tpf", "-iog", "-gba", "-gbc", "-gbg",
            "-fis", "samantha", "karen", "alice", "emma", "sarah", "victoria"
        )
    }
}
