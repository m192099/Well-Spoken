package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

internal object BookCatalogLevels3To4 {

    val books: List<GradedBook> = listOf(
        // ==================== LEVEL 3 (Simple Everyday English — 6 Short Chapters Each) ====================
        createBook(
            level = 3, number = 1,
            title = "The Ticket in the Coat",
            setting = "Intercity Train Station",
            virtue = "Honesty",
            teaser = "Sami buys a used winter coat and finds a hidden envelope sewn inside the lining.",
            chapters = listOf(
                "A Warm Winter Coat" to
                    "Winter came early to the cold town. Sami went into a small charity shop to buy a warm wool coat.\n" +
                    "He tried on a nice gray coat and smiled. \"Assalamu Alaikum, Auntie! This coat fits me well.\"\n" +
                    "\"Wa Alaikum Assalam!\" she said kindly. \"I hope it keeps you warm all winter.\"",
                "Something in the Lining" to
                    "Later, Sami stood on the windy train platform. He put his cold hand deep into the inner pocket.\n" +
                    "His fingers felt a small open seam in the cloth lining.\n" +
                    "Sami reached in slowly and felt a flat paper envelope hidden inside the coat!",
                "The Name on the Envelope" to
                    "Sami pulled the envelope out with care. Inside, he found a train ticket and three clean bills.\n" +
                    "It was enough savings to buy books for a whole year!\n" +
                    "Neat writing on the front said: \"For Grandfather Kareem. Spring Visit.\"",
                "Missing the Train" to
                    "His friend Rami saw the money and whispered, \"You paid for that coat, Sami! Keep it. Our train leaves in ten minutes!\"\n" +
                    "Sami shook his head calmly. \"No, Rami. This is a family's savings.\"\n" +
                    "\"I will take the next train. Right now I am going back to the shop.\"",
                "Checking the Donation Log" to
                    "Sami walked back to the shop counter and put the envelope down.\n" +
                    "\"Auntie, I found this hidden inside the lining of the gray coat,\" he said.\n" +
                    "The manager gasped and opened her donation book. \"SubhanAllah! Sister Nadia gave us this coat yesterday. I will call her family right now!\"",
                "A Joyful Reunion" to
                    "One hour later, a happy father hurried into the shop. \"Assalamu Alaikum! My daughter gave away my coat by mistake.\"\n" +
                    "\"Alhamdulillah, everything is safe, Uncle,\" Sami smiled.\n" +
                    "\"JazakAllahu khayran!\" the father cheered. \"Your honesty saved my father's spring reunion!\""
            ),
            moral = "Returning lost things brings joy to others and peace to your own heart.",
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
            teaser = "Why did the village well turn cloudy, and how did Nadia solve the problem before night?",
            chapters = listOf(
                "Water of the Oasis" to
                    "Every family in the green desert oasis drank sweet water from the old stone well.\n" +
                    "One warm Thursday morning, young Nadia pulled up her bucket.\n" +
                    "She looked inside the water and frowned right away.",
                "Cloudy Buckets" to
                    "\"Auntie Zahra, look at this water!\" Nadia called out. \"It is cloudy with tiny bits of bark and dust!\"\n" +
                    "\"Oh no! Is our spring drying up?\" Auntie Zahra asked in worry.\n" +
                    "\"Let us check around the top of the well first,\" Nadia said calmly.",
                "Grandfather's Rule" to
                    "Nadia ran home to get a bright lantern. She came back and climbed onto the clean stone wall.\n" +
                    "She looked carefully into the dark top of the well.\n" +
                    "She remembered her grandfather's rule: \"We must safeguard clean water for every person in the oasis.\"",
                "The Cracked Cover" to
                    "Nadia pointed up with her lantern. \"Uncle Tariq, come look up here!\" she called to the village carpenter.\n" +
                    "\"The old wooden cover on top has a wide crack!\"\n" +
                    "\"Every afternoon, the desert wind blows dry palm leaves right through that crack into our water!\"",
                "Building a Hinged Lid" to
                    "\"MashaAllah, you have sharp eyes, Nadia!\" Uncle Tariq smiled.\n" +
                    "He brought smooth cedar wood and strong metal hinges from his shop.\n" +
                    "Before sunset, they built a clean hinged lid and swept all the stones around the well.",
                "Sparkling by Dawn" to
                    "The next morning, Nadia pulled up a clear, shining bucket of water. Then she saw something bright on the clean stone wall!\n" +
                    "\"SubhanAllah! That is my lost silver bangle!\" cried an old neighbor nearby.\n" +
                    "\"JazakAllahu khayran, Nadia! You gave us clean water and found my lost ring too!\""
            ),
            moral = "Keeping shared water clean protects every family in the village.",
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
            teaser = "A rich buyer offers double pay if young Tariq hides a cracked wooden beam under thick paint.",
            chapters = listOf(
                "An Urgent Porch" to
                    "In his father's busy wood shop, young Tariq checked every piece of timber two times.\n" +
                    "A rich merchant walked in fast. \"Assalamu Alaikum! Can you finish my wooden porch by tonight?\"\n" +
                    "\"Wa Alaikum Assalam, sir! I will start right away,\" Tariq replied politely.",
                "A Hidden Flaw" to
                    "Tariq picked up his saw to cut the big main oak pillar.\n" +
                    "After a few cuts, he stopped at once and looked inside the wood.\n" +
                    "\"Oh no!\" Tariq said. \"Look inside this timber. There is a deep hidden flaw right down the middle!\"",
                "The Tempting Offer" to
                    "The rich merchant looked at his watch and frowned. \"Just fill that crack with glue and thick white paint!\"\n" +
                    "\"I will pay you double if you finish tonight,\" he said.\n" +
                    "\"Nobody will ever see inside the wood!\"",
                "Safety Over Gold" to
                    "Tariq put down his brush calmly. \"Forgive me, sir, but I cannot do that.\"\n" +
                    "\"If a strong winter gale blows and this weak wood breaks, your family could get hurt.\"\n" +
                    "\"An honest reputation is worth more than gold. Give me until morning, and I will cut a strong new oak pillar.\"",
                "Working by Lamplight" to
                    "Tariq stayed awake all night under his warm shop lamp.\n" +
                    "He cut, smoothed, and fitted a strong new oak beam with great care.\n" +
                    "By sunrise, the clean, straight porch was ready without one shortcut.",
                "Tested by the Gale" to
                    "Two months later, a fierce winter gale blew through town. Weak roofs broke down the street, but the merchant's oak porch stood strong!\n" +
                    "The next morning, the merchant knocked on Tariq's door. \"JazakAllahu khayran, Tariq! Your honest work saved my home!\"\n" +
                    "\"Now every neighbor on my street wants to hire your shop!\""
            ),
            moral = "Never hide a bad crack in your work. Honest craft keeps people safe and builds a good name.",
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
            teaser = "Uncle Musa always gives a fair weight at the market, until a surprise inspector checks every scale.",
            chapters = listOf(
                "Saturday at the Grain Stall" to
                    "Every Saturday morning, Uncle Musa weighed red lentils and wheat on his shiny brass balance.\n" +
                    "A young mother walked up to his stall with a basket.\n" +
                    "\"Assalamu Alaikum, Uncle Musa! Two kilos of red lentils, please!\" she smiled.",
                "One Extra Scoop" to
                    "\"Wa Alaikum Assalam, sister! Right away,\" Uncle Musa said.\n" +
                    "When the scale sat completely level, he added one extra small scoop into her bag.\n" +
                    "\"Uncle, you already gave me two full kilos!\" she laughed. \"Better one grain extra than one grain short!\" he replied.",
                "The Rival's Teasing" to
                    "Across the lane, a loud new seller laughed at him. \"Hey Musa! You are throwing your profit away with every scoop!\"\n" +
                    "Uncle Musa stayed calm and smiled back.\n" +
                    "\"Blessing lives in fair weight, brother, not in taking grains away from a neighbor's bag.\"",
                "The Market Inspector Arrives" to
                    "A few minutes later, a strict town inspector walked into the market square.\n" +
                    "He carried a heavy, certified iron block in his hand.\n" +
                    "\"Assalamu Alaikum, sellers!\" he called out. \"Today we will check every single scale in the grain market!\"",
                "The Hidden Magnet" to
                    "The inspector tested the loud seller's shiny pan first. He frowned and lifted the pan right up!\n" +
                    "\"What is this tiny magnet stuck under your tray?!\" the inspector asked.\n" +
                    "\"Your scale cheats buyers! You must pay a heavy fine today!\"",
                "Honoring Fair Measure" to
                    "Next, the inspector set his certified iron block on Uncle Musa's brass balance. It matched to the very last gram!\n" +
                    "\"MashaAllah, Uncle Musa!\" the inspector beamed.\n" +
                    "\"Our city needs fifty sacks of clean grain for the local orphanage. We will buy every sack from you!\""
            ),
            moral = "Giving fair weight brings trust and blessing, while cheating always ends in shame.",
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
            teaser = "A cold traveler walks into a small mountain inn with only two copper coins in his pocket.",
            chapters = listOf(
                "Snow on the Pass" to
                    "Cold snow began to swirl across the high mountain road as night came.\n" +
                    "Inside their modest small inn, Hasan and his wife Fatimah lit the warm fire.\n" +
                    "Suddenly, they heard a soft knock on the wooden door.",
                "Two Copper Coins" to
                    "A tired, cold traveler stood in the snow. His coat was old and patched.\n" +
                    "He held out two tiny copper coins in his hand.\n" +
                    "\"Assalamu Alaikum. These two coins are all I have. May I sit by your door for a cup of hot tea?\"",
                "The Warmest Chair" to
                    "\"Wa Alaikum Assalam, brother! Put your coins away and come inside!\" Hasan said warmly.\n" +
                    "He guided the cold guest straight to the best chair beside the warm hearth.\n" +
                    "\"A guest on a snowy night is a blessing for our home,\" Hasan smiled.",
                "Soup and Kindness" to
                    "Fatimah brought a big hot bowl of lentil soup and fresh warm bread. She also gave him their cleanest blanket.\n" +
                    "\"JazakAllahu khayran,\" the guest said softly. \"You did not even ask my name.\"\n" +
                    "\"True hospitality honors the guest first,\" Hasan answered with a kind smile.",
                "An Empty Room at Dawn" to
                    "The next morning, the bright blue sky returned over the white peaks.\n" +
                    "Hasan walked into the kitchen to make hot breakfast for his visitor.\n" +
                    "The quiet guest had already left, but a sealed official folder sat beside the teapot!",
                "The Chief Water Engineer" to
                    "\"Fatimah, look at this!\" Hasan called in joy. Inside was an approved plan to fix the whole village's broken water pipe!\n" +
                    "A note inside said: \"I am the chief water engineer. I walked the hills in plain clothes.\"\n" +
                    "\"Your kind hospitality touched my heart. Fresh water will come to your village next month!\""
            ),
            moral = "Warm hospitality treats every guest with kindness without asking who they are.",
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
            teaser = "Two brothers stopped talking for five years, until a wise carpenter built something unexpected.",
            chapters = listOf(
                "Two Lush Orchards" to
                    "Brothers Khalid and Omar owned two lush green orchards beside a small blue river.\n" +
                    "Five years ago, they had an angry argument and stopped speaking to each other.\n" +
                    "Since that sad day, both brothers lived in cold silence.",
                "A Tall Wooden Fence" to
                    "One Monday morning, Khalid hired a visiting carpenter.\n" +
                    "\"Assalamu Alaikum! See that house across the river? My younger brother lives there,\" Khalid said.\n" +
                    "\"Please build me a tall wooden fence so I never see his house again!\"",
                "The Carpenter's Quiet Smile" to
                    "\"Wa Alaikum Assalam,\" the wise carpenter answered gently. \"I understand. I will build just what this farm needs.\"\n" +
                    "Khalid pointed to a big stack of wood planks.\n" +
                    "\"Good! I have work in town until sunset,\" Khalid said, and he rode away.",
                "Saw and Hammer" to
                    "All afternoon, the sound of saw and hammer rang out beside the river. The carpenter cut and nailed every smooth plank.\n" +
                    "A shepherd walked by and grinned. \"Are you sure that is a fence?\"\n" +
                    "\"Some walls only hurt the people who build them,\" the carpenter laughed softly.",
                "Sunset Surprise" to
                    "At sunset, Khalid came home expecting a tall wooden wall. He stopped his horse in total surprise!\n" +
                    "There was no fence at all beside the water.\n" +
                    "Instead, a clean, strong wooden footbridge stretched right across the stream!",
                "Meeting in the Middle" to
                    "Omar walked onto the bridge with tears in his eyes. \"Assalamu Alaikum, Khalid! You built a bridge to welcome me? Please forgive me!\"\n" +
                    "Khalid stepped forward to embrace his brother warmly. \"Wa Alaikum Assalam, Omar. Forgive me too!\"\n" +
                    "The carpenter smiled and packed his tools. \"I have many more bridges to build!\""
            ),
            moral = "Building bridges of forgiveness heals hearts faster than building walls of anger.",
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
            teaser = "The referee calls a winning goal in the final seconds, and only Zaid knows the ball missed.",
            chapters = listOf(
                "Thirty Seconds Left" to
                    "The big youth football match was tied one to one. Only thirty seconds were left on the clock!\n" +
                    "Eleven-year-old Zaid ran fast down the green grass.\n" +
                    "He kicked a hard, low shot straight toward the goal post.",
                "Through the Torn Net" to
                    "The ball missed the post by an inch. It hit the outside net and slipped through a small hole into the goal!\n" +
                    "Far away at midfield, the referee blew his loud whistle.\n" +
                    "\"Goal! Blue team leads two to one!\" the referee shouted.",
                "A Heartbroken Goalkeeper" to
                    "\"No! Ref, please look! It went through a hole on the side!\" the other goalkeeper cried. He looked heartbroken.\n" +
                    "At the same time, Zaid's teammates ran over cheering loudly.\n" +
                    "\"We won the cup, Zaid! You did it!\" they shouted.",
                "Speaking Up to His Team" to
                    "Zaid stepped back and pointed to the torn side net. \"Wait, everyone! My ball never crossed the goal line!\"\n" +
                    "\"Shh, the referee already counted it!\" whispered one boy on his team.\n" +
                    "\"Winning unfairly is not real winning,\" Zaid said firmly.",
                "Walking to the Referee" to
                    "Zaid jogged straight up to the referee in the center circle.\n" +
                    "\"Excuse me, Referee! My kick went through a tear in the side net. It was not a real goal.\"\n" +
                    "The whole crowd fell hushed as the referee checked the net and canceled the goal.",
                "Thunderous Applause" to
                    "Suddenly, warm applause rang out from both sides of the field!\n" +
                    "The other goalkeeper shook Zaid's hand. \"That is the bravest thing I have ever seen!\"\n" +
                    "Both teams shared the trophy, and the league made a new Fair Play Medal in Zaid's name."
            ),
            moral = "A fair win makes you proud forever, while an unfair prize feels heavy in your heart.",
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
            teaser = "An old woman warns a kind helper about a famous teacher, not knowing who is carrying her basket.",
            chapters = listOf(
                "A Steep Alley" to
                    "An old grandmother stopped halfway up a steep cobblestone street.\n" +
                    "Beside her sat a big, heavy basket full of fresh vegetables.\n" +
                    "Her tired knees hurt, so she rested against the warm stone wall.",
                "A Helpful Stranger" to
                    "A calm man in a clean, simple linen garment stopped beside her and smiled.\n" +
                    "\"Assalamu Alaikum, Mother! That basket looks heavy. May I carry it up the hill for you?\"\n" +
                    "\"Wa Alaikum Assalam, kind son! May Allah reward you!\" she answered gratefully.",
                "Walking Side by Side" to
                    "They climbed the cobblestone steps slowly side by side. The grandmother liked to talk as they walked.\n" +
                    "\"You have very good manners, young man,\" she said.\n" +
                    "\"Listen to my advice. Stay away from that new teacher at the lecture hall!\"",
                "Patient Listening" to
                    "The man walked calmly and did not interrupt her once. \"Why do you say that, Mother?\" he asked gently.\n" +
                    "\"People spread a rumor that he is proud and harsh!\" she warned.\n" +
                    "\"May Allah help us all have gentle manners,\" the man replied softly.",
                "At the Doorstep" to
                    "When they reached her door, he placed the heavy basket neatly inside.\n" +
                    "\"Is there anything else I can help you with, Mother?\" he asked kindly.\n" +
                    "Just then, two young students walked by and called out, \"Assalamu Alaikum, Teacher! Does class start after Asr?\"",
                "Character Over Rumor" to
                    "The grandmother gasped in surprise! \"SubhanAllah! You are the famous teacher!\"\n" +
                    "\"Please forgive me for repeating an unfair rumor right to your face!\"\n" +
                    "\"There is nothing to forgive, Mother,\" he smiled humbly. \"True kindness is shown by helping, not by arguing.\""
            ),
            moral = "Good character answers unfair rumors with kindness and service, never with pride.",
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
            teaser = "Salman wins first place at the science fair, then remembers whose drawing made the filter work.",
            chapters = listOf(
                "The Science Fair" to
                    "The school hall was full of busy tables for the big science fair.\n" +
                    "Salman showed his water filter made of clean sand and black charcoal.\n" +
                    "Muddy pond water went in the top, and clean clear water dripped out the bottom!",
                "First-Place Ribbon" to
                    "\"MashaAllah, Salman! Your charcoal filter works so well!\" said the head judge.\n" +
                    "The judge pinned a blue first-place ribbon onto Salman's display board.\n" +
                    "\"Alhamdulillah! Thank you, sir!\" Salman smiled as people clapped at the prize ceremony.",
                "Page Four of the Binder" to
                    "After the ceremony, Salman began to pack up his project binder.\n" +
                    "He turned to page four and suddenly stopped moving.\n" +
                    "\"Oh no! How did I forget?\" he whispered, looking at a neat pencil diagram of the charcoal funnel.",
                "Remembering His Partner" to
                    "\"What is wrong, Salman?\" asked his friend Bilal.\n" +
                    "\"Look at these letters in the corner!\" Salman said. \"My shy partner Yasir drew this exact diagram before he got sick with the flu.\"\n" +
                    "\"In my rush this morning, I left Yasir's name off our poster!\"",
                "Speaking to the Judges" to
                    "Before the school paper printed the winners, Salman ran back to the judges' table.\n" +
                    "\"Excuse me, sir! My partner Yasir designed the main funnel. Without his diagram, our filter leaked.\"\n" +
                    "\"Half of this first prize belongs to Yasir!\"",
                "Two Certificates" to
                    "\"That honesty is better than any invention!\" the judge smiled. He printed two first-place certificates right away.\n" +
                    "That afternoon, Salman knocked at Yasir's front door with a huge grin.\n" +
                    "\"Assalamu Alaikum, partner! We won First Place together!\""
            ),
            moral = "Always share credit honestly with the people who helped you succeed.",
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
            teaser = "Ten students get flower seeds from a master gardener, and only Hana brings back an empty pot.",
            chapters = listOf(
                "Ten Tiny Seeds" to
                    "Inside his warm glass greenhouse, Master Farid gave one tiny brown seed to each of ten students.\n" +
                    "\"Assalamu Alaikum! Care for this seed for sixty days,\" he said.\n" +
                    "\"The student who brings back the best honest flower will become my summer helper!\"",
                "Patient Daily Care" to
                    "\"Wa Alaikum Assalam, Master! We will try our best, InshaAllah!\" Hana promised.\n" +
                    "Every single morning for eight weeks, she watered her clay pot with care.\n" +
                    "She placed it in the warm sun and checked the dark soil gently.",
                "Nothing Begins to Sprout" to
                    "Week after week passed, but not one tiny green leaf began to sprout in Hana's pot!\n" +
                    "At school, other students started to boast loudly about their tall stems.\n" +
                    "\"My flowers are bright gold!\" one boy bragged. Hana felt sad, yet she kept watering her soil.",
                "Refusing a Shortcut" to
                    "On day fifty-eight, her friend Lina whispered, \"Hana, your pot is still bare!\"\n" +
                    "\"Buy a flower at the market tonight. Nobody will ever know!\"\n" +
                    "\"No, Lina,\" Hana answered firmly. \"I will carry an honest bare pot instead of a fake flower.\"",
                "Judging Day" to
                    "On day sixty, nine students walked in holding bright, colorful flowers.\n" +
                    "Hana felt nervous as she set her bare clay pot on the wooden table.\n" +
                    "\"Forgive me, Master Farid,\" she said softly. \"I watered it every day, but nothing grew.\"",
                "The Boiled Seeds" to
                    "Master Farid walked past all nine flowers and smiled beside Hana.\n" +
                    "\"Listen, everyone! Before I gave you those ten seeds, I boiled every single one in hot water!\"\n" +
                    "The whole room gasped. \"None of those seeds could sprout. Only Hana brought me the truth! Welcome, my honest helper!\""
            ),
            moral = "Honesty may look quiet next to big shows, yet truth is the only seed that truly wins.",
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

        // ==================== LEVEL 4 (Clear Everyday English — 6 Short Chapters Each) ====================
        createBook(
            level = 4, number = 1,
            title = "The Clockmaker's Secret Drawer",
            setting = "Old Bazaar Clockshop",
            virtue = "Trustworthiness (Amanah)",
            teaser = "Mansoor cleans his late grandfather's clockshop and finds a secret drawer holding a thirty-year trust.",
            chapters = listOf(
                "Inheriting the Clockshop" to
                    "After Grandfather Sulaiman passed away, his grandson Mansoor came to inherit the old bazaar clockshop.\n" +
                    "Mansoor and his sister Amina began to clean the wooden workbench.\n" +
                    "When Mansoor wiped the side wood, a hidden panel suddenly clicked open!",
                "The Velvet Drawer" to
                    "\"Amina, come look! There is a secret velvet drawer here!\" Mansoor called softly.\n" +
                    "Inside the drawer lay a clean leather ledger.\n" +
                    "Next to the book sat a small cloth bag sealed tightly with red wax.",
                "A Thirty-Year Entry" to
                    "Mansoor opened the leather ledger and read the last page aloud.\n" +
                    "\"1996. Antique brass-and-gold compass left in my care by Merchant Rashid before his trip east.\"\n" +
                    "Under the date, Grandfather wrote: \"Guard this safely until Rashid or his family returns.\"",
                "A Trust Never Expires" to
                    "\"Thirty years ago!\" Amina gasped as she saw the shiny antique compass. \"Grandfather never touched it once!\"\n" +
                    "\"And we will not touch it either,\" Mansoor said gently.\n" +
                    "\"A trust never ends. Let us ask the older merchants at the port about Rashid's family.\"",
                "Three Weekends of Searching" to
                    "For three weekends, Mansoor walked around the old port asking for Merchant Rashid's family.\n" +
                    "Many people did not know, yet Mansoor did not stop trying.\n" +
                    "At last, an old spice seller smiled. \"Rashid's grandson teaches at the school on Olive Lane!\"",
                "Returning the Heirloom" to
                    "\"Assalamu Alaikum, brother!\" Mansoor said to the young teacher. \"My grandfather Sulaiman kept your family heirloom safe for thirty years.\"\n" +
                    "Happy tears filled the teacher's eyes. \"SubhanAllah! My grandfather always called Sulaiman the most honest man in town!\"\n" +
                    "\"Now I see his honor lives on in you too!\""
            ),
            moral = "Keeping a trust faithfully, even after many years, honors both your family and Allah.",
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
            teaser = "Small sacks of flour vanish from the mill at night, so Miller Younus sets a gentle plan to learn why.",
            chapters = listOf(
                "Missing Sacks at the Mill" to
                    "Beside the fast river, Miller Younus ran an old stone mill. He ground golden wheat into soft white flour.\n" +
                    "Three mornings in a row, he noticed something strange.\n" +
                    "One small sack of plain flour had gone missing during the night.",
                "Slow to Judge" to
                    "\"Buy heavy iron locks and call the town magistrate today!\" his angry neighbor Salim shouted.\n" +
                    "\"Wait, Salim,\" Younus answered calmly. \"This person only took one small bag of flour, never my coin box.\"\n" +
                    "\"Before I judge anyone, I want to find out why.\"",
                "Flour Across the Doorway" to
                    "That evening, Younus sprinkled a thin layer of white flour across the doorway.\n" +
                    "Then he climbed up to the quiet wooden loft to watch.\n" +
                    "At midnight, the wooden door latch clicked open very softly.",
                "Moonlight Compassion" to
                    "In the moonlight, Younus saw no mean thief at all.\n" +
                    "A thin, sad widow from the edge of town stood crying as she lifted one small sack of flour.\n" +
                    "\"O Allah, forgive me,\" she whispered softly. \"My four little children have had no bread for two days.\"",
                "Protecting Her Dignity" to
                    "Up in the loft, Younus bowed his head in deep kindness. \"I will never humiliate a hungry mother,\" he told himself.\n" +
                    "Before sunset the next day, he left two full sacks of wheat, olive oil, and warm bread outside her door.\n" +
                    "He added a polite note without telling anyone else.",
                "Honest Work and Peace" to
                    "The next morning, the mother came to the mill gate with tears in her eyes. \"Assalamu Alaikum, Uncle Younus. Please forgive me.\"\n" +
                    "\"Say nothing about yesterday, sister,\" Younus smiled with dignity.\n" +
                    "\"My mill needs a good sewer to stitch cloth flour sacks for fair daily pay. Can you start tomorrow?\""
            ),
            moral = "Wise kindness helps people out of need with dignity instead of putting them to shame.",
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
            teaser = "Why did young engineer Karim refuse a fortune for his freshwater invention?",
            chapters = listOf(
                "Salty Coastal Wells" to
                    "It was a very dry summer in the fishing town by the sea.\n" +
                    "Salty seawater began to seep into the town's shallow drinking wells.\n" +
                    "Young engineer Karim watched his old neighbor put down a heavy water jug with a tired sigh.",
                "A Promise Under the Sun" to
                    "\"Assalamu Alaikum, Auntie! Walking four miles for fresh water every day is too hard,\" Karim said gently.\n" +
                    "\"Give me one week, Auntie,\" he promised with a smile.\n" +
                    "\"InshaAllah, warm sunlight and a clean sheet of glass will solve this for our town!\"",
                "Building the Solar Box" to
                    "For five evenings, Karim worked hard in his small yard.\n" +
                    "He built a neat sloped wooden box and put clear window glass on top.\n" +
                    "On Saturday at noon, neighbors gathered around as he poured salty water inside the box.",
                "Pure Vapor Turns Sweet" to
                    "\"Watch closely!\" Karim smiled. \"The sun warms the salt water. Pure clean vapor rises to the cool glass.\"\n" +
                    "\"Then sweet fresh water drips right down into this clean basin!\"\n" +
                    "Auntie tasted the first cup and cheered, \"SubhanAllah! It is as sweet as rain!\"",
                "The Wealthy Investor" to
                    "That evening, a rich investor knocked on Karim's door.\n" +
                    "\"Young man, I will pay you a fortune for the exclusive right to sell your solar box!\" he offered.\n" +
                    "Karim shook his head politely. \"If I sell exclusive rights, poor families on this coast will stay thirsty.\"",
                "Open Blueprints for All" to
                    "The next morning, Karim painted his exact blueprint on the big town square board.\n" +
                    "\"Assalamu Alaikum, carpenters!\" he called cheerfully. \"Copy every step for free and build one for every roof!\"\n" +
                    "Within one month, clean sweet water shone in homes all along the coast."
            ),
            moral = "Sharing helpful knowledge for free becomes a lasting charity for everyone.",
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
            teaser = "Maryam repairs an old dictionary and finds a twenty-year-old apology letter hidden inside.",
            chapters = listOf(
                "A Battered Dictionary" to
                    "Maryam loved fixing old books in her cozy bookshop.\n" +
                    "One day, retired teacher Mr. Nabil brought in a battered leather dictionary.\n" +
                    "\"Assalamu Alaikum, Maryam! Can you fix my old book? Its cover is falling off,\" he smiled.",
                "The Hidden Page" to
                    "\"Wa Alaikum Assalam, Uncle Nabil! I will sew it with strong new thread,\" Maryam promised.\n" +
                    "She gently lifted the loose back cover of the dictionary.\n" +
                    "Suddenly, an old yellow letter slipped right out onto her wooden table!",
                "Respecting Privacy" to
                    "Maryam folded the paper carefully without reading the whole page.\n" +
                    "She only saw the top line: \"Dear Cousin Tariq, please forgive my bad temper.\"\n" +
                    "When Mr. Nabil returned on Friday, Maryam handed the letter back to him kindly.",
                "Twenty Silent Years" to
                    "Mr. Nabil looked down sadly. \"SubhanAllah. I wrote this twenty years ago after I lost my temper.\"\n" +
                    "\"My stubborn pride stopped me from sending it.\"\n" +
                    "\"Uncle Nabil,\" Maryam asked gently, \"is it really too late to mend a family bond today?\"",
                "The Afternoon Train" to
                    "A bright smile slowly came to Mr. Nabil's face.\n" +
                    "\"You are right, Maryam! The best time to fix a broken bond is today!\"\n" +
                    "\"I will not just mail this letter. I will take the afternoon train and ask him to forgive me in person!\"",
                "Two Cousins Arm in Arm" to
                    "Two weeks later, the shop bell rang. Two smiling older men walked in side by side!\n" +
                    "\"Assalamu Alaikum, Maryam! Meet my Cousin Tariq!\" Mr. Nabil cheered.\n" +
                    "\"We brought a brand-new family photo album for you to bind!\""
            ),
            moral = "It is never too late to say sorry. One humble step can heal twenty silent years.",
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
            teaser = "Why did the city's top food critic pick a tiny harbor café over the grand luxury hotel?",
            chapters = listOf(
                "Dawn at the Harbor Café" to
                    "Every morning at dawn, Chef Adel opened his tiny six-table harbor café.\n" +
                    "First, he used fresh lemon and sea salt to scrub every wooden cutting board clean.\n" +
                    "Even the hidden back shelves shone bright before one guest walked in.",
                "Why Clean What Nobody Sees?" to
                    "\"Chef Adel, why do you wipe every spice jar twice?\" asked his young helper Sam. \"Guests never see the back wall!\"\n" +
                    "\"Because good hygiene is a sincere trust, Sam,\" Adel smiled warmly.\n" +
                    "\"We cook for our neighbors as cleanly as we cook for our own mothers!\"",
                "A Quiet Rainy Visitor" to
                    "On a rainy Thursday, an older man in a plain raincoat walked into the café.\n" +
                    "\"Assalamu Alaikum!\" he said politely. \"One bowl of hot lentil soup, please.\"\n" +
                    "\"Also, where may I wash my hands before eating?\"",
                "Past the Open Kitchen" to
                    "\"Wa Alaikum Assalam, welcome! Right this way, Uncle,\" Adel said proudly.\n" +
                    "The visitor walked past the shining open kitchen to the clean hand towels.\n" +
                    "He stopped and smiled. \"MashaAllah! I rarely see a kitchen shine as clean as this one.\"",
                "Sunday Morning Headlines" to
                    "On Sunday morning, Sam ran through the café door waving the city paper!\n" +
                    "\"Chef Adel! Look at the yearly Dining Guide right here!\"\n" +
                    "\"We won First Place over every big luxury hotel in the whole city!\"",
                "The Top Critic's Praise" to
                    "Adel looked at the photo in total surprise. The quiet man in the raincoat was the city's top food critic!\n" +
                    "Sam read the review aloud with a huge smile.\n" +
                    "\"A great meal starts with clean hygiene and sincere care. Nobody beats Chef Adel's tiny harbor kitchen!\""
            ),
            moral = "Clean habits and sincere care earn deep respect, even when you think nobody is looking.",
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
            teaser = "A winter blizzard traps two rival cloth sellers in the same small mountain shelter.",
            chapters = listOf(
                "Two Stubborn Rivals" to
                    "Cloth sellers Nizar and Basel had been angry rivals in the market for years.\n" +
                    "One cold November day, a sudden blizzard hit the high mountain road.\n" +
                    "The fierce snow forced both of their carts into the exact same small stone shelter!",
                "Opposite Corners" to
                    "\"Of all the shelters on this mountain!\" Basel grumbled softly.\n" +
                    "He carried his thick wool blankets to the left corner and sat down alone.\n" +
                    "Nizar stayed silent and put his dry firewood and sweet dates in the right corner.",
                "Freezing in Silence" to
                    "Night fell fast, and the icy wind howled outside the stone door.\n" +
                    "Without a warm fire, Basel shook hard from the freezing cold.\n" +
                    "Across the floor, Nizar's fingers grew totally numb without a wool blanket.",
                "Breaking the Cold Pride" to
                    "At last, Nizar stood up carrying half of his dry wood. \"Assalamu Alaikum, Basel! Pride will freeze us both tonight.\"\n" +
                    "\"Let us light one warm fire and share these dates together.\"\n" +
                    "Basel stood up fast with two warm blankets. \"Wa Alaikum Assalam, Nizar! You are wiser than I am. Wrap this wool around you!\"",
                "Clearing Old Misunderstandings" to
                    "Soon they drank warm tea beside the bright fire and talked openly for the first time.\n" +
                    "\"Wait! You never lowered your wool prices just to hurt my shop?\" Basel asked in surprise.\n" +
                    "\"SubhanAllah, never!\" Nizar laughed. \"I bought extra wool so poor families could afford winter coats!\"",
                "Partners at Sunrise" to
                    "In the morning, the bright sun shone over the white snow.\n" +
                    "Nizar and Basel rode down the mountain road side by side as good friends.\n" +
                    "Both men learned that warm cooperation beats cold pride every single time!"
            ),
            moral = "Cold pride hurts everyone, while warm sharing and cooperation can turn rivals into friends.",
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
            teaser = "Before Faisal repeats gossip about a neighbor, Uncle Jamil teaches him three wise tests.",
            chapters = listOf(
                "Eager to Share News" to
                    "Faisal hurried into Uncle Jamil's warm pastry shop. He could not wait to share some gossip.\n" +
                    "\"Assalamu Alaikum, Uncle Jamil!\" Faisal called out.\n" +
                    "\"Wait until you hear what people are saying about Mr. Sami the tailor!\"",
                "The Brass Flour Sieve" to
                    "\"Wa Alaikum Assalam, Faisal! Wait one second before you talk,\" Uncle Jamil smiled calmly.\n" +
                    "He held up his clean brass flour sieve from the baking table.\n" +
                    "\"Let us test your story through three wise sieves first.\"",
                "Sieve One: Truth" to
                    "\"Here is the first sieve, my son,\" Uncle Jamil said gently. \"Are you completely certain that this story is true?\"\n" +
                    "Faisal stopped and scratched his head.\n" +
                    "\"Well, no, Uncle. I only heard someone talking about it at the barber shop.\"",
                "Sieve Two: Kindness" to
                    "Uncle Jamil nodded calmly and asked his next question.\n" +
                    "\"Here is the second sieve. Is what you want to say kind and good about Mr. Sami?\"\n" +
                    "Faisal looked down and answered softly, \"Um, actually, no.\"",
                "Sieve Three: Benefit" to
                    "\"Now the third sieve,\" Uncle Jamil smiled. \"Is telling me this story truly necessary to help anyone?\"\n" +
                    "Faisal sighed with a shy grin. \"No, Uncle! It failed all three tests!\"\n" +
                    "\"Then let us keep it in golden silence,\" Uncle Jamil advised.",
                "Saved by Silence" to
                    "The next afternoon, Faisal ran back into the shop with wide eyes. \"Uncle Jamil! That whole story about Mr. Sami was false!\"\n" +
                    "\"He only closed his shop to take care of his sick brother!\"\n" +
                    "\"Alhamdulillah you stopped talking,\" Uncle Jamil smiled. \"Wise silence keeps both our neighbor and our own heart safe.\""
            ),
            moral = "Before you speak about others, ask: Is it true? Is it kind? Is it necessary?",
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
            teaser = "Why did a lonely hospital patient who had not smiled in three weeks suddenly sit up laughing?",
            chapters = listOf(
                "Quiet Room Twelve" to
                    "Retired sailor Uncle Idris broke his hip and had to stay in Hospital Room Twelve.\n" +
                    "Every day, he stared sadly at the gray curtain by his bed.\n" +
                    "His family lived far across the sea, and nobody had visited him for three long weeks.",
                "A Fresh Mint Plant" to
                    "One afternoon, a gentle knock sounded at the door. \"Assalamu Alaikum, Uncle Idris! I am Hamza, a hospital volunteer.\"\n" +
                    "\"May I put this fresh mint plant on your sunny window?\"\n" +
                    "\"Wa Alaikum Assalam, son,\" Idris whispered. \"Nobody ever visits Room Twelve.\"",
                "Unhurried Time" to
                    "Every Tuesday and Friday after class, Hamza came back to Room Twelve.\n" +
                    "He brought two warm cups of tea and sat down beside the bed.\n" +
                    "He listened with real care and never checked his watch even once.",
                "Stories of the Sea" to
                    "\"Uncle Idris, please tell me about your longest sea voyage!\" Hamza asked with bright eyes.\n" +
                    "For the first time in a month, Uncle Idris smiled wide and laughed!\n" +
                    "\"Wait until you hear how our compass guided us past the coral reef under the stars!\"",
                "Doctors Marvel" to
                    "Week after week, happy laughter came out of Room Twelve.\n" +
                    "Uncle Idris began to eat well, walk down the hall, and grow stronger each day.\n" +
                    "Even the hospital doctors began to marvel at his fast recovery!",
                "The Brass Ship Compass" to
                    "On the morning he went home, Uncle Idris placed his brass ship compass in Hamza's hand.\n" +
                    "\"Please keep this, my son,\" he smiled with happy tears.\n" +
                    "\"Medicine healed my broken bone, Hamza, but your kind visits healed my lonely heart!\""
            ),
            moral = "Visiting lonely and sick people with warm, unhurried time helps heal the heart.",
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
            teaser = "When a dry summer hits the valley, only one hilltop school garden stays bright green. How?",
            chapters = listOf(
                "Watching the Drain" to
                    "Outside her hilltop school, Yasmin watched students wash their hands after recess.\n" +
                    "Clean rinse water ran straight down the stone drain and disappeared.\n" +
                    "\"Teacher Amina, look how much clean water we waste every single day!\" Yasmin said.",
                "Wise Stewardship" to
                    "\"Our wise teaching tells us never to waste water, even next to a big river,\" Yasmin said.\n" +
                    "Teacher Amina smiled proudly at her student.\n" +
                    "\"That is true stewardship, Yasmin! How can our class save that water right here?\"",
                "The Bamboo Trough" to
                    "\"Let us build a clean bamboo trough from the outdoor sink,\" Yasmin suggested.\n" +
                    "\"It can send the water through a gravel filter into a shaded water barrel!\"\n" +
                    "\"Count me in!\" her classmate Tariq cheered. \"That water can feed our whole school garden!\"",
                "One Sunny Afternoon" to
                    "Teacher Amina helped the students cut smooth bamboo and wash clean gravel.\n" +
                    "In one sunny afternoon, the class finished the tidy trough and filter.\n" +
                    "All through April and May, the shaded barrel filled slowly drop by drop.",
                "The August Drought" to
                    "In August, a hot summer drought dried up the whole valley. Plants in careless gardens began to wither.\n" +
                    "Yet one green schoolyard on the hilltop stayed fresh and bright!\n" +
                    "Crisp red tomatoes and green mint grew tall in every row.",
                "The Mayor's Visit" to
                    "The town mayor visited the hilltop school in surprise. \"How are you giving fresh vegetables to older neighbors during a drought?\"\n" +
                    "\"Every drop we saved in April kept our garden alive in August!\" Yasmin beamed.\n" +
                    "\"MashaAllah!\" the mayor cheered. \"Every school in town will build your trough next month!\""
            ),
            moral = "Good stewardship saves small drops today so they can help everyone in dry times.",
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
            teaser = "Rain washes away half the address on a wooden box. Can Postman Omar find the owner before frost?",
            chapters = listOf(
                "Smudged Ink" to
                    "One rainy Friday at the mountain post office, Postman Omar picked up a wet wooden box.\n" +
                    "Rain had smudged almost all the ink on the paper label.\n" +
                    "Omar could only read three faint clues: \"Mrs. Halima. White Cedar. Warmth.\"",
                "Refusing to Give Up" to
                    "\"Just stamp it 'Lost' and put it on the back shelf, Omar,\" his young helper said.\n" +
                    "\"No, my friend,\" Omar answered gently.\n" +
                    "\"Someone sent this gift with love right before winter. I will not give up so fast!\"",
                "Hiking the Ridge" to
                    "All afternoon, Omar walked along the high White Cedar ridge in the cool mist.\n" +
                    "He stopped to ask shopkeepers, bakers, and shepherds along the path.\n" +
                    "\"Assalamu Alaikum! Do you know a Mrs. Halima near the White Cedar trees?\" he asked warmly.",
                "The Weaver's Clue" to
                    "An older weaver outside his cottage smiled wide. \"Wa Alaikum Assalam, Omar! Yes, I do!\"\n" +
                    "\"Blind Grandmother Halima lives in the stone house by the cedar spring.\"\n" +
                    "\"Her daughter is studying far away overseas!\" \"Alhamdulillah!\" Omar cheered happily.",
                "Arriving at Twilight" to
                    "At quiet twilight, the first winter frost began to shine on the green grass.\n" +
                    "Omar climbed the stone path and knocked softly on the wooden door.\n" +
                    "\"Assalamu Alaikum, Grandmother Halima! I brought a special parcel from your daughter!\"",
                "A Knitted Miracle" to
                    "\"Wa Alaikum Assalam! Oh, my daughter remembered the first frost!\" she cried with happy tears.\n" +
                    "Inside the box lay a soft warm wool shawl and a loving voice message from her daughter.\n" +
                    "\"May Allah bless every step you walked today, Omar!\" she prayed as he walked home smiling."
            ),
            moral = "Doing your daily job with real care can bring great joy to someone who needs it.",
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
