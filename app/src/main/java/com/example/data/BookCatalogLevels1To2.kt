package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

internal object BookCatalogLevels1To2 {

    val books: List<GradedBook> = listOf(
        // ==================== LEVEL 1 (250 Headwords — 5 Simple Chapters Each) ====================
        createBook(
            level = 1, number = 1,
            title = "The Extra Coin",
            setting = "Village Bakery",
            virtue = "Honesty",
            teaser = "Omar finds one shiny extra coin in his pocket after buying warm bread.",
            chapters = listOf(
                "Morning at the Bakery" to
                    "Early in the morning, Omar steps into the warm village bakery. The sweet smell of fresh bread fills the air.\n" +
                    "\"Assalamu Alaikum, Uncle! I would like two warm loaves, please,\" Omar says with a bright smile.",
                "Warm Bread and Change" to
                    "\"Wa Alaikum Assalam, Omar!\" replies the baker cheerfully. \"Fresh from the oven just for you. Here are your two loaves and your change.\"\n" +
                    "\"JazakAllahu khayran, Uncle! Have a blessed morning,\" says Omar, slipping the coins into his pocket.",
                "The Shiny Gold Coin" to
                    "Back in his clean kitchen, Omar pours the change onto the wooden table to count it. One shiny gold coin sits among the silver!\n" +
                    "\"Whoa, Omar! Is that gold?\" asks his friend Rami. \"Keep it! Nobody will ever know.\"",
                "Choosing What Is Right" to
                    "Omar looks at the bright coin and shakes his head gently. \"No, Rami. Even if Uncle does not notice, Allah sees every honest deed.\"\n" +
                    "\"You are right, Omar,\" Rami admits softly. \"Let us run back before the bakery gets busy!\"",
                "The Family Treasure" to
                    "Omar hurries back and opens his palm across the counter. \"Assalamu Alaikum again, Uncle! This gold coin slipped into my change by mistake.\"\n" +
                    "Warm tears shine in the baker's eyes. \"SubhanAllah! That is my late father's special coin! BarakAllahu feek, my son—your honest heart saved my greatest family treasure!\""
            ),
            moral = "Truthfulness and returning what belongs to others bring peace to the heart and barakah in life.",
            vocab = listOf(
                VocabSpec("bakery", "/ˈbeɪ.kər.i/", "noun", "A small shop where fresh bread and cakes are baked.", "The bakery smells like warm bread every morning."),
                VocabSpec("change", "/tʃeɪndʒ/", "noun", "The extra money given back after you pay.", "Always count your change carefully."),
                VocabSpec("honest", "/ˈɒn.ɪst/", "adjective", "Always telling the truth and never cheating.", "An honest person returns lost things right away."),
                VocabSpec("treasure", "/ˈtreʒ.ər/", "noun", "Something very valuable or deeply special.", "A truthful heart is a greater treasure than gold.")
            ),
            questions = listOf(
                BookQuestion("What did Omar find when he counted his money at home?", listOf("A torn note", "An extra gold coin", "A silver key", "A small ring"), 1, "Omar found an extra gold coin mixed into his change."),
                BookQuestion("Why did Omar return to the bakery?", listOf("He forgot his bread", "He wanted to buy cake", "He wanted to return the coin honestly", "His mother sent him for milk"), 2, "Omar chose honesty because returning someone's money is right even when nobody sees."),
                BookQuestion("What was the surprise at the end?", listOf("The coin was fake", "It was the baker's special family coin", "The shop was closed", "The baker gave him a job"), 1, "The coin was the baker's treasured family coin that slipped into the till by mistake.")
            )
        ),
        createBook(
            level = 1, number = 2,
            title = "Clean Hands, Bright Smile",
            setting = "School Courtyard",
            virtue = "Cleanliness",
            teaser = "Why did the school garden suddenly shine before the big visitor arrived?",
            chapters = listOf(
                "A Fresh Morning" to
                    "Every morning, Bilal washes his hands and face with cool water, brushes his teeth, and puts on a neat white shirt.\n" +
                    "\"Ready for school, Bilal?\" calls his mother. \"Yes, Mama! Assalamu Alaikum!\"",
                "Leaves in the Courtyard" to
                    "One windy morning, dry leaves and loose paper scatter across the school courtyard.\n" +
                    "\"Look at this mess, Bilal!\" says his friend Karim, stepping over the paper. \"Come on, let us hurry inside before the bell rings.\"",
                "Picking Up the Broom" to
                    "\"Wait, Karim—we still have ten minutes,\" Bilal replies kindly. \"Let us leave our school steps neat and clean.\"\n" +
                    "Bilal sets down his blue bag, grabs a wooden broom from the porch, and begins sweeping the stone steps.",
                "Helping Hands Join In" to
                    "\"Assalamu Alaikum, Bilal! Why are you sweeping before class?\" asks young Tariq from second grade.\n" +
                    "\"Wa Alaikum Assalam, Tariq! Cleanliness is part of our faith,\" Bilal smiles. \"Can we help too?\" Tariq asks, grabbing a basket with his friend.",
                "The Surprise Visitor" to
                    "Just as the boys wash their hands, a sleek black car stops at the gate. The city's head of schools steps out for an early surprise visit!\n" +
                    "\"Assalamu Alaikum, boys! Your courtyard is sparkling!\" he beams at the principal. \"MashaAllah—I am gifting twenty brand-new storybooks to your library today!\""
            ),
            moral = "Cleanliness is part of faith; caring for yourself and shared spaces spreads beauty and respect.",
            vocab = listOf(
                VocabSpec("courtyard", "/ˈkɔːrt.jɑːrd/", "noun", "An open area surrounded by walls or buildings.", "Children play together in the sunny courtyard."),
                VocabSpec("broom", "/bruːm/", "noun", "A brush with a long handle used for sweeping.", "Bilal used a wooden broom to sweep the steps."),
                VocabSpec("neat", "/niːt/", "adjective", "Clean, tidy, and well arranged.", "Keep your desk neat before you start reading."),
                VocabSpec("sparkling", "/ˈspɑːr.klɪŋ/", "adjective", "Very clean and shining brightly.", "The stone steps looked sparkling after sweeping.")
            ),
            questions = listOf(
                BookQuestion("What made the school yard messy?", listOf("Heavy rain", "Windy leaves and paper", "A broken bench", "Spilled paint"), 1, "A strong wind blew dry leaves and paper across the yard."),
                BookQuestion("What happened after Bilal started sweeping?", listOf("Everyone laughed", "Two younger boys joined to help", "The bell rang immediately", "He broke the broom"), 1, "Good actions inspire others—two younger boys quickly joined him."),
                BookQuestion("What was the surprise ending?", listOf("School closed early", "The head of schools visited early and gifted books", "They found lost money", "It started to snow"), 1, "The head of schools arrived early and rewarded the clean school with new storybooks.")
            )
        ),
        createBook(
            level = 1, number = 3,
            title = "The Secret Dawn Basket",
            setting = "Quiet Neighborhood",
            virtue = "Silent Charity",
            teaser = "Every Friday morning, a fresh basket of fruit appears outside Mrs. Huda's door.",
            chapters = listOf(
                "A Friday Surprise" to
                    "Old Mrs. Huda lives alone in a small blue house, and walking to the market makes her knees ache.\n" +
                    "Every Friday at dawn, she opens her door to find a neat basket of apples, sweet dates, and warm bread.",
                "A Kind Mystery" to
                    "\"Assalamu Alaikum, Auntie Huda! Did the secret basket come again today?\" calls young Layla from across the lane.\n" +
                    "\"Wa Alaikum Assalam, sweet Layla! Yes, Alhamdulillah—and still no name card inside!\" Mrs. Huda smiles.",
                "Guessing at Dusk" to
                    "That evening, Layla folds laundry by the window with her mother. \"Mama, I am sure the rich man on the hill leaves those baskets!\"\n" +
                    "\"Perhaps,\" her mother smiles gently. \"Or perhaps it is someone with a big heart instead of a big house.\"",
                "Footsteps at Dawn" to
                    "\"I will wake up before dawn and solve this mystery,\" Layla whispers.\n" +
                    "At the first pink light of Friday, soft footsteps come down the quiet lane—not the rich man, but Uncle Tariq, the humble shoe mender!",
                "Keeping the Secret" to
                    "Uncle Tariq sets the basket gently by the door and whispers, \"O Allah, accept this quietly and ease her pain.\"\n" +
                    "Layla smiles through happy tears. \"Mama, it was Uncle Tariq!\" \"Let us keep his gentle secret too,\" her mother replies. \"Charity shines brightest when given for Allah alone.\""
            ),
            moral = "The sweetest charity is given quietly for Allah alone, even when you do not own much yourself.",
            vocab = listOf(
                VocabSpec("dawn", "/dɔːn/", "noun", "The very first light of the morning sky.", "Birds begin singing gently at dawn."),
                VocabSpec("lane", "/leɪn/", "noun", "A narrow, quiet street or path.", "Trees shade the quiet lane beside our home."),
                VocabSpec("mystery", "/ˈmɪs.tər.i/", "noun", "Something secret that you want to understand.", "Layla wanted to solve the basket mystery."),
                VocabSpec("gentle", "/ˈdʒen.təl/", "adjective", "Kind, soft, and careful with others.", "Uncle Tariq always speaks in a gentle voice.")
            ),
            questions = listOf(
                BookQuestion("What appeared outside Mrs. Huda's door every Friday?", listOf("A letter", "A basket of fruit and warm bread", "A new coat", "A box of tea"), 1, "A neat basket of apples, dates, and warm bread appeared at dawn."),
                BookQuestion("Who did Layla guess was leaving the basket?", listOf("The rich man on the hill", "Her teacher", "The bus driver", "Her cousin"), 0, "Layla assumed only the wealthy neighbor could give gifts every week."),
                BookQuestion("Who was the real secret giver?", listOf("The postman", "Uncle Tariq, the humble shoe mender", "The bakery owner", "Layla's father"), 1, "Uncle Tariq gave quietly from his modest earnings without seeking praise.")
            )
        ),
        createBook(
            level = 1, number = 4,
            title = "Water for a Thirsty Cat",
            setting = "Summer Market",
            virtue = "Mercy",
            teaser = "Yusuf shares his very last cup of cold water on the hottest noon of summer.",
            chapters = listOf(
                "The Hot Noon Street" to
                    "It is July, and the street stones burn under Yusuf's sandals as he walks home carrying his last bottle of cool water.\n" +
                    "Suddenly, a faint, weak cry drifts from beside a dry brick wall.",
                "A Little Friend in the Dust" to
                    "Yusuf kneels in the shade and sees a thin white cat panting in the heat.\n" +
                    "\"Oh, little cat, are you okay?\" Yusuf whispers softly. \"You look so thirsty. Wait right here—let me help you.\"",
                "The Clean Clay Saucer" to
                    "Yusuf's own throat is dry, and home is still ten minutes away. Still, he spots a dusty clay saucer near the wall and rinses it cleanly.\n" +
                    "\"Bismillah, drink slowly now,\" Yusuf smiles, pouring the rest of his cool water into the saucer.",
                "Why Share Your Last Drop?" to
                    "\"Yusuf, why did you give away all your water?\" asks a boy walking past. \"It is boiling hot today!\"\n" +
                    "\"I have a tap at home,\" Yusuf answers warmly. \"This little creature has none. Showing mercy to every living soul matters.\"",
                "Kindness Returns" to
                    "The cat drinks every drop and rubs gently against Yusuf's sandal. Just then, a fruit seller steps out from a shaded doorway.\n" +
                    "\"Assalamu Alaikum, son! I saw your mercy from my window,\" he smiles. \"Please take this sweet melon and chilled spring water—Allah sends mercy back to merciful hearts!\""
            ),
            moral = "Showing mercy to every living creature brings mercy from the Most Merciful.",
            vocab = listOf(
                VocabSpec("thirsty", "/ˈθɜːr.sti/", "adjective", "Needing and wanting water to drink.", "The stray cat was very thirsty in the noon heat."),
                VocabSpec("saucer", "/ˈsɔː.sər/", "noun", "A small shallow dish.", "Yusuf poured cool water into a clean clay saucer."),
                VocabSpec("mercy", "/ˈmɜːr.si/", "noun", "Deep kindness and care toward someone weak.", "Kindness and mercy soften every hard day."),
                VocabSpec("chilled", "/tʃɪld/", "adjective", "Pleasantly cold and refreshing.", "Chilled spring water tastes wonderful in summer.")
            ),
            questions = listOf(
                BookQuestion("Where did Yusuf find the thirsty cat?", listOf("Inside a bus", "Near a dry brick wall", "On a roof", "Inside his house"), 1, "The thin white cat sat beside a hot brick wall in the dust."),
                BookQuestion("What did Yusuf do before pouring the water?", listOf("He drank half first", "He washed the dust out of a clay saucer", "He called his friends", "He bought milk"), 1, "He carefully cleaned the saucer first so the cat had clean water."),
                BookQuestion("What surprised Yusuf right afterward?", listOf("The cat followed him to school", "A fruit seller gave him fresh melon and cold water", "Rain fell suddenly", "He found a fountain"), 1, "A shopkeeper witnessed his kindness and warmly shared melon and chilled water.")
            )
        ),
        createBook(
            level = 1, number = 5,
            title = "The Broken Blue Vase",
            setting = "Grandmother's Parlor",
            virtue = "Truthfulness",
            teaser = "A crash echoes in the quiet room—and nobody saw who bumped the table.",
            chapters = listOf(
                "A Cozy Saturday" to
                    "On Saturday afternoon, Zayd visits his grandmother's cozy parlor while the warm smell of tea drifts from the kitchen.\n" +
                    "He reaches down quickly for his red ball—and his elbow bumps the small wooden side table!",
                "The Loud Crash" to
                    "Crash! Grandmother's favorite blue glass vase shatters into five bright pieces across the rug.\n" +
                    "\"Zayd, habibi, are you all right?\" Grandmother calls from the kitchen. \"What was that sound?\"",
                "The Easy Excuse" to
                    "A cool breeze blows through the open window, making the white curtains flutter.\n" +
                    "\"Maybe I can blame the breeze,\" Zayd whispers to himself. \"Nobody saw me do it—it is such an easy excuse.\"",
                "Choosing Courage" to
                    "Then Zayd remembers his father's steady advice: \"A believer never hides behind a lie, Zayd, even when afraid.\"\n" +
                    "He takes a deep breath, fetches a dustpan, and carefully sweeps up every single piece of glass.",
                "Better Than Glass" to
                    "\"Grandma, I am so sorry,\" Zayd says honestly. \"I bumped the table reaching for my ball and broke your blue vase.\"\n" +
                    "Grandmother hugs him tight with a warm smile. \"Alhamdulillah you are safe, my dear! Glass can be bought again, but a truthful grandson is priceless!\""
            ),
            moral = "Telling the truth takes courage for one moment and builds trust for a lifetime.",
            vocab = listOf(
                VocabSpec("cozy", "/ˈkoʊ.zi/", "adjective", "Warm, comfortable, and welcoming.", "Grandmother's living room feels warm and cozy."),
                VocabSpec("breeze", "/briːz/", "noun", "A light, gentle wind.", "A cool evening breeze blew through the window."),
                VocabSpec("excuse", "/ɪkˈskjuːz/", "noun", "A reason given to avoid blame.", "Zayd chose honesty instead of making an excuse."),
                VocabSpec("priceless", "/ˈpraɪs.ləs/", "adjective", "So valuable that no amount of money can buy it.", "Trust inside a family is truly priceless.")
            ),
            questions = listOf(
                BookQuestion("How did the blue vase break?", listOf("The cat jumped on it", "Zayd bumped the table reaching for his ball", "The wind blew it down", "It fell off a shelf"), 1, "Zayd accidentally bumped the table with his elbow."),
                BookQuestion("What false excuse crossed Zayd's mind?", listOf("Blaming the open window's wind", "Blaming his sister", "Hiding the pieces outside", "Saying it was already cracked"), 0, "He briefly thought of blaming the wind, then refused to lie."),
                BookQuestion("How did Grandmother react when Zayd told the truth?", listOf("She was angry all day", "She hugged him and praised his honesty", "She sent him home", "She did not believe him"), 1, "She treasured his truthfulness far more than the glass vase.")
            )
        ),
        createBook(
            level = 1, number = 6,
            title = "The Soft Answer",
            setting = "Busy Bus Stop",
            virtue = "Good Manners",
            teaser = "An angry commuter shouts at a stranger—until one calm sentence changes everything.",
            chapters = listOf(
                "A Rainy Morning" to
                    "It is a rainy Monday morning, and Sami waits neatly under his umbrella at the city bus stop.\n" +
                    "Suddenly a tall man hurries past and steps straight into a deep puddle!",
                "Cold Splash and Harsh Words" to
                    "Cold water splashes right onto Sami's clean trousers.\n" +
                    "\"Watch where you are standing!\" the tired man snaps loudly without even saying sorry.",
                "Breathing Through Anger" to
                    "Sami's cheeks grow warm, and sharp words rush to his tongue.\n" +
                    "He pauses, takes one slow breath, and chooses patience instead of shouting back.",
                "Sharing the Umbrella" to
                    "\"Assalamu Alaikum, brother! No harm done—rain dries fast,\" Sami says with a gentle smile. \"Please share my umbrella until the bus comes.\"\n" +
                    "The tall man blinks in surprise, and his angry frown melts away at once.",
                "A Heavy Heart Lifted" to
                    "\"Wa Alaikum Assalam... please accept my sincere apology,\" the man says softly. \"My little son had a high fever all night, and I am full of worry.\"\n" +
                    "\"May Allah heal him completely, Ameen,\" Sami replies. \"JazakAllahu khayran—your soft answer lifted a huge weight off my heart!\""
            ),
            moral = "Repelling harsh words with kindness turns strangers into friends and cools the fire of anger.",
            vocab = listOf(
                VocabSpec("puddle", "/ˈpʌd.əl/", "noun", "A small pool of rainwater on the ground.", "Step around the puddle so your shoes stay dry."),
                VocabSpec("patience", "/ˈpeɪ.ʃəns/", "noun", "Staying calm without getting angry.", "Patience helps you speak wisely in hard moments."),
                VocabSpec("frown", "/fraʊn/", "noun", "An unhappy or angry look on someone's face.", "A gentle smile quickly softened his frown."),
                VocabSpec("apology", "/əˈpɒl.ə.dʒi/", "noun", "Saying sorry when you make a mistake.", "The tired man offered a sincere apology.")
            ),
            questions = listOf(
                BookQuestion("Why was Sami's clothing wet?", listOf("He forgot his coat", "A hurried man splashed a puddle on him", "The bus roof leaked", "He dropped his bottle"), 1, "A rushing commuter stepped in a puddle and splashed Sami."),
                BookQuestion("How did Sami respond to the shouting?", listOf("He shouted louder", "He walked away angrily", "He spoke gently and offered his umbrella", "He pushed past the man"), 2, "Sami controlled his anger and offered kindness instead."),
                BookQuestion("Why had the tall man been so stressed?", listOf("He lost his wallet", "His young son had a fever at home", "He missed his train", "He hated rain"), 1, "The man was exhausted and worried about his sick child.")
            )
        ),
        createBook(
            level = 1, number = 7,
            title = "The Seat on the Train",
            setting = "Evening Commuter Train",
            virtue = "Respecting Elders",
            teaser = "Amina gives up the last empty seat—and receives an unforgettable surprise.",
            chapters = listOf(
                "A Long School Day" to
                    "After a long day of classes, Amina's feet ache as she steps onto the evening train.\n" +
                    "\"Alhamdulillah, the last empty seat!\" she sighs softly, sitting by the window with her study notebook.",
                "The Next Station" to
                    "At the next stop, an elderly grandfather boards carrying a heavy cloth bag of groceries.\n" +
                    "The train is crowded, and nobody nearby looks up from their phones.",
                "Offering Her Seat" to
                    "Right away, Amina stands up and holds the overhead rail.\n" +
                    "\"Assalamu Alaikum, Uncle! Please take my seat—you have heavy bags to carry,\" she offers warmly.",
                "A Grateful Smile" to
                    "\"Wa Alaikum Assalam, my daughter! Are you sure? You look tired too,\" the grandfather asks kindly.\n" +
                    "\"I am completely fine, Uncle. Please sit and rest!\" Amina smiles, and he sits down gratefully.",
                "The Saved Notebook" to
                    "Ten minutes later, Amina hurries off at her stop—forgetting her study notebook under the seat!\n" +
                    "Just before the doors close, the grandfather rushes over: \"Daughter, your notebook!\" \"JazakAllahu khayran, Uncle!\" Amina gasps. \"Kindness always comes home,\" he beams."
            ),
            moral = "Honoring our elders is a mark of noble character, and goodness returns when we least expect it.",
            vocab = listOf(
                VocabSpec("board", "/bɔːrd/", "verb", "To get onto a train, bus, or ship.", "Passengers board the train quickly at five o'clock."),
                VocabSpec("elderly", "/ˈel.dər.li/", "adjective", "Polite word for an older person.", "We always offer seats to elderly neighbors."),
                VocabSpec("groceries", "/ˈɡroʊ.sər.iz/", "noun", "Food and everyday goods bought at a store.", "He carried a cloth bag filled with groceries."),
                VocabSpec("gratefully", "/ˈɡreɪt.fəl.i/", "adverb", "In a thankful, appreciative way.", "The grandfather smiled gratefully at Amina.")
            ),
            questions = listOf(
                BookQuestion("Why did Amina stand up on the train?", listOf("It was her stop", "To offer her seat to an elderly man", "Her seat was wet", "To talk to a friend"), 1, "She respected the elderly grandfather carrying heavy groceries."),
                BookQuestion("What did Amina accidentally leave behind?", listOf("Her umbrella", "Her scarf", "Her study notebook", "Her lunchbox"), 2, "Her study notebook had slipped beneath the seat."),
                BookQuestion("How did her kindness come back to her?", listOf("She got a free ticket", "The grandfather spotted and returned her notebook before the doors closed", "The train arrived early", "She found a coin"), 1, "Because the grandfather sat in her seat, he noticed and saved her notebook.")
            )
        ),
        createBook(
            level = 1, number = 8,
            title = "The Borrowed Pencil Box",
            setting = "Art Classroom",
            virtue = "Trustworthiness",
            teaser = "Kareem promises to guard his classmate's special tin box—then one pencil vanishes!",
            chapters = listOf(
                "A Special Favor" to
                    "Just before art class ends, Noor packs her bag quickly for a dentist visit.\n" +
                    "\"Assalamu Alaikum, Kareem! Could you keep my green metal pencil box safe until tomorrow?\" she asks.",
                "Giving His Word" to
                    "\"Wa Alaikum Assalam, Noor! Of course,\" Kareem nods firmly. \"I give you my promise—I will guard it well.\"\n" +
                    "\"JazakAllahu khayran! Watch my bright green drawing pencil especially!\" Noor smiles.",
                "The Loose Latch" to
                    "After the bell rings, Kareem checks the tin box—and freezes. The metal latch was loose, and Noor's favorite green pencil seemed to vanish!\n" +
                    "\"Kareem, the bus leaves in five minutes!\" calls his friend Sam. \"Maybe she will not notice one pencil.\"",
                "Honoring a Trust" to
                    "\"No, Sam, I gave my word,\" Kareem says steadily. \"A trust means guarding someone's things even better than my own.\"\n" +
                    "\"You go ahead,\" Kareem adds. \"I will take the next bus and search every corner of the room!\"",
                "Found Under the Shelves" to
                    "Dust coats Kareem's knees as he checks under the tall bookshelves—and there flashes bright green near the wall! \"Alhamdulillah!\"\n" +
                    "The next morning, Noor opens her spotless box and beams. \"Every single pencil is here! Thank you so much, Kareem!\""
            ),
            moral = "An amanah (trust) means protecting someone else's belongings with even greater care than your own.",
            vocab = listOf(
                VocabSpec("promise", "/ˈprɒm.ɪs/", "noun", "A serious word that you will certainly do something.", "Always keep a promise once you give your word."),
                VocabSpec("latch", "/lætʃ/", "noun", "A small metal catch that holds a box or door shut.", "Make sure the latch on the tin box clicks closed."),
                VocabSpec("vanish", "/ˈvæn.ɪʃ/", "verb", "To disappear suddenly from sight.", "The green pencil seemed to vanish from the desk."),
                VocabSpec("trust", "/trʌst/", "noun", "Belief that someone is honest and reliable.", "Guarding borrowed items carefully builds strong trust.")
            ),
            questions = listOf(
                BookQuestion("What did Noor ask Kareem to guard?", listOf("Her textbook", "Her green metal pencil box", "Her painting", "Her lunch bag"), 1, "She trusted Kareem with her green pencil box until the next day."),
                BookQuestion("What problem did Kareem discover after class?", listOf("The box was crushed", "Noor's favorite green pencil had fallen out", "He lost the whole box", "Someone painted over it"), 1, "The loose latch allowed Noor's favorite green pencil to roll out."),
                BookQuestion("Where did Kareem finally find the missing pencil?", listOf("In his shoe", "Under the tall bookshelves near the back wall", "Outside on the grass", "In Noor's desk"), 1, "His patient search paid off when he spotted it under the bookshelves.")
            )
        ),
        createBook(
            level = 1, number = 9,
            title = "Two Apples on the Bench",
            setting = "City Park",
            virtue = "Generosity",
            teaser = "Why did Adam give away the bigger, redder apple to a boy he had just met?",
            chapters = listOf(
                "Under the Oak Tree" to
                    "Under a shady oak tree, Adam sits on a sunny park bench and opens his lunch bag.\n" +
                    "Inside sit two apples: one big shiny red apple and one small green apple.",
                "A Quiet New Face" to
                    "At the other end of the bench sits a quiet boy with no lunch bag at all.\n" +
                    "\"Assalamu Alaikum! I am Adam,\" he calls warmly. \"Wa Alaikum Assalam, I am Hamza. We just moved today, and our kitchen boxes are still packed.\"",
                "Pausing to Choose" to
                    "Adam reaches to share right away. At first, his fingers touch the small green apple—then he decides to pause.\n" +
                    "\"Wait,\" Adam thinks softly. \"Good manners mean loving for my brother what I love for myself.\"",
                "The Bigger Red Apple" to
                    "With a bright smile, Adam holds out the huge red apple instead. \"Here, Hamza! Take this red one—it is crisp and sweet!\"\n" +
                    "\"Are you sure, Adam? That is your bigger apple!\" Hamza asks in happy surprise. \"Food tastes twice as good when we share!\" Adam laughs.",
                "A Brand-New Neighbor" to
                    "As they crunch their apples, Adam asks, \"Where is your new home?\" \"Cedar Street, apartment 4B,\" Hamza replies.\n" +
                    "Adam's eyes light up. \"We live in 4A! You are my new neighbor!\" \"Alhamdulillah!\" Hamza grins. \"InshaAllah we will be best friends!\""
            ),
            moral = "True generosity means sharing the best of what you have, not just what is left over.",
            vocab = listOf(
                VocabSpec("bench", "/bentʃ/", "noun", "A long wooden or metal seat in a park.", "They sat together on a sunny wooden bench."),
                VocabSpec("share", "/ʃeər/", "verb", "To give part of what you have to someone else.", "Sharing food brings warmth to every table."),
                VocabSpec("pause", "/pɔːz/", "verb", "To stop briefly to think before acting.", "Adam paused and chose the kinder action."),
                VocabSpec("neighbor", "/ˈneɪ.bər/", "noun", "Someone who lives right next to you.", "Hamza turned out to be Adam's brand-new neighbor.")
            ),
            questions = listOf(
                BookQuestion("Why did Hamza have no lunch?", listOf("He dropped it", "His family had just moved and boxes were still packed", "He forgot it at school", "He was not hungry"), 1, "Hamza's family had moved in that very morning."),
                BookQuestion("Which apple did Adam choose to give Hamza?", listOf("The small green one", "The big shiny red one", "Half of each", "Neither one"), 1, "Adam gave the better apple, loving for others what he loved for himself."),
                BookQuestion("What was the joyful surprise at the end?", listOf("Hamza was Adam's new next-door neighbor", "Hamza was the park guard's son", "They found a lost puppy", "It was Hamza's birthday"), 0, "Hamza had just moved into the apartment right next to Adam's.")
            )
        ),
        createBook(
            level = 1, number = 10,
            title = "The Quiet Helper at Home",
            setting = "Family Kitchen",
            virtue = "Honoring Parents",
            teaser = "Mother wakes up expecting a sink full of dishes—and finds a bright morning miracle.",
            chapters = listOf(
                "A Tireless Mother" to
                    "All day long, Mariam's mother cares for the baby and cooks warm lentil soup for the family.\n" +
                    "After dinner, Mother rubs her tired eyes. \"Let me rest on the sofa for five minutes, then I will wash the dishes.\"",
                "Peaceful Sleep" to
                    "\"Please rest, Mama—you worked so hard today,\" Mariam says gently.\n" +
                    "Two minutes later, Mother drifts peacefully off to sleep.",
                "On Tiptoe to the Sink" to
                    "Mariam looks at the tall stack of bowls and walks softly on tiptoe into the kitchen.\n" +
                    "\"Psst, Mariam! What are you doing?\" whispers her little brother Adam. \"Shh! Let Mama sleep—pass me the towel!\"",
                "Warm Soapy Bubbles" to
                    "Mariam fills the sink with warm soapy water. Quietly, they wash every bowl, dry every spoon, and wipe the counter.\n" +
                    "Before heading to bed, Mariam sets Mother's favorite teacup right beside the kettle with a small note.",
                "A Morning of Amazement" to
                    "At dawn, Mother steps into the shining kitchen and stops in amazement! \"SubhanAllah! Who cleaned all this?\"\n" +
                    "She reads the note—'Thank you for all you do, Mama'—and hugs Mariam with happy tears. \"May Allah fill your life with light, my sweet helper!\""
            ),
            moral = "Serving your parents cheerfully before they even ask is one of the highest doors of goodness.",
            vocab = listOf(
                VocabSpec("tiptoe", "/ˈtɪp.toʊ/", "noun", "Walking quietly on the very front of your feet.", "Mariam walked on tiptoe so her mother could sleep."),
                VocabSpec("soapy", "/ˈsoʊ.pi/", "adjective", "Filled with clean soap bubbles.", "Warm soapy water makes dishes clean and bright."),
                VocabSpec("kettle", "/ˈket.əl/", "noun", "A pot used for boiling water for tea.", "She placed a sweet note beside the tea kettle."),
                VocabSpec("amazement", "/əˈmeɪz.mənt/", "noun", "A feeling of very happy surprise.", "Mother looked around the clean kitchen in amazement.")
            ),
            questions = listOf(
                BookQuestion("Why did Mariam's mother fall asleep on the sofa?", listOf("She was bored", "She was very tired from caring for the family all day", "She had a cold", "The lights went out"), 1, "She had spent the entire day caring for the baby and cooking."),
                BookQuestion("How did Mariam make sure not to wake her mother?", listOf("She shut the bedroom door", "She walked softly on tiptoe", "She waited until noon", "She asked her brother to watch"), 1, "Mariam moved gently on tiptoe while cleaning the whole kitchen."),
                BookQuestion("What did Mother find beside the kettle in the morning?", listOf("A new pot", "A fresh cake", "A sweet thank-you note from Mariam", "Her lost glasses"), 2, "Mariam left a thoughtful note thanking her mother.")
            )
        ),

        // ==================== LEVEL 2 (400 Headwords — 5 Simple Chapters Each) ====================
        createBook(
            level = 2, number = 1,
            title = "The Locked Wooden Box",
            setting = "Harbor Post Office",
            virtue = "Trustworthiness",
            teaser = "A sailor asks young Hasan to guard a heavy box for three days—without ever peeking inside.",
            chapters = listOf(
                "A Visitor at the Harbor" to
                    "Every afternoon, Hasan sweeps his uncle's busy harbor shop. One windy Tuesday, a ship captain walks in carrying a heavy cedar box tied with blue string.\n" +
                    "\"Assalamu Alaikum, young man! Could you guard this box until my ship returns on Friday?\"",
                "The Captain's Rule" to
                    "\"Wa Alaikum Assalam, Captain! I will place it safely behind the counter,\" Hasan replies politely.\n" +
                    "\"Thank you, Hasan,\" says the captain, tapping the lid. \"Please do not open it for any reason.\"",
                "The Loose Blue String" to
                    "On Thursday morning, while Hasan dusts the shelf, the blue string slips loose and the lid lifts just a crack.\n" +
                    "\"Look, Hasan! One quick peek!\" whispers his friend Nabil. \"What if there are pearls or an old sea map inside?\"",
                "Resisting Curiosity" to
                    "Hasan feels curiosity tugging at his fingers, then firmly closes the lid.\n" +
                    "\"No, Nabil—a true keeper never spies on a trust. Help me hold this while I tie the knot tightly again!\"",
                "The Silver Seal" to
                    "On Friday, the captain stops to inspect the knot, then laughs as he opens the box—inside sit clean white sand and an unbroken silver seal!\n" +
                    "\"Why guard sand, Captain?\" Hasan blinks. \"I needed an honest clerk for my shipping office,\" he smiles. \"You never broke my seal—the job is yours, InshaAllah!\""
            ),
            moral = "Integrity in small hidden moments opens doors that cleverness alone can never unlock.",
            vocab = listOf(
                VocabSpec("harbor", "/ˈhɑːr.bər/", "noun", "A sheltered port where ships dock safely.", "Fishing boats rest quietly inside the harbor."),
                VocabSpec("curiosity", "/ˌkjʊr.iˈɒs.ə.ti/", "noun", "A strong wish to know or see something secret.", "Hasan controlled his curiosity and honored his promise."),
                VocabSpec("inspect", "/ɪnˈspekt/", "verb", "To look at something very carefully.", "The captain inspected the blue knot carefully."),
                VocabSpec("seal", "/siːl/", "noun", "A mark showing something has not been opened.", "The silver seal proved nobody had peeked inside.")
            ),
            questions = listOf(
                BookQuestion("What tempted Hasan on Thursday?", listOf("Keeping the box", "Peeking inside when the string slipped loose", "Selling the cedar wood", "Going onto the ship"), 1, "The loose string tempted him to look inside, but he resisted."),
                BookQuestion("What was actually inside the heavy box?", listOf("Gold coins", "Old letters", "White sand and a tiny silver seal", "Spices from India"), 2, "The captain had filled it with sand and a seal as a real-life test of trust."),
                BookQuestion("What reward came from Hasan's trustworthiness?", listOf("A free boat", "A respected job at the shipping office", "A silver coin", "A trip across the sea"), 1, "The captain offered Hasan the clerk position because he proved his honesty.")
            )
        ),
        createBook(
            level = 2, number = 2,
            title = "The Missing Spice Jar",
            setting = "Old Town Market",
            virtue = "Avoiding Suspicion",
            teaser = "A jar of rare saffron disappears from Uncle Salim's counter—and everyone blames the quiet boy.",
            chapters = listOf(
                "A Fragrant Stall" to
                    "Uncle Salim's spice stall is always fragrant with cinnamon, cardamom, and bright red saffron.\n" +
                    "On Wednesday afternoon, he turns back to his top shelf and gasps: \"SubhanAllah! Where is my glass jar of saffron?\"",
                "Pointing Fingers" to
                    "\"Uncle! Look at that boy by the corner!\" says a shopper quickly, pointing at young Rami. \"He stood right beside that shelf!\"\n" +
                    "\"Wait—I did not touch anything!\" Rami says softly, holding only his mother's paper list.",
                "Waiting for Proof" to
                    "\"Check his pockets, Salim!\" whispers a second shopper.\n" +
                    "Uncle Salim raises a calm hand. \"Stop, brothers! We never accuse anyone—especially a child—without clear proof.\"",
                "Searching Behind the Sacks" to
                    "\"JazakAllahu khayran, Uncle Salim,\" Rami says with grateful eyes. \"I only came to buy cardamom.\"\n" +
                    "\"Do not worry, son,\" Uncle Salim smiles, checking behind the tall sacks of rice and a wooden crate.",
                "The Squirrel on the Ledge" to
                    "Suddenly Uncle Salim spots the shiny glass jar rolling behind the crate—and a brown squirrel chattering beside a pile of walnuts up on the ledge!\n" +
                    "\"Aha! Our walnut-hunting squirrel nudged it off!\" Uncle Salim laughs. The shoppers apologize warmly to Rami, who forgives them with a bright smile."
            ),
            moral = "Good character means thinking well of people and checking the truth before ever accusing anyone.",
            vocab = listOf(
                VocabSpec("fragrant", "/ˈfreɪ.ɡrənt/", "adjective", "Having a pleasant, sweet smell.", "The spice market was fragrant with cardamom and mint."),
                VocabSpec("accuse", "/əˈkjuːz/", "verb", "To say someone did something wrong.", "Never accuse a person without real proof."),
                VocabSpec("proof", "/pruːf/", "noun", "Clear facts showing what really happened.", "Uncle Salim insisted on finding true proof first."),
                VocabSpec("crate", "/kreɪt/", "noun", "A large wooden box used to carry goods.", "The missing jar had rolled behind a wooden crate.")
            ),
            questions = listOf(
                BookQuestion("What went missing from Uncle Salim's spice stall?", listOf("A bag of salt", "A jar of rare saffron", "A brass scale", "A basket of dates"), 1, "A small glass jar of valuable saffron vanished from the shelf."),
                BookQuestion("Why did Uncle Salim stop the shoppers from searching Rami?", listOf("Rami was his son", "He refused to accuse anyone without proof", "The jar was cheap", "He was closing the shop"), 1, "He upheld Islamic manners by refusing hasty suspicion."),
                BookQuestion("Who really knocked the jar off the shelf?", listOf("A stray dog", "A gust of wind", "A brown squirrel reaching for walnuts", "A delivery boy"), 2, "A squirrel had nudged the jar off the back ledge.")
            )
        ),
        createBook(
            level = 2, number = 3,
            title = "The Muddy Boots",
            setting = "Mountain Village",
            virtue = "Cleanliness & Respect",
            teaser = "Why did the famous architect clean a stranger's muddy shoes outside the community hall?",
            chapters = listOf(
                "Rain on the Mountain Trail" to
                    "Heavy autumn rain turns the mountain trail into thick brown mud.\n" +
                    "Villagers hurry into the warm community hall to hear a famous architect speak about building bright, clean homes.",
                "A Pair of Muddy Boots" to
                    "\"Assalamu Alaikum, Dawud! Hurry before the front seats fill up,\" calls his cousin Omar.\n" +
                    "\"Wa Alaikum Assalam! Go ahead,\" Dawud says, spotting a pair of boots coated in wet clay near the shoe rack.",
                "By the Courtyard Tap" to
                    "Outside by the tap, Dawud sees an older man in a plain wool coat wiping those muddy boots with a clean damp cloth.\n" +
                    "\"Assalamu Alaikum, Uncle! Are you the hall caretaker? Let me rinse that cloth for you!\"",
                "Many Hands Make Light Work" to
                    "\"Wa Alaikum Assalam, my son! Thank you—many hands make light work,\" the older man smiles warmly.\n" +
                    "Together they wash away the clay until the boots look spotless, and set them neatly back beside the door.",
                "The Guest on Stage" to
                    "Minutes later, the host announces, \"Please welcome our famous guest architect, Master Yusuf!\"—and the exact man in the plain wool coat steps onstage!\n" +
                    "He smiles straight at Dawud: \"Cleanliness and humility are the very first bricks of every noble home.\""
            ),
            moral = "True greatness never looks down on humble service or keeping shared spaces clean.",
            vocab = listOf(
                VocabSpec("trail", "/treɪl/", "noun", "A path through hills, fields, or woods.", "Rain turned the mountain trail into soft mud."),
                VocabSpec("damp", "/dæmp/", "adjective", "Slightly wet.", "He wiped the clay away with a clean damp cloth."),
                VocabSpec("spotless", "/ˈspɒt.ləs/", "adjective", "Completely clean without a single mark.", "The boots looked spotless when they finished."),
                VocabSpec("humility", "/hjuːˈmɪl.ə.ti/", "noun", "Being modest and never acting proud or above others.", "Humility makes a wise person even more respected.")
            ),
            questions = listOf(
                BookQuestion("What was the man in the wool coat doing outside the hall?", listOf("Collecting tickets", "Cleaning someone's muddy boots neatly", "Fixing the roof", "Selling umbrellas"), 1, "He quietly cleaned a muddy pair of boots near the water tap."),
                BookQuestion("Who did Dawud think the man was?", listOf("The hall caretaker", "His uncle", "A bus driver", "A shoe seller"), 0, "Because the man acted so humbly, Dawud assumed he was the caretaker."),
                BookQuestion("What was the twist when the talk began?", listOf("The talk was canceled", "The humble man was the famous guest speaker", "The boots belonged to Dawud", "It started to snow"), 1, "The renowned architect himself had cleaned the boots with humility.")
            )
        ),
        createBook(
            level = 2, number = 4,
            title = "The Cracked Milk Pitcher",
            setting = "Country Farm",
            virtue = "Honest Trade",
            teaser = "A dairy farmer notices a tiny drop of rainwater fell into his milk jug—what happens next?",
            chapters = listOf(
                "Sunrise on the Farm" to
                    "At sunrise, Farmer Idris finishes milking his cows and lines up shining steel cans for the town market.\n" +
                    "\"Oh no, Father! A loose barn tile just dripped rainwater into the third pitcher!\" calls his son, Sami.",
                "Barely Half a Cup" to
                    "Idris lifts the pitcher under the lantern light to inspect it.\n" +
                    "\"It is barely half a cup of clean rainwater, Father,\" Sami says. \"Nobody at the market could ever taste it!\"",
                "Listening to Conscience" to
                    "Idris shakes his head firmly and sets the pitcher aside.\n" +
                    "\"Even if no customer tastes it, Sami, my conscience knows it is no longer pure milk.\"",
                "For Our Own Breakfast" to
                    "\"So what will we do with it, Father?\" asks Sami.\n" +
                    "\"We will use this pitcher for our family's porridge,\" Idris smiles. \"Only completely pure milk goes to our customers.\"",
                "The Unannounced Inspector" to
                    "At noon, a town food inspector arrives unannounced with a glass testing gauge. \"Assalamu Alaikum! Checking milk purity today!\"\n" +
                    "He tests every can and grins wide: \"MashaAllah—one hundred percent pure!\" Word spreads fast, and Idris sells out before sunset."
            ),
            moral = "Honest trade may look slower for an hour, yet it earns lasting blessing and honor.",
            vocab = listOf(
                VocabSpec("pure", "/pjʊər/", "adjective", "Clean and not mixed with anything else.", "Idris promised to sell only pure, fresh milk."),
                VocabSpec("conscience", "/ˈkɒn.ʃəns/", "noun", "The inner voice guiding you between right and wrong.", "His honest conscience would not allow cheating."),
                VocabSpec("unannounced", "/ˌʌn.əˈnaʊnst/", "adjective", "Happening suddenly without warning.", "The inspector arrived unannounced at noon."),
                VocabSpec("purity", "/ˈpjʊr.ə.ti/", "noun", "The quality of being completely clean and unmixed.", "His milk earned the top mark for purity.")
            ),
            questions = listOf(
                BookQuestion("What accidentally fell into one milk pitcher?", listOf("A dry leaf", "Rainwater from a loose roof tile", "A spoon of flour", "Dust from the road"), 1, "Storm rainwater dripped through a loose tile into the pitcher."),
                BookQuestion("What did Idris do with the diluted pitcher?", listOf("He sold it quietly", "He lowered the price secretly", "He kept it aside for his own family instead of selling it", "He poured it in the street"), 2, "He refused to sell mixed milk as pure milk."),
                BookQuestion("What happened at the market at noon?", listOf("A surprise purity check proved his milk was 100% pure", "The market closed", "Rain ruined the stalls", "Nobody bought milk"), 0, "An unannounced quality check verified his spotless honesty.")
            )
        ),
        createBook(
            level = 2, number = 5,
            title = "The Two Letters",
            setting = "Coastal Post Boat",
            virtue = "Keeping Promises",
            teaser = "Faris promises to deliver a sealed letter before sunset—even when the ferry breaks down.",
            chapters = listOf(
                "An Urgent Envelope" to
                    "Old Doctor Amin hurries to the harbor dock holding a sealed white envelope.\n" +
                    "\"Assalamu Alaikum, Faris! Can you deliver this signed medicine form to the clinic across the bay before five?\"",
                "A Promise Given" to
                    "\"Wa Alaikum Assalam, Doctor!\" Faris tucks the envelope safely inside his jacket.\n" +
                    "\"I give you my word—it will reach the clinic before sunset, InshaAllah!\" \"BarakAllahu feek, Faris!\"",
                "The Ferry Stalls" to
                    "At three o'clock, the afternoon ferry engine coughs twice and dies right at the pier!\n" +
                    "\"Sorry, everyone—no ferry until tomorrow!\" shouts the captain. \"Let us go home, Faris,\" sighs a neighbor.",
                "Five Miles Around the Bay" to
                    "Faris checks the sinking sun and ties his laces tight.\n" +
                    "\"I gave my word, Uncle! The stone bridge around the bay is five miles—if I jog steadily, I can still make it!\"",
                "Just Before Five" to
                    "With ten minutes to spare, Faris bursts into the clinic and hands over the crisp white envelope.\n" +
                    "The nurse exhales in deep relief: \"Alhamdulillah! Faris, this form releases urgent medicine for three newborn babies tonight!\""
            ),
            moral = "A promise is a debt of honor; keeping your word can help others in ways you never imagined.",
            vocab = listOf(
                VocabSpec("ferry", "/ˈfer.i/", "noun", "A boat that carries people across a river or bay.", "The afternoon ferry crosses the bay in twenty minutes."),
                VocabSpec("clinic", "/ˈklɪn.ɪk/", "noun", "A small medical center where doctors treat patients.", "Faris delivered the urgent form to the clinic."),
                VocabSpec("steadily", "/ˈsted.əl.i/", "adverb", "At a calm, even pace without giving up.", "He jogged steadily all the way around the bay."),
                VocabSpec("relief", "/rɪˈliːf/", "noun", "A warm feeling when worry finally disappears.", "The nurse smiled in deep relief when he arrived.")
            ),
            questions = listOf(
                BookQuestion("Why couldn't Faris take the ferry across the bay?", listOf("He lost his ticket", "The ferry engine broke down at the dock", "The sea was frozen", "The ferry left early"), 1, "The ferry engine stalled, leaving passengers stranded."),
                BookQuestion("How did Faris keep his promise?", listOf("He sent a text", "He waited for tomorrow", "He walked and jogged five miles around the bridge", "He asked a stranger"), 2, "He took the long bridge route on foot to honor his word."),
                BookQuestion("Why was the letter so urgently needed?", listOf("It was a birthday card", "It released medicine for three newborn babies", "It was a house key", "It was a school grade"), 1, "The signed form allowed the clinic to release urgent newborn medicine.")
            )
        ),
        createBook(
            level = 2, number = 6,
            title = "The Quiet Seat in the Library",
            setting = "Town Library",
            virtue = "Consideration for Others",
            teaser = "Why did a noisy group suddenly become the calmest readers in the entire building?",
            chapters = listOf(
                "Noise in the Reading Hall" to
                    "The town library is cool and peaceful until four excited boys burst in, letting their chairs scrape loudly on the floor.\n" +
                    "\"Hey, look at this giant dinosaur book!\" one boy laughs loudly.",
                "A Tired Student Nearby" to
                    "At the next oak table, an older student preparing for a huge medical exam rubs his forehead quietly.\n" +
                    "He does not complain, even though it is hard to focus.",
                "Choosing Kindness Over Anger" to
                    "Young Samira watches from across the aisle. She refuses to glare angrily or scold the boys.\n" +
                    "Instead, she walks over with a friendly smile.",
                "A Gentle Request" to
                    "\"Assalamu Alaikum, brothers! That dinosaur book looks awesome,\" Samira whispers. \"That brother has his big medical exam tomorrow—could we lower our voices so he passes?\"\n" +
                    "\"Wa Alaikum Assalam! Oh—we did not notice him! Thank you for telling us so nicely!\" the tallest boy says.",
                "A Sweet Box of Dates" to
                    "All afternoon, the boys stay considerate and quiet. Two weeks later, a box of sweet dates sits at the library desk with a note:\n" +
                    "\"Alhamdulillah, I passed my medical exam! Thank you for the respectful quiet that helped me focus!\""
            ),
            moral = "Gentle advice given with respect touches hearts far more deeply than harsh criticism.",
            vocab = listOf(
                VocabSpec("scrape", "/skreɪp/", "verb", "To drag something loudly across a hard surface.", "Lift your chair gently so it does not scrape the floor."),
                VocabSpec("glare", "/ɡleər/", "verb", "To look at someone in an angry way.", "Samira smiled kindly instead of glaring."),
                VocabSpec("scold", "/skoʊld/", "verb", "To speak angrily to someone for a mistake.", "Polite reminders work better than scolding."),
                VocabSpec("considerate", "/kənˈsɪd.ər.ət/", "adjective", "Careful not to disturb or hurt other people.", "Being considerate makes shared spaces peaceful.")
            ),
            questions = listOf(
                BookQuestion("Who was disturbed by the noise in the library?", listOf("The librarian's cat", "A student studying for a medical exam", "A sleeping baby", "A tour group"), 1, "An older student was trying to prepare for an important medical exam."),
                BookQuestion("How did Samira ask the boys to quiet down?", listOf("She shouted across the room", "She called the guard", "She spoke politely and explained the student's exam", "She wrote an angry note"), 2, "Her warm, respectful explanation won their cooperation immediately."),
                BookQuestion("What appeared at the library two weeks later?", listOf("A box of pencils", "Sweet dates and a thank-you card from the student who passed", "New chairs", "A quiet sign"), 1, "The medical student passed his exam and shared dates in gratitude.")
            )
        ),
        createBook(
            level = 2, number = 7,
            title = "The Borrowed Umbrella",
            setting = "Subway Station",
            virtue = "Gratitude",
            teaser = "Malik borrows a green umbrella from a stranger in a storm—will he ever find its owner again?",
            chapters = listOf(
                "Trapped by the Storm" to
                    "A sudden downpour crashes over the subway exit. Malik stands trapped on the steps clutching his paper school project.\n" +
                    "\"Oh no! If I walk out now, my whole map will melt in seconds!\" Malik worries.",
                "A Kind Stranger's Gift" to
                    "A cheerful grandfather presses a sturdy green umbrella into Malik's hands.\n" +
                    "\"Assalamu Alaikum, son! Take this—my building is right across the street!\" \"JazakAllahu khayran, Uncle! How can I return it?\" Malik calls as the man dashes across.",
                "Waiting on Sunny Mornings" to
                    "The next sunny morning, Malik washes the umbrella, dries it neatly, and waits on the subway steps.\n" +
                    "Day after day passes, yet the smiling grandfather does not walk by.",
                "The Hidden Tag" to
                    "On the third day, Malik's sister checks the wooden handle.\n" +
                    "\"Wait, Malik! Look at this tiny tag stitched inside the strap: 'Al-Noor Bookshop'!\" \"Alhamdulillah—that is only two blocks away!\" Malik grins.",
                "The Warm Bookshop" to
                    "A brass bell jingles as Malik enters Al-Noor Bookshop—and there stands the grandfather behind the counter!\n" +
                    "\"Assalamu Alaikum, Uncle! I am so grateful—my project earned an A!\" \"SubhanAllah, what manners!\" the bookseller beams. \"Pick any adventure book as my gift!\""
            ),
            moral = "He who does not thank people does not truly thank Allah; returning kindness doubles its joy.",
            vocab = listOf(
                VocabSpec("downpour", "/ˈdaʊn.pɔːr/", "noun", "Very heavy rain falling suddenly.", "A sudden downpour trapped commuters at the exit."),
                VocabSpec("sturdy", "/ˈstɜːr.di/", "adjective", "Strong and well made.", "A sturdy umbrella will not bend in the wind."),
                VocabSpec("stitched", "/stɪtʃt/", "adjective", "Sewn firmly with thread.", "A small shop tag was stitched inside the handle."),
                VocabSpec("grateful", "/ˈɡreɪt.fəl/", "adjective", "Feeling and showing sincere thanks.", "Malik was grateful and determined to return the favor.")
            ),
            questions = listOf(
                BookQuestion("Why did Malik urgently need an umbrella?", listOf("He had new shoes", "His paper school project would be ruined by rain", "He was sick", "He had a cat"), 1, "Heavy rain would have soaked his paper school project."),
                BookQuestion("What clue helped Malik find the umbrella's owner?", listOf("A phone number", "A small tag stitched inside reading 'Al-Noor Bookshop'", "A yellow ribbon", "A receipt"), 1, "The stitched tag inside the handle led him straight to the bookshop."),
                BookQuestion("How did the bookseller react?", listOf("He was surprised and gifted Malik a book", "He did not remember him", "He asked for money", "He closed the shop"), 0, "Moved by Malik's gratitude, he gifted him an adventure book.")
            )
        ),
        createBook(
            level = 2, number = 8,
            title = "The Neighbor's Fig Tree",
            setting = "Garden Wall",
            virtue = "Neighborly Rights",
            teaser = "Sweet purple figs hang over the stone wall—who really owns them?",
            chapters = listOf(
                "Purple Figs in August" to
                    "In August, two heavy branches of Uncle Rashid's tall fig tree stretch over the stone wall into Taha's backyard.\n" +
                    "\"Look, Baba! Ripe purple figs are hanging right over our own grass! May I pick two?\" Taha calls excitedly.",
                "Where the Roots Grow" to
                    "His father smiles gently and rests a hand on Taha's shoulder.\n" +
                    "\"Hold on, Taha. Even though the branches reach over our yard, the tree's roots grow in Uncle Rashid's garden. Always ask permission first.\"",
                "Knocking on the Gate" to
                    "\"You are right, Baba! I will go ask him right now,\" Taha says cheerfully.\n" +
                    "He walks around the corner and knocks politely at the wooden garden gate.",
                "A Polite Question" to
                    "\"Assalamu Alaikum, Uncle Rashid! Some ripe figs from your tree hang over our wall. May I have your permission to pick one or two?\"\n" +
                    "\"Wa Alaikum Assalam, Taha! MashaAllah, what noble manners! Wait right here one second!\"",
                "A Full Woven Basket" to
                    "Uncle Rashid returns carrying a full woven basket piled high with the sweetest sunlit figs from the top of the tree.\n" +
                    "\"Please take this whole basket home to your family!\" he beams. \"Respect between neighbors always brings abundance!\""
            ),
            moral = "Respecting your neighbor's rights and asking permission brings warmth and abundance between homes.",
            vocab = listOf(
                VocabSpec("ripe", "/raɪp/", "adjective", "Fully grown and ready to eat.", "The ripe purple figs tasted sweet like honey."),
                VocabSpec("permission", "/pərˈmɪʃ.ən/", "noun", "Agreement allowing you to do something.", "Always ask permission before taking something."),
                VocabSpec("woven", "/ˈwoʊ.vən/", "adjective", "Made by crossing reeds or threads together.", "Uncle Rashid filled a woven basket with fruit."),
                VocabSpec("abundance", "/əˈbʌn.dəns/", "noun", "A large, generous amount of something good.", "Respect between neighbors brings joy and abundance.")
            ),
            questions = listOf(
                BookQuestion("Why didn't Taha pick the figs right away?", listOf("They were sour", "The tree's roots belonged to his neighbor, so he wanted permission", "They were too high", "He disliked figs"), 1, "He honored his neighbor's property rights by asking first."),
                BookQuestion("What did Uncle Rashid do after Taha knocked politely?", listOf("He cut the branch", "He shared a full basket of the best figs", "He said no", "He asked Taha to pay"), 1, "Delighted by Taha's manners, he gifted an entire basket of top figs."),
                BookQuestion("What lesson does this story teach?", listOf("Plant your own trees", "Respecting neighbors and asking permission earns warmth and trust", "Eat fruit in winter", "Build taller walls"), 1, "Respecting neighbors' rights builds love and harmony.")
            )
        ),
        createBook(
            level = 2, number = 9,
            title = "The Silver Pocket Watch",
            setting = "Antique Repair Shop",
            virtue = "Doing Work Well (Itqan)",
            teaser = "Why did a young apprentice spend two extra hours polishing a tiny hidden gear nobody would ever see?",
            chapters = listOf(
                "A Stopped Silver Watch" to
                    "Sixteen-year-old Ibrahim works as a watchmaker's apprentice under Master Hamza.\n" +
                    "\"Assalamu Alaikum, Ibrahim! Please clean all the small brass gears inside this silver pocket watch before closing the case,\" says Master Hamza.",
                "Polishing Under the Lamp" to
                    "\"Wa Alaikum Assalam, Master! I will take great care with every piece,\" Ibrahim replies.\n" +
                    "He works steadily until the front brass wheels gleam brightly under the warm desk lamp.",
                "The Hidden Back Gear" to
                    "Deep at the back sits one tiny hidden gear. \"Ibrahim, it is closing time!\" calls his coworker Yasir.\n" +
                    "\"Nobody ever opens the back case—just skip that tiny gear and come grab dinner!\"",
                "Excellence When Unseen" to
                    "Ibrahim shakes his head with a calm smile. \"No, Yasir. Excellence means doing our work properly even when no human eye sees it.\"\n" +
                    "He stays twenty extra minutes until the hidden gear turns smoothly like silk.",
                "The Museum Curator" to
                    "Next morning, the customer clicks open the back lid with a magnifier and gasps: \"SubhanAllah! Even the deepest gear is spotless!\"\n" +
                    "\"I am the national museum clock curator,\" he smiles warmly. \"Ibrahim, would you join our workshop to restore historic clocks?\""
            ),
            moral = "Excellence (Itqan) in hidden details shows true sincerity and prepares you for great responsibility.",
            vocab = listOf(
                VocabSpec("apprentice", "/əˈpren.tɪs/", "noun", "A young person learning a craft from a master.", "Ibrahim worked carefully as a watchmaker's apprentice."),
                VocabSpec("gear", "/ɡɪər/", "noun", "A toothed wheel inside a clock or machine.", "Every tiny gear must stay clean for a watch to run."),
                VocabSpec("gleam", "/ɡliːm/", "verb", "To shine cleanly and brightly.", "The polished brass began to gleam under the lamp."),
                VocabSpec("restore", "/rɪˈstɔːr/", "verb", "To repair something old back to fine condition.", "Experts restore historic clocks with patience.")
            ),
            questions = listOf(
                BookQuestion("Why was Ibrahim tempted to skip the tiny back gear?", listOf("It was broken", "Nobody would normally see it inside the closed case", "He had no tools", "Master Hamza told him to skip it"), 1, "It sat deep inside the watch where customers never look."),
                BookQuestion("Why did Ibrahim polish the hidden gear anyway?", listOf("He wanted extra pay", "He believed in excellence (Itqan) even when unseen", "He had nothing else to do", "The customer watched him"), 1, "True excellence means working sincerely whether seen or unseen."),
                BookQuestion("Who did the customer turn out to be?", listOf("A museum clock inspector who offered Ibrahim a rare opportunity", "A baker", "Ibrahim's uncle", "A journalist"), 0, "The customer inspected the inside and invited Ibrahim to restore museum clocks.")
            )
        ),
        createBook(
            level = 2, number = 10,
            title = "The Lantern on the Path",
            setting = "Hillside Village",
            virtue = "Removing Harm",
            teaser = "Every evening, someone hangs a warm oil lantern beside a dangerous rocky bend—until one stormy night.",
            chapters = listOf(
                "A Sharp Stone on the Curve" to
                    "Outside a hillside village, the dirt path curves sharply beside a rocky ditch.\n" +
                    "\"Whoa! Brother Zaid, look at this jagged stone!\" Salma calls out. \"Someone walking after sunset could fall right into the ditch!\"",
                "Fetching the Lever" to
                    "Zaid pushes the heavy stone with his boot—it barely moves.\n" +
                    "\"It is too heavy for bare hands,\" Zaid says. \"Let us fetch the sturdy wooden lever from our shed!\"",
                "Rolling the Danger Away" to
                    "\"Ready? On three—Bismillah!\" Zaid calls as they press the lever beneath the rock.\n" +
                    "With one steady heave, the jagged stone rolls safely off the path!",
                "Smooth Gravel and Warm Light" to
                    "\"Alhamdulillah! Now let us fill the hole with smooth gravel,\" Salma says happily. \"Can we hang our spare glass lantern on this post too?\"\n" +
                    "\"Great idea!\" Zaid grins, lighting the wick. \"Removing harm from people's path is charity!\"",
                "The Midnight Doctor" to
                    "Thick white fog blankets the hills that midnight. Next morning, the village doctor stops warmly at Salma's gate.\n" +
                    "\"BarakAllahu feekum!\" he smiles gratefully. \"In last night's thick fog, your smooth path and warm lantern kept me safe so I could reach a sick neighbor in time!\""
            ),
            moral = "Removing even a single harmful thing from people's path is a shining act of charity.",
            vocab = listOf(
                VocabSpec("ditch", "/dɪtʃ/", "noun", "A narrow trench along the side of a road.", "Stay away from the deep ditch in the dark."),
                VocabSpec("lever", "/ˈlev.ər/", "noun", "A strong bar used to lift or move a heavy weight.", "They used a wooden lever to roll the heavy rock."),
                VocabSpec("gravel", "/ˈɡræv.əl/", "noun", "Small smooth stones used to cover paths.", "They filled the hole neatly with gravel."),
                VocabSpec("fog", "/fɒɡ/", "noun", "Thick low cloud that makes it hard to see.", "Thick white fog covered the hillside at midnight.")
            ),
            questions = listOf(
                BookQuestion("What danger did Salma spot on the village path?", listOf("A fallen tree", "A sharp rock right on a dark bend", "A broken bridge", "A stray animal"), 1, "A sharp stone stuck out on a dark curve beside a ditch."),
                BookQuestion("What two things did Salma and her brother do?", listOf("Put up a fence", "Rolled the rock away and hung a lantern", "Closed the path", "Called the mayor"), 1, "They cleared the rock, smoothed the hole, and lit the bend."),
                BookQuestion("Who was saved from falling that foggy night?", listOf("The postman", "The village doctor rushing to help a neighbor", "A lost traveler", "A shepherd"), 1, "The doctor safely reached a sick neighbor thanks to their cleared, lit path.")
            )
        )
    )
}
