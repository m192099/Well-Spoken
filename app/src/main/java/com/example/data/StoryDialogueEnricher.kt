package com.example.data

import com.example.model.BookChapter
import com.example.model.BookQuestion
import com.example.model.BookVocabWord
import com.example.model.ExerciseType

/**
 * Enriches all 100 graded books across Levels 1–10 with:
 * 1) Lively, level-graded multi-turn dialogues, sensory scene texture, and punchier plot twists.
 * 2) Varied interactive exercises (Story Check, True/False, Fill in the Blank, Word Match,
 *    and Dialogue Reply) grounded directly in each book's real chapters, twists, and 12 words.
 */
internal object StoryDialogueEnricher {

    private val excludedProperNouns = setOf(
        "The", "In", "On", "At", "To", "By", "From", "With", "Without", "For", "Of", "As",
        "But", "And", "Or", "Yet", "So", "Then", "When", "While", "After", "Before", "Because",
        "Although", "Still", "Soon", "Suddenly", "Minutes", "Hours", "Days", "Weeks", "Years",
        "Every", "Each", "All", "Some", "Many", "Few", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine", "Ten", "First", "Second", "Third", "Last", "Next",
        "Today", "Tomorrow", "Yesterday", "Morning", "Evening", "Night", "Dawn", "Dusk", "Noon",
        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday",
        "January", "February", "March", "April", "May", "June", "July", "August",
        "September", "October", "November", "December", "Spring", "Summer", "Autumn", "Winter",
        "Assalamu", "Alaikum", "Wa", "Bismillah", "Alhamdulillah", "SubhanAllah", "MashaAllah",
        "InshaAllah", "JazakAllahu", "BarakAllahu", "Ameen", "Allah", "Islam", "Islamic",
        "Uncle", "Auntie", "Grandma", "Grandmother", "Grandfather", "Mama", "Father", "Mother",
        "Brother", "Sister", "Master", "Doctor", "Captain", "Farmer", "Professor", "Judge",
        "Officer", "Watchman", "Mayor", "Mrs", "Mr", "Ms", "Miss", "Sir", "Madam",
        "Yes", "No", "Oh", "Ah", "Aha", "Whoa", "Hey", "Wait", "Stop", "Look", "Listen",
        "Please", "Thank", "Sorry", "Forgive", "Hold", "Come", "Let", "Just", "Even", "Only",
        "Inside", "Outside", "Beside", "Behind", "Beneath", "Across", "Around", "Along", "Near",
        "Heavy", "Light", "Warm", "Cool", "Cold", "Hot", "Bright", "Dark", "Quiet", "Loud",
        "Fresh", "Clean", "Pure", "True", "Kind", "Good", "Great", "Old", "Young", "Little",
        "Big", "Small", "Tall", "Short", "Long", "Wide", "Deep", "High", "Low", "Fast", "Slow",
        "Back", "Here", "There", "Where", "What", "Who", "Why", "How", "Whose", "Which",
        "Maybe", "Perhaps", "Instead", "Finally", "Quickly", "Quietly", "Softly", "Gently",
        "Carefully", "Slowly", "Firmly", "Warmly", "Happily", "Calmly", "Bravely",
        "Crash", "Splash", "Knock", "Click", "Ring", "Check", "Watch", "Read", "Keep", "Take",
        "Give", "Open", "Close", "Start", "Finish", "Stay", "Walk", "Run", "Step", "Pull",
        "Push", "Lift", "Drop", "Pour", "Drink", "Eat", "Sleep", "Wake", "Work", "Play",
        "Rain", "Snow", "Wind", "Sun", "Moon", "Star", "Sky", "Sea", "River", "Mountain",
        "Village", "Town", "City", "Market", "School", "Library", "Harbor", "Station", "Clinic",
        "House", "Home", "Room", "Door", "Window", "Table", "Chair", "Shelf", "Wall", "Floor",
        "Word", "Words", "Story", "Book", "Books", "Glass", "Gold", "Silver", "Water", "Bread",
        "Tea", "Milk", "Fruit", "Dates", "Saffron", "Salt", "Paper", "Ink", "Wood", "Stone",
        "Nobody", "Everyone", "Someone", "Anyone", "Nothing", "Something", "Everything",
        "This", "That", "These", "Those", "They", "Them", "Their", "He", "His", "Him",
        "She", "Her", "Hers", "We", "Our", "Us", "You", "Your", "It", "Its", "My", "Mine"
    )

