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
import java.util.concurrent.ConcurrentHashMap

class SpeechController(context: Context) {

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeUtteranceKey = MutableStateFlow<String?>(null)
    val activeUtteranceKey: StateFlow<String?> = _activeUtteranceKey.asStateFlow()

    private val _activeSequenceKey = MutableStateFlow<String?>(null)
    val activeSequenceKey: StateFlow<String?> = _activeSequenceKey.asStateFlow()

    private var currentAccent: SpeechAccent = SpeechAccent.US
    private var tts: TextToSpeech? = null
    private var usingDedicatedMaleVoice: Boolean = false

    @Volatile
    private var activeFinalUtteranceId: String? = null
    @Volatile
    private var activeTokenPrefix: String? = null
    private val utteranceToUiKey = ConcurrentHashMap<String, String>()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                applyMaleVoiceForAccent(currentAccent)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        val prefix = activeTokenPrefix
                        if (utteranceId != null && prefix != null && utteranceId.startsWith(prefix)) {
                            utteranceToUiKey[utteranceId]?.let { mappedKey ->
                                _activeUtteranceKey.value = mappedKey
                            }
                            _isSpeaking.value = true
                        } else if (utteranceId == null || utteranceId == activeFinalUtteranceId) {
                            _isSpeaking.value = true
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId == activeFinalUtteranceId) {
                            clearPlaybackState()
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        val prefix = activeTokenPrefix
                        if (utteranceId == activeFinalUtteranceId ||
                            (utteranceId != null && prefix != null && utteranceId.startsWith(prefix))
                        ) {
                            clearPlaybackState()
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        val prefix = activeTokenPrefix
                        if (utteranceId == activeFinalUtteranceId ||
                            (utteranceId != null && prefix != null && utteranceId.startsWith(prefix))
                        ) {
                            clearPlaybackState()
                        }
                    }

                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        val prefix = activeTokenPrefix
                        if (utteranceId == activeFinalUtteranceId ||
                            (utteranceId != null && prefix != null && utteranceId.startsWith(prefix))
                        ) {
                            clearPlaybackState()
                        }
                    }
                })
                _isReady.value = true
            } else {
                Log.w(TAG, "TextToSpeech initialization returned status=$status")
                _isReady.value = false
            }
        }
    }

    private fun clearPlaybackState() {
        activeFinalUtteranceId = null
        activeTokenPrefix = null
        utteranceToUiKey.clear()
        _isSpeaking.value = false
        _activeUtteranceKey.value = null
        _activeSequenceKey.value = null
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

        if (FEMALE_MARKERS.any { marker -> combined.contains(marker) }) {
            return -1
        }

        val hasExplicitMaleMarker = MALE_MARKERS.any { marker -> combined.contains(marker) } ||
            hasStandaloneMaleToken(combined)

        if (!hasExplicitMaleMarker) {
            return 0
        }

        var score = 100
        if (voice.locale?.country.equals(targetCountry, ignoreCase = true)) {
            score += 50
        }
        if (!voice.isNetworkConnectionRequired) {
            score += 40
        }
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
        val resolvedKey = key ?: cleanText
        if (_isSpeaking.value && _activeUtteranceKey.value == resolvedKey && _activeSequenceKey.value == null) {
            stop()
            return
        }
        val engine = tts ?: return
        engine.setSpeechRate(if (slow) SLOW_RATE else NORMAL_RATE)
        engine.setPitch(if (usingDedicatedMaleVoice) 0.94f else 0.72f)

        val chunks = splitIntoSafeChunks(cleanText, MAX_CHUNK_CHARS)
        val token = UUID.randomUUID().toString()
        val finalUtteranceId = "${token}_${chunks.lastIndex}"
        utteranceToUiKey.clear()
        activeTokenPrefix = "${token}_"
        activeFinalUtteranceId = finalUtteranceId
        _activeSequenceKey.value = null
        _activeUtteranceKey.value = resolvedKey
        _isSpeaking.value = true

        chunks.forEachIndexed { index, chunk ->
            val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val chunkId = "${token}_$index"
            utteranceToUiKey[chunkId] = resolvedKey
            val result = engine.speak(chunk, queueMode, null, chunkId)
            if (result == TextToSpeech.ERROR) {
                clearPlaybackState()
                return
            }
        }
    }

    /**
     * Speaks a chapter paragraph-by-paragraph while updating [activeUtteranceKey] live as each
     * paragraph begins, enabling smooth synchronized reading highlight across the chapter.
     */
    fun speakSequence(
        sequenceKey: String,
        segments: List<Pair<String, String>>,
        slow: Boolean = false,
        forceRestart: Boolean = false
    ) {
        val cleanSegments = segments.mapNotNull { (segKey, segText) ->
            val trimmed = segText.trim()
            if (trimmed.isEmpty()) null else segKey to trimmed
        }
        if (cleanSegments.isEmpty() || !_isReady.value) return
        if (!forceRestart && _isSpeaking.value && _activeSequenceKey.value == sequenceKey) {
            stop()
            return
        }
        val engine = tts ?: return
        engine.setSpeechRate(if (slow) SLOW_RATE else NORMAL_RATE)
        engine.setPitch(if (usingDedicatedMaleVoice) 0.94f else 0.72f)

        val token = UUID.randomUUID().toString()
        utteranceToUiKey.clear()
        activeTokenPrefix = "${token}_"
        _activeSequenceKey.value = sequenceKey
        _activeUtteranceKey.value = cleanSegments.first().first
        _isSpeaking.value = true

        val flattened = mutableListOf<Pair<String, String>>()
        cleanSegments.forEach { (segKey, segText) ->
            splitIntoSafeChunks(segText, MAX_CHUNK_CHARS).forEach { chunk ->
                flattened.add(segKey to chunk)
            }
        }
        val finalId = "${token}_${flattened.lastIndex}"
        activeFinalUtteranceId = finalId

        flattened.forEachIndexed { index, (segKey, chunk) ->
            val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val uttId = "${token}_$index"
            utteranceToUiKey[uttId] = segKey
            val result = engine.speak(chunk, queueMode, null, uttId)
            if (result == TextToSpeech.ERROR) {
                clearPlaybackState()
                return
            }
        }
    }

    private fun splitIntoSafeChunks(text: String, maxChars: Int): List<String> {
        if (text.length <= maxChars) return listOf(text)
        val chunks = mutableListOf<String>()
        var start = 0
        while (start < text.length) {
            val end = (start + maxChars).coerceAtMost(text.length)
            if (end == text.length) {
                chunks.add(text.substring(start).trim())
                break
            }
            val periodSplit = text.lastIndexOf('.', end - 1).takeIf { it > start + maxChars / 2 }
            val spaceSplit = text.lastIndexOf(' ', end - 1).takeIf { it > start }
            val cutExclusive = when {
                periodSplit != null -> (periodSplit + 1).coerceAtMost(text.length)
                spaceSplit != null -> (spaceSplit + 1).coerceAtMost(text.length)
                else -> end
            }
            chunks.add(text.substring(start, cutExclusive).trim())
            start = cutExclusive
        }
        return chunks.filter { it.isNotEmpty() }
    }

    fun stop() {
        tts?.stop()
        clearPlaybackState()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        _isReady.value = false
        clearPlaybackState()
    }

    private companion object {
        const val TAG = "SpeechController"
        const val MAX_CHUNK_CHARS = 3200
        const val NORMAL_RATE = 0.96f
        const val SLOW_RATE = 0.74f

        val MALE_MARKERS = listOf(
            "-tpd", "-iom", "-iob", "-iol", "-gbd", "-rjs", "-aud", "-aub",
            "gender=male", "voice_male", "daniel", "oliver", "arthur",
            "brian", "james", "david", "matthew", "george", "ryan", "chris"
        )

        val FEMALE_MARKERS = listOf(
            "female", "-sfg", "-tpc", "-tpf", "-iog", "-gba", "-gbc", "-gbg",
            "-fis", "samantha", "karen", "alice", "emma", "sarah", "victoria"
        )
    }
}
