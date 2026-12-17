package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

internal object BookCatalogLevels3To4 {

    val books: List<GradedBook> = listOf(
        // ==================== LEVEL 3 (600 Headwords — 6 Simple Chapters Each) ====================
        createBook(
            level = 3, number = 1,
            title = "The Ticket in the Coat",
            setting = "Intercity Train Station",
            virtue = "Honesty",
            teaser = "A young traveler buys a secondhand winter coat—and discovers a folded envelope sewn into the lining.",
            chapters = listOf(
                "A Warm Winter Coat" to
                    "Winter arrived early in the northern town, so Sami stepped into the charity shop looking for a warm wool coat.\n" +
                    "\"Assalamu Alaikum, Auntie! This gray coat fits me perfectly,\" Sami smiled. \"Wa Alaikum Assalam! May it keep you warm all winter,\" she replied.",
                "Something in the Lining" to
                    "Later on the breezy train platform, Sami reached deep into the inner pocket.\n" +
                    "His fingers brushed a crisp paper envelope tucked inside an open seam beneath the smooth lining!",
                "The Name on the Envelope" to
                    "Sami pulled the envelope out gently. Inside lay a return rail pass and three crisp bills—enough savings for a year of university books!\n" +
                    "Neat ink on the front read: 'For Grandfather Kareem—Spring Visit.'",
                "Missing the Train" to
                    "\"Whoa, Sami! You paid for the coat fair and square—keep it!\" whispered his friend Rami. \"Our train leaves in ten minutes!\"\n" +
                    "\"No, Rami, that is someone's family savings,\" Sami said calmly. \"I will catch the evening train—right now I am going back to the shop!\"",
                "Checking the Donation Log" to
                    "Back at the counter, Sami laid the envelope down. \"Auntie, I found this sewn inside the coat's lining.\"\n" +
                    "The manager gasped and checked her log. \"SubhanAllah! Sister Nadia donated this coat yesterday—let me call her family right now!\"",
                "A Joyful Reunion" to
                    "An hour later, a beaming father hurried in. \"Assalamu Alaikum! My daughter accidentally donated my coat with our grandfather's savings inside!\"\n" +
                    "\"Alhamdulillah everything is safe, Uncle,\" Sami smiled. \"JazakAllahu khayran—your honesty saved my father's spring reunion!\""
            ),
            moral = "True provision is pure; returning lost property brings joy to others and peace to your soul.",
            vocab = listOf(
                VocabSpec("lining", "/ˈlaɪ.nɪŋ/", "noun", "The smooth inner cloth sewn inside a coat.", "The envelope had slipped beneath the coat's lining."),
                VocabSpec("seam", "/siːm/", "noun", "The line where two pieces of cloth are sewn together.", "He noticed a small open seam inside the pocket."),
                VocabSpec("savings", "/ˈseɪ.vɪŋz/", "noun", "Money carefully kept for an important purpose.", "The family had gathered their savings for the trip."),
                VocabSpec("reunion", "/riːˈjuː.njən/", "noun", "A happy meeting of family or friends after time apart.", "Honesty made the grandfather's spring reunion possible.")
            ),
            questions = listOf(
                BookQuestion("Where did Sami find the hidden envelope?", listOf("Under a train seat", "Tucked inside the seam of a thrift-shop coat", "On the platform floor", "Inside a library book"), 1, "It had slipped into the inner seam of his secondhand winter coat."),
                BookQuestion("How did the shop manager locate the rightful owner?", listOf("By checking the donation log", "By posting on the wall", "By asking passengers", "By reading a newspaper"), 0, "The charity shop kept a neat log of recent donations."),
                BookQuestion("How had the money ended up in the shop?", listOf("It was a gift", "A daughter accidentally donated the coat with the envelope inside", "Someone threw it away", "The shopkeeper hid it"), 1, "The coat had been donated by mistake while the travel savings were still inside.")
            )
        ),
        createBook(
            level = 3, number = 2,
            title = "The Whispering Well",
            setting = "Desert Oasis",
            virtue = "Cleanliness of Water",
            teaser = "Why did the village well suddenly turn cloudy, and who solved the quiet mystery before dusk?",
            chapters = listOf(
                "Water of the Oasis" to
                    "Every family in the desert oasis relied on the old stone spring well for sweet drinking water.\n" +
                    "One warm Thursday, young Nadia pulled up her bucket and frowned.",
                "Cloudy Buckets" to
                    "\"Auntie Zahra, look at this water! It is cloudy with tiny bits of bark and dust!\" Nadia called out.\n" +
                    "\"Oh dear! Is our spring drying up?\" Auntie Zahra worried. \"Let us check around the rim first,\" Nadia said calmly.",
                "Grandfather's Rule" to
                    "Nadia fetched a bright lantern and climbed onto the clean stone ledge.\n" +
                    "She remembered her grandfather's wise words: \"We must safeguard clean water for every living soul in the oasis.\"",
                "The Cracked Cover" to
                    "\"Uncle Tariq, come look up here!\" Nadia called to the village carpenter.\n" +
                    "\"The old wooden cover on the arch has a wide crack! Every afternoon, desert wind blows dry palm leaves straight down into our spring!\"",
                "Building a Hinged Lid" to
                    "\"MashaAllah, sharp eyes, Nadia!\" Uncle Tariq grinned, fetching smooth cedar planks and brass hinges.\n" +
                    "Before sunset, they built a sturdy hinged cover and swept every flagstone around the well spotless.",
                "Sparkling by Dawn" to
                    "At dawn, Nadia drew a crystal-clear bucket and gasped—something silver gleamed on the clean stone rim!\n" +
                    "\"SubhanAllah—my lost silver bangle!\" cried the elderly village midwife nearby. \"JazakAllahu khayran, Nadia—clean water and a lost treasure!\""
            ),
            moral = "Protecting shared water and keeping our environment pure safeguards the entire community.",
            vocab = listOf(
                VocabSpec("oasis", "/oʊˈeɪ.sɪs/", "noun", "A fertile green spot with water in a desert.", "Date palms shaded the peaceful desert oasis."),
                VocabSpec("cloudy", "/ˈklaʊ.di/", "adjective", "Not clear; slightly muddy or misty.", "The bucket of water looked cloudy with dust."),
                VocabSpec("hinged", "/hɪndʒd/", "adjective", "Attached so a lid or door swings open smoothly.", "Her uncle built a sturdy hinged cover for the well."),
                VocabSpec("safeguard", "/ˈseɪf.ɡɑːrd/", "verb", "To protect carefully from harm or dirt.", "Everyone must safeguard clean drinking water.")
            ),
            questions = listOf(
                BookQuestion("What worried the oasis villagers on Thursday?", listOf("The bucket broke", "The well water turned cloudy", "The palm trees fell", "A sandstorm blocked the road"), 1, "The normally clear spring water looked cloudy with bark and dust."),
                BookQuestion("What caused the water to get dirty?", listOf("A cracked wooden cover letting leaves blow in", "Too many buckets", "Heavy rain", "A broken rope"), 0, "Nadia inspected closely and spotted a cracked cover letting debris fall inside."),
                BookQuestion("What did Nadia and her uncle build to solve the problem?", listOf("A new wall", "A clean hinged cedar cover", "A second well", "A cloth roof"), 1, "A tidy hinged cover kept the spring pure and spotless.")
            )
        ),
        createBook(
            level = 3, number = 3,
            title = "The Carpenter's Straight Line",
            setting = "Timber Workshop",
            virtue = "Honesty in Craft",
            teaser = "A wealthy merchant offers double pay if young Tariq hides a cracked beam inside a painted wall.",
            chapters = listOf(
                "An Urgent Porch" to
                    "In his father's busy workshop, Tariq inspected every plank of timber twice.\n" +
                    "\"Assalamu Alaikum, young craftsman! Can you finish my wooden porch by tonight?\" asked a hurried wealthy merchant.",
                "A Hidden Flaw" to
                    "\"Wa Alaikum Assalam, sir! Let me saw the main oak pillar first,\" Tariq replied.\n" +
                    "Suddenly he halted his saw: \"Oh no! Look right inside this timber—there is a deep hidden flaw!\"",
                "The Tempting Offer" to
                    "The merchant checked his gold watch impatiently. \"Just pack that crack with glue and thick white paint!\"\n" +
                    "\"I will pay you double if you finish tonight—nobody will ever see inside!\"",
                "Safety Over Gold" to
                    "Tariq set down his paintbrush calmly. \"Forgive me, sir, but if a strong winter gale strikes and that cracked pillar snaps, someone in your family could get hurt.\"\n" +
                    "\"An honest reputation is worth far more than gold,\" Tariq added. \"Give me until sunrise—I will cut a fresh solid oak pillar tonight.\"",
                "Working by Lamplight" to
                    "Tariq stayed up faithfully under his workshop lamp, planing and fitting a rock-solid oak beam.\n" +
                    "By sunrise, the straight, sturdy porch stood ready without a single shortcut.",
                "Tested by the Gale" to
                    "Two months later, a fierce winter gale tore weak awnings down the lane—while the merchant's oak porch stood without a creak!\n" +
                    "Next morning the humbled merchant knocked warmly: \"JazakAllahu khayran, Tariq! Your straight line saved my home—every neighbor on my street wants your honest shop!\""
            ),
            moral = "Refusing to hide defects protects people and builds a reputation stronger than oak.",
            vocab = listOf(
                VocabSpec("timber", "/ˈtɪm.bər/", "noun", "Strong wood prepared for building.", "Good builders inspect every piece of timber carefully."),
                VocabSpec("flaw", "/flɔː/", "noun", "A crack, mistake, or weakness in something.", "An honest craftsman never hides a dangerous flaw."),
                VocabSpec("gale", "/ɡeɪl/", "noun", "A very strong, fierce wind.", "The winter gale tested every roof in town."),
                VocabSpec("reputation", "/ˌrep.jʊˈteɪ.ʃən/", "noun", "The good name people know you for.", "Honest work builds a lasting reputation.")
            ),
            questions = listOf(
                BookQuestion("What problem did Tariq find in the wooden pillar?", listOf("It was too short", "A deep hidden crack inside the wood", "The color was wrong", "It was wet"), 1, "He noticed a serious structural crack inside the timber."),
                BookQuestion("Why did Tariq refuse the buyer's offer of double pay?", listOf("He was too tired", "Hiding a flaw is dishonest and unsafe", "He ran out of paint", "His father locked the door"), 1, "He refused to cheat or risk anyone's safety."),
                BookQuestion("What proved Tariq right two months later?", listOf("A winter gale struck and his solid oak porch stood firm", "The buyer moved away", "The paint peeled", "The price of oak rose"), 0, "The fierce storm proved why replacing the cracked beam mattered.")
            )
        ),
        createBook(
            level = 3, number = 4,
            title = "The Two-Sided Scale",
            setting = "Grain Market",
            virtue = "Justice & Fair Measure",
            teaser = "A clever shopper notices that a grain sack feels heavier than expected—and uncovers a secret.",
            chapters = listOf(
                "Saturday at the Grain Stall" to
                    "Every Saturday morning, Uncle Musa weighed red lentils and wheat on his gleaming brass balance.\n" +
                    "\"Assalamu Alaikum, Uncle Musa! Two kilos of red lentils, please!\" asked a young mother.",
                "One Extra Scoop" to
                    "\"Wa Alaikum Assalam, sister! Right away,\" Uncle Musa smiled. Once the needle sat level, he added one extra generous scoop.\n" +
                    "\"Uncle, you already gave me two full kilos!\" she laughed. \"Better a grain extra than a single grain short!\" he replied.",
                "The Rival's Teasing" to
                    "Across the aisle, a flashy new merchant chuckled: \"Hey Musa! You are throwing profit away with every scoop!\"\n" +
                    "\"Barakah lives in fair measure, brother, not in shaving grains off a neighbor's bag,\" Uncle Musa answered calmly.",
                "The Market Inspector Arrives" to
                    "Moments later, a strict town market inspector stepped into the square carrying a certified iron testing block.\n" +
                    "\"Assalamu Alaikum, merchants! Today we are checking every single balance in the grain market!\"",
                "The Hidden Magnet" to
                    "The inspector tested the flashy rival's shiny tray—and lifted the pan sharply!\n" +
                    "\"What is this tiny magnet hidden underneath?! Your scale cheats buyers! You owe a heavy fine!\"",
                "Honoring Fair Measure" to
                    "Next, the inspector set his certified iron block on Uncle Musa's brass balance—exact to the single gram!\n" +
                    "\"MashaAllah, Uncle Musa!\" he beamed. \"Our city needs fifty sacks of clean grain for the local orphanage—and we are buying every sack from you!\""
            ),
            moral = "Giving full and fair measure brings trust, dignity, and blessing that shortcuts always destroy.",
            vocab = listOf(
                VocabSpec("balance", "/ˈbæl.əns/", "noun", "A two-sided scale used to weigh goods fairly.", "The brass balance rested completely level."),
                VocabSpec("scoop", "/skuːp/", "noun", "A deep spoon used for measuring grain or flour.", "He added one generous scoop to each sack."),
                VocabSpec("certified", "/ˈsɜːr.tɪ.faɪd/", "adjective", "Officially checked and proven accurate.", "The inspector used a certified iron weight."),
                VocabSpec("orphanage", "/ˈɔːr.fən.ɪdʒ/", "noun", "A caring home for children without parents.", "The city bought pure grain for the local orphanage.")
            ),
            questions = listOf(
                BookQuestion("What habit did Uncle Musa have after weighing grain?", listOf("He charged extra", "He added one small extra handful to be sure it was full measure", "He weighed with his eyes closed", "He only sold rice"), 1, "He gave a generous handful so no buyer was ever shortchanged."),
                BookQuestion("What did the inspector find under the rival's scale?", listOf("Dust", "A tiny hidden magnet making weights short", "A silver coin", "A cracked spring"), 1, "The rival had cheated with a hidden magnet and received a fine."),
                BookQuestion("What big order did Uncle Musa receive at the end?", listOf("Fifty sacks for the city orphanage", "Ten jars of oil", "A new shop", "A silver medal"), 0, "His proven fairness earned a large, blessed order for the orphanage.")
            )
        ),
        createBook(
            level = 3, number = 5,
            title = "The Silent Guest",
            setting = "Mountain Inn",
            virtue = "Hospitality",
            teaser = "A travel-worn stranger enters a simple family guesthouse with only two copper coins in his pocket.",
            chapters = listOf(
                "Snow on the Pass" to
                    "Snowflakes began to swirl wildly across the high mountain pass as dusk fell.\n" +
                    "Inside their modest guesthouse, Hasan and his wife Fatimah heard a quiet knock at the wooden door.",
                "Two Copper Coins" to
                    "A shivering traveler in a patched coat stood holding out two copper coins.\n" +
                    "\"Assalamu Alaikum... these two coins are all I have left. Could I sit near your doorway for hot tea?\"",
                "The Warmest Chair" to
                    "\"Wa Alaikum Assalam, brother! Put your coins away and come inside at once!\" Hasan insisted warmly.\n" +
                    "\"A winter guest is a blessing sent to our roof,\" he smiled, leading him straight to the glowing hearth.",
                "Soup and Kindness" to
                    "Fatimah ladled out the fullest steaming bowl of lentil soup and fresh flatbread.\n" +
                    "\"JazakAllahu khayran... you did not even ask my name,\" the guest whispered. \"True hospitality honors the guest first,\" Hasan replied.",
                "An Empty Room at Dawn" to
                    "At sunrise, blue skies returned over the snowy peaks.\n" +
                    "When Hasan stepped into the kitchen, the quiet guest had already departed—leaving a sealed official folder beside the teapot!",
                "The Chief Water Engineer" to
                    "\"Fatimah, read this!\" Hasan gasped—inside was an approved order to repair the entire village's broken mountain water pipe!\n" +
                    "The card read: \"I am the province's chief water engineer, walking the passes in plain clothes. Your hospitality touched my heart—fresh spring water comes next month!\""
            ),
            moral = "Generous hospitality honors the guest without asking who they are or expecting anything in return.",
            vocab = listOf(
                VocabSpec("swirl", "/swɜːrl/", "verb", "To move around quickly in circles.", "Snowflakes swirled through the cold mountain air."),
                VocabSpec("hearth", "/hɑːrθ/", "noun", "The warm fireplace area in a home.", "They invited the cold guest near the warm hearth."),
                VocabSpec("modest", "/ˈmɒd.ɪst/", "adjective", "Simple, clean, and not overly large or fancy.", "Their modest guesthouse welcomed every traveler."),
                VocabSpec("hospitality", "/ˌhɒs.pɪˈtæl.ə.ti/", "noun", "Warm, generous welcome given to guests.", "True hospitality treats every visitor with dignity.")
            ),
            questions = listOf(
                BookQuestion("Why did Hasan refuse the traveler's two copper coins?", listOf("They were old", "He welcomed a winter guest as a blessing", "He only took silver", "He did not need money"), 1, "Hasan practiced noble hospitality without looking at the guest's wealth."),
                BookQuestion("How did the family treat the stranger?", listOf("They asked many questions", "They gave him the warmest seat, fullest soup, and cleanest blanket", "They let him sleep outside", "They gave him cold bread"), 1, "They offered him the very best of their modest home."),
                BookQuestion("Who did the quiet traveler turn out to be?", listOf("A famous painter", "The chief water engineer inspecting mountain villages", "Hasan's long-lost brother", "A merchant captain"), 1, "The engineer was surveying villages incognito and arranged to fix their water pipe.")
            )
        ),
        createBook(
            level = 3, number = 6,
            title = "The Half-Built Bridge",
            setting = "Riverside Town",
            virtue = "Reconciliation",
            teaser = "Two stubborn brothers stopped speaking for five years—until a wise carpenter received an unusual request.",
            chapters = listOf(
                "Two Lush Orchards" to
                    "Brothers Khalid and Omar owned two lush green orchards divided by a narrow blue stream.\n" +
                    "Five years earlier, a bitter argument had ended their friendship and left them living in cold silence.",
                "A Tall Wooden Fence" to
                    "One Monday morning, Khalid hired a visiting carpenter. \"Assalamu Alaikum! See that farm across the stream? My younger brother lives there.\"\n" +
                    "\"Please build me a high wooden fence so I never have to look at his house again!\"",
                "The Carpenter's Quiet Smile" to
                    "\"Wa Alaikum Assalam,\" the wise carpenter replied thoughtfully. \"I understand well—I will build just what this place needs.\"\n" +
                    "\"Good! I have errands in town until sunset,\" Khalid said, pointing to a tall stack of strong wood.",
                "Saw and Hammer" to
                    "All afternoon, the calm rhythm of saw and hammer echoed beside the water as the carpenter laid every smooth plank.\n" +
                    "\"Are you sure that is a fence?\" grinned a passing shepherd. \"Some walls only hurt the hands that build them,\" the carpenter chuckled.",
                "Sunset Surprise" to
                    "At golden sunset, Khalid rode home expecting a tall fence—and stopped in total astonishment!\n" +
                    "There was NO fence at all! Instead, a graceful wooden footbridge stretched across the sparkling stream!",
                "Meeting in the Middle" to
                    "Omar stepped onto the bridge with bright tears: \"Assalamu Alaikum, Khalid! You built a bridge to welcome me back? Please forgive me!\"\n" +
                    "Khalid stepped forward to embrace his brother warmly. \"Wa Alaikum Assalam, Omar—forgive me too!\" Smiling, the carpenter packed his tools: \"I have many more bridges to build!\""
            ),
            moral = "Building bridges of forgiveness heals hearts faster than building walls of pride.",
            vocab = listOf(
                VocabSpec("lush", "/lʌʃ/", "adjective", "Green, healthy, and full of thriving plants.", "Both brothers cared for lush riverside orchards."),
                VocabSpec("argument", "/ˈɑːr.ɡjʊ.mənt/", "noun", "An angry disagreement between people.", "A small argument kept the brothers apart for years."),
                VocabSpec("plank", "/plæŋk/", "noun", "A long, flat piece of smooth timber.", "The carpenter laid each wooden plank evenly."),
                VocabSpec("embrace", "/ɪmˈbreɪs/", "verb", "To hug warmly in love or forgiveness.", "The two brothers embraced on the new bridge.")
            ),
            questions = listOf(
                BookQuestion("What did Khalid originally ask the carpenter to build?", listOf("A barn", "A tall fence to hide his brother's house", "A boat", "A stone well"), 1, "Still hurt from an old quarrel, Khalid asked for a wall."),
                BookQuestion("What did the wise carpenter build instead?", listOf("A wooden bench", "A footbridge connecting the two farms", "A tall gate", "A watchtower"), 1, "He chose to mend their tie by building a graceful bridge."),
                BookQuestion("What happened when Omar saw the bridge?", listOf("He walked across and asked forgiveness, reuniting the brothers", "He tore it down", "He stayed indoors", "He called the sheriff"), 0, "Seeing the bridge melted Omar's heart and healed their five-year rift.")
            )
        ),
        createBook(
            level = 3, number = 7,
            title = "The Missed Penalty",
            setting = "Youth Football Field",
            virtue = "Fair Play",
            teaser = "The referee awards a championship winning goal—and only one player knows the ball never crossed the line.",
            chapters = listOf(
                "Thirty Seconds Left" to
                    "The youth championship match was tied 1–1 with just thirty seconds left on the clock!\n" +
                    "Eleven-year-old Zaid raced down the grassy wing and struck a fierce low shot toward the post.",
                "Through the Torn Net" to
                    "The ball grazed the outside side-netting and slipped through a small tear into the back of the goal!\n" +
                    "From midfield, the referee blew his whistle: \"Goal! Blue team leads 2–1!\"",
                "A Heartbroken Goalkeeper" to
                    "\"No! Ref, please look! It went through a hole on the side!\" the opposing goalkeeper cried out, looking heartbroken.\n" +
                    "Meanwhile, Zaid's teammates sprinted over cheering wildly: \"We won the cup, Zaid!\"",
                "Speaking Up to His Team" to
                    "Zaid pulled back gently and pointed to the tear. \"Wait, guys—my ball never crossed the goal line!\"\n" +
                    "\"Shh, the referee already counted it!\" whispered a teammate. \"Winning unfairly is not winning at all,\" Zaid answered firmly.",
                "Walking to the Referee" to
                    "Zaid jogged straight to the center circle. \"Excuse me, Referee! My shot slipped through a hole on the outside net—it was not a real goal.\"\n" +
                    "The entire stadium fell hushed as the referee checked the torn net and canceled the goal.",
                "Thunderous Applause" to
                    "Suddenly, warm applause erupted from BOTH sidelines! The opposing goalkeeper shook Zaid's hand: \"That is the bravest thing I have ever seen!\"\n" +
                    "Both teams shared the championship cup—and the league created a brand-new Fair Play Medal in Zaid's honor."
            ),
            moral = "A victory won through truth honors you forever; a prize won unfairly weighs heavy on the heart.",
            vocab = listOf(
                VocabSpec("referee", "/ˌref.əˈriː/", "noun", "The official who makes sure a game follows the rules.", "Zaid walked straight to the referee to tell the truth."),
                VocabSpec("heartbroken", "/ˈhɑːrt.broʊ.kən/", "adjective", "Feeling deeply sad and disappointed.", "The goalkeeper looked heartbroken at the unfair goal."),
                VocabSpec("hushed", "/hʌʃt/", "adjective", "Suddenly very quiet.", "The entire stadium fell hushed in surprise."),
                VocabSpec("applause", "/əˈplɔːz/", "noun", "Clapping hands to praise someone warmly.", "Both teams cheered Zaid with warm applause.")
            ),
            questions = listOf(
                BookQuestion("Why did the referee mistakenly award a goal?", listOf("The sun was in his eyes", "The ball slipped through a tear in the outside netting", "A teammate pushed the ball", "The goalkeeper tripped"), 1, "A small hole in the side net made it look like a goal from afar."),
                BookQuestion("What did Zaid decide to do?", listOf("Celebrate silently", "Tell the referee the honest truth right away", "Wait until after the game", "Ask his coach to lie"), 1, "He immediately informed the referee that the shot had missed."),
                BookQuestion("How did the crowd respond to Zaid's honesty?", listOf("They booed", "They left early", "Both sides erupted in applause", "Nobody noticed"), 2, "Everyone admired his courage and truthfulness.")
            )
        ),
        createBook(
            level = 3, number = 8,
            title = "The Scholar's Heavy Basket",
            setting = "Old City Alley",
            virtue = "Humility",
            teaser = "An elderly woman warns a helpful young stranger not to listen to a famous teacher—not knowing who is carrying her groceries!",
            chapters = listOf(
                "A Steep Alley" to
                    "An elderly grandmother paused halfway up a steep cobblestone alley beside a heavy woven basket of vegetables.\n" +
                    "Her knees ached as she rested against the sunlit limestone wall.",
                "A Helpful Stranger" to
                    "A calm man in a simple, spotless linen garment stopped beside her with a gentle smile.\n" +
                    "\"Assalamu Alaikum, Mother! That basket looks heavy—may I carry it up the hill to your door?\" \"Wa Alaikum Assalam, kind son! May Allah reward you!\"",
                "Walking Side by Side" to
                    "As they climbed the cobblestone steps together, the grandmother chatted warmly.\n" +
                    "\"You have such lovely manners, young man. Listen to my advice—stay away from that new scholar at the lecture hall!\"",
                "Patient Listening" to
                    "The man walked calmly without trying to interrupt once. \"Why do you say that, Mother?\"\n" +
                    "\"Folks spread a rumor that he is proud and stern!\" she warned. \"May Allah guide us all to gentle character,\" he replied softly.",
                "At the Doorstep" to
                    "At her doorway, he set the heavy basket neatly inside. \"Is there anything else I can carry for you, Mother?\"\n" +
                    "Just then, two students hurried past and greeted him warmly: \"Assalamu Alaikum, Teacher! Does class start after Asr?\"",
                "Character Over Rumor" to
                    "The grandmother gasped! \"SubhanAllah! You are the famous scholar?! Forgive me for repeating an unfair rumor right to your face!\"\n" +
                    "\"Nothing to forgive, Mother,\" he smiled humbly. \"True character is shown in service, never in arguments.\""
            ),
            moral = "Noble character answers misunderstanding with service and patience, never with pride.",
            vocab = listOf(
                VocabSpec("cobblestone", "/ˈkɒb.əl.stoʊn/", "noun", "Round stones laid tightly to pave an old street.", "They climbed the steep cobblestone alley together."),
                VocabSpec("garment", "/ˈɡɑːr.mənt/", "noun", "An article of clean clothing.", "He wore a simple, spotless linen garment."),
                VocabSpec("interrupt", "/ˌɪn.təˈrʌpt/", "verb", "To stop someone in the middle of speaking.", "Good manners mean listening without interrupting."),
                VocabSpec("rumor", "/ˈruː.mər/", "noun", "An unverified story repeated from person to person.", "Real kindness quickly disproves unfair rumors.")
            ),
            questions = listOf(
                BookQuestion("How did the scholar help the elderly woman?", listOf("He bought her a horse", "He carried her heavy vegetable basket up the steep lane", "He gave her money", "He fixed her gate"), 1, "He humbly carried her groceries all the way to her door."),
                BookQuestion("How did the scholar react when she spoke against him?", listOf("He argued loudly", "He put the basket down", "He smiled patiently and kept serving her", "He laughed at her"), 2, "He showed gentle forbearance and never revealed himself boastfully."),
                BookQuestion("How did the woman learn who he really was?", listOf("He told her at the start", "Two students greeted him politely as 'Teacher'", "Her neighbor called out", "She saw his portrait"), 1, "Passing students greeted him, revealing his identity naturally.")
            )
        ),
        createBook(
            level = 3, number = 9,
            title = "The Forgotten Notebook",
            setting = "Science Fair Hall",
            virtue = "Credit & Integrity",
            teaser = "Salman wins first prize for a solar water filter—until he notices whose sketch made it work.",
            chapters = listOf(
                "The Science Fair" to
                    "The school hall buzzed with science fair booths as Salman demonstrated his sand-and-charcoal water filter.\n" +
                    "Muddy pond water poured in the top—and sparkling clear water dripped out the bottom!",
                "First-Place Ribbon" to
                    "\"MashaAllah, Salman! That charcoal filter works wonderfully!\" praised the head judge, pinning a blue first-place ribbon on his board.\n" +
                    "\"Alhamdulillah! Thank you, sir!\" Salman beamed as cameras flashed during the ceremony.",
                "Page Four of the Binder" to
                    "Packing his binder afterward, Salman flipped to page four and froze.\n" +
                    "\"Oh no... how could I forget?!\" he whispered, staring at a neat pencil diagram of the double-charcoal funnel.",
                "Remembering His Partner" to
                    "\"What is wrong, Salman?\" asked his friend Bilal.\n" +
                    "\"Look at the initials! My shy partner Yasir drew this exact diagram before he caught the flu—and in this morning's rush, I left his name off our poster!\"",
                "Speaking to the Judges" to
                    "Before the newsletter went to print, Salman hurried back to the judges' table.\n" +
                    "\"Excuse me, sir! My partner Yasir designed the key funnel—without his diagram, our filter leaked. Half of this prize belongs to him!\"",
                "Two Certificates" to
                    "\"That honesty is rarer than a great invention!\" the judge smiled, printing TWO first-place certificates.\n" +
                    "That afternoon Salman knocked at Yasir's door beaming: \"Assalamu Alaikum, partner! We won First Place together!\""
            ),
            moral = "Giving credit honestly to those who helped you elevates your own honor and strengthens brotherhood.",
            vocab = listOf(
                VocabSpec("charcoal", "/ˈtʃɑːr.koʊl/", "noun", "Black carbon wood used to filter and purify water.", "Layers of sand and charcoal made the water clear."),
                VocabSpec("diagram", "/ˈdaɪ.ə.ɡræm/", "noun", "A clear drawing showing how something works.", "Yasir's neat diagram solved the tricky filter leak."),
                VocabSpec("ceremony", "/ˈser.ə.moʊ.ni/", "noun", "A formal event to celebrate an achievement.", "Students clapped warmly during the prize ceremony."),
                VocabSpec("certificate", "/sərˈtɪf.ɪ.kət/", "noun", "An official printed award or document.", "The judges printed two certificates to honor both boys.")
            ),
            questions = listOf(
                BookQuestion("What did Salman's science project do?", listOf("Measured wind", "Purified muddy water using sand, charcoal, and sunlight", "Built a small robot", "Grew bean plants"), 1, "It filtered muddy water into clean clear water."),
                BookQuestion("What did Salman realize when he checked his binder?", listOf("He broke the filter", "He had left his sick partner Yasir's name off the poster", "His notes were missing", "He copied a textbook"), 1, "Yasir had drawn the key charcoal funnel design before falling ill."),
                BookQuestion("What did Salman do before the final photos?", listOf("Nothing", "Asked the judges to recognize Yasir as co-winner", "Gave away his project", "Wrote Yasir a short text"), 1, "He ensured Yasir received full credit and his own certificate.")
            )
        ),
        createBook(
            level = 3, number = 10,
            title = "The Seed That Waited",
            setting = "Botanical Greenhouse",
            virtue = "Patience & Honesty",
            teaser = "Ten students receive rare flower seeds from a master gardener—only Hana brings back an empty pot!",
            chapters = listOf(
                "Ten Tiny Seeds" to
                    "Inside his sunlit glass greenhouse, Master Botanist Farid placed one small brown seed into each of ten students' hands.\n" +
                    "\"Assalamu Alaikum! Tend this seed faithfully for sixty days—whoever returns with the finest honest bloom becomes my summer apprentice!\"",
                "Patient Daily Care" to
                    "\"Wa Alaikum Assalam, Master! We will do our very best, InshaAllah!\" Hana promised.\n" +
                    "Every morning for eight weeks, she watered her clay pot gently and set it in warm sunlight.",
                "Nothing Begins to Sprout" to
                    "Yet week after week, not one tiny green leaf began to sprout in Hana's pot!\n" +
                    "Meanwhile, other students began to boast loudly about tall stems and bright golden petals.",
                "Refusing a Shortcut" to
                    "\"Hana, your pot is still bare!\" whispered Lina on day fifty-eight. \"Buy a market flower tonight—nobody will ever tell!\"\n" +
                    "\"No, Lina,\" Hana answered steadily. \"I would rather carry an honest bare pot than a false flower.\"",
                "Judging Day" to
                    "On day sixty, nine students held up bright bouquets while Hana set her bare clay pot nervously on the table.\n" +
                    "\"Forgive me, Master Farid... I watered it every single day, yet nothing grew.\"",
                "The Boiled Seeds" to
                    "Master Farid walked past all nine flowers and beamed beside Hana: \"Listen, everyone—before I handed out those ten seeds, I boiled every single one!\"\n" +
                    "The greenhouse gasped in silence. \"Not one seed could ever sprout—only Hana brought me the truth! Welcome, my honest apprentice!\""
            ),
            moral = "Honesty may look quiet beside showy shortcuts, yet truth is the only seed that truly blossoms.",
            vocab = listOf(
                VocabSpec("greenhouse", "/ˈɡriːn.haʊs/", "noun", "A warm glass building where plants grow safely.", "Hundreds of herbs thrived inside the glass greenhouse."),
                VocabSpec("sprout", "/spraʊt/", "verb", "To begin growing out of the soil.", "Hana waited patiently for her seed to sprout."),
                VocabSpec("boast", "/boʊst/", "verb", "To talk proudly about what you have done.", "Other students boasted loudly about their tall blooms."),
                VocabSpec("bare", "/beər/", "adjective", "Empty, plain, with nothing covering it.", "Hana bravely brought her bare clay pot.")
            ),
            questions = listOf(
                BookQuestion("Why didn't Hana's seed grow after sixty days?", listOf("She forgot to water it", "Master Farid had boiled all the seeds beforehand", "Birds ate it", "The pot was too small"), 1, "None of the original seeds could sprout—it was a test of honesty!"),
                BookQuestion("What dishonest shortcut did Hana refuse?", listOf("Stealing a pot", "Buying a market flower to pretend it grew from her seed", "Skipping the contest", "Hiding her pot"), 1, "She refused to deceive the master gardener."),
                BookQuestion("Why did Master Farid choose Hana as his apprentice?", listOf("Her soil was darkest", "She was the only student honest enough to bring the truth", "She arrived first", "She knew the most plant names"), 1, "Her truthfulness proved she was worthy of his trust.")
            )
        ),

        // ==================== LEVEL 4 (850 Headwords — 6 Simple Chapters Each) ====================
        createBook(
            level = 4, number = 1,
            title = "The Clockmaker's Secret Drawer",
            setting = "Old Bazaar Clockshop",
            virtue = "Trustworthiness (Amanah)",
            teaser = "After Grandfather passes away, his grandson finds a locked drawer containing thirty tagged rings—and one mystery.",
            chapters = listOf(
                "Inheriting the Clockshop" to
                    "After Grandfather Sulaiman passed away peacefully, his grandson Mansoor came to inherit the quiet bazaar clockshop.\n" +
                    "While cleaning the cedar workbench with his sister Amina, a hidden side panel clicked open!",
                "The Velvet Drawer" to
                    "\"Amina, look—a secret velvet drawer!\" Mansoor exclaimed softly.\n" +
                    "Inside rested a leather ledger and a linen pouch sealed neatly in red wax.",
                "A Thirty-Year Entry" to
                    "Mansoor read the last inked page of the ledger: \"1996—Antique brass-and-gold compass entrusted by Merchant Rashid before traveling east.\"\n" +
                    "\"Guard faithfully until he or his family returns.\"",
                "A Trust Never Expires" to
                    "\"Thirty years ago?!\" Amina gasped, glimpsing the gleaming antique compass. \"Grandfather never touched it once!\"\n" +
                    "\"And neither will we,\" Mansoor vowed gently. \"An amanah never expires—let us ask the elder merchants down at the port!\"",
                "Three Weekends of Searching" to
                    "For three weekends, Mansoor patiently visited old port merchants asking for Merchant Rashid's relatives.\n" +
                    "Finally, an elderly spice trader smiled: \"Rashid's grandson teaches right down on Olive Lane!\"",
                "Returning the Heirloom" to
                    "\"Assalamu Alaikum, brother! My late grandfather Sulaiman guarded your family heirloom for thirty years,\" Mansoor said warmly.\n" +
                    "The young teacher's eyes shone with tears: \"SubhanAllah! Grandfather always called Sulaiman the most trustworthy man in town—and his honor lives on in you!\""
            ),
            moral = "Honoring a family's trusts after decades shows the deepest loyalty to both people and Allah.",
            vocab = listOf(
                VocabSpec("inherit", "/ɪnˈher.ɪt/", "verb", "To receive property or responsibility from family.", "Mansoor inherited both the shop and his grandfather's honesty."),
                VocabSpec("ledger", "/ˈledʒ.ər/", "noun", "A neat notebook recording accounts and trusts.", "Every repair was written cleanly inside the leather ledger."),
                VocabSpec("heirloom", "/ˈeər.luːm/", "noun", "A cherished object passed down through generations.", "The antique compass was a priceless family heirloom."),
                VocabSpec("antique", "/ænˈtiːk/", "adjective", "Old, rare, and finely crafted from an earlier era.", "The antique brass compass still pointed true north.")
            ),
            questions = listOf(
                BookQuestion("What did Mansoor discover inside the hidden workbench drawer?", listOf("Old clocks", "A ledger and a sealed pouch holding a gold compass", "A map to treasure", "Silver keys"), 1, "He found a 1996 trust record and Merchant Rashid's gold compass."),
                BookQuestion("How did Mansoor locate Merchant Rashid's family?", listOf("By posting signs", "By patiently asking elder merchants around the old port", "Through a newspaper", "Rashid walked in"), 1, "He spent three weekends inquiring until he found Rashid's grandson."),
                BookQuestion("What surprised the young schoolteacher?", listOf("The compass was broken", "Grandfather Sulaiman's trust had been faithfully kept for thirty years", "The shop was sold", "He knew Mansoor from school"), 1, "He was deeply moved that the amanah had been guarded across generations.")
            )
        ),
        createBook(
            level = 4, number = 2,
            title = "The Footprints in the Flour",
            setting = "Night Millhouse",
            virtue = "Forgiveness & Wisdom",
            teaser = "Every morning, fresh sacks of flour vanish from the mill—until Miller Younus sets a gentle trap.",
            chapters = listOf(
                "Missing Sacks at the Mill" to
                    "Beside the rushing river, Miller Younus ground golden wheat into fine flour at his stone mill.\n" +
                    "Three mornings in a row, one small flour sack vanished overnight.",
                "Slow to Judge" to
                    "\"Buy heavy iron chains and call the town magistrate today!\" urged his angry neighbor, Salim.\n" +
                    "\"Wait, Salim,\" Younus answered calmly. \"Whoever came took only one small sack of plain flour, never my silver box. Let me learn why first.\"",
                "Flour Across the Doorway" to
                    "That evening, Younus dusted a thin veil of white flour across the doorway and waited quietly in the wooden loft.\n" +
                    "At midnight, the wooden latch clicked softly open.",
                "Moonlight Compassion" to
                    "In the moonlight stood no hardened burglar—only a trembling widow from the edge of town wiping tears as she lifted a small sack.\n" +
                    "\"O Allah, forgive me... my four little children have not eaten bread in two days,\" she whispered brokenly.",
                "Protecting Her Dignity" to
                    "Up in the loft, Younus lowered his head in quiet mercy. \"I will never humiliate a hungry mother,\" he vowed.\n" +
                    "Before dusk next evening, he left two full sacks of wheat, olive oil, and warm flatbread outside her door with a respectful note.",
                "Honest Work and Peace" to
                    "Next morning she arrived at the mill gate in tears: \"Assalamu Alaikum, Uncle Younus... please forgive me.\"\n" +
                    "\"Say nothing of yesterday, sister,\" Younus smiled with dignity. \"My mill needs a skilled seamstress to stitch linen sacks for fair daily wages—can you start tomorrow?\""
            ),
            moral = "Wisdom looks beneath a mistake to heal poverty with dignity rather than humiliating someone in need.",
            vocab = listOf(
                VocabSpec("mill", "/mɪl/", "noun", "A building where grain is ground into flour.", "The water wheel turned the old stone mill steadily."),
                VocabSpec("magistrate", "/ˈmædʒ.ɪ.streɪt/", "noun", "A local judge who handles town disputes.", "Neighbors told Younus to call the magistrate."),
                VocabSpec("dignity", "/ˈdɪɡ.nə.ti/", "noun", "Self-respect and being treated with honor.", "Helping quietly protects a person's dignity."),
                VocabSpec("humiliate", "/hjuːˈmɪl.i.eɪt/", "verb", "To make someone feel deeply ashamed in public.", "A noble soul never seeks to humiliate the needy.")
            ),
            questions = listOf(
                BookQuestion("How did Miller Younus discover who was taking the flour?", listOf("He installed cameras", "He dusted flour by the doorway and watched quietly from the loft", "A neighbor told him", "He followed footsteps in mud"), 1, "He stayed calm and watched quietly to learn the real story."),
                BookQuestion("Who turned out to be taking the small flour sacks?", listOf("A rival baker", "A struggling widow trying to feed her four hungry children", "Stray animals", "A careless helper"), 1, "A destitute mother had taken flour in desperation."),
                BookQuestion("How did Younus resolve the situation?", listOf("He had her arrested", "He quietly provided food and offered her dignified paid work", "He closed the mill", "He moved away"), 1, "He protected her honor by helping her earn a clean living.")
            )
        ),
        createBook(
            level = 4, number = 3,
            title = "The Saltwater Well",
            setting = "Coastal Fishing Town",
            virtue = "Community Service",
            teaser = "Why did a young engineer refuse to sell his freshwater invention for a fortune?",
            chapters = listOf(
                "Salty Coastal Wells" to
                    "After a dry summer along the coast, salty seawater began to seep into the town's shallow wells.\n" +
                    "Young engineer Karim watched his elderly neighbor set down a heavy clay jug with a tired sigh.",
                "A Promise Under the Sun" to
                    "\"Assalamu Alaikum, Auntie! Walking four miles inland every morning is too hard,\" Karim said gently.\n" +
                    "\"Give me one week, Auntie—InshaAllah, sunlight and a clean sheet of glass will solve this for us!\"",
                "Building the Solar Box" to
                    "For five evenings, Karim crafted a neat sloped cedar box topped with clear window glass.\n" +
                    "On Saturday noon, curious neighbors gathered as he poured bitter saltwater inside.",
                "Pure Vapor Turns Sweet" to
                    "\"Watch closely!\" Karim smiled. \"Sunlight warms the saltwater, pure vapor rises to the cool glass, and sweet freshwater runs right into this stone basin!\"\n" +
                    "Auntie tasted the very first cup and cheered: \"SubhanAllah! It is as sweet as mountain rain!\"",
                "The Wealthy Investor" to
                    "That evening, a visiting investor knocked eagerly: \"Young man, I will pay you a fortune for the exclusive rights to sell this solar still!\"\n" +
                    "Karim shook his head politely. \"If I lock this behind exclusive prices, poor coastal families will stay thirsty.\"",
                "Open Blueprints for All" to
                    "Next morning, Karim painted his exact blueprint clearly onto the town square board.\n" +
                    "\"Assalamu Alaikum, carpenters! Copy every measurement freely and build one for every roof!\" Within a month, sweet water sparkled across the whole coast."
            ),
            moral = "Beneficial knowledge shared freely becomes a lasting charity (Sadaqah Jariyah) for generations.",
            vocab = listOf(
                VocabSpec("seep", "/siːp/", "verb", "To flow or leak slowly through small openings.", "Salty seawater seeped into the shallow wells."),
                VocabSpec("vapor", "/ˈveɪ.pər/", "noun", "Fine mist or steam rising from warmed water.", "Clean water vapor condensed on the cool glass."),
                VocabSpec("exclusive", "/ɪkˈskluː.sɪv/", "adjective", "Owned or controlled by only one person or group.", "Karim refused to lock his helpful design behind exclusive fees."),
                VocabSpec("blueprint", "/ˈbluː.prɪnt/", "noun", "A clear design plan showing how to build something.", "He shared his clear blueprint with the entire town.")
            ),
            questions = listOf(
                BookQuestion("What crisis faced the coastal fishing town?", listOf("Storms destroyed boats", "Seawater made their drinking wells salty", "The road collapsed", "Fish disappeared"), 1, "Dry weather allowed salty seawater to seep into local wells."),
                BookQuestion("How did Karim's solar device purify the water?", listOf("Using chemicals", "Using sunlight and sloped glass to collect pure condensed vapor", "Boiling it with coal", "Digging deeper"), 1, "Natural sunlight evaporated pure freshwater away from the salt."),
                BookQuestion("What was Karim's surprising choice with the investor?", listOf("He sold the patent", "He shared the plans freely so every family could build one", "He left town", "He raised the price"), 1, "He chose lasting community benefit over personal monopoly.")
            )
        ),
        createBook(
            level = 4, number = 4,
            title = "The Unsent Apology",
            setting = "Old Bookbindery",
            virtue = "Mending Ties",
            teaser = "Inside a battered dictionary brought in for repair, Bookbinder Maryam finds a twenty-year-old letter never mailed.",
            chapters = listOf(
                "A Battered Dictionary" to
                    "In her cozy bookbindery, Maryam greeted retired teacher Mr. Nabil as he set a battered leather dictionary on the counter.\n" +
                    "\"Assalamu Alaikum, Maryam! Can you save my old friend? Its spine is coming apart,\" he smiled.",
                "The Hidden Page" to
                    "\"Wa Alaikum Assalam, Uncle Nabil! I will stitch it with fresh linen thread,\" Maryam promised.\n" +
                    "As she lifted the loose back cover, a yellowed, unsealed letter slipped right onto her workmat!",
                "Respecting Privacy" to
                    "Maryam folded the page carefully without reading on, only glimpsing the top line: 'Dear Cousin Tariq—Please forgive my harsh temper.'\n" +
                    "When Mr. Nabil returned on Friday, she handed it back gently.",
                "Twenty Silent Years" to
                    "Mr. Nabil's shoulders sank. \"SubhanAllah... I wrote that twenty years ago after losing my temper, yet stubborn pride stopped me from mailing it.\"\n" +
                    "\"Uncle Nabil,\" Maryam asked softly, \"is it truly too late to mend a family bond today?\"",
                "The Afternoon Train" to
                    "A spark of hope lit Mr. Nabil's eyes. \"You are right, Maryam! The best hour to heal a bond is the moment Allah reminds you!\"\n" +
                    "\"I will not just mail it—I am taking the afternoon train to ask his forgiveness in person!\"",
                "Two Cousins Arm in Arm" to
                    "Two weeks later, the shop bell rang—and BOTH smiling cousins walked in arm in arm!\n" +
                    "\"Assalamu Alaikum, Maryam! Meet Cousin Tariq—we brought a brand-new family photo album for you to bind!\""
            ),
            moral = "Swallowing pride to ask forgiveness is never too late; one humble step can heal twenty silent years.",
            vocab = listOf(
                VocabSpec("battered", "/ˈbæt.ərd/", "adjective", "Worn and damaged from long use.", "Maryam carefully repaired the battered leather book."),
                VocabSpec("temper", "/ˈtem.pər/", "noun", "Quick anger that can cause regretful words.", "A hasty temper had broken a dear family tie."),
                VocabSpec("bond", "/bɒnd/", "noun", "A close, loving connection between people.", "Keeping family bonds strong brings peace and blessing."),
                VocabSpec("mend", "/mend/", "verb", "To repair something broken—either an object or a friendship.", "It is never too late to mend a broken friendship.")
            ),
            questions = listOf(
                BookQuestion("What slipped out of Mr. Nabil's old dictionary?", listOf("A pressed flower", "A twenty-year-old unsent apology letter", "A train ticket", "A bank note"), 1, "An old letter asking his cousin for forgiveness had stayed hidden inside."),
                BookQuestion("Why had Mr. Nabil never mailed the letter years ago?", listOf("He lost the stamp", "Pride held him back", "His cousin moved abroad", "The post office closed"), 1, "Stubborn pride kept him from sending his sincere apology."),
                BookQuestion("What heartwarming twist occurred two weeks later?", listOf("Both reconciled cousins visited Maryam's shop together", "The book was lost", "He mailed another letter", "Maryam moved shops"), 0, "He traveled in person, healed the bond, and returned happily with his cousin.")
            )
        ),
        createBook(
            level = 4, number = 5,
            title = "The Cleanest Kitchen in Town",
            setting = "Harbor Restaurant",
            virtue = "Personal Hygiene & Care",
            teaser = "Why did a famous food critic walk straight past the grand chandelier dining room into a tiny side-street kitchen?",
            chapters = listOf(
                "Dawn at the Harbor Café" to
                    "Every morning at dawn in his tiny six-table harbor café, Chef Adel began to scrub every wooden cutting board with lemon and sea salt.\n" +
                    "Even the hidden back shelves gleamed before a single guest arrived.",
                "Why Clean What Nobody Sees?" to
                    "\"Chef Adel, why polish every spice jar twice when diners never see the back counter?\" asked young helper Sam.\n" +
                    "\"Because personal hygiene is an act of sincere trust, Sam,\" Adel smiled. \"We feed neighbors as cleanly as our own mothers!\"",
                "A Quiet Rainy Visitor" to
                    "On a rainy Thursday, an elderly gentleman in a plain raincoat stepped inside.\n" +
                    "\"Assalamu Alaikum! One bowl of hot lentil soup, please—and where may I wash my hands?\"",
                "Past the Open Kitchen" to
                    "\"Wa Alaikum Assalam, welcome! Right this way, Uncle,\" Adel invited proudly.\n" +
                    "Walking past the sparkling kitchen to the crisp folded hand towels, the visitor paused: \"MashaAllah! I rarely see a kitchen shine like this.\"",
                "Sunday Morning Headlines" to
                    "On Sunday morning, Sam burst through the café door waving the city newspaper!\n" +
                    "\"Chef Adel! Look at the annual Dining Guide—we won FIRST PLACE over every grand chandelier hotel in town!\"",
                "The Top Critic's Praise" to
                    "Adel stared in amazement at the photo of the gentleman in the raincoat—the city's top dining critic!\n" +
                    "Sam read aloud with a huge grin: \"'An unforgettable meal starts with spotless hygiene and sincere care—and nobody beats Chef Adel's tiny harbor kitchen!'\""
            ),
            moral = "Purity and cleanliness in food and personal habits reflect inner faith and earn genuine respect.",
            vocab = listOf(
                VocabSpec("scrub", "/skrʌb/", "verb", "To rub hard with soap and water to clean thoroughly.", "Adel scrubbed every wooden board spotless each morning."),
                VocabSpec("critic", "/ˈkrɪt.ɪk/", "noun", "An expert who reviews food, books, or craft fairly.", "The dining critic praised the café's purity and flavor."),
                VocabSpec("hygiene", "/ˈhaɪ.dʒiːn/", "noun", "Clean daily habits that protect health.", "Strict personal hygiene keeps every meal safe and pure."),
                VocabSpec("sincere", "/sɪnˈsɪər/", "adjective", "Honest, genuine, and coming from the heart.", "Customers felt Adel's sincere care in every dish.")
            ),
            questions = listOf(
                BookQuestion("What stood out about Chef Adel's tiny café?", listOf("Expensive chandeliers", "Spotless cleanliness, pure hands, and scrubbed pine tables", "Loud music", "Gold plates"), 1, "Adel prioritized immaculate hygiene and sincere care."),
                BookQuestion("How did the visitor see Adel's kitchen?", listOf("He sneaked in", "He passed the open spotless kitchen on his way to wash his hands", "Adel invited the press", "He looked through a window"), 1, "Going to wash his hands revealed the sparkling kitchen and crisp towels."),
                BookQuestion("What was the surprise in Sunday's newspaper?", listOf("The café won First Place in the city Dining Guide", "The harbor closed", "A storm was coming", "The luxury hotel bought Adel's café"), 0, "The quiet visitor was the city's top dining and health critic.")
            )
        ),
        createBook(
            level = 4, number = 6,
            title = "The Stranded Caravan",
            setting = "High Mountain Pass",
            virtue = "Selfless Sharing",
            teaser = "Caught in an early snowstorm, two rival merchants must decide whether to guard their last supplies or share.",
            chapters = listOf(
                "Two Stubborn Rivals" to
                    "Textile traders Nizar and Basel had been stiff business rivals for years.\n" +
                    "One November afternoon, a sudden blizzard forced both of their carts into the very same stone mountain shelter!",
                "Opposite Corners" to
                    "\"Hmph—of all shelters on the ridge!\" Basel muttered, clutching his stack of thick wool blankets in the left corner.\n" +
                    "Nizar said nothing, setting his dry cedar firewood and sweet dates on the right side.",
                "Freezing in Silence" to
                    "As icy darkness deepened, Basel shivered fiercely without a fire.\n" +
                    "Across the stone floor, Nizar's fingers grew completely numb without a blanket.",
                "Breaking the Cold Pride" to
                    "Finally, Nizar walked across carrying half his dry firewood. \"Assalamu Alaikum, Basel—pride will freeze us both tonight. Let us light one warm fire and share these dates.\"\n" +
                    "Basel rose quickly with two thick blankets: \"Wa Alaikum Assalam, Nizar! You are wiser than I am—wrap this wool around your shoulders!\"",
                "Clearing Old Misunderstandings" to
                    "Sipping warm mint tea by the crackling fire, the rival traders finally talked openly.\n" +
                    "\"Wait—you never lowered wool prices to drive me out?\" Basel gasped. \"SubhanAllah, never—I simply bought bulk wool so families could afford winter coats!\" Nizar laughed.",
                "Partners at Sunrise" to
                    "When golden dawn melted the blizzard, they rode down the pass side by side.\n" +
                    "No longer rivals, both men had learned that warm cooperation beats cold pride every single time!"
            ),
            moral = "Selfish rivalry leaves everyone poorer; cooperation and goodwill warm even the coldest storm.",
            vocab = listOf(
                VocabSpec("blizzard", "/ˈblɪz.ərd/", "noun", "A severe snowstorm with fierce winds.", "An early blizzard trapped both carts on the mountain pass."),
                VocabSpec("rival", "/ˈraɪ.vəl/", "noun", "A person competing against you for the same goal.", "The storm turned two stubborn rivals into warm friends."),
                VocabSpec("numb", "/nʌm/", "adjective", "Unable to feel properly because of cold.", "His fingers grew numb in the freezing mountain air."),
                VocabSpec("cooperation", "/koʊˌɒp.əˈreɪ.ʃən/", "noun", "Working together helpfully for a shared good.", "Cooperation saved both travelers through the night.")
            ),
            questions = listOf(
                BookQuestion("What supplies did each trader carry?", listOf("Both carried silk", "Basel had wool blankets and Nizar had firewood and dates", "Both had only water", "Nizar had lanterns"), 1, "Each man held half of what they both needed to survive the freeze."),
                BookQuestion("Who took the first step to break the cold silence?", listOf("A mountain guide", "Nizar offered half his firewood to build one shared fire", "Basel shouted first", "A horse wandered over"), 1, "Nizar set aside pride and initiated kindness."),
                BookQuestion("How did their relationship change by morning?", listOf("They raced away", "They cleared up their misunderstanding and became partners", "They traded carts", "They argued again"), 1, "Sharing warmth and conversation turned rivals into trusted partners.")
            )
        ),
        createBook(
            level = 4, number = 7,
            title = "The Three Questions of the Baker",
            setting = "Morning Street Corner",
            virtue = "Controlling the Tongue",
            teaser = "Before repeating a juicy story about a neighbor, young Faisal hears three simple filters that stop him cold.",
            chapters = listOf(
                "Eager to Share News" to
                    "Faisal burst into Uncle Jamil's warm pastry shop eager to repeat gossip he had just overheard.\n" +
                    "\"Assalamu Alaikum, Uncle Jamil! Wait until you hear what people are saying about Mr. Sami the tailor!\"",
                "The Brass Flour Sieve" to
                    "\"Wa Alaikum Assalam, Faisal! Pause one second before you speak,\" Uncle Jamil smiled calmly, holding up his fine brass flour sieve.\n" +
                    "\"Let us sift your story through three wise sieves first.\"",
                "Sieve One: Truth" to
                    "\"First sieve, my son: are you one hundred percent certain this story is true?\" Uncle Jamil asked gently.\n" +
                    "Faisal scratched his head. \"Well... no, Uncle, I only overheard someone talking at the barber's.\"",
                "Sieve Two: Kindness" to
                    "\"Second sieve: is what you want to say kind and good about Mr. Sami?\"\n" +
                    "\"Um... actually, no,\" Faisal admitted softly.",
                "Sieve Three: Benefit" to
                    "\"Third sieve: is telling me truly necessary to help anyone?\"\n" +
                    "Faisal sighed with a sheepish smile: \"No, Uncle—it failed all three sieves!\" \"Then let it rest in golden silence,\" Uncle Jamil advised.",
                "Saved by Silence" to
                    "Next afternoon, Faisal ran back wide-eyed: \"Uncle Jamil! That whole story about Mr. Sami was completely false—he only closed his shop to care for his sick brother!\"\n" +
                    "\"Alhamdulillah you guarded your tongue,\" Uncle Jamil beamed. \"Wise silence protects both our neighbor's honor and our own peace.\""
            ),
            moral = "Guard your tongue with three gates: Is it true? Is it kind? Is it beneficial? If not, silence is gold.",
            vocab = listOf(
                VocabSpec("sieve", "/sɪv/", "noun", "A fine mesh tool used to filter flour or separate good from bad.", "Pass every rumor through three wise sieves first."),
                VocabSpec("certain", "/ˈsɜːr.tən/", "adjective", "Completely sure without any doubt.", "Never repeat news unless you are certain it is true."),
                VocabSpec("necessary", "/ˈnes.ə.ser.i/", "adjective", "Truly needed for a helpful purpose.", "Ask whether speaking is truly necessary before talking."),
                VocabSpec("silence", "/ˈsaɪ.ləns/", "noun", "Choosing not to speak.", "Wise silence protects both your heart and your neighbor's honor.")
            ),
            questions = listOf(
                BookQuestion("What are Uncle Jamil's three sieves for speech?", listOf("Fast, loud, funny", "True, kind, and necessary", "Short, clever, famous", "Old, secret, exciting"), 1, "Before speaking about others, check truth, kindness, and benefit."),
                BookQuestion("How many of the three sieves did Faisal's rumor pass?", listOf("All three", "Two", "None of them", "Only the first"), 2, "Faisal admitted he had to answer 'No' to all three questions."),
                BookQuestion("What did Faisal learn the next day?", listOf("The rumor was completely false", "The tailor moved away", "Uncle Jamil knew the secret", "The shop closed"), 0, "The rumor was untrue—guarding his tongue saved him from backbiting.")
            )
        ),
        createBook(
            level = 4, number = 8,
            title = "The Orchid in the Courtyard",
            setting = "Hospital Garden",
            virtue = "Visiting the Sick",
            teaser = "Why did a silent patient who hadn't smiled in three weeks suddenly sit up laughing?",
            chapters = listOf(
                "Quiet Room Twelve" to
                    "After breaking his hip, retired sailor Uncle Idris sat quietly in Hospital Room Twelve staring at the gray curtain.\n" +
                    "His family lived far across the sea, and nobody had visited him in three long weeks.",
                "A Fresh Mint Plant" to
                    "A gentle knock sounded at the door. \"Assalamu Alaikum, Uncle Idris! I am Hamza, a hospital volunteer.\"\n" +
                    "\"May I set this fresh mint plant by your sunny window?\" \"Wa Alaikum Assalam, son... nobody ever stops by Room Twelve,\" Idris whispered.",
                "Unhurried Time" to
                    "Every Tuesday and Friday after class, Hamza returned with warm tea and genuine, unhurried attention.\n" +
                    "He pulled up a chair without once glancing at his watch.",
                "Stories of the Sea" to
                    "\"Uncle Idris, tell me about your longest sea voyage!\" Hamza asked eagerly.\n" +
                    "Uncle Idris's eyes sparkled for the first time in a month! \"Haha! Wait until you hear how our compass led us past the starlit coral reef!\"",
                "Doctors Marvel" to
                    "Warm laughter drifted out of Room Twelve week after week.\n" +
                    "Soon Uncle Idris grew stronger every day, and even the doctors began to marvel at his rapid recovery!",
                "The Brass Ship Compass" to
                    "On his discharge morning, Uncle Idris pressed his treasured brass ship compass into Hamza's hand.\n" +
                    "\"Please keep it, my son,\" he smiled with happy tears. \"Medicine healed my bone, Hamza, but your visits healed my lonely spirit!\""
            ),
            moral = "Visiting the lonely and sick with genuine attention carries a healing power beyond medicine.",
            vocab = listOf(
                VocabSpec("volunteer", "/ˌvɒl.ənˈtɪər/", "noun", "Someone who gives time freely to help others.", "Hamza served cheerfully as a hospital volunteer."),
                VocabSpec("voyage", "/ˈvɔɪ.ɪdʒ/", "noun", "A long journey across the sea.", "Uncle Idris shared joyful stories of his sea voyages."),
                VocabSpec("marvel", "/ˈmɑːr.vəl/", "verb", "To feel amazed and delighted by something wonderful.", "Doctors marveled at how fast his strength returned."),
                VocabSpec("recovery", "/rɪˈkʌv.ər.i/", "noun", "Getting healthy and strong again after illness.", "Kind company speeds up a patient's recovery.")
            ),
            questions = listOf(
                BookQuestion("Why was Uncle Idris feeling so lonely in Room Twelve?", listOf("He disliked doctors", "His family lived far across the sea", "He lost his glasses", "The room had no window"), 1, "His relatives were far away, leaving him without visitors."),
                BookQuestion("What made Hamza's visits so comforting?", listOf("He brought expensive gifts", "He listened patiently with warmth and never rushed", "He sang songs", "He read the news quickly"), 1, "Genuine unhurried attention lifted Uncle Idris's spirits."),
                BookQuestion("What happened as a result of Hamza's regular visits?", listOf("Uncle Idris recovered rapidly and gifted Hamza his brass compass", "Hamza became a sailor", "The plant died", "Uncle Idris stayed longer"), 0, "The encouragement helped speed his recovery and built a deep bond.")
            )
        ),
        createBook(
            level = 4, number = 9,
            title = "The Rainwater Cistern",
            setting = "Hilltop School",
            virtue = "Avoiding Waste",
            teaser = "When a summer drought hits the valley, only one small school garden remains lush and green—how?",
            chapters = listOf(
                "Watching the Drain" to
                    "Outside her hilltop school, Yasmin watched clear rinse water rushing down the stone drain after afternoon handwashing.\n" +
                    "\"Teacher Amina, look how much clean water we lose every single day!\"",
                "Wise Stewardship" to
                    "\"Our noble teaching says never to waste water—even beside a flowing river,\" Yasmin said thoughtfully.\n" +
                    "\"What a wise observation, Yasmin!\" her teacher smiled. \"How can we practice good stewardship right here?\"",
                "The Bamboo Trough" to
                    "\"Let us connect a clean bamboo trough from the outdoor sink through a gravel filter straight into a shaded water barrel!\" Yasmin proposed.\n" +
                    "\"Count me in!\" cheered her classmate Tariq. \"That water can feed our entire vegetable garden!\"",
                "One Sunny Afternoon" to
                    "With Teacher Amina's help, the class built the tidy trough and gravel filter in a single sunny afternoon.\n" +
                    "Day after day through April and May, the shaded barrel filled quietly drop by drop.",
                "The August Drought" to
                    "By August, a fierce summer drought caused gardens across the valley to dry up and wither.\n" +
                    "Yet ONE emerald-green courtyard on the hilltop stayed bursting with crisp tomatoes and fresh mint!",
                "The Mayor's Visit" to
                    "The town mayor visited in amazement: \"How are you feeding elderly neighbors during a drought?\"\n" +
                    "\"Every drop we saved in April kept our garden alive in August!\" Yasmin beamed. \"MashaAllah—every school in our district is building your trough next month!\""
            ),
            moral = "Stewardship and avoiding waste turn tiny daily savings into a lifeline during times of scarcity.",
            vocab = listOf(
                VocabSpec("drought", "/draʊt/", "noun", "A long dry period with very little rain.", "The summer drought dried up careless gardens."),
                VocabSpec("trough", "/trɒf/", "noun", "A long narrow channel used to guide water.", "A clean trough guided saved water into the barrel."),
                VocabSpec("wither", "/ˈwɪð.ər/", "verb", "To dry up and droop from lack of water.", "Without water, summer plants quickly wither."),
                VocabSpec("stewardship", "/ˈstjuː.ərd.ʃɪp/", "noun", "Responsible, grateful care of blessings and nature.", "Saving water is an act of faithful stewardship.")
            ),
            questions = listOf(
                BookQuestion("What inspired Yasmin's water-saving project?", listOf("A movie", "The teaching never to waste water even when it seems plentiful", "A fine from the mayor", "A broken pipe"), 1, "She remembered the noble principle of never wasting water."),
                BookQuestion("Where did the clean trough guide the saved water?", listOf("Into the street", "Through a filter into a barrel feeding the school garden", "Into a swimming pool", "Back into the roof"), 1, "It filtered and stored water safely for the courtyard garden."),
                BookQuestion("What surprised the mayor in August?", listOf("The school garden stayed lush and fed elderly neighbors during the drought", "It rained only at school", "The barrel was empty", "Students stopped gardening"), 0, "Their steady water stewardship produced an abundant harvest in a dry summer.")
            )
        ),
        createBook(
            level = 4, number = 10,
            title = "The Unlabeled Parcel",
            setting = "Mountain Post Station",
            virtue = "Perseverance & Duty",
            teaser = "Rain washes away half an address on an urgent wooden parcel—can Postman Omar solve the puzzle before winter snow?",
            chapters = listOf(
                "Smudged Ink" to
                    "One rainy Friday at the mountain post station, Postman Omar lifted a damp wooden parcel whose ink label was badly smudged.\n" +
                    "Only three faint clues remained readable: 'Mrs. Halima... White Cedar... Warmth.'",
                "Refusing to Give Up" to
                    "\"Just stamp it 'Undeliverable' and stack it in the back, Omar,\" his young assistant shrugged.\n" +
                    "\"No, my friend,\" Omar answered gently. \"Someone wrapped this with love right before winter—let us not give up so easily!\"",
                "Hiking the Ridge" to
                    "All afternoon, Omar hiked along the misty White Cedar ridge asking shopkeepers and shepherds.\n" +
                    "\"Assalamu Alaikum! Do you know a Mrs. Halima living near the White Cedar trees?\" he asked warmly.",
                "The Weaver's Clue" to
                    "An elderly weaver outside his cottage smiled brightly: \"Wa Alaikum Assalam, Omar! Yes!\"\n" +
                    "\"Blind Grandmother Halima lives in the stone cottage beside the cedar spring—her daughter is studying overseas!\" \"Alhamdulillah!\" Omar cheered.",
                "Arriving at Twilight" to
                    "At quiet twilight, just as the first winter frost began to sparkle on the grass, Omar knocked gently at the stone door.\n" +
                    "\"Assalamu Alaikum, Grandmother Halima! I brought a special parcel from your daughter!\"",
                "A Knitted Miracle" to
                    "\"Wa Alaikum Assalam! Oh, my daughter remembered the first frost!\" she wept with joy, unwrapping a soft wool shawl and pressing play on a loving voice message.\n" +
                    "\"May Allah bless every step you walked today, Omar!\" she prayed as he walked home glowing with peace."
            ),
            moral = "Caring deeply about your daily duty turns an ordinary job into an extraordinary source of joy.",
            vocab = listOf(
                VocabSpec("smudged", "/smʌdʒd/", "adjective", "Blurred or smeared so it is hard to read.", "Rain had smudged half of the ink address."),
                VocabSpec("ridge", "/rɪdʒ/", "noun", "A long high edge along the top of hills.", "Omar hiked along the White Cedar ridge asking for clues."),
                VocabSpec("twilight", "/ˈtwaɪ.laɪt/", "noun", "The soft dim light just after sunset.", "He reached the stone cottage at quiet twilight."),
                VocabSpec("frost", "/frɒst/", "noun", "A thin layer of icy white crystals on cold nights.", "The warm shawl arrived right before the first frost.")
            ),
            questions = listOf(
                BookQuestion("Why was the wooden parcel hard to deliver?", listOf("It was too heavy", "Rain had smudged most of the address", "It had no stamp", "The bridge was broken"), 1, "Only three faint words remained readable on the parcel."),
                BookQuestion("What did Omar refuse to do?", listOf("Open the box", "Give up and mark it undeliverable", "Ask for help", "Walk uphill"), 1, "He persevered in his duty because someone had sent it with love."),
                BookQuestion("What was inside the parcel for Grandmother Halima?", listOf("Medicine", "A hand-knitted wool shawl and voice message from her daughter", "Gold coins", "Spices"), 1, "Her daughter overseas had sent warmth and love just before winter frost.")
            )
        )
    )
}