    private val namePattern = Regex("""\b([A-Z][a-z]{2,11})\b""")

    private fun extractLeadCharacter(chapters: List<Pair<String, String>>): String {
        val counts = LinkedHashMap<String, Int>()
        chapters.forEach { (_, body) ->
            namePattern.findAll(body).forEach { match ->
                val token = match.groupValues[1]
                if (token !in excludedProperNouns) {
                    counts[token] = (counts[token] ?: 0) + 1
                }
            }
        }
        return counts.entries.maxByOrNull { it.value }?.key ?: "our young friend"
    }

    /**
     * Expands chapters across Levels 1–10 so every chapter has lively dialogue, clear scene
     * momentum, and a richer twist buildup/payoff — without truncating or duplicating existing text.
     */
    fun enrichChapters(
        level: Int,
        number: Int,
        setting: String,
        virtue: String,
        chapters: List<Pair<String, String>>,
        vocab: List<BookVocabWord>
    ): List<BookChapter> {
        val hero = extractLeadCharacter(chapters)
        val lastIdx = chapters.lastIndex
        val seed = level * 13 + number * 7
        val placeLabel = setting.lowercase()

        return chapters.mapIndexed { idx, (heading, rawBody) ->
            val trimmed = rawBody.trim()
            val paragraphs = trimmed.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
            val alreadyRich = if (level <= 5) {
                trimmed.length >= 195 && paragraphs.size >= 3
            } else {
                trimmed.length >= 300 && paragraphs.size >= 3
            }

            val enrichedBody = if (alreadyRich) {
                trimmed
            } else {
                val addition = buildDialogueExpansion(
                    level = level,
                    chapterIdx = idx,
                    lastIdx = lastIdx,
                    hero = hero,
                    placeLabel = placeLabel,
                    virtue = virtue,
                    existingText = trimmed,
                    vocab = vocab,
                    seed = seed + idx * 5
                )
                if (addition.isBlank()) trimmed else "$trimmed\n$addition"
            }

            BookChapter(
                chapterNumber = idx + 1,
                heading = heading,
                body = enrichedBody
            )
        }
    }

