package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BookLibraryCatalog
import com.example.data.LearningRepository
import com.example.data.PreferencesRepository
import com.example.data.SpacedRepetition
import com.example.data.SpeechController
import com.example.model.BookVocabWord
import com.example.model.CustomWordRecord
import com.example.model.GradedBook
import com.example.model.SpeechAccent
import com.example.model.TextSizeMode
import com.example.model.ThemeMode
import com.example.model.UserLearningProfile
import com.example.model.WordProgressRecord
import com.example.model.WordStatus
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardData(
    val profile: UserLearningProfile = UserLearningProfile(),
    val wordProgress: Map<String, WordProgressRecord> = emptyMap(),
    val customWords: List<CustomWordRecord> = emptyList()
) {
    val todayWordsCount: Int
        get() = if (profile.todayEpochDay == LearningRepository.currentEpochDay()) {
            profile.todayWordsCount
        } else {
            0
        }

    val effectiveStreak: Int
        get() {
            val today = LearningRepository.currentEpochDay()
            return if (profile.lastStudyEpochDay == today || profile.lastStudyEpochDay == today - 1L) {
                profile.currentStreak
            } else {
                0
            }
        }

    val completedBookIds: Set<String>
        get() = profile.completedLessonIds.filterTo(mutableSetOf()) { it.startsWith("book_") }

    val completedBooksCount: Int
        get() = completedBookIds.size

    val completedLevelsCount: Int
        get() = BookLibraryCatalog.completedLevelsCount(completedBookIds)

    val unlockedVocabulary: List<BookVocabWord>
        get() {
            val bookmarkedIds = wordProgress.filterValues { it.bookmarked }.keys
            return BookLibraryCatalog.unlockedVocabulary(completedBookIds, bookmarkedIds)
        }

    val unlockedWordsCount: Int
        get() = unlockedVocabulary.size

    val masteredCount: Int
        get() = wordProgress.values.count { it.resolvedStatus() == WordStatus.MASTERED } +
            customWords.count { it.mastered }

    val savedCount: Int
        get() = wordProgress.values.count { it.bookmarked } +
            customWords.count { it.bookmarked }

    /** Book words whose scheduled review time has passed, most overdue first. */
    fun dueBookWords(nowMillis: Long = System.currentTimeMillis()): List<BookVocabWord> =
        BookLibraryCatalog.allVocabulary
            .filter { SpacedRepetition.isDue(wordProgress[it.id]?.dueAtMillis ?: 0L, nowMillis) }
            .sortedBy { wordProgress[it.id]?.dueAtMillis ?: 0L }

    fun dueCustomWords(nowMillis: Long = System.currentTimeMillis()): List<CustomWordRecord> =
        customWords
            .filter { SpacedRepetition.isDue(it.dueAtMillis, nowMillis) }
            .sortedBy { it.dueAtMillis }

    val dueCount: Int
        get() = dueBookWords().size + dueCustomWords().size
}

enum class BookReaderPhase {
    CHAPTERS,
    VOCABULARY,
    QUESTIONS,
    COMPLETE
}

data class BookReaderSessionState(
    val book: GradedBook,
    val phase: BookReaderPhase = BookReaderPhase.CHAPTERS,
    val chapterIndex: Int = 0,
    val questionIndex: Int = 0,
    val selectedOption: Int? = null,
    val correctCount: Int = 0,
    val pdfAnsweredOptions: Map<Int, Int> = emptyMap()
)

enum class StudyPhase {
    FLASHCARDS,
    COMPLETE
}

data class StudyCardItem(
    val id: String,
    val term: String,
    val phonetic: String,
    val partOfSpeech: String,
    val meaning: String,
    val exampleSentence: String,
    val tip: String,
    val isCustomWord: Boolean = false
)

data class StudySessionState(
    val title: String = "",
    val cards: List<StudyCardItem> = emptyList(),
    val phase: StudyPhase = StudyPhase.FLASHCARDS,
    val cardIndex: Int = 0,
    val cardFlipped: Boolean = false,
    val wordsReviewedInSession: Int = 0
)

