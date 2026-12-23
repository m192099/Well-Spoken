package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BookLibraryCatalog
import com.example.model.WordStatus
import com.example.ui.DashboardData
import com.example.ui.components.AudioPillButton
import com.example.ui.components.EditorialPillTag
import com.example.ui.components.FastDrawableImage
import com.example.ui.components.ImageDecodeBuckets
import com.example.ui.theme.LocalWellspokenColors

private enum class WordbookFilter(val labelRes: Int) {
    UNLOCKED(R.string.wordbook_filter_unlocked),
    ALL(R.string.wordbook_filter_all),
    SAVED(R.string.wordbook_filter_saved),
    MASTERED(R.string.wordbook_filter_mastered),
    CUSTOM(R.string.wordbook_filter_custom)
}

private data class DisplayWordItem(
    val id: String,
    val term: String,
    val phonetic: String,
    val partOfSpeech: String,
    val meaning: String,
    val example: String,
    val sourceLabel: String,
    val levelNumber: Int?,
    val isUnlocked: Boolean,
    val isBookmarked: Boolean,
    val isMastered: Boolean,
    val personalNote: String,
    val isCustom: Boolean,
    val searchBlob: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordbookScreen(
    data: DashboardData,
    isSpeaking: Boolean,
    activeUtteranceKey: String?,
    onSpeak: (String, Boolean, String) -> Unit,
    onToggleBookmark: (String, Boolean, Boolean) -> Unit,
    onUpdateStatus: (String, WordStatus, Boolean) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onAddCustomWord: (String, String, String) -> Unit,
    onDeleteCustomWord: (String) -> Unit,
    onPracticeUnlocked: () -> Unit,
    onPracticeSaved: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var activeFilter by rememberSaveable { mutableStateOf(WordbookFilter.UNLOCKED) }
    var selectedItemId by remember { mutableStateOf<String?>(null) }
    var showAddSheet by remember { mutableStateOf(false) }

    val allItems = remember(data) {
        val storyItems = BookLibraryCatalog.allVocabulary.map { vocab ->
            val progress = data.wordProgress[vocab.id]
            val sourceBook = BookLibraryCatalog.getBook(vocab.bookId)
            val unlocked = vocab.bookId in data.completedBookIds || (progress?.bookmarked == true)
            val sourceLabel = sourceBook?.let { "Lv ${it.levelNumber} · ${it.title}" } ?: "Level ${vocab.levelNumber}"
            DisplayWordItem(
                id = vocab.id,
                term = vocab.word,
                phonetic = vocab.phonetic,
                partOfSpeech = vocab.partOfSpeech,
                meaning = vocab.meaning,
                example = vocab.example,
                sourceLabel = sourceLabel,
                levelNumber = vocab.levelNumber,
                isUnlocked = unlocked,
                isBookmarked = progress?.bookmarked ?: false,
                isMastered = progress?.resolvedStatus() == WordStatus.MASTERED,
                personalNote = progress?.personalNote.orEmpty(),
                isCustom = false,
                searchBlob = "${vocab.word} ${vocab.meaning} $sourceLabel".lowercase()
            )
        }
        val customItems = data.customWords.map { custom ->
            DisplayWordItem(
                id = custom.id,
                term = custom.term,
                phonetic = "Personal word",
                partOfSpeech = "my word",
                meaning = custom.meaning,
                example = custom.exampleSentence.ifBlank { "Added to your personal Wordbook." },
                sourceLabel = "My Wordbook",
                levelNumber = null,
                isUnlocked = true,
                isBookmarked = custom.bookmarked,
                isMastered = custom.mastered,
                personalNote = "",
                isCustom = true,
                searchBlob = "${custom.term} ${custom.meaning} my wordbook".lowercase()
            )
        }
        customItems + storyItems
    }

    val filteredItems = remember(allItems, searchQuery, activeFilter) {
        val q = searchQuery.trim().lowercase()
        allItems.filter { item ->
            val matchesFilter = when (activeFilter) {
                WordbookFilter.UNLOCKED -> item.isUnlocked
                WordbookFilter.ALL -> true
                WordbookFilter.SAVED -> item.isBookmarked
                WordbookFilter.MASTERED -> item.isMastered
                WordbookFilter.CUSTOM -> item.isCustom
            }
            matchesFilter && (q.isEmpty() || item.searchBlob.contains(q))
        }
    }

    val activeDetailItem = remember(allItems, selectedItemId) {
        allItems.firstOrNull { it.id == selectedItemId }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            item(key = "wb_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.wordbook_title),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        val totalStoryWords = remember { BookLibraryCatalog.totalVocabCount() }
                        Text(
                            text = "${data.unlockedWordsCount} / ${"%,d".format(totalStoryWords)} unlocked · ${data.masteredCount} mastered",
                            style = MaterialTheme.typography.bodySmall.copy(fontFeatureSettings = "tnum"),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        onClick = { showAddSheet = true },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("add_custom_word_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = stringResource(R.string.wordbook_add_word),
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.wordbook_add_word),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }

            // Flashcard Practice Action Bar
            item(key = "wb_practice_bar") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onPracticeUnlocked,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 52.dp)
                            .testTag("practice_unlocked_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Style,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Practice Unlocked",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    OutlinedButton(
                        onClick = onPracticeSaved,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = BorderStroke(0.9.dp, extended.borderSubtle),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 52.dp)
                            .testTag("practice_saved_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bookmark,
                            contentDescription = null,
                            tint = extended.gold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.wordbook_practice_saved, data.savedCount),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Sleek Mobbin Pill Search Field
            item(key = "wb_search") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(stringResource(R.string.wordbook_search_hint)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = CircleShape,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = extended.borderSubtle
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("wordbook_search_input")
                )
            }

            // Refined Sapphire Filter Capsules
            item(key = "wb_filters") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(WordbookFilter.entries) { filter ->
                        val selected = activeFilter == filter
                        Surface(
                            onClick = { activeFilter = filter },
                            shape = CircleShape,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = if (selected) null else BorderStroke(0.9.dp, extended.borderSubtle),
                            shadowElevation = if (selected) 3.dp else 0.dp,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("wb_filter_${filter.name.lowercase()}")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = stringResource(filter.labelRes),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (filteredItems.isEmpty()) {
                item(key = "wb_empty") {
                    Surface(
                        shape = RoundedCornerShape(26.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, extended.borderSubtle),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FastDrawableImage(
                                drawableRes = R.drawable.img_empty_wordbook_1797372882278,
                                contentDescription = stringResource(R.string.cd_empty_wordbook),
                                targetWidthPx = ImageDecodeBuckets.THUMB_WIDTH_PX,
                                placeholderColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(136.dp)
                                    .clip(RoundedCornerShape(22.dp))
                            )
                            Text(
                                text = if (activeFilter == WordbookFilter.UNLOCKED) {
                                    "Finish Your First Story to Unlock Words!"
                                } else {
                                    stringResource(R.string.wordbook_empty_title)
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            val formattedTotal = remember { "%,d".format(BookLibraryCatalog.totalVocabCount()) }
                            Text(
                                text = if (activeFilter == WordbookFilter.UNLOCKED) {
                                    "Every completed story unlocks 12 new progressive vocabulary words right here—or tap \"All $formattedTotal\" above to preview the entire word bank."
                                } else {
                                    stringResource(R.string.wordbook_empty_body)
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            if (activeFilter == WordbookFilter.UNLOCKED) {
                                Button(
                                    onClick = { activeFilter = WordbookFilter.ALL },
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("browse_all_400_button")
                                ) {
                                    Text("Preview All $formattedTotal Words")
                                }
                            }
                        }
                    }
                }
            } else {
                items(filteredItems, key = { it.id }) { item ->
                    WordbookEntryCard(
                        item = item,
                        isSpeaking = isSpeaking && activeUtteranceKey == "wb_${item.id}",
                        onSpeak = { onSpeak(item.term, false, "wb_${item.id}") },
                        onToggleBookmark = { onToggleBookmark(item.id, item.isBookmarked, item.isCustom) },
                        onClick = { selectedItemId = item.id }
                    )
                }
            }

            item(key = "wb_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    // Word Detail ModalBottomSheet
    if (activeDetailItem != null) {
        var noteDraft by remember(activeDetailItem.id) { mutableStateOf(activeDetailItem.personalNote) }
        ModalBottomSheet(
            onDismissRequest = { selectedItemId = null },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 10.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        EditorialPillTag(
                            text = activeDetailItem.sourceLabel,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = activeDetailItem.term,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${activeDetailItem.phonetic} · ${activeDetailItem.partOfSpeech}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            onToggleBookmark(
                                activeDetailItem.id,
                                activeDetailItem.isBookmarked,
                                activeDetailItem.isCustom
                            )
                        },
                        modifier = Modifier.testTag("detail_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (activeDetailItem.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = stringResource(R.string.cd_bookmark_word),
                            tint = if (activeDetailItem.isBookmarked) extended.gold else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = activeDetailItem.meaning,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "\"${activeDetailItem.example}\"",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(14.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AudioPillButton(
                        label = stringResource(R.string.study_listen),
                        slow = false,
                        isPlaying = isSpeaking && activeUtteranceKey == "det_${activeDetailItem.id}",
                        onClick = { onSpeak("${activeDetailItem.term}. ${activeDetailItem.example}", false, "det_${activeDetailItem.id}") },
                        modifier = Modifier.weight(1f),
                        testTagName = "detail_listen_button"
                    )
                    AudioPillButton(
                        label = stringResource(R.string.study_listen_slow),
                        slow = true,
                        isPlaying = isSpeaking && activeUtteranceKey == "dets_${activeDetailItem.id}",
                        onClick = { onSpeak(activeDetailItem.term, true, "dets_${activeDetailItem.id}") },
                        modifier = Modifier.weight(1f),
                        testTagName = "detail_slow_button"
                    )
                }

                if (!activeDetailItem.isCustom) {
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        label = { Text(stringResource(R.string.word_detail_note_label)) },
                        placeholder = { Text(stringResource(R.string.word_detail_note_hint)) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSaveNote(activeDetailItem.id, noteDraft) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("save_note_button")
                        ) {
                            Text(stringResource(R.string.word_detail_save_note))
                        }
                        Button(
                            onClick = {
                                val nextStatus = if (activeDetailItem.isMastered) {
                                    WordStatus.LEARNING
                                } else {
                                    WordStatus.MASTERED
                                }
                                onUpdateStatus(activeDetailItem.id, nextStatus, false)
                            },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (activeDetailItem.isMastered) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    extended.mastery
                                }
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("toggle_mastery_button")
                        ) {
                            Text(
                                if (activeDetailItem.isMastered) {
                                    stringResource(R.string.word_detail_mark_learning)
                                } else {
                                    stringResource(R.string.word_detail_mark_mastered)
                                }
                            )
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                onDeleteCustomWord(activeDetailItem.id)
                                selectedItemId = null
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("delete_custom_word_button")
                        ) {
                            Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.word_detail_delete_custom))
                        }
                        Button(
                            onClick = {
                                val nextStatus = if (activeDetailItem.isMastered) {
                                    WordStatus.LEARNING
                                } else {
                                    WordStatus.MASTERED
                                }
                                onUpdateStatus(activeDetailItem.id, nextStatus, true)
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                        ) {
                            Text(
                                if (activeDetailItem.isMastered) {
                                    stringResource(R.string.word_detail_mark_learning)
                                } else {
                                    stringResource(R.string.word_detail_mark_mastered)
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Add Custom Word ModalBottomSheet
    if (showAddSheet) {
        var term by remember { mutableStateOf("") }
        var meaning by remember { mutableStateOf("") }
        var example by remember { mutableStateOf("") }
        var showError by remember { mutableStateOf(false) }

        ModalBottomSheet(
            onDismissRequest = { showAddSheet = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 10.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.add_custom_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                OutlinedTextField(
                    value = term,
                    onValueChange = { term = it; showError = false },
                    label = { Text(stringResource(R.string.add_custom_term_label)) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = meaning,
                    onValueChange = { meaning = it; showError = false },
                    label = { Text(stringResource(R.string.add_custom_meaning_label)) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = example,
                    onValueChange = { example = it },
                    label = { Text(stringResource(R.string.add_custom_example_label)) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                if (showError) {
                    Text(
                        text = stringResource(R.string.add_custom_error_required),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                Button(
                    onClick = {
                        if (term.isBlank() || meaning.isBlank()) {
                            showError = true
                        } else {
                            onAddCustomWord(term.trim(), meaning.trim(), example.trim())
                            showAddSheet = false
                        }
                    },
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("save_custom_word_button")
                ) {
                    Text(stringResource(R.string.add_custom_save))
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun WordbookEntryCard(
    item: DisplayWordItem,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    val extended = LocalWellspokenColors.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.9.dp, extended.borderSubtle),
        shadowElevation = if (extended.isDark) 0.dp else 1.5.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("word_card_${item.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = item.term,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (item.levelNumber != null) {
                        EditorialPillTag(
                            text = "L${item.levelNumber}",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    if (item.isMastered) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Mastered",
                            tint = extended.mastery,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = item.meaning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.sourceLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onSpeak,
                modifier = Modifier.testTag("wb_speak_${item.id}")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = stringResource(R.string.cd_play_audio),
                    tint = if (isSpeaking) extended.gold else MaterialTheme.colorScheme.primary
                )
            }

            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("wb_bookmark_${item.id}")
            ) {
                Icon(
                    imageVector = if (item.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = stringResource(R.string.cd_bookmark_word),
                    tint = if (item.isBookmarked) extended.gold else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