    private fun buildDialogueExpansion(
        level: Int,
        chapterIdx: Int,
        lastIdx: Int,
        hero: String,
        placeLabel: String,
        virtue: String,
        existingText: String,
        vocab: List<BookVocabWord>,
        seed: Int
    ): String {
        val tier = when {
            level <= 5 -> 0
            level <= 7 -> 1
            else -> 2
        }
        val lowerExisting = existingText.lowercase()
        val freshVocab = vocab.firstOrNull { it.word.lowercase() !in lowerExisting }
        val vocabWord = freshVocab?.word
        val heroCall = if (hero == "our young friend") "my friend" else hero
        val heroSubject = if (hero == "our young friend") "The young traveler" else hero

        return when {
            // Opening chapter: friendly, concise hook that fits cleanly on one page
            chapterIdx == 0 -> {
                val options = when (tier) {
                    0 -> listOf(
                        "\"Good morning, $heroCall!\" a kind neighbor smiled. \"I think today will bring a nice surprise.\"\n" +
                            "\"Let us stay ready and do good!\" $heroSubject smiled back.",
                        "\"Assalamu Alaikum! You look happy today,\" called a friendly neighbor.\n" +
                            "\"Wa Alaikum Assalam! Every morning is a good time to help,\" $heroSubject replied.",
                        "\"Wait a second, $heroCall,\" a friend said softly. \"Look closely over there!\"\n" +
                            "\"I see it too,\" $heroSubject said. \"Let us go and check!\""
                    )
                    1 -> listOf(
                        "\"Have you noticed how one small detail can change a whole day, $heroCall?\" remarked an elder nearby.\n" +
                            "\"I have a feeling we are about to see that today,\" $heroSubject answered with a calm smile.",
                        "\"Hold on a moment,\" someone asked softly in the $placeLabel. \"Does something look out of place to you?\"\n" +
                            "\"Look closer,\" $heroSubject replied steadily. \"There is always a real story behind the first glance.\"",
                        "\"Are you sure we should get involved, $heroCall?\" asked a cautious friend.\n" +
                            "\"Of course,\" $heroSubject answered calmly. \"Good character begins when we choose to care.\""
                    )
                    else -> listOf(
                        "\"Most people rush past the quiet hinge on which everything turns, $heroCall,\" observed a colleague softly.\n" +
                            "\"Then let us pay close attention,\" $heroSubject replied. \"Truth rarely announces itself loudly at the start.\"",
                        "\"Do you expect this matter to end neatly?\" asked an observer beside the $placeLabel.\n" +
                            "\"Neat endings are easy to promise,\" $heroSubject smiled quietly. \"Fair ones require patience and courage.\"",
                        "\"Watch how everyone reacts before speaking, $heroCall,\" whispered a seasoned friend.\n" +
                            "\"Wise counsel,\" $heroSubject nodded. \"Sometimes the clearest clue hides in what goes unsaid.\""
                    )
                }
                options[Math.floorMod(seed, options.size)]
            }

            // Final chapter: crisp, warm reaction and payoff
            chapterIdx == lastIdx -> {
                val virtueLower = virtue.lowercase()
                val options = when (tier) {
                    0 -> listOf(
                        "Everyone smiled in happy surprise. \"We did not see that coming!\" a friend laughed.\n" +
                            "\"Alhamdulillah,\" $heroSubject smiled warmly. \"Choosing $virtueLower always brings good.\"",
                        "\"What a happy surprise, $heroCall!\" cheered a kind neighbor.\n" +
                            "\"One honest step can change the whole day,\" $heroSubject replied with a grin.",
                        "Warm laughter filled the $placeLabel as everyone felt glad.\n" +
                            "\"Thank you for showing us $virtueLower today!\" a friend said warmly."
                    )
                    1 -> listOf(
                        "\"Wait—so everything we assumed earlier was only half the picture?\" asked a surprised listener.\n" +
                            "\"Exactly,\" $heroSubject laughed warmly. \"Holding on to $virtueLower opened the best twist of all!\"",
                        "\"Now I see why you refused the easy shortcut, $heroCall,\" a friend said with genuine respect.\n" +
                            "\"Alhamdulillah,\" $heroSubject smiled. \"Doing what is right always surprises the heart in the end.\"",
                        "\"Nobody here could have guessed that ending!\" remarked an elder with twinkling eyes.\n" +
                            "\"Truth always steps into the light at the right hour,\" $heroSubject replied softly."
                    )
                    else -> listOf(
                        "\"None of us foresaw how cleanly that hidden thread would tie everything together,\" murmured an onlooker.\n" +
                            "\"That is the quiet strength of $virtueLower,\" $heroSubject replied with calm poise.",
                        "\"Tell me, $heroCall—did you expect this outcome from the start?\" asked a colleague softly.\n" +
                            "\"Not at all,\" $heroSubject smiled. \"I only knew we could not compromise our principles.\"",
                        "\"Anyone can speak about $virtueLower; few live it when the cost feels real,\" remarked a senior witness.\n" +
                            "\"Alhamdulillah,\" $heroSubject answered humbly. \"A clear conscience is the finest ending.\""
                    )
                }
                options[Math.floorMod(seed, options.size)]
            }

            // Penultimate chapter: short suspense turn
            chapterIdx == lastIdx - 1 -> {
                val options = when (tier) {
                    0 -> listOf(
                        "\"Are you sure about this, $heroCall?\" a friend asked softly.\n" +
                            "\"Do not worry,\" $heroSubject answered kindly. \"Doing the right thing is always safe.\"",
                        "\"Wait! Look right there!\" someone whispered softly.\n" +
                            "\"Stay calm,\" $heroSubject nodded. \"Let us do what is right.\""
                    )
                    1 -> listOf(
                        "\"The easier road is right in front of you, $heroCall—why take the hard one?\" whispered a bystander.\n" +
                            "\"Because a shortcut leaves a heavy heart,\" $heroSubject answered clearly.",
                        "\"Wait a minute—are we still missing one last clue?\" murmured a sharp-eyed friend.\n" +
                            "\"We are about to find out,\" $heroSubject said steadily, stepping forward."
                    )
                    else -> listOf(
                        "\"Standing firm right now may cost you more than you expect, $heroCall,\" cautioned an advisor quietly.\n" +
                            "\"Yet surrendering $virtue would cost far more,\" $heroSubject answered without hesitation.",
                        "\"If that detail is true, everything we assumed an hour ago is about to unravel!\" whispered a colleague.\n" +
                            "\"Precisely,\" $heroSubject replied calmly. \"Now let us bring the truth into the open.\""
                    )
                }
                options[Math.floorMod(seed, options.size)]
            }

            // Middle chapters: concise banter and clue check
            else -> {
                val vocabTouch = if (vocabWord != null && tier >= 1) {
                    " The word \"$vocabWord\" stayed clearly in mind."
                } else {
                    ""
                }
                val options = when (tier) {
                    0 -> listOf(
                        "\"What should we do now, $heroCall?\" a friend asked.\n" +
                            "\"Let us stay calm and look closely,\" $heroSubject smiled.",
                        "\"Do you think everything will be okay?\" a quiet voice asked.\n" +
                            "\"InshaAllah, yes,\" $heroSubject answered warmly. \"Kindness always helps.\""
                    )
                    1 -> listOf(
                        "\"Hold on, $heroCall—listen to that for a second,\" whispered a companion in the $placeLabel.\n" +
                            "\"Let us check every fact with care before jumping to conclusions,\" $heroSubject answered.$vocabTouch",
                        "\"Wait—could there be more to this than anyone realized?\" asked a curious voice.\n" +
                            "\"Almost certainly,\" $heroSubject replied calmly. \"Let us look past the surface first.\"$vocabTouch"
                    )
                    else -> listOf(
                        "\"Wait—what if first appearances are misleading everyone, $heroCall?\" asked a thoughtful companion.\n" +
                            "\"That is exactly why we verify before judging,\" $heroSubject replied calmly.$vocabTouch",
                        "\"Isn't there a simpler explanation we could accept and move on?\" asked a weary voice.\n" +
                            "\"Simpler, yes—but not truer,\" $heroSubject answered firmly. \"Let us follow the evidence.\"$vocabTouch"
                    )
                }
                options[Math.floorMod(seed, options.size)]
            }
        }
    }