class LearningViewModel(
    private val repository: LearningRepository,
    private val preferencesRepository: PreferencesRepository,
    val speechController: SpeechController
) : ViewModel() {

    private val _selectedBookLevel = MutableStateFlow(1)
    val selectedBookLevel: StateFlow<Int> = _selectedBookLevel.asStateFlow()

    private val _bookReaderSession = MutableStateFlow<BookReaderSessionState?>(null)
    val bookReaderSession: StateFlow<BookReaderSessionState?> = _bookReaderSession.asStateFlow()

    private val _studySession = MutableStateFlow<StudySessionState?>(null)
    val studySession: StateFlow<StudySessionState?> = _studySession.asStateFlow()

    private val _snackbarMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarMessages: SharedFlow<String> = _snackbarMessages.asSharedFlow()

    val themeMode: StateFlow<ThemeMode> = preferencesRepository.themeMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), ThemeMode.SYSTEM)

    val speechAccent: StateFlow<SpeechAccent> = preferencesRepository.speechAccent
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), SpeechAccent.US)

    val textSizeMode: StateFlow<TextSizeMode> = preferencesRepository.textSizeMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), TextSizeMode.STANDARD)

    val dashboardData: StateFlow<DashboardData> = combine(
        repository.observeProfile(),
        repository.observeWordProgress(),
        repository.observeCustomWords()
    ) { profile, progress, customWords ->
        DashboardData(
            profile = profile,
            wordProgress = progress,
            customWords = customWords
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
        initialValue = DashboardData()
    )

    init {
        viewModelScope.launch {
            speechAccent.collect { accent ->
                speechController.setAccent(accent)
            }
        }
    }

    fun selectBookLevel(levelNumber: Int) {
        _selectedBookLevel.value = levelNumber.coerceIn(1, 10)
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(mode)
        }
    }

    fun setSpeechAccent(accent: SpeechAccent) {
        viewModelScope.launch {
            preferencesRepository.setSpeechAccent(accent)
            speechController.setAccent(accent)
        }
    }

    fun setTextSizeMode(mode: TextSizeMode) {
        viewModelScope.launch {
            preferencesRepository.setTextSizeMode(mode)
            val label = if (mode == TextSizeMode.LARGE) {
                "Large easy-read text enabled"
            } else {
                "Standard text size enabled"
            }
            _snackbarMessages.tryEmit(label)
        }
    }

    fun setDailyGoal(goal: Int) {
        viewModelScope.launch {
            repository.updateDailyGoal(goal)
            _snackbarMessages.tryEmit("Daily goal updated to $goal words")
        }
    }

    fun speak(text: String, slow: Boolean = false, key: String? = null) {
        speechController.speak(text = text, slow = slow, key = key)
    }

    // --- Graded Storybook Reader ---

    fun openBook(book: GradedBook) {
        speechController.stop()
        _selectedBookLevel.value = book.levelNumber
        _bookReaderSession.value = BookReaderSessionState(
            book = book,
            phase = BookReaderPhase.CHAPTERS,
            chapterIndex = 0
        )
    }

    fun closeBookReader() {
        speechController.stop()
        _bookReaderSession.value = null
    }

    fun jumpToBookChapter(chapterIndex: Int) {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        val safeIdx = chapterIndex.coerceIn(0, (current.book.chapters.size - 1).coerceAtLeast(0))
        _bookReaderSession.value = current.copy(
            phase = BookReaderPhase.CHAPTERS,
            chapterIndex = safeIdx,
            selectedOption = null
        )
    }

    fun jumpToBookPhase(phase: BookReaderPhase) {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        _bookReaderSession.value = current.copy(
            phase = phase,
            questionIndex = 0,
            selectedOption = null
        )
    }

    fun nextBookPhase() {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        val lastChapterIdx = (current.book.chapters.size - 1).coerceAtLeast(0)
        when (current.phase) {
            BookReaderPhase.CHAPTERS -> {
                if (current.chapterIndex < lastChapterIdx) {
                    _bookReaderSession.value = current.copy(
                        chapterIndex = current.chapterIndex + 1
                    )
                } else {
                    _bookReaderSession.value = current.copy(
                        phase = BookReaderPhase.VOCABULARY,
                        questionIndex = 0,
                        selectedOption = null
                    )
                }
            }
            BookReaderPhase.VOCABULARY -> {
                _bookReaderSession.value = current.copy(
                    phase = BookReaderPhase.QUESTIONS,
                    questionIndex = 0,
                    selectedOption = null
                )
            }
            BookReaderPhase.QUESTIONS -> {
                _bookReaderSession.value = current.copy(
                    phase = BookReaderPhase.COMPLETE,
                    selectedOption = null
                )
            }
            BookReaderPhase.COMPLETE -> Unit
        }
    }

    fun previousBookPhase() {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        val lastChapterIdx = (current.book.chapters.size - 1).coerceAtLeast(0)
        when (current.phase) {
            BookReaderPhase.CHAPTERS -> {
                if (current.chapterIndex > 0) {
                    _bookReaderSession.value = current.copy(
                        chapterIndex = current.chapterIndex - 1
                    )
                } else {
                    closeBookReader()
                }
            }
            BookReaderPhase.VOCABULARY -> {
                _bookReaderSession.value = current.copy(
                    phase = BookReaderPhase.CHAPTERS,
                    chapterIndex = lastChapterIdx,
                    selectedOption = null
                )
            }
            BookReaderPhase.QUESTIONS -> {
                _bookReaderSession.value = current.copy(
                    phase = BookReaderPhase.VOCABULARY,
                    selectedOption = null
                )
            }
            BookReaderPhase.COMPLETE -> {
                _bookReaderSession.value = current.copy(
                    phase = BookReaderPhase.VOCABULARY,
                    selectedOption = null
                )
            }
        }
    }

    fun selectBookQuestionOption(optionIndex: Int) {
        val current = _bookReaderSession.value ?: return
        if (current.selectedOption != null) return
        val question = current.book.questions.getOrNull(current.questionIndex) ?: return
        val isCorrect = optionIndex == question.correctIndex
        _bookReaderSession.value = current.copy(
            selectedOption = optionIndex,
            correctCount = current.correctCount + if (isCorrect) 1 else 0
        )
    }

    fun advanceBookQuestion() {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        val nextIndex = current.questionIndex + 1
        if (nextIndex < current.book.questions.size) {
            _bookReaderSession.value = current.copy(
                questionIndex = nextIndex,
                selectedOption = null
            )
        } else {
            recordBookCompletion(current.book, current.correctCount)
        }
    }

    fun selectPdfQuestionOption(questionIndex: Int, optionIndex: Int) {
        val current = _bookReaderSession.value ?: return
        if (current.pdfAnsweredOptions.containsKey(questionIndex)) return
        val updated = current.pdfAnsweredOptions + (questionIndex to optionIndex)
        val correctTotal = updated.count { (qIdx, ansIdx) ->
            current.book.questions.getOrNull(qIdx)?.correctIndex == ansIdx
        }
        _bookReaderSession.value = current.copy(
            pdfAnsweredOptions = updated,
            correctCount = correctTotal
        )
    }

    fun completeBookFromPdf() {
        val current = _bookReaderSession.value ?: return
        val correctTotal = current.pdfAnsweredOptions.count { (qIdx, ansIdx) ->
            current.book.questions.getOrNull(qIdx)?.correctIndex == ansIdx
        }
        recordBookCompletion(current.book, correctTotal)
    }

    private fun recordBookCompletion(book: GradedBook, correctCount: Int) {
        val current = _bookReaderSession.value ?: return
        speechController.stop()
        _bookReaderSession.value = current.copy(
            phase = BookReaderPhase.COMPLETE,
            correctCount = correctCount
        )
        viewModelScope.launch {
            repository.recordStudyActivity(
                wordsPracticedDelta = book.vocabulary.size,
                completedLessonId = book.id
            )
            val existingProgress = dashboardData.value.wordProgress
            book.vocabulary.forEach { vocab ->
                val currentStatus = existingProgress[vocab.id]?.resolvedStatus() ?: WordStatus.NEW
                if (currentStatus == WordStatus.NEW) {
                    repository.upsertWordProgress(
                        wordId = vocab.id,
                        status = WordStatus.LEARNING,
                        incrementReview = true
                    )
                }
            }
        }
    }

    fun openNextBookAfter(currentBook: GradedBook) {
        val all = BookLibraryCatalog.books
        val idx = all.indexOfFirst { it.id == currentBook.id }
        val next = if (idx >= 0 && idx + 1 < all.size) all[idx + 1] else all.first()
        openBook(next)
    }

    // --- Wordbook Flashcard Practice ---

    fun startWordbookPractice(data: DashboardData, savedOnly: Boolean) {
        val bookWords = if (savedOnly) {
            BookLibraryCatalog.allVocabulary.filter { data.wordProgress[it.id]?.bookmarked == true }
        } else {
            data.unlockedVocabulary.take(12)
        }
        val bookCards = bookWords.map { it.toStudyCard() }
        val customCards = data.customWords
            .filter { if (savedOnly) it.bookmarked else true }
            .map { it.toStudyCard() }
        val allCards = (bookCards + customCards).take(16)
        if (allCards.isEmpty()) {
            val msg = if (savedOnly) {
                "Bookmark words first to start a saved flashcard review"
            } else {
                "Finish a story first to unlock vocabulary flashcards!"
            }
            _snackbarMessages.tryEmit(msg)
            return
        }
        speechController.stop()
        _studySession.value = StudySessionState(
            title = if (savedOnly) "Saved Words Review" else "Unlocked Vocabulary Practice",
            cards = allCards,
            phase = StudyPhase.FLASHCARDS
        )
    }

    /** Starts a session with only the words whose spaced-repetition review is due, most overdue first. */
    fun startDueReview(data: DashboardData) {
        val now = System.currentTimeMillis()
        val dueBook = data.dueBookWords(now).map { (data.wordProgress[it.id]?.dueAtMillis ?: 0L) to it.toStudyCard() }
        val dueCustom = data.dueCustomWords(now).map { it.dueAtMillis to it.toStudyCard() }
        val cards = (dueBook + dueCustom).sortedBy { it.first }.map { it.second }.take(16)
        if (cards.isEmpty()) {
            _snackbarMessages.tryEmit("Nothing due right now. Come back later!")
            return
        }
        speechController.stop()
        _studySession.value = StudySessionState(
            title = "Review Due",
            cards = cards,
            phase = StudyPhase.FLASHCARDS
        )
    }

    private fun BookVocabWord.toStudyCard(): StudyCardItem {
        val sourceBook = BookLibraryCatalog.getBook(bookId)
        return StudyCardItem(
            id = id,
            term = word,
            phonetic = phonetic,
            partOfSpeech = partOfSpeech,
            meaning = meaning,
            exampleSentence = example,
            tip = sourceBook?.let { "From Level ${it.levelNumber}: ${it.title}" }
                ?: "Level $levelNumber Story Vocabulary",
            isCustomWord = false
        )
    }

    private fun CustomWordRecord.toStudyCard(): StudyCardItem = StudyCardItem(
        id = id,
        term = term,
        phonetic = "Personal note",
        partOfSpeech = "my word",
        meaning = meaning,
        exampleSentence = exampleSentence.ifBlank {
            "Tap Listen to practice saying this word aloud."
        },
        tip = "Saved in your personal Wordbook.",
        isCustomWord = true
    )
    fun closeStudySession() {
        speechController.stop()
        _studySession.value = null
    }

    fun toggleFlashcardFlip() {
        val session = _studySession.value ?: return
        _studySession.value = session.copy(cardFlipped = !session.cardFlipped)
    }

    fun markCurrentCard(mastered: Boolean) {
        val session = _studySession.value ?: return
        val card = session.cards.getOrNull(session.cardIndex) ?: return

        viewModelScope.launch {
            if (card.isCustomWord) {
                repository.recordCustomReview(customWordId = card.id, remembered = mastered)
            } else {
                repository.recordReview(wordId = card.id, remembered = mastered)
            }
            repository.recordStudyActivity(wordsPracticedDelta = 1)
        }

        val nextCardIndex = session.cardIndex + 1
        val reviewed = session.wordsReviewedInSession + 1
        if (nextCardIndex < session.cards.size) {
            _studySession.value = session.copy(
                cardIndex = nextCardIndex,
                cardFlipped = false,
                wordsReviewedInSession = reviewed
            )
        } else {
            _studySession.value = session.copy(
                phase = StudyPhase.COMPLETE,
                wordsReviewedInSession = reviewed
            )
        }
    }

    // --- Wordbook Management ---

    fun toggleBookmark(wordId: String, currentlyBookmarked: Boolean, isCustomWord: Boolean = false) {
        viewModelScope.launch {
            if (isCustomWord) {
                repository.updateCustomWord(
                    customWordId = wordId,
                    bookmarked = !currentlyBookmarked
                )
            } else {
                repository.upsertWordProgress(
                    wordId = wordId,
                    bookmarked = !currentlyBookmarked
                )
            }
        }
    }

    fun updateWordStatus(wordId: String, status: WordStatus, isCustomWord: Boolean = false) {
        viewModelScope.launch {
            if (isCustomWord) {
                repository.updateCustomWord(
                    customWordId = wordId,
                    mastered = status == WordStatus.MASTERED
                )
            } else {
                repository.upsertWordProgress(
                    wordId = wordId,
                    status = status
                )
            }
            val label = if (status == WordStatus.MASTERED) "Marked as mastered" else "Moved to learning"
            _snackbarMessages.tryEmit(label)
        }
    }

    fun savePersonalNote(wordId: String, note: String) {
        viewModelScope.launch {
            repository.upsertWordProgress(
                wordId = wordId,
                personalNote = note
            )
            _snackbarMessages.tryEmit("Memory note saved")
        }
    }

    fun addCustomWord(term: String, meaning: String, example: String) {
        viewModelScope.launch {
            repository.addCustomWord(
                term = term,
                meaning = meaning,
                exampleSentence = example
            )
            _snackbarMessages.tryEmit("Added \"$term\" to Wordbook")
        }
    }

    fun deleteCustomWord(customWordId: String) {
        viewModelScope.launch {
            repository.deleteCustomWord(customWordId)
            _snackbarMessages.tryEmit("Removed word from Wordbook")
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
