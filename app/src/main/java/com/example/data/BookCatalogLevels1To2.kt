package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

internal object BookCatalogLevels1To2 {

    val books: List<GradedBook> = listOf(
        // ==================== LEVEL 1 (250 Headwords — Very Simple & Easy Sentences) ====================
        createBook(
            level = 1, number = 1,
            title = "The Extra Coin",
            setting = "Village Bakery",
            virtue = "Honesty",
            teaser = "Omar finds one extra gold coin after buying morning bread for his family.",
            chapters = listOf(
                "Morning at the Bakery" to
                    "Omar lives in a quiet village. Every morning, he wakes up early to buy warm bread for his family.\n" +
                    "The morning air is cool and fresh. The sweet smell of bread fills the street.\n" +
                    "Omar opens the bakery door, and a small bell rings.\n" +
                    "\"Assalamu Alaikum, Uncle! Your bread smells so good today!\" says Omar with a big smile.\n" +
                    "\"Wa Alaikum Assalam, Omar! How is your mother today?\" asks the baker.\n" +
                    "\"Alhamdulillah, she feels much better! Two warm loaves, please.\"",
                "Warm Bread and Change" to
                    "Uncle Mahmoud is a kind old baker. He takes two hot loaves from the oven and wraps them in brown paper.\n" +
                    "\"Be careful, my son! The bread is very hot!\" says Uncle Mahmoud with a laugh.\n" +
                    "He puts silver coins into Omar's hand. Many people are waiting in line now.\n" +
                    "\"Are you sure this is the right change, Uncle?\" asks Omar.\n" +
                    "\"Count it at home, Omar. Say hello to your parents for me!\" says the baker.",
                "The Shiny Gold Coin" to
                    "Omar walks home and puts the warm bread on the table. He counts his change carefully.\n" +
                    "Wait! Right between the silver coins sits one shiny gold coin!\n" +
                    "His best friend Rami looks at the table and opens his eyes wide.\n" +
                    "\"Whoa, Omar! Is that real gold?!\" whispers Rami.\n" +
                    "\"Yes, look at the small moon on it,\" says Omar. \"Uncle Mahmoud gave it to me by mistake.\"\n" +
                    "\"Keep it, Omar! The shop was busy. Nobody will know!\" says Rami.",
                "Choosing What Is Right" to
                    "Omar holds the heavy gold coin in his hand. He looks out the window toward the street.\n" +
                    "\"We can buy a new football with it!\" says Rami with a quick smile.\n" +
                    "Omar shakes his head calmly and closes his hand around the coin.\n" +
                    "\"No, Rami. Keeping what is not ours never feels good,\" says Omar. \"Allah sees everything we do. What if this coin is very special to Uncle?\"\n" +
                    "Rami stops and nods slowly. \"You are right, Omar. Let us run back now!\"",
                "The Family Treasure" to
                    "Omar runs back to the bakery. Inside, Uncle Mahmoud looks very sad and checks all his pockets.\n" +
                    "\"Assalamu Alaikum, Uncle! Are you looking for this?\" asks Omar. He puts the gold coin on the desk.\n" +
                    "Uncle Mahmoud stops and stares in surprise. Happy tears fill his eyes!\n" +
                    "\"SubhanAllah! You brought it back!\" says the baker. \"Omar, this coin is my family's treasure. My father gave it to me long ago!\"\n" +
                    "Uncle Mahmoud hugs Omar warmly. \"Thank you, my honest son! You saved something priceless!\""
            ),
            moral = "Being honest and returning lost things brings peace to the heart.",
            vocab = listOf(
                VocabSpec("bakery", "/ˈbeɪ.kər.i/", "noun", "A small shop where fresh bread and cakes are baked.", "The bakery smells like warm bread every morning."),
                VocabSpec("change", "/tʃeɪndʒ/", "noun", "The extra money given back after you pay.", "Always count your change carefully."),
                VocabSpec("honest", "/ˈɒn.ɪst/", "adjective", "Always telling the truth and never cheating.", "An honest person returns lost things right away."),
                VocabSpec("treasure", "/ˈtreʒ.ər/", "noun", "Something very valuable or deeply special.", "A truthful heart is a greater treasure than gold.")
            ),
            questions = listOf(
                BookQuestion("What did Omar find when he counted his money at home?", listOf("A torn note", "An extra gold coin", "A silver key", "A small ring"), 1, "Omar found an extra gold coin mixed into his change."),
                BookQuestion("Why did Omar return to the bakery?", listOf("He forgot his bread", "He wanted to buy cake", "He wanted to return the coin honestly", "His mother sent him for milk"), 2, "Omar chose honesty because returning someone's money is right even when nobody sees."),
                BookQuestion("What was the surprise at the end?", listOf("The coin was fake", "It was the baker's special family coin", "The shop was closed", "The baker gave him a job"), 1, "The coin was the baker's special family coin that fell into the money box by mistake.")
            )
        ),
        createBook(
            level = 1, number = 2,
            title = "Clean Hands, Bright Smile",
            setting = "School Courtyard",
            virtue = "Cleanliness",
            teaser = "Bilal loves keeping his home and school clean, and he gets a happy surprise.",
            chapters = listOf(
                "A Fresh Morning" to
                    "Bilal is twelve years old. He lives in a small, clean house on a green street.\n" +
                    "Every morning, Bilal washes his hands and face with cool water. He brushes his teeth and puts on a neat white shirt.\n" +
                    "His mother waits by the door with his blue school bag.\n" +
                    "\"Ready for school, Bilal? You look very neat today!\" says his mother.\n" +
                    "\"Yes, Mama! Assalamu Alaikum!\" says Bilal with a bright smile.",
                "Leaves in the Courtyard" to
                    "Bilal walks to school with his best friend Karim. Today, a strong wind blows dry leaves and paper into the school courtyard.\n" +
                    "The stone yard looks very messy.\n" +
                    "Karim walks fast over the leaves and points to the classroom door.\n" +
                    "\"Look at this mess, Bilal!\" says Karim. \"Let us go inside before the bell rings!\"",
                "Picking Up the Broom" to
                    "Bilal looks at the messy courtyard. Then he checks the big clock on the wall.\n" +
                    "They still have ten minutes before class starts.\n" +
                    "\"Wait, Karim! We have ten minutes,\" says Bilal kindly. \"Let us make our school clean and neat.\"\n" +
                    "Bilal puts down his blue bag. He takes a wooden broom and starts to sweep the steps.",
                "Helping Hands Join In" to
                    "Soon, younger boys come through the school gate. They stop and watch Bilal sweep with a happy smile.\n" +
                    "Eight-year-old Tariq walks over to him.\n" +
                    "\"Assalamu Alaikum, Bilal! Why are you sweeping before class?\" asks Tariq.\n" +
                    "\"Wa Alaikum Assalam, Tariq! Keeping our school clean is part of our faith,\" says Bilal.\n" +
                    "\"Can we help too?\" asks Tariq happily. He and his friend grab a basket and help.",
                "The Surprise Visitor" to
                    "In five minutes, the courtyard looks clean and sparkling. The boys wash their hands at the water tap.\n" +
                    "Just then, a black car stops at the school gate. The city's head of schools steps out for a surprise visit!\n" +
                    "He looks at the clean yard and smiles wide.\n" +
                    "\"Assalamu Alaikum, boys! Your courtyard is sparkling!\" he says. \"MashaAllah! I will give twenty new storybooks to your school library today!\""
            ),
            moral = "Cleanliness is part of faith. Keeping our spaces clean brings joy and respect.",
            vocab = listOf(
                VocabSpec("courtyard", "/ˈkɔːrt.jɑːrd/", "noun", "An open area surrounded by walls or buildings.", "Children play together in the sunny courtyard."),
                VocabSpec("broom", "/bruːm/", "noun", "A brush with a long handle used for sweeping.", "Bilal used a wooden broom to sweep the steps."),
                VocabSpec("neat", "/niːt/", "adjective", "Clean, tidy, and well arranged.", "Keep your desk neat before you start reading."),
                VocabSpec("sparkling", "/ˈspɑːr.klɪŋ/", "adjective", "Very clean and shining brightly.", "The stone steps looked sparkling after sweeping.")
            ),
            questions = listOf(
                BookQuestion("What made the school yard messy?", listOf("Heavy rain", "Windy leaves and paper", "A broken bench", "Spilled paint"), 1, "A strong wind blew dry leaves and paper across the yard."),
                BookQuestion("What happened after Bilal started sweeping?", listOf("Everyone laughed", "Two younger boys joined to help", "The bell rang immediately", "He broke the broom"), 1, "Good actions inspire others. Two younger boys quickly joined him."),
                BookQuestion("What was the surprise ending?", listOf("School closed early", "The head of schools visited early and gifted books", "They found lost money", "It started to snow"), 1, "The head of schools arrived early and rewarded the clean school with new storybooks.")
            )
        ),
        createBook(
            level = 1, number = 3,
            title = "The Secret Dawn Basket",
            setting = "Quiet Neighborhood",
            virtue = "Silent Charity",
            teaser = "Layla wants to solve the kind mystery of the Friday basket at Mrs. Huda's door.",
            chapters = listOf(
                "A Friday Surprise" to
                    "Mrs. Huda is a kind grandmother. She is seventy years old and lives alone in a small blue house on a quiet lane.\n" +
                    "Walking to the market is hard for her knees. Across the lane lives thirteen-year-old Layla, who visits her every week.\n" +
                    "Every Friday at dawn, Mrs. Huda opens her front door. A neat basket of red apples, sweet dates, and warm bread sits on her step!",
                "A Kind Mystery" to
                    "This Friday morning, Layla steps outside into the warm sun. She waves across the lane as Mrs. Huda lifts the basket.\n" +
                    "\"Assalamu Alaikum, Auntie Huda! Did the secret basket come again?\" calls Layla.\n" +
                    "\"Wa Alaikum Assalam, sweet Layla! Yes, Alhamdulillah!\" smiles Mrs. Huda. \"There is still no name card inside!\"",
                "Guessing at Dusk" to
                    "That evening, Layla folds clean clothes with her mother near the window. She keeps thinking about the mystery.\n" +
                    "\"Mama, I know who leaves the basket!\" says Layla. \"It must be the rich man in the big house on the hill.\"\n" +
                    "Her mother smiles softly. \"Maybe, Layla. Or maybe it is someone with a big heart, not a big house.\"",
                "Footsteps at Dawn" to
                    "Layla really wants to know the secret giver.\n" +
                    "\"I will wake up early on Friday and see who comes,\" says Layla.\n" +
                    "At dawn on Friday, soft footsteps walk down the quiet lane. Layla looks out the window.\n" +
                    "It is not the rich man! It is Uncle Tariq, the kind shoe maker from the corner shop!",
                "Keeping the Secret" to
                    "Uncle Tariq gently puts the basket by Mrs. Huda's door. He looks up at the morning sky.\n" +
                    "\"O Allah, please accept this quietly and help her,\" he whispers softly.\n" +
                    "Happy tears fill Layla's eyes. \"Mama, it was Uncle Tariq!\" she says.\n" +
                    "\"Let us keep his gentle secret,\" says her mother. \"The best charity is given quietly for Allah alone.\""
            ),
            moral = "The best charity is given quietly for Allah alone, even when you do not have much.",
            vocab = listOf(
                VocabSpec("dawn", "/dɔːn/", "noun", "The very first light of the morning sky.", "Birds begin singing gently at dawn."),
                VocabSpec("lane", "/leɪn/", "noun", "A narrow, quiet street or path.", "Trees shade the quiet lane beside our home."),
                VocabSpec("mystery", "/ˈmɪs.tər.i/", "noun", "Something secret that you want to understand.", "Layla wanted to solve the basket mystery."),
                VocabSpec("gentle", "/ˈdʒen.təl/", "adjective", "Kind, soft, and careful with others.", "Uncle Tariq always speaks in a gentle voice.")
            ),
            questions = listOf(
                BookQuestion("What appeared outside Mrs. Huda's door every Friday?", listOf("A letter", "A basket of fruit and warm bread", "A new coat", "A box of tea"), 1, "A neat basket of apples, dates, and warm bread appeared at dawn."),
                BookQuestion("Who did Layla guess was leaving the basket?", listOf("The rich man on the hill", "Her teacher", "The bus driver", "Her cousin"), 0, "Layla thought only the rich neighbor could give gifts every week."),
                BookQuestion("Who was the real secret giver?", listOf("The postman", "Uncle Tariq, the humble shoe mender", "The bakery owner", "Layla's father"), 1, "Uncle Tariq gave quietly from his small earnings without seeking praise.")
            )
        ),
        createBook(
            level = 1, number = 4,
            title = "Water for a Thirsty Cat",
            setting = "Summer Market",
            virtue = "Mercy",
            teaser = "Yusuf shares his last cup of cool water on the hottest day of summer.",
            chapters = listOf(
                "The Hot Noon Street" to
                    "Yusuf is fourteen years old. Every afternoon in July, he walks home from class with a bottle of cool water.\n" +
                    "Today is the hottest day of summer. The road feels very hot under his shoes.\n" +
                    "Only one cup of water is left in his bottle. Suddenly, Yusuf stops. He hears a soft, weak cry near a brick wall.",
                "A Little Friend in the Dust" to
                    "Yusuf steps into the shade by the wall and looks down. A thin white cat sits in the dry dust.\n" +
                    "The little cat breathes fast in the hot sun. Yusuf feels very sorry for it.\n" +
                    "\"Oh, little cat, are you okay?\" whispers Yusuf. \"You look so thirsty. Wait here. Let me help you.\"",
                "The Clean Clay Saucer" to
                    "Yusuf is thirsty too, and his home is ten minutes away. Still, he wants to help the cat first.\n" +
                    "He finds a dusty clay saucer near the wall. He washes it clean with a little water.\n" +
                    "Then he pours all his cool water into the clean saucer.\n" +
                    "\"Bismillah, drink slowly now,\" smiles Yusuf as the cat begins to drink.",
                "Why Share Your Last Drop?" to
                    "A boy from the street walks past under the hot sun. He sees Yusuf's empty bottle.\n" +
                    "\"Yusuf, why did you give away all your water?\" asks the boy. \"It is so hot today!\"\n" +
                    "\"I have cold water at home,\" says Yusuf kindly. \"This little cat has none. Showing mercy to animals matters.\"",
                "Kindness Returns" to
                    "The little cat drinks all the water and looks happy and strong again. Yusuf stands up to go home.\n" +
                    "Just then, a friendly fruit seller steps out of his shop.\n" +
                    "\"Assalamu Alaikum, son! I saw your mercy from my window,\" smiles the seller.\n" +
                    "\"Please take this sweet melon and chilled water! Allah sends mercy back to kind hearts.\""
            ),
            moral = "Showing mercy to every living creature brings mercy from Allah.",
            vocab = listOf(
                VocabSpec("thirsty", "/ˈθɜːr.sti/", "adjective", "Needing and wanting water to drink.", "The stray cat was very thirsty in the noon heat."),
                VocabSpec("saucer", "/ˈsɔː.sər/", "noun", "A small shallow dish.", "Yusuf poured cool water into a clean clay saucer."),
                VocabSpec("mercy", "/ˈmɜːr.si/", "noun", "Deep kindness and care toward someone weak.", "Kindness and mercy soften every hard day."),
                VocabSpec("chilled", "/tʃɪld/", "adjective", "Pleasantly cold and refreshing.", "Chilled spring water tastes wonderful in summer.")
            ),
            questions = listOf(
                BookQuestion("Where did Yusuf find the thirsty cat?", listOf("Inside a bus", "Near a dry brick wall", "On a roof", "Inside his house"), 1, "The thin white cat sat beside a hot brick wall in the dust."),
                BookQuestion("What did Yusuf do before pouring the water?", listOf("He drank half first", "He washed the dust out of a clay saucer", "He called his friends", "He bought milk"), 1, "He carefully cleaned the saucer first so the cat had clean water."),
                BookQuestion("What surprised Yusuf right afterward?", listOf("The cat followed him to school", "A fruit seller gave him fresh melon and cold water", "Rain fell suddenly", "He found a fountain"), 1, "A shopkeeper saw his kindness and warmly shared melon and chilled water.")
            )
        ),
        createBook(
            level = 1, number = 5,
            title = "The Broken Blue Vase",
            setting = "Grandmother's Parlor",
            virtue = "Truthfulness",
            teaser = "Zayd breaks his grandmother's favorite blue vase and chooses to tell the truth.",
            chapters = listOf(
                "A Cozy Saturday" to
                    "Every Saturday, eleven-year-old Zayd visits his grandmother's cozy house. He loves her sunny living room and her sweet mint tea.\n" +
                    "On a small table sits Grandmother's favorite blue glass vase. Today, Zayd's red ball rolls right under that table.\n" +
                    "\"Let me grab my ball before tea,\" says Zayd. He reaches down fast, and his arm hits the table!",
                "The Loud Crash" to
                    "Crash! The blue glass vase falls off the table and breaks into five pieces on the rug.\n" +
                    "Zayd freezes beside the glass. His heart beats very fast.\n" +
                    "\"Zayd, dear, are you okay?\" calls Grandmother from the kitchen. \"What was that loud sound?\"",
                "The Easy Excuse" to
                    "Just then, a cool breeze blows through the open window. The white curtains move wide.\n" +
                    "Nobody was in the room when the vase fell. A quick idea comes to Zayd.\n" +
                    "\"Maybe I can blame the breeze,\" whispers Zayd nervously. \"Nobody saw me. It is an easy excuse.\"",
                "Choosing Courage" to
                    "Then Zayd stops and remembers his father's words: \"A good person never tells a lie, even when scared.\"\n" +
                    "He takes one slow breath and gets a small brush and pan.\n" +
                    "\"I will tell the truth,\" says Zayd firmly. He sweeps up all the broken blue glass carefully.",
                "Better Than Glass" to
                    "Grandmother walks in with two hot cups of mint tea. Zayd looks right into her kind eyes.\n" +
                    "\"Grandma, I am very sorry,\" says Zayd honestly. \"I hit the table reaching for my ball and broke your blue vase.\"\n" +
                    "Grandmother puts down the tray and hugs him tightly.\n" +
                    "\"Alhamdulillah you are safe, my dear! We can buy new glass, but a truthful grandson is priceless!\""
            ),
            moral = "Telling the truth takes courage for one moment and builds trust for life.",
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
            teaser = "Sami answers an angry shout on a rainy morning with calm, kind words.",
            chapters = listOf(
                "A Rainy Morning" to
                    "Sami is a polite sixteen-year-old student. Every Monday morning, he walks to the bus stop to catch the eight o'clock bus.\n" +
                    "Today, gray clouds fill the sky and heavy rain falls on the road. Sami stands dry under his blue umbrella.\n" +
                    "\"It is raining so hard today,\" says Sami. Just then, a tall man runs past right into a deep puddle!",
                "Cold Splash and Harsh Words" to
                    "Splash! Cold water hits the bottom of Sami's clean pants.\n" +
                    "The tired man does not say sorry. Instead, he stops and gives Sami an angry frown.\n" +
                    "\"Watch where you are standing!\" shouts the man loudly.",
                "Breathing Through Anger" to
                    "Sami feels upset. Angry words almost jump out of his mouth.\n" +
                    "He looks at the rain on the green leaves and takes one slow breath. He chooses patience instead of shouting back.\n" +
                    "\"Stay calm, Sami,\" he tells himself softly. \"Good manners matter most when someone is angry.\"",
                "Sharing the Umbrella" to
                    "Sami steps closer and holds his wide umbrella over both of them.\n" +
                    "\"Assalamu Alaikum, brother! It is okay. Rain dries fast,\" says Sami with a kind smile. \"Please share my umbrella until the bus comes.\"\n" +
                    "The tall man blinks in surprise. His angry frown disappears at once.",
                "A Heavy Heart Lifted" to
                    "Warm sunlight starts to shine through the clouds. The man lowers his shoulders and speaks gently.\n" +
                    "\"Wa Alaikum Assalam. Please accept my apology,\" he says. \"My little son was very sick all night, and I am so worried.\"\n" +
                    "\"May Allah heal him soon, Ameen,\" says Sami warmly.\n" +
                    "\"Thank you, young man. Your kind answer made my heavy heart feel light!\""
            ),
            moral = "Answering angry words with kindness cools anger and builds peace.",
            vocab = listOf(
                VocabSpec("puddle", "/ˈpʌd.əl/", "noun", "A small pool of rainwater on the ground.", "Step around the puddle so your shoes stay dry."),
                VocabSpec("patience", "/ˈpeɪ.ʃəns/", "noun", "Staying calm without getting angry.", "Patience helps you speak wisely in hard moments."),
                VocabSpec("frown", "/fraʊn/", "noun", "An unhappy or angry look on someone's face.", "A gentle smile quickly softened his frown."),
                VocabSpec("apology", "/əˈpɒl.ə.dʒi/", "noun", "Saying sorry when you make a mistake.", "The tired man offered a sincere apology.")
            ),
            questions = listOf(
                BookQuestion("Why was Sami's clothing wet?", listOf("He forgot his coat", "A hurried man splashed a puddle on him", "The bus roof leaked", "He dropped his bottle"), 1, "A rushing man stepped in a puddle and splashed Sami."),
                BookQuestion("How did Sami respond to the shouting?", listOf("He shouted louder", "He walked away angrily", "He spoke gently and offered his umbrella", "He pushed past the man"), 2, "Sami controlled his anger and offered kindness instead."),
                BookQuestion("Why had the tall man been so stressed?", listOf("He lost his wallet", "His young son had a fever at home", "He missed his train", "He hated rain"), 1, "The man was tired and worried about his sick child.")
            )
        ),
        createBook(
            level = 1, number = 7,
            title = "The Seat on the Train",
            setting = "Evening Commuter Train",
            virtue = "Respecting Elders",
            teaser = "Amina gives up the last empty seat on the train and gets a happy surprise.",
            chapters = listOf(
                "A Long School Day" to
                    "Amina is fifteen years old. Every afternoon, she rides the evening train home after school with her blue study notebook.\n" +
                    "Today her feet feel very tired. When she steps onto the warm train, she finds one empty window seat.\n" +
                    "\"Alhamdulillah, the last seat!\" sighs Amina happily as she sits down.",
                "The Next Station" to
                    "Two minutes later, the train stops at the next station. An elderly grandfather boards the train slowly.\n" +
                    "He carries a heavy bag of groceries. The train is full, and nobody else looks up.\n" +
                    "Amina sees him holding the rail. She knows right away what to do.",
                "Offering Her Seat" to
                    "Amina stands up at once. She holds the metal bar above her and smiles at the old man.\n" +
                    "\"Assalamu Alaikum, Uncle! Please take my seat,\" says Amina politely.\n" +
                    "\"Your bag of groceries looks very heavy. Please sit down.\"",
                "A Grateful Smile" to
                    "The grandfather looks at Amina's school bag and speaks kindly.\n" +
                    "\"Wa Alaikum Assalam, my daughter! Are you sure? You look tired from school too,\" he says.\n" +
                    "\"I am fine, Uncle. Please sit and rest!\" smiles Amina. He sits down gratefully and smiles back.",
                "The Saved Notebook" to
                    "Ten minutes later, the train reaches Amina's stop. She walks out fast onto the platform.\n" +
                    "Oh no! Her blue study notebook fell under her seat!\n" +
                    "Just before the doors close, the grandfather hurries to the door holding it out.\n" +
                    "\"Daughter, your notebook!\" he calls. \"Thank you so much, Uncle!\" gasps Amina. \"Kindness always comes back,\" he smiles."
            ),
            moral = "Respecting our elders is noble, and goodness returns when we least expect it.",
            vocab = listOf(
                VocabSpec("board", "/bɔːrd/", "verb", "To get onto a train, bus, or ship.", "Passengers board the train quickly at five o'clock."),
                VocabSpec("elderly", "/ˈel.dər.li/", "adjective", "Polite word for an older person.", "We always offer seats to elderly neighbors."),
                VocabSpec("groceries", "/ˈɡroʊ.sər.iz/", "noun", "Food and everyday goods bought at a store.", "He carried a cloth bag filled with groceries."),
                VocabSpec("gratefully", "/ˈɡreɪt.fəl.i/", "adverb", "In a thankful, appreciative way.", "The grandfather smiled gratefully at Amina.")
            ),
            questions = listOf(
                BookQuestion("Why did Amina stand up on the train?", listOf("It was her stop", "To offer her seat to an elderly man", "Her seat was wet", "To talk to a friend"), 1, "She respected the elderly grandfather carrying heavy groceries."),
                BookQuestion("What did Amina accidentally leave behind?", listOf("Her umbrella", "Her scarf", "Her study notebook", "Her lunchbox"), 2, "Her study notebook had fallen under the seat."),
                BookQuestion("How did her kindness come back to her?", listOf("She got a free ticket", "The grandfather spotted and returned her notebook before the doors closed", "The train arrived early", "She found a coin"), 1, "Because the grandfather sat in her seat, he saw and saved her notebook.")
            )
        ),
        createBook(
            level = 1, number = 8,
            title = "The Borrowed Pencil Box",
            setting = "Art Classroom",
            virtue = "Trustworthiness",
            teaser = "Kareem promises to guard Noor's green pencil box, and then one pencil goes missing!",
            chapters = listOf(
                "A Special Favor" to
                    "Kareem is thirteen years old and loves art class. Across the table sits his classmate Noor.\n" +
                    "Noor keeps her colored pencils in a shiny green metal box. Today, she has to leave early for the dentist.\n" +
                    "\"Assalamu Alaikum, Kareem! Can you keep my green pencil box safe until tomorrow?\" asks Noor.",
                "Giving His Word" to
                    "Kareem closes his drawing book and takes the green box carefully.\n" +
                    "\"Wa Alaikum Assalam, Noor! Of course,\" says Kareem. \"I give you my promise. I will keep it safe.\"\n" +
                    "\"Thank you, Kareem! Please watch my favorite bright green pencil!\" smiles Noor as she leaves.",
                "The Loose Latch" to
                    "After class ends, Kareem lifts the box to put it in his bag. He stops in worry!\n" +
                    "The small silver latch was loose. One spot is empty! Noor's favorite green pencil seemed to vanish!\n" +
                    "His friend Sam waves from the door. \"Kareem, the bus leaves in five minutes! Maybe she will not notice one pencil.\"",
                "Honoring a Trust" to
                    "Kareem shakes his head as the afternoon sun shines into the quiet room.\n" +
                    "\"No, Sam. I gave Noor my promise,\" says Kareem calmly. \"Trust means taking great care of a friend's things.\"\n" +
                    "\"You go on the bus,\" says Kareem. \"I will take the next bus and look everywhere here!\"",
                "Found Under the Shelves" to
                    "Kareem checks under every desk and chair. His knees get dusty, but he does not stop.\n" +
                    "At last, deep under the back bookshelves, he sees a bright green pencil!\n" +
                    "\"Alhamdulillah! I found it!\" smiles Kareem. He closes the latch tight.\n" +
                    "Next morning, Noor opens her box and beams. \"Every pencil is here! Thank you so much, Kareem!\""
            ),
            moral = "Keeping a trust means guarding another person's things with great care.",
            vocab = listOf(
                VocabSpec("promise", "/ˈprɒm.ɪs/", "noun", "A serious word that you will certainly do something.", "Always keep a promise once you give your word."),
                VocabSpec("latch", "/lætʃ/", "noun", "A small metal catch that holds a box or door shut.", "Make sure the latch on the tin box clicks closed."),
                VocabSpec("vanish", "/ˈvæn.ɪʃ/", "verb", "To disappear suddenly from sight.", "The green pencil seemed to vanish from the desk."),
                VocabSpec("trust", "/trʌst/", "noun", "Belief that someone is honest and reliable.", "Guarding borrowed items carefully builds strong trust.")
            ),
            questions = listOf(
                BookQuestion("What did Noor ask Kareem to guard?", listOf("Her textbook", "Her green metal pencil box", "Her painting", "Her lunch bag"), 1, "She trusted Kareem with her green pencil box until the next day."),
                BookQuestion("What problem did Kareem discover after class?", listOf("The box was crushed", "Noor's favorite green pencil had fallen out", "He lost the whole box", "Someone painted over it"), 1, "The loose latch let Noor's favorite green pencil roll out."),
                BookQuestion("Where did Kareem finally find the missing pencil?", listOf("In his shoe", "Under the tall bookshelves near the back wall", "Outside on the grass", "In Noor's desk"), 1, "His patient search paid off when he found it under the bookshelves.")
            )
        ),
        createBook(
            level = 1, number = 9,
            title = "Two Apples on the Bench",
            setting = "City Park",
            virtue = "Generosity",
            teaser = "Adam meets a new boy in the park and chooses to share his bigger red apple.",
            chapters = listOf(
                "Under the Oak Tree" to
                    "Adam is twelve years old. After school, he likes to sit on a sunny wooden bench in the park.\n" +
                    "Today, Adam opens his lunch bag and smiles. Inside are two fresh apples.\n" +
                    "One is a big, shiny red apple. The other is a small green apple.\n" +
                    "\"Bismillah! Both apples look so good!\" says Adam happily.",
                "A Quiet New Face" to
                    "Adam looks down the long wooden bench. A quiet boy sits alone with no lunch bag.\n" +
                    "Adam waves right away with a friendly smile.\n" +
                    "\"Assalamu Alaikum! I am Adam,\" he says.\n" +
                    "\"Wa Alaikum Assalam, I am Hamza,\" says the boy softly. \"My family just moved here today. Our kitchen boxes are still closed.\"",
                "Pausing to Choose" to
                    "Adam wants to share his food with Hamza right away.\n" +
                    "First, his hand touches the small green apple. Then Adam decides to pause and think.\n" +
                    "\"Wait a second,\" thinks Adam. \"Good manners mean giving my friend what I love best for myself.\"",
                "The Bigger Red Apple" to
                    "Adam smiles wide and takes out the big red apple instead. He hands it to Hamza on a clean napkin.\n" +
                    "\"Here, Hamza! Please take this big red apple. It is very sweet!\" says Adam.\n" +
                    "\"Are you sure, Adam? That is your bigger apple!\" asks Hamza in surprise.\n" +
                    "\"Food tastes twice as good when we share!\" laughs Adam.",
                "A Brand-New Neighbor" to
                    "They sit and eat their apples in the warm sun. \"Where is your new home, Hamza?\" asks Adam.\n" +
                    "\"On Cedar Street, apartment 4B,\" smiles Hamza.\n" +
                    "Adam's eyes open wide with joy! \"No way! My family lives in 4A! You are my new neighbor!\"\n" +
                    "\"Alhamdulillah!\" grins Hamza. \"InshaAllah we will be best friends!\""
            ),
            moral = "True generosity means sharing your best, not just what is left over.",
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
            teaser = "Mariam cleans the kitchen quietly at night to surprise her tired mother.",
            chapters = listOf(
                "A Tireless Mother" to
                    "Mariam is fourteen years old. She lives with her parents, her baby sister, and her little brother Adam.\n" +
                    "Every day, Mariam's mother works very hard. She cares for the baby, cleans the house, and cooks warm soup for dinner.\n" +
                    "Tonight after dinner, Mother rubs her tired eyes. \"Let me rest on the sofa for five minutes, Mariam. Then I will wash the dishes.\"",
                "Peaceful Sleep" to
                    "Mariam brings a soft warm blanket from the hall. She covers her mother gently on the sofa.\n" +
                    "\"Please rest as long as you want, Mama. You worked so hard today,\" says Mariam softly.\n" +
                    "Two minutes later, her mother falls fast asleep.",
                "On Tiptoe to the Sink" to
                    "Mariam walks on tiptoe into the quiet kitchen. A tall stack of bowls and plates sits by the sink.\n" +
                    "Suddenly, her little brother Adam peeks into the room in his pajamas.\n" +
                    "\"Psst, Mariam! What are you doing?\" whispers Adam.\n" +
                    "\"Shh! Let Mama sleep. Come pass me that clean towel!\" whispers Mariam.",
                "Warm Soapy Bubbles" to
                    "Mariam fills the sink with warm soapy water. Quietly, Mariam and Adam wash every bowl and dry every spoon.\n" +
                    "They wipe the table clean and shining. Mariam puts Mother's favorite blue cup beside the tea kettle with a sweet note.\n" +
                    "\"Mama will smile so big tomorrow,\" whispers Adam happily.",
                "A Morning of Amazement" to
                    "In the morning, Mother walks into the clean, sunny kitchen. She stops in amazement!\n" +
                    "\"SubhanAllah! Who washed every dish?\" she asks softly.\n" +
                    "She opens the little note by the kettle: 'Thank you for all you do, Mama.'\n" +
                    "She hugs Mariam with happy tears. \"May Allah bless you, my sweet quiet helper!\""
            ),
            moral = "Helping your parents before they ask brings joy and light into the home.",
            vocab = listOf(
                VocabSpec("tiptoe", "/ˈtɪp.toʊ/", "noun", "Walking quietly on the very front of your feet.", "Mariam walked on tiptoe so her mother could sleep."),
                VocabSpec("soapy", "/ˈsoʊ.pi/", "adjective", "Filled with clean soap bubbles.", "Warm soapy water makes dishes clean and bright."),
                VocabSpec("kettle", "/ˈket.əl/", "noun", "A pot used for boiling water for tea.", "She placed a sweet note beside the tea kettle."),
                VocabSpec("amazement", "/əˈmeɪz.mənt/", "noun", "A feeling of very happy surprise.", "Mother looked around the clean kitchen in amazement.")
            ),
            questions = listOf(
                BookQuestion("Why did Mariam's mother fall asleep on the sofa?", listOf("She was bored", "She was very tired from caring for the family all day", "She had a cold", "The lights went out"), 1, "She had spent the whole day caring for the baby and cooking."),
                BookQuestion("How did Mariam make sure not to wake her mother?", listOf("She shut the bedroom door", "She walked softly on tiptoe", "She waited until noon", "She asked her brother to watch"), 1, "Mariam moved gently on tiptoe while cleaning the whole kitchen."),
                BookQuestion("What did Mother find beside the kettle in the morning?", listOf("A new pot", "A fresh cake", "A sweet thank-you note from Mariam", "Her lost glasses"), 2, "Mariam left a thoughtful note thanking her mother.")
            )
        ),

        // ==================== LEVEL 2 (400 Headwords — Clear & Easy Beginner Sentences) ====================
        createBook(
            level = 2, number = 1,
            title = "The Locked Wooden Box",
            setting = "Harbor Post Office",
            virtue = "Trustworthiness",
            teaser = "A ship captain asks Hasan to guard a heavy box for three days without looking inside.",
            chapters = listOf(
                "A Visitor at the Harbor" to
                    "Every afternoon, Hasan helps at his uncle's post shop near the harbor. Sea birds fly above the boats outside.\n" +
                    "One windy Tuesday, a tall ship captain walks in with a heavy wooden box tied with blue string.\n" +
                    "\"Assalamu Alaikum, young man! People say I can trust you,\" says the captain.\n" +
                    "\"Wa Alaikum Assalam, Captain! How can I help you?\" asks Hasan.\n" +
                    "\"My ship sails tonight. Can you keep this box safe until Friday?\"",
                "The Captain's Rule" to
                    "\"Of course, Captain! I will put it on the high shelf behind the desk,\" promises Hasan.\n" +
                    "The captain stops at the door and taps the box twice.\n" +
                    "\"There is one clear rule, Hasan,\" he says quietly. \"Please do not untie the blue string or open the box.\"\n" +
                    "\"You have my word, Captain,\" answers Hasan firmly. \"I will not touch the knot.\"",
                "The Loose Blue String" to
                    "On Thursday morning, Hasan cleans the high shelf. The heavy box moves a little, and the blue string slips off one corner!\n" +
                    "His friend Nabil hears a soft sound inside the box and runs over.\n" +
                    "\"Wait! Did you hear that?\" whispers Nabil. \"Maybe it is pearls or a sea map! Take one quick look, Hasan!\"\n" +
                    "\"Stop, Nabil! Step back,\" says Hasan, even though his curiosity grows strong.\n" +
                    "\"Just one second! We can tie the string back and he will never know!\"",
                "Resisting Curiosity" to
                    "Hasan looks at the tiny gap under the wooden lid. One small lift would show everything inside. Nobody else is in the shop.\n" +
                    "Then Hasan takes a calm breath and presses the lid shut without looking.\n" +
                    "\"No, Nabil,\" says Hasan clearly. \"A real promise stays strong even when nobody watches. Help me tie the string back.\"\n" +
                    "Nabil feels a bit shy and holds the box steady. \"You really keep your word, Hasan. Let us tie it tight.\"",
                "The Silver Seal" to
                    "On Friday afternoon, the captain returns and comes straight to inspect the blue knot.\n" +
                    "\"Hmm, nobody touched it,\" he smiles. He unties the string and opens the lid wide.\n" +
                    "Hasan blinks in surprise! Inside is only clean white sand and a tiny silver paper seal!\n" +
                    "\"Wait! I guarded a box of sand, Captain?!\" laughs Hasan.\n" +
                    "\"If anyone lifted the lid, that thin silver seal would break,\" smiles the captain. \"I needed an honest clerk for my harbor office, and you passed!\""
            ),
            moral = "Being honest when nobody is watching opens great doors in life.",
            vocab = listOf(
                VocabSpec("harbor", "/ˈhɑːr.bər/", "noun", "A sheltered port where ships dock safely.", "Fishing boats rest quietly inside the harbor."),
                VocabSpec("curiosity", "/ˌkjʊr.iˈɒs.ə.ti/", "noun", "A strong wish to know or see something secret.", "Hasan controlled his curiosity and honored his promise."),
                VocabSpec("inspect", "/ɪnˈspekt/", "verb", "To look at something very carefully.", "The captain inspected the blue knot carefully."),
                VocabSpec("seal", "/siːl/", "noun", "A mark showing something has not been opened.", "The silver seal proved nobody had peeked inside.")
            ),
            questions = listOf(
                BookQuestion("What tempted Hasan on Thursday?", listOf("Keeping the box", "Peeking inside when the string slipped loose", "Selling the cedar wood", "Going onto the ship"), 1, "The loose string tempted him to look inside, but he resisted."),
                BookQuestion("What was actually inside the heavy box?", listOf("Gold coins", "Old letters", "White sand and a tiny silver seal", "Spices from India"), 2, "The captain filled it with sand and a seal as a test of trust."),
                BookQuestion("What reward came from Hasan's trustworthiness?", listOf("A free boat", "A respected job at the shipping office", "A silver coin", "A trip across the sea"), 1, "The captain offered Hasan the clerk job because he proved his honesty.")
            )
        ),
        createBook(
            level = 2, number = 2,
            title = "The Missing Spice Jar",
            setting = "Old Town Market",
            virtue = "Avoiding Suspicion",
            teaser = "A jar of rare spice goes missing from Uncle Salim's shop, and people blame a quiet boy.",
            chapters = listOf(
                "A Fragrant Stall" to
                    "Uncle Salim runs a small spice shop in the old market. His stall is always fragrant with sweet spices and red saffron.\n" +
                    "On Wednesday afternoon, he looks up at his top shelf and stops in shock.\n" +
                    "\"SubhanAllah! Where is my glass jar of saffron?\" asks Uncle Salim. \"It was right here a minute ago!\"",
                "Pointing Fingers" to
                    "\"Uncle! Look at that boy by the corner!\" shouts a shopper. He points straight at young Rami.\n" +
                    "\"He stood right next to that shelf!\" says the shopper.\n" +
                    "\"Wait! I did not touch anything!\" says Rami softly. He only holds his mother's shopping list.",
                "Waiting for Proof" to
                    "\"Check his pockets, Salim!\" whispers another shopper nearby.\n" +
                    "Uncle Salim holds up a calm hand and shakes his head.\n" +
                    "\"Stop, brothers! We never accuse anyone without clear proof. Let us look carefully first.\"",
                "Searching Behind the Sacks" to
                    "\"Thank you, Uncle Salim,\" says Rami with a grateful smile. \"I only came to buy spices for my mother.\"\n" +
                    "\"Do not worry, son,\" says Uncle Salim warmly.\n" +
                    "He bends down to check behind the tall rice sacks and a wooden crate.",
                "The Squirrel on the Ledge" to
                    "Suddenly, Uncle Salim sees the glass jar behind the wooden crate! Up on the wall sits a brown squirrel eating walnuts!\n" +
                    "\"Aha! That little squirrel bumped my jar off the shelf!\" laughs Uncle Salim.\n" +
                    "The shoppers feel sorry and apologize to Rami. Rami smiles brightly and forgives them right away."
            ),
            moral = "Think well of people and always check the truth before blaming anyone.",
            vocab = listOf(
                VocabSpec("fragrant", "/ˈfreɪ.ɡrənt/", "adjective", "Having a pleasant, sweet smell.", "The spice market was fragrant with cardamom and mint."),
                VocabSpec("accuse", "/əˈkjuːz/", "verb", "To say someone did something wrong.", "Never accuse a person without real proof."),
                VocabSpec("proof", "/pruːf/", "noun", "Clear facts showing what really happened.", "Uncle Salim insisted on finding true proof first."),
                VocabSpec("crate", "/kreɪt/", "noun", "A large wooden box used to carry goods.", "The missing jar had rolled behind a wooden crate.")
            ),
            questions = listOf(
                BookQuestion("What went missing from Uncle Salim's spice stall?", listOf("A bag of salt", "A jar of rare saffron", "A brass scale", "A basket of dates"), 1, "A small glass jar of valuable saffron went missing from the shelf."),
                BookQuestion("Why did Uncle Salim stop the shoppers from searching Rami?", listOf("Rami was his son", "He refused to accuse anyone without proof", "The jar was cheap", "He was closing the shop"), 1, "He refused to blame anyone without clear proof."),
                BookQuestion("Who really knocked the jar off the shelf?", listOf("A stray dog", "A gust of wind", "A brown squirrel reaching for walnuts", "A delivery boy"), 2, "A brown squirrel bumped the jar off the shelf.")
            )
        ),
        createBook(
            level = 2, number = 3,
            title = "The Muddy Boots",
            setting = "Mountain Village",
            virtue = "Cleanliness & Respect",
            teaser = "Why did a famous builder clean a stranger's muddy boots outside the village hall?",
            chapters = listOf(
                "Rain on the Mountain Trail" to
                    "Heavy rain falls on the mountain trail and turns the ground into brown mud.\n" +
                    "People from the village hurry into the warm town hall. Today, a famous builder is coming to talk about making clean, bright homes.\n" +
                    "Everyone wants a good seat near the front.",
                "A Pair of Muddy Boots" to
                    "\"Assalamu Alaikum, Dawud! Hurry before all the seats are full!\" calls his cousin Omar.\n" +
                    "\"Wa Alaikum Assalam! Go ahead,\" says Dawud.\n" +
                    "Near the front door, Dawud sees a pair of boots covered in thick mud.",
                "By the Courtyard Tap" to
                    "Outside by the water tap, Dawud sees an older man in a plain gray coat. The man is wiping those muddy boots with a clean damp cloth.\n" +
                    "\"Assalamu Alaikum, Uncle! Are you the hall cleaner?\" asks Dawud kindly. \"Let me help wash that cloth for you!\"",
                "Many Hands Make Light Work" to
                    "\"Wa Alaikum Assalam, my son! Thank you. Two people finish faster than one!\" smiles the older man.\n" +
                    "Together they clean all the mud off until the boots look spotless. Then they put them neatly by the door.",
                "The Guest on Stage" to
                    "Minutes later, the host speaks into the microphone: \"Please welcome our famous guest builder, Master Yusuf!\"\n" +
                    "Dawud gasps! The exact man in the plain coat walks onto the stage!\n" +
                    "He smiles straight at Dawud. \"Cleanliness and humility are the first bricks of every great home.\""
            ),
            moral = "Great people stay humble and gladly help keep shared places clean.",
            vocab = listOf(
                VocabSpec("trail", "/treɪl/", "noun", "A path through hills, fields, or woods.", "Rain turned the mountain trail into soft mud."),
                VocabSpec("damp", "/dæmp/", "adjective", "Slightly wet.", "He wiped the clay away with a clean damp cloth."),
                VocabSpec("spotless", "/ˈspɒt.ləs/", "adjective", "Completely clean without a single mark.", "The boots looked spotless when they finished."),
                VocabSpec("humility", "/hjuːˈmɪl.ə.ti/", "noun", "Being modest and never acting proud or above others.", "Humility makes a wise person even more respected.")
            ),
            questions = listOf(
                BookQuestion("What was the man in the wool coat doing outside the hall?", listOf("Collecting tickets", "Cleaning someone's muddy boots neatly", "Fixing the roof", "Selling umbrellas"), 1, "He quietly cleaned a muddy pair of boots near the water tap."),
                BookQuestion("Who did Dawud think the man was?", listOf("The hall caretaker", "His uncle", "A bus driver", "A shoe seller"), 0, "Because the man acted so humbly, Dawud thought he was the cleaner."),
                BookQuestion("What was the twist when the talk began?", listOf("The talk was canceled", "The humble man was the famous guest speaker", "The boots belonged to Dawud", "It started to snow"), 1, "The famous builder himself had cleaned the boots with humility.")
            )
        ),
        createBook(
            level = 2, number = 4,
            title = "The Cracked Milk Pitcher",
            setting = "Country Farm",
            virtue = "Honest Trade",
            teaser = "A little rainwater drips into Farmer Idris's milk jug. What will he do?",
            chapters = listOf(
                "Sunrise on the Farm" to
                    "At sunrise, Farmer Idris finishes milking his cows. He lines up his shining milk cans for the town market.\n" +
                    "Suddenly, his son Sami calls out from the corner of the barn.\n" +
                    "\"Oh no, Father! A loose roof tile dripped rainwater into the third milk jug!\"",
                "Barely Half a Cup" to
                    "Farmer Idris picks up the jug and looks closely under the lamp.\n" +
                    "\"It is only half a cup of clean rain, Father,\" says Sami. \"Nobody at the market will ever taste it!\"\n" +
                    "The jug is still almost full of fresh white milk.",
                "Listening to Conscience" to
                    "Farmer Idris shakes his head firmly and puts the jug to the side.\n" +
                    "\"No, Sami,\" he says calmly. \"Even if buyers do not taste it, my conscience knows it is not pure milk.\"\n" +
                    "\"We must always sell people the exact thing we promise.\"",
                "For Our Own Breakfast" to
                    "\"So what will we do with this jug, Father?\" asks Sami.\n" +
                    "\"We will keep it for our own family breakfast,\" smiles Idris.\n" +
                    "\"Only one hundred percent pure milk goes to our market buyers today.\"",
                "The Unannounced Inspector" to
                    "At noon, a town food checker arrives unannounced with a glass tool. \"Assalamu Alaikum! We are checking milk purity today!\"\n" +
                    "He tests every can on Idris's table and smiles wide!\n" +
                    "\"MashaAllah! One hundred percent pure!\" People hear the news and buy all of Idris's milk before sunset."
            ),
            moral = "Honest business earns people's trust and brings lasting blessing.",
            vocab = listOf(
                VocabSpec("pure", "/pjʊər/", "adjective", "Clean and not mixed with anything else.", "Idris promised to sell only pure, fresh milk."),
                VocabSpec("conscience", "/ˈkɒn.ʃəns/", "noun", "The inner voice guiding you between right and wrong.", "His honest conscience would not allow cheating."),
                VocabSpec("unannounced", "/ˌʌn.əˈnaʊnst/", "adjective", "Happening suddenly without warning.", "The inspector arrived unannounced at noon."),
                VocabSpec("purity", "/ˈpjʊr.ə.ti/", "noun", "The quality of being completely clean and unmixed.", "His milk earned the top mark for purity.")
            ),
            questions = listOf(
                BookQuestion("What accidentally fell into one milk pitcher?", listOf("A dry leaf", "Rainwater from a loose roof tile", "A spoon of flour", "Dust from the road"), 1, "Rainwater dripped through a loose tile into the milk jug."),
                BookQuestion("What did Idris do with the diluted pitcher?", listOf("He sold it quietly", "He lowered the price secretly", "He kept it aside for his own family instead of selling it", "He poured it in the street"), 2, "He refused to sell mixed milk as pure milk."),
                BookQuestion("What happened at the market at noon?", listOf("A surprise purity check proved his milk was 100% pure", "The market closed", "Rain ruined the stalls", "Nobody bought milk"), 0, "An unannounced quality check proved his milk was completely pure.")
            )
        ),
        createBook(
            level = 2, number = 5,
            title = "The Two Letters",
            setting = "Coastal Post Boat",
            virtue = "Keeping Promises",
            teaser = "Faris promises to deliver an urgent letter before five, even when the ferry stops working.",
            chapters = listOf(
                "An Urgent Envelope" to
                    "Old Doctor Amin hurries to the harbor dock holding a closed white letter.\n" +
                    "\"Assalamu Alaikum, Faris! I need your help,\" says the doctor.\n" +
                    "\"Can you take this signed medicine paper to the clinic across the bay before five o'clock?\"",
                "A Promise Given" to
                    "\"Wa Alaikum Assalam, Doctor!\" says Faris. He puts the letter safely inside his jacket.\n" +
                    "\"I give you my word. It will reach the clinic before sunset, InshaAllah!\"\n" +
                    "\"Thank you so much, Faris!\" smiles Doctor Amin.",
                "The Ferry Stalls" to
                    "At three o'clock, the ferry boat engine makes a loud noise and stops right at the dock!\n" +
                    "\"Sorry, everyone! No ferry until tomorrow!\" calls the boat driver.\n" +
                    "\"Let us go home, Faris,\" sighs a neighbor. \"We can try again tomorrow.\"",
                "Five Miles Around the Bay" to
                    "Faris looks at the low sun and ties his shoes tight.\n" +
                    "\"No, Uncle! I gave my word to the doctor,\" says Faris.\n" +
                    "\"The bridge around the bay is five miles. If I run steadily, I can still get there on time!\"",
                "Just Before Five" to
                    "With ten minutes left, Faris runs into the clinic and hands over the white letter.\n" +
                    "The nurse smiles in huge relief!\n" +
                    "\"Alhamdulillah! Faris, this paper gives urgent medicine to three newborn babies tonight! Thank you for keeping your word!\""
            ),
            moral = "Keeping your promise can help others in ways you never expected.",
            vocab = listOf(
                VocabSpec("ferry", "/ˈfer.i/", "noun", "A boat that carries people across a river or bay.", "The afternoon ferry crosses the bay in twenty minutes."),
                VocabSpec("clinic", "/ˈklɪn.ɪk/", "noun", "A small medical center where doctors treat patients.", "Faris delivered the urgent form to the clinic."),
                VocabSpec("steadily", "/ˈsted.əl.i/", "adverb", "At a calm, even pace without giving up.", "He jogged steadily all the way around the bay."),
                VocabSpec("relief", "/rɪˈliːf/", "noun", "A warm feeling when worry finally disappears.", "The nurse smiled in deep relief when he arrived.")
            ),
            questions = listOf(
                BookQuestion("Why couldn't Faris take the ferry across the bay?", listOf("He lost his ticket", "The ferry engine broke down at the dock", "The sea was frozen", "The ferry left early"), 1, "The ferry engine stopped working at the dock."),
                BookQuestion("How did Faris keep his promise?", listOf("He sent a text", "He waited for tomorrow", "He walked and jogged five miles around the bridge", "He asked a stranger"), 2, "He ran five miles around the bridge to keep his promise."),
                BookQuestion("Why was the letter so urgently needed?", listOf("It was a birthday card", "It released medicine for three newborn babies", "It was a house key", "It was a school grade"), 1, "The signed paper let the clinic give urgent medicine to three newborn babies.")
            )
        ),
        createBook(
            level = 2, number = 6,
            title = "The Quiet Seat in the Library",
            setting = "Town Library",
            virtue = "Consideration for Others",
            teaser = "How did one polite smile turn a noisy group into the quietest readers in the library?",
            chapters = listOf(
                "Noise in the Reading Hall" to
                    "The town library is cool and quiet. Suddenly, four excited boys walk in and pull their chairs out loudly.\n" +
                    "Their chairs scrape across the wooden floor.\n" +
                    "\"Hey, look at this huge dinosaur book!\" laughs one boy very loudly.",
                "A Tired Student Nearby" to
                    "At the next table sits an older student. He is studying for a big doctor's exam tomorrow.\n" +
                    "He looks very tired and rubs his head quietly.\n" +
                    "He does not get angry, even though it is hard for him to read.",
                "Choosing Kindness Over Anger" to
                    "Young Samira watches from the next table. She does not want to glare angrily or scold the boys.\n" +
                    "\"Shouting will only make more noise,\" thinks Samira.\n" +
                    "Instead, she stands up and walks over with a warm smile.",
                "A Gentle Request" to
                    "\"Assalamu Alaikum, brothers! That dinosaur book looks so cool!\" whispers Samira.\n" +
                    "\"That brother next to us has a big exam tomorrow. Can we speak softly so he can pass?\"\n" +
                    "\"Wa Alaikum Assalam! Oh, we did not see him! Thank you for telling us so nicely!\" says the tallest boy.",
                "A Sweet Box of Dates" to
                    "All afternoon, the four boys stay quiet and considerate.\n" +
                    "Two weeks later, a box of sweet dates sits on the library desk with a happy note:\n" +
                    "\"Alhamdulillah, I passed my exam! Thank you for the kind quiet that helped me study!\""
            ),
            moral = "Polite, kind advice works much better than angry words.",
            vocab = listOf(
                VocabSpec("scrape", "/skreɪp/", "verb", "To drag something loudly across a hard surface.", "Lift your chair gently so it does not scrape the floor."),
                VocabSpec("glare", "/ɡleər/", "verb", "To look at someone in an angry way.", "Samira smiled kindly instead of glaring."),
                VocabSpec("scold", "/skoʊld/", "verb", "To speak angrily to someone for a mistake.", "Polite reminders work better than scolding."),
                VocabSpec("considerate", "/kənˈsɪd.ər.ət/", "adjective", "Careful not to disturb or hurt other people.", "Being considerate makes shared spaces peaceful.")
            ),
            questions = listOf(
                BookQuestion("Who was disturbed by the noise in the library?", listOf("The librarian's cat", "A student studying for a medical exam", "A sleeping baby", "A tour group"), 1, "An older student was trying to study for an important medical exam."),
                BookQuestion("How did Samira ask the boys to quiet down?", listOf("She shouted across the room", "She called the guard", "She spoke politely and explained the student's exam", "She wrote an angry note"), 2, "Her warm, polite request made the boys quiet down right away."),
                BookQuestion("What appeared at the library two weeks later?", listOf("A box of pencils", "Sweet dates and a thank-you card from the student who passed", "New chairs", "A quiet sign"), 1, "The student passed his exam and shared sweet dates to say thank you.")
            )
        ),
        createBook(
            level = 2, number = 7,
            title = "The Borrowed Umbrella",
            setting = "Subway Station",
            virtue = "Gratitude",
            teaser = "A kind stranger lends Malik a green umbrella in a storm. How will Malik return it?",
            chapters = listOf(
                "Trapped by the Storm" to
                    "A heavy downpour falls suddenly outside the train station. Malik stops on the steps holding his paper school map.\n" +
                    "\"Oh no! If I walk out now, the rain will ruin my whole project!\" worries Malik.\n" +
                    "He has no coat and no umbrella.",
                "A Kind Stranger's Gift" to
                    "A smiling grandfather steps over and puts a sturdy green umbrella into Malik's hands.\n" +
                    "\"Assalamu Alaikum, son! Take this. My home is right across the street!\" says the old man.\n" +
                    "\"Thank you so much, Uncle! How can I give it back?\" calls Malik, but the man runs quickly across the road.",
                "Waiting on Sunny Mornings" to
                    "The next sunny morning, Malik cleans and dries the green umbrella neatly.\n" +
                    "He waits by the station steps before school. He waits again the next day.\n" +
                    "Three days pass, but the kind grandfather does not walk by.",
                "The Hidden Tag" to
                    "On the third evening, Malik's sister looks closely at the wooden handle.\n" +
                    "\"Wait, Malik! Look at this tiny tag stitched inside the strap!\" she says. \"It says 'Al-Noor Bookshop'!\"\n" +
                    "\"Alhamdulillah! That shop is only two streets away!\" grins Malik.",
                "The Warm Bookshop" to
                    "A little bell rings as Malik walks into Al-Noor Bookshop. There stands the smiling grandfather behind the desk!\n" +
                    "\"Assalamu Alaikum, Uncle! I am so grateful. My project got an A!\" says Malik.\n" +
                    "\"SubhanAllah, what great manners!\" beams the shop owner. \"Pick any story book you like as my gift!\""
            ),
            moral = "Saying thank you and returning kindness makes joy grow twice as big.",
            vocab = listOf(
                VocabSpec("downpour", "/ˈdaʊn.pɔːr/", "noun", "Very heavy rain falling suddenly.", "A sudden downpour trapped commuters at the exit."),
                VocabSpec("sturdy", "/ˈstɜːr.di/", "adjective", "Strong and well made.", "A sturdy umbrella will not bend in the wind."),
                VocabSpec("stitched", "/stɪtʃt/", "adjective", "Sewn firmly with thread.", "A small shop tag was stitched inside the handle."),
                VocabSpec("grateful", "/ˈɡreɪt.fəl/", "adjective", "Feeling and showing sincere thanks.", "Malik was grateful and determined to return the favor.")
            ),
            questions = listOf(
                BookQuestion("Why did Malik urgently need an umbrella?", listOf("He had new shoes", "His paper school project would be ruined by rain", "He was sick", "He had a cat"), 1, "Heavy rain would have ruined his paper school project."),
                BookQuestion("What clue helped Malik find the umbrella's owner?", listOf("A phone number", "A small tag stitched inside reading 'Al-Noor Bookshop'", "A yellow ribbon", "A receipt"), 1, "The stitched tag inside the handle led him straight to the bookshop."),
                BookQuestion("How did the bookseller react?", listOf("He was surprised and gifted Malik a book", "He did not remember him", "He asked for money", "He closed the shop"), 0, "Happy with Malik's gratitude, he gifted him a storybook.")
            )
        ),
        createBook(
            level = 2, number = 8,
            title = "The Neighbor's Fig Tree",
            setting = "Garden Wall",
            virtue = "Neighborly Rights",
            teaser = "Sweet purple figs hang over Taha's garden wall. Should he pick them first or ask?",
            chapters = listOf(
                "Purple Figs in August" to
                    "In August, Uncle Rashid's tall fig tree is full of fruit. Two big branches hang over the wall into Taha's backyard.\n" +
                    "\"Look, Baba! Ripe purple figs are hanging right over our grass!\" calls Taha happily.\n" +
                    "\"May I pick two of them right now?\"",
                "Where the Roots Grow" to
                    "Taha's father smiles gently and puts a hand on Taha's shoulder.\n" +
                    "\"Hold on, Taha,\" says his father. \"The branch hangs over our yard, but the tree grows in Uncle Rashid's garden.\"\n" +
                    "\"We must always ask permission from our neighbor first.\"",
                "Knocking on the Gate" to
                    "\"You are right, Baba! I will go ask him now,\" says Taha cheerfully.\n" +
                    "Taha walks around the corner to the next house. He knocks politely on the wooden garden gate.\n" +
                    "Uncle Rashid opens the gate with a warm smile.",
                "A Polite Question" to
                    "\"Assalamu Alaikum, Uncle Rashid! Some ripe figs from your tree hang over our wall,\" says Taha politely.\n" +
                    "\"May I have your permission to pick one or two?\"\n" +
                    "\"Wa Alaikum Assalam, Taha! MashaAllah, what good manners! Wait right here one minute!\"",
                "A Full Woven Basket" to
                    "Uncle Rashid comes back holding a full woven basket of the sweetest purple figs from the top of the tree.\n" +
                    "\"Please take this whole basket home to your family!\" smiles Uncle Rashid.\n" +
                    "\"Respect between neighbors always brings joy and abundance!\""
            ),
            moral = "Respecting your neighbors and asking permission brings love and abundance.",
            vocab = listOf(
                VocabSpec("ripe", "/raɪp/", "adjective", "Fully grown and ready to eat.", "The ripe purple figs tasted sweet like honey."),
                VocabSpec("permission", "/pərˈmɪʃ.ən/", "noun", "Agreement allowing you to do something.", "Always ask permission before taking something."),
                VocabSpec("woven", "/ˈwoʊ.vən/", "adjective", "Made by crossing reeds or threads together.", "Uncle Rashid filled a woven basket with fruit."),
                VocabSpec("abundance", "/əˈbʌn.dəns/", "noun", "A large, generous amount of something good.", "Respect between neighbors brings joy and abundance.")
            ),
            questions = listOf(
                BookQuestion("Why didn't Taha pick the figs right away?", listOf("They were sour", "The tree's roots belonged to his neighbor, so he wanted permission", "They were too high", "He disliked figs"), 1, "He respected his neighbor's rights by asking permission first."),
                BookQuestion("What did Uncle Rashid do after Taha knocked politely?", listOf("He cut the branch", "He shared a full basket of the best figs", "He said no", "He asked Taha to pay"), 1, "Happy with Taha's manners, he shared a whole basket of sweet figs."),
                BookQuestion("What lesson does this story teach?", listOf("Plant your own trees", "Respecting neighbors and asking permission earns warmth and trust", "Eat fruit in winter", "Build taller walls"), 1, "Respecting neighbors builds love and friendship.")
            )
        ),
        createBook(
            level = 2, number = 9,
            title = "The Silver Pocket Watch",
            setting = "Antique Repair Shop",
            virtue = "Doing Work Well (Itqan)",
            teaser = "Why did Ibrahim spend extra time cleaning a tiny hidden gear nobody would ever see?",
            chapters = listOf(
                "A Stopped Silver Watch" to
                    "Ibrahim is sixteen years old. He works as an apprentice in Master Hamza's clock shop.\n" +
                    "One afternoon, Master Hamza hands him an old silver pocket watch.\n" +
                    "\"Assalamu Alaikum, Ibrahim! Please clean every tiny gear inside before you close the cover.\"",
                "Polishing Under the Lamp" to
                    "\"Wa Alaikum Assalam, Master! I will clean every piece with care,\" replies Ibrahim.\n" +
                    "He sits under the bright desk lamp with his small brush.\n" +
                    "Soon, all the front brass wheels begin to gleam cleanly.",
                "The Hidden Back Gear" to
                    "Deep at the back sits one tiny hidden gear. His friend Yasir puts on his coat.\n" +
                    "\"Ibrahim, it is time to close!\" calls Yasir.\n" +
                    "\"Nobody ever opens the back lid. Skip that tiny gear and come eat dinner!\"",
                "Excellence When Unseen" to
                    "Ibrahim shakes his head with a calm smile.\n" +
                    "\"No, Yasir. Good work means doing every part well, even when nobody sees it,\" says Ibrahim.\n" +
                    "He stays twenty extra minutes until the hidden gear turns smoothly.",
                "The Museum Curator" to
                    "Next morning, the watch owner opens the back lid with a small glass lens and gasps!\n" +
                    "\"SubhanAllah! Even the deepest hidden gear is spotless!\" he smiles.\n" +
                    "\"I work at the city museum. Ibrahim, would you like to join us and restore historic clocks?\""
            ),
            moral = "Doing your work well even in hidden places prepares you for great things.",
            vocab = listOf(
                VocabSpec("apprentice", "/əˈpren.tɪs/", "noun", "A young person learning a craft from a master.", "Ibrahim worked carefully as a watchmaker's apprentice."),
                VocabSpec("gear", "/ɡɪər/", "noun", "A toothed wheel inside a clock or machine.", "Every tiny gear must stay clean for a watch to run."),
                VocabSpec("gleam", "/ɡliːm/", "verb", "To shine cleanly and brightly.", "The polished brass began to gleam under the lamp."),
                VocabSpec("restore", "/rɪˈstɔːr/", "verb", "To repair something old back to fine condition.", "Experts restore historic clocks with patience.")
            ),
            questions = listOf(
                BookQuestion("Why was Ibrahim tempted to skip the tiny back gear?", listOf("It was broken", "Nobody would normally see it inside the closed case", "He had no tools", "Master Hamza told him to skip it"), 1, "It sat deep inside the watch where people normally never look."),
                BookQuestion("Why did Ibrahim polish the hidden gear anyway?", listOf("He wanted extra pay", "He believed in excellence (Itqan) even when unseen", "He had nothing else to do", "The customer watched him"), 1, "Doing work well means working sincerely whether seen or unseen."),
                BookQuestion("Who did the customer turn out to be?", listOf("A museum clock inspector who offered Ibrahim a rare opportunity", "A baker", "Ibrahim's uncle", "A journalist"), 0, "The customer checked inside and invited Ibrahim to restore museum clocks.")
            )
        ),
        createBook(
            level = 2, number = 10,
            title = "The Lantern on the Path",
            setting = "Hillside Village",
            virtue = "Removing Harm",
            teaser = "Salma and Zaid clear a sharp rock from a dark path, and a foggy night brings a big surprise.",
            chapters = listOf(
                "A Sharp Stone on the Curve" to
                    "Outside the hillside village, the dirt path turns sharply near a deep ditch.\n" +
                    "\"Whoa! Zaid, look at this sharp stone!\" calls Salma.\n" +
                    "\"Someone walking in the dark could trip and fall right into the ditch!\"",
                "Fetching the Lever" to
                    "Zaid pushes the big rock with his shoe, but it does not move at all.\n" +
                    "\"It is too heavy for our hands,\" says Zaid.\n" +
                    "\"Let us get the strong wooden lever from our shed. That will move it!\"",
                "Rolling the Danger Away" to
                    "They slide the wooden lever under the sharp stone.\n" +
                    "\"Ready? One, two, three, Bismillah!\" calls Zaid.\n" +
                    "They push together hard, and the heavy rock rolls safely off the path!",
                "Smooth Gravel and Warm Light" to
                    "\"Alhamdulillah! Let us fill the hole with smooth gravel,\" says Salma happily.\n" +
                    "\"Can we hang our extra glass lantern on this wooden post too?\"\n" +
                    "\"Great idea!\" smiles Zaid. \"Removing harm from the road is charity!\"",
                "The Midnight Doctor" to
                    "That night, thick white fog covers the whole hill. Next morning, the village doctor stops at Salma's gate.\n" +
                    "\"Thank you both so much!\" smiles the doctor.\n" +
                    "\"In last night's thick fog, your smooth path and bright lantern kept me safe so I reached a sick neighbor in time!\""
            ),
            moral = "Removing anything harmful from people's path is a great act of charity.",
            vocab = listOf(
                VocabSpec("ditch", "/dɪtʃ/", "noun", "A narrow trench along the side of a road.", "Stay away from the deep ditch in the dark."),
                VocabSpec("lever", "/ˈlev.ər/", "noun", "A strong bar used to lift or move a heavy weight.", "They used a wooden lever to roll the heavy rock."),
                VocabSpec("gravel", "/ˈɡræv.əl/", "noun", "Small smooth stones used to cover paths.", "They filled the hole neatly with gravel."),
                VocabSpec("fog", "/fɒɡ/", "noun", "Thick low cloud that makes it hard to see.", "Thick white fog covered the hillside at midnight.")
            ),
            questions = listOf(
                BookQuestion("What danger did Salma spot on the village path?", listOf("A fallen tree", "A sharp rock right on a dark bend", "A broken bridge", "A stray animal"), 1, "A sharp stone stuck out on a dark curve beside a ditch."),
                BookQuestion("What two things did Salma and her brother do?", listOf("Put up a fence", "Rolled the rock away and hung a lantern", "Closed the path", "Called the mayor"), 1, "They moved the rock, filled the hole, and hung a lantern."),
                BookQuestion("Who was saved from falling that foggy night?", listOf("The postman", "The village doctor rushing to help a neighbor", "A lost traveler", "A shepherd"), 1, "The doctor safely reached a sick neighbor thanks to their cleared, lit path.")
            )
        )
    )
}