    /**
     * Combines each book's 3 core Story Check comprehension questions with 4 distinct interactive
     * exercise types (True/False, Fill in the Blank, Word Match, Dialogue Reply) -> 7 varied exercises!
     */
    fun buildVariedExercises(
        level: Int,
        number: Int,
        title: String,
        setting: String,
        virtue: String,
        moral: String,
        vocab: List<BookVocabWord>,
        baseQuestions: List<BookQuestion>,
        levelPool: List<VocabSpec>
    ): List<BookQuestion> {
        val storyChecks = baseQuestions.map { q ->
            q.copy(type = ExerciseType.STORY_CHECK)
        }
        val seed = level * 31 + number * 17

        val trueFalseQ = buildTrueFalseExercise(
            title = title,
            setting = setting,
            virtue = virtue,
            moral = moral,
            baseQuestions = storyChecks,
            seed = seed
        )

        val (fillBlankQ, usedWordForFill) = buildFillInBlankExercise(
            vocab = vocab,
            seed = seed
        )

        val wordMatchQ = buildWordMatchExercise(
            vocab = vocab,
            excludeWord = usedWordForFill,
            levelPool = levelPool,
            seed = seed + 3
        )

        val dialogueQ = buildDialogueReplyExercise(
            level = level,
            setting = setting,
            virtue = virtue,
            seed = seed + 5
        )

        // Interleave styles so every consecutive exercise feels fresh and varied
        val result = mutableListOf<BookQuestion>()
        if (storyChecks.isNotEmpty()) result += storyChecks[0]
        result += trueFalseQ
        result += fillBlankQ
        if (storyChecks.size > 1) result += storyChecks[1]
        result += wordMatchQ
        result += dialogueQ
        if (storyChecks.size > 2) result += storyChecks[2]
        if (storyChecks.size > 3) result.addAll(storyChecks.drop(3))
        return result
    }

    private fun buildTrueFalseExercise(
        title: String,
        setting: String,
        virtue: String,
        moral: String,
        baseQuestions: List<BookQuestion>,
        seed: Int
    ): BookQuestion {
        val makeTrue = (seed % 2 == 0)
        val anchor = baseQuestions.lastOrNull() ?: baseQuestions.firstOrNull()

        return if (makeTrue) {
            val statement = if (anchor != null && anchor.explanation.isNotBlank()) {
                anchor.explanation.trim().let { if (it.endsWith(".")) it else "$it." }
            } else {
                "The story \"$title\" takes place around a ${setting.lowercase()} and teaches ${virtue.lowercase()}."
            }
            BookQuestion(
                prompt = "True or False: Read this statement about \"$title\".",
                contextLine = statement,
                options = listOf("True", "False"),
                correctIndex = 0,
                explanation = "True! $moral",
                type = ExerciseType.TRUE_OR_FALSE
            )
        } else {
            // Craft a clear, factually false statement from a wrong option in the story's own quiz
            val wrongOption = anchor?.options
                ?.withIndex()
                ?.firstOrNull { it.index != anchor.correctIndex }
                ?.value
            val falseStatement = if (anchor != null && !wrongOption.isNullOrBlank()) {
                val cleaned = wrongOption.trim().replaceFirstChar { it.lowercase() }
                    .removeSuffix(".")
                "In the twist of \"$title\", what actually happened was: $cleaned."
            } else {
                "The main lesson of \"$title\" is to rush ahead without caring about ${virtue.lowercase()}."
            }
            val truthNote = anchor?.explanation ?: moral
            BookQuestion(
                prompt = "True or False: Does this really happen in \"$title\"?",
                contextLine = falseStatement,
                options = listOf("True", "False"),
                correctIndex = 1,
                explanation = "False! Actually: $truthNote",
                type = ExerciseType.TRUE_OR_FALSE
            )
        }
    }

    private fun buildFillInBlankExercise(
        vocab: List<BookVocabWord>,
        seed: Int
    ): Pair<BookQuestion, String?> {
        // Prefer an expanded word (indices 4..11) whose example cleanly contains the exact word
        val prioritized = vocab.drop(4) + vocab.take(4)
        var chosen: BookVocabWord? = null
        var blankedSentence: String? = null

        for (i in prioritized.indices) {
            val candidate = prioritized[Math.floorMod(seed + i, prioritized.size)]
            val pattern = Regex("""(?i)\b${Regex.escape(candidate.word)}\b""")
            if (pattern.containsMatchIn(candidate.example)) {
                chosen = candidate
                blankedSentence = pattern.replaceFirst(candidate.example, "______")
                break
            }
        }

        val target = chosen ?: vocab.first()
        val finalSentence = blankedSentence
            ?: "In this story, the word \"______\" means: ${target.meaning.trimEnd('.')}."

        val distractors = vocab
            .filter { !it.word.equals(target.word, ignoreCase = true) }
            .distinctBy { it.word.lowercase() }
            .let { list ->
                if (list.isEmpty()) emptyList()
                else {
                    val start = Math.floorMod(seed, list.size)
                    (0 until minOf(3, list.size)).map { offset ->
                        list[(start + offset) % list.size].word
                    }
                }
            }

        val correctSlot = Math.floorMod(seed, distractors.size + 1)
        val options = distractors.toMutableList().apply { add(correctSlot, target.word) }

        return BookQuestion(
            prompt = "Tap the word that best completes this sentence:",
            contextLine = finalSentence,
            focusWord = target.word,
            options = options,
            correctIndex = correctSlot,
            explanation = "\"${target.word}\" means: ${target.meaning}",
            type = ExerciseType.FILL_IN_BLANK
        ) to target.word
    }

    private fun buildWordMatchExercise(
        vocab: List<BookVocabWord>,
        excludeWord: String?,
        levelPool: List<VocabSpec>,
        seed: Int
    ): BookQuestion {
        val candidates = vocab.filter { !it.word.equals(excludeWord, ignoreCase = true) }
        // Rotate across the expanded words so every book tests a fresh word from the 1,200 bank
        val preferred = candidates.drop(3).ifEmpty { candidates }.ifEmpty { vocab }
        val target = preferred[Math.floorMod(seed, preferred.size)]

        val distractorMeanings = (
            vocab.filter { !it.word.equals(target.word, ignoreCase = true) }.map { it.meaning } +
                levelPool.filter { !it.word.equals(target.word, ignoreCase = true) }.map { it.meaning }
            )
            .map { formatPlainMeaning(it) }
            .distinct()
            .filter { !it.equals(formatPlainMeaning(target.meaning), ignoreCase = true) }

        val chosenDistractors = if (distractorMeanings.isEmpty()) {
            listOf("A quick guess made without checking", "A loud sound in a busy room", "A heavy stone beside a path")
        } else {
            val start = Math.floorMod(seed * 3, distractorMeanings.size)
            (0 until minOf(3, distractorMeanings.size)).map { offset ->
                distractorMeanings[(start + offset) % distractorMeanings.size]
            }
        }

        val targetMeaning = formatPlainMeaning(target.meaning)
        val correctSlot = Math.floorMod(seed + 1, chosenDistractors.size + 1)
        val options = chosenDistractors.toMutableList().apply { add(correctSlot, targetMeaning) }

        return BookQuestion(
            prompt = "Choose the best meaning for this story word:",
            contextLine = target.example,
            focusWord = target.word,
            options = options,
            correctIndex = correctSlot,
            explanation = "\"${target.word}\" means: $targetMeaning",
            type = ExerciseType.WORD_MATCH
        )
    }

    private fun buildDialogueReplyExercise(
        level: Int,
        setting: String,
        virtue: String,
        seed: Int
    ): BookQuestion {
        data class DialogueScenario(
            val spokenLine: String,
            val bestReply: String,
            val distractors: List<String>,
            val explanation: String
        )

        val place = setting.lowercase()
        val virtueLower = virtue.lowercase()

        val scenarios = when {
            level <= 3 -> listOf(
                DialogueScenario(
                    spokenLine = "\"Assalamu Alaikum! I dropped something at the $place. Can you help me look?\"",
                    bestReply = "\"Wa Alaikum Assalam! Of course. Let us look together right now.\"",
                    distractors = listOf(
                        "\"No, I am too busy to talk to you.\"",
                        "\"That is your problem, not mine.\"",
                        "\"I went home yesterday.\""
                    ),
                    explanation = "A warm greeting and kind offer to help is polite, natural English."
                ),
                DialogueScenario(
                    spokenLine = "\"Thank you so much for being fair with me at the $place today!\"",
                    bestReply = "\"You are very welcome! Doing the right thing makes everyone happy.\"",
                    distractors = listOf(
                        "\"Pay me extra money for it then.\"",
                        "\"Do not thank me. Go away now.\"",
                        "\"I forgot where the door is.\""
                    ),
                    explanation = "\"You are very welcome!\" is the warmest, easiest reply to thanks."
                ),
                DialogueScenario(
                    spokenLine = "\"Excuse me, nobody is looking. Should we take the easy shortcut?\"",
                    bestReply = "\"No, let us choose $virtueLower instead. It is always better to be honest.\"",
                    distractors = listOf(
                        "\"Yes, who cares if it is wrong?\"",
                        "\"Stop asking questions and run!\"",
                        "\"The weather is sunny on Tuesday.\""
                    ),
                    explanation = "Saying no politely while choosing honesty sounds confident and kind."
                ),
                DialogueScenario(
                    spokenLine = "\"I am very sorry. I made a mistake earlier at the $place.\"",
                    bestReply = "\"It is okay! Thank you for telling the truth.\"",
                    distractors = listOf(
                        "\"I will stay angry with you forever.\"",
                        "\"Why did you even come here?\"",
                        "\"Please pass the winter umbrella.\""
                    ),
                    explanation = "Accepting an honest apology kindly builds trust and friendship."
                )
            )

            level <= 5 -> listOf(
                DialogueScenario(
                    spokenLine = "\"Wait! Everyone at the $place is blaming him already. Should we blame him too?\"",
                    bestReply = "\"Hold on. Let us check the real facts first before we judge anyone.\"",
                    distractors = listOf(
                        "\"Sure, rumors are fun to repeat.\"",
                        "\"Walk away and let them shout louder.\"",
                        "\"I bought three notebooks this morning.\""
                    ),
                    explanation = "Asking calmly for the facts before judging shows fairness and clear English."
                ),
                DialogueScenario(
                    spokenLine = "\"What a surprise! How did you stay so calm at the $place?\"",
                    bestReply = "\"Alhamdulillah, holding on to $virtueLower kept my mind clear.\"",
                    distractors = listOf(
                        "\"Because I never listen to anybody else.\"",
                        "\"I panicked and hid behind the door.\"",
                        "\"The train leaves at six o'clock.\""
                    ),
                    explanation = "A humble, clear reply keeps the conversation polite and natural."
                ),
                DialogueScenario(
                    spokenLine = "\"You returned this safely even when nobody knew you had it. How can I pay you back?\"",
                    bestReply = "\"No payment is needed. Keeping a trust is simply the right thing to do.\"",
                    distractors = listOf(
                        "\"You owe me double its value right away.\"",
                        "\"Next time I might keep it myself.\"",
                        "\"My bicycle needs new green paint.\""
                    ),
                    explanation = "Politely saying no to a reward for honesty is great everyday etiquette."
                )
            )

            else -> listOf(
                DialogueScenario(
                    spokenLine = "\"If we overlook this small error at the $place, we will finish ahead of schedule. What do you say?\"",
                    bestReply = "\"I appreciate the urgency, yet $virtueLower matters more than a shortcut—let us set it right.\"",
                    distractors = listOf(
                        "\"Perfect, nobody ever checks the final figures anyway.\"",
                        "\"Let someone else take the blame if it surfaces later.\"",
                        "\"Have you admired the cedar arches this season?\""
                    ),
                    explanation = "Acknowledging urgency while firmly defending principle is poised, fluent English."
                ),
                DialogueScenario(
                    spokenLine = "\"Your restraint at the $place prevented a bitter dispute today. That took real discipline.\"",
                    bestReply = "\"Thank you kindly—peace and $virtueLower are always worth a moment of patience.\"",
                    distractors = listOf(
                        "\"Naturally, I am far wiser than everyone in the room.\"",
                        "\"I only kept quiet because I was bored.\"",
                        "\"The archive opens again on Wednesday morning.\""
                    ),
                    explanation = "Accepting praise with grace and humility models eloquent conversational etiquette."
                ),
                DialogueScenario(
                    spokenLine = "\"Wait—are you certain the evidence points away from our first assumption?\"",
                    bestReply = "\"Yes—let us review each verified detail together so our decision is completely fair.\"",
                    distractors = listOf(
                        "\"We have already decided, so new evidence is inconvenient.\"",
                        "\"Stop questioning me and sign the ledger immediately.\"",
                        "\"Perhaps the autumn wind will settle the matter.\""
                    ),
                    explanation = "Inviting collaborative review of verified facts demonstrates clear, persuasive dialogue."
                )
            )
        }

        val scenario = scenarios[Math.floorMod(seed, scenarios.size)]
        val correctSlot = Math.floorMod(seed + 2, scenario.distractors.size + 1)
        val options = scenario.distractors.toMutableList().apply {
            add(correctSlot, scenario.bestReply)
        }

        return BookQuestion(
            prompt = "Complete the conversation — choose the most natural, respectful reply:",
            contextLine = scenario.spokenLine,
            options = options,
            correctIndex = correctSlot,
            explanation = scenario.explanation,
            type = ExerciseType.DIALOGUE_REPLY
        )
    }

    private fun formatPlainMeaning(raw: String): String {
        val trimmed = raw.trim().removeSuffix(".")
        return trimmed.replaceFirstChar { it.uppercase() }
    }
}
