package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

object BookCatalogLevels5To6 {
    val books: List<GradedBook> = level5Books() + level6Books()

    // ==================== LEVEL 5 (1100 Headwords — 7 Simple Chapters Each) ====================
    private fun level5Books(): List<GradedBook> = listOf(
        createBook(
            level = 5, number = 1,
            title = "The Brass Compass of Al-Mina",
            setting = "Harbor Workshop",
            virtue = "Trustworthiness",
            teaser = "An apprentice watchmaker discovers a hidden note inside an antique brass compass left for repair.",
            chapters = listOf(
                "Rain on the Harbor Glass" to
                    "Rain tapped softly against the glass of the harbor workshop as Zayd polished brass watch gears.\n" +
                    "A retired sea captain stepped inside carrying a worn antique brass compass.",
                "A Careful Calibration" to
                    "\"Assalamu Alaikum, young craftsman! Its needle trembles off north—could you calibrate it before Friday?\"\n" +
                    "\"Wa Alaikum Assalam, Captain! I will clean the corroded rim and balance the pivot carefully.\"",
                "A Sacred Trust" to
                    "\"Please safeguard it with great care, Zayd,\" the captain added earnestly.\n" +
                    "\"This compass carries far more sentimental worth to me than silver.\"",
                "The Hairline Seam" to
                    "While brushing salt off the corroded casing, Zayd noticed a hairline seam beneath the dial.\n" +
                    "Lifting the plate, he gasped—inside lay a folded parchment and two antique gold coins sealed in red wax!",
                "The Merchant's Temptation" to
                    "A visiting merchant caught the golden glint: \"Two rare gold dinars! Sell them to me right now—that old captain forgot they exist!\"\n" +
                    "Zayd clicked the plate firmly shut: \"Forgive me, sir, those are not mine to sell. A craftsman's oath is to safeguard every trust intact.\"",
                "Friday Morning Return" to
                    "On Friday, the captain admired the steady compass needle, and Zayd placed the untouched wax-sealed packet beside it.\n" +
                    "\"Assalamu Alaikum, Captain! I found this hidden beneath the corroded rim and kept it sealed for you.\"",
                "The Harbor Guild Grant" to
                    "The captain laughed warmly and unfolded the parchment: \"MashaAllah! Read this—it is an official apprenticeship grant from the harbor guild!\"\n" +
                    "\"I hid those coins searching for an upright young craftsman to lead our maritime clockhouse—and you passed with flying colors!\""
            ),
            moral = "True trustworthiness holds steady even when no human eye appears to be watching.",
            vocab = listOf(
                VocabSpec("antique", "/ænˈtiːk/", "adjective", "very old and valuable because of its age and craftsmanship", "The antique compass still guided sailors after sixty years."),
                VocabSpec("safeguard", "/ˈseɪfɡɑːrd/", "verb", "to protect something valuable from harm or loss", "He promised to safeguard the family heirloom until Friday."),
                VocabSpec("corroded", "/kəˈroʊdɪd/", "adjective", "damaged slowly by rust, salt, or weather over time", "Salt air had corroded the outer edge of the brass lid."),
                VocabSpec("upright", "/ˈʌpraɪt/", "adjective", "honest, moral, and fair in character and conduct", "The guild chose an upright craftsman to manage the clockhouse.")
            ),
            questions = listOf(
                BookQuestion("What did Zayd discover beneath the compass dial?", listOf("A broken spring", "A folded parchment and two gold coins", "A harbor map", "A silver key"), 1, "Beneath the hairline seam, Zayd found a folded parchment and two antique gold coins."),
                BookQuestion("How did Zayd respond to the visiting merchant's offer?", listOf("He sold one coin", "He asked his uncle to sell it", "He refused and resealed the compartment", "He hid the compass"), 2, "Zayd firmly refused the merchant's offer and kept the captain's property intact."),
                BookQuestion("What was the surprising truth revealed on Friday?", listOf("The coins belonged to Zayd's uncle", "The captain had placed the packet to find an honest craftsman for a guild grant", "The compass was stolen", "The coins were fake"), 1, "The parchment was an apprenticeship grant, and the captain was testing for trustworthiness.")
            )
        ),
        createBook(
            level = 5, number = 2,
            title = "The Unclaimed Parcel",
            setting = "Mountain Train Station",
            virtue = "Honesty",
            teaser = "A winter storm traps passengers overnight, and a luggage clerk traces an unmarked leather satchel.",
            chapters = listOf(
                "Stranded by Snow" to
                    "Heavy snow blanketed the mountain tracks, leaving evening express passengers stranded until sunrise.\n" +
                    "Station clerk Kareem poured steaming spiced tea beside the warm ticket booth.",
                "The Cedar-Leaf Buckle" to
                    "Spotting a lone leather satchel on the bench, Kareem called the stationmaster.\n" +
                    "\"Assalamu Alaikum, Uncle Hasan! There is no name tag here—only a brass buckle engraved with cedar leaves!\"",
                "Checking With a Witness" to
                    "\"What if it holds vital medicine someone needs tonight?\" Kareem worried.\n" +
                    "\"Please stand beside me as a witness while I check for an owner's card.\"",
                "The Blue Cooling Case" to
                    "Inside rested neatly folded wool blankets, an insulin cooling case, and a handwritten timetable for a remote mountain clinic!\n" +
                    "\"SubhanAllah! A visiting doctor must have stepped off for bread and boarded the wrong carriage!\"",
                "Verifying With Integrity" to
                    "\"Should we announce 'insulin' over the loudspeaker?\" asked Uncle Hasan.\n" +
                    "\"Better keep the contents private for integrity,\" Kareem answered. \"I will ask who lost a cedar buckle—the true owner will name what is inside!\"",
                "Walking the Sleeping Cars" to
                    "Braving the biting wind, Kareem walked car to car calling warmly: \"Assalamu Alaikum! Has anyone misplaced a satchel with an engraved cedar buckle?\"\n" +
                    "In the very last carriage, an exhausted physician leaped up in relief!",
                "Protecting Patients at Dawn" to
                    "\"Wa Alaikum Assalam! That is mine—inside is my blue insulin cooling case and clinic timetable!\"\n" +
                    "\"Alhamdulillah, every vial is safe, Doctor!\" Kareem smiled. \"JazakAllahu khayran—your integrity just protected dozens of mountain patients!\""
            ),
            moral = "Prompt honesty and practical care can protect a stranger's health in an unseen moment.",
            vocab = listOf(
                VocabSpec("stranded", "/ˈstrændɪd/", "adjective", "left somewhere unable to continue a journey", "The sudden blizzard left dozens of commuters stranded at the station."),
                VocabSpec("engraved", "/ɪnˈɡreɪvd/", "adjective", "carved or etched with letters or a design on a hard surface", "Cedar leaves were finely engraved onto the leather buckle."),
                VocabSpec("vital", "/ˈvaɪtəl/", "adjective", "absolutely necessary or essential for life or success", "Quick action ensured the vital medicine reached the clinic safely."),
                VocabSpec("integrity", "/ɪnˈteɡrəti/", "noun", "the quality of being honest and holding strong moral principles", "Kareem verified the owner with care and integrity.")
            ),
            questions = listOf(
                BookQuestion("Why did Kareem open the satchel beside the stationmaster?", listOf("To look for money", "To have a witness while checking if it held vital medicine", "To borrow a blanket", "Because the stationmaster demanded it"), 1, "Kareem asked the stationmaster to witness the check in case the bag held urgent medicine."),
                BookQuestion("How did Kareem verify the true owner of the satchel?", listOf("He announced the cedar buckle and asked the owner to describe what was inside", "He showed everyone the medicine", "He checked passports", "He waited until spring"), 0, "He described only the outer buckle so the real owner could prove ownership by naming the contents."),
                BookQuestion("Who turned out to be the owner?", listOf("A train conductor", "A visiting physician traveling to a rural clinic", "A wool merchant", "A baker"), 1, "An exhausted physician carrying insulin to a mountain clinic owned the satchel.")
            )
        ),
        createBook(
            level = 5, number = 3,
            title = "The Well Beside the Cedar",
            setting = "Hillside Village",
            virtue = "Cleanliness",
            teaser = "When the village spring turns cloudy, a young hydrology student uncovers an unexpected upstream source.",
            chapters = listOf(
                "Silt in the Buckets" to
                    "On a dry August morning, villagers gathered uneasily around the stone cedar well.\n" +
                    "Fine gray silt clouded every single bucket pulled from the spring!",
                "Hasty Accusations" to
                    "\"Look at that clay tint!\" shouted an angry neighbor. \"The pottery family at the eastern bend must be rinsing clay into our brook!\"\n" +
                    "\"Hold on, everyone!\" stepped forward hydrology student Salma. \"Never trade accusations before we walk upstream and check!\"",
                "The Potter's Spotless Yard" to
                    "Salma hiked first to Uncle Jawad's workshop. \"Assalamu Alaikum, Uncle! May I inspect your drainage troughs?\"\n" +
                    "\"Wa Alaikum Assalam, Salma—look freely!\" Every clay basin was spotless, draining safely far from the stream.",
                "Climbing the Ridge" to
                    "Continuing higher up the rocky hillside, Salma traced the narrow feeder brook with her notebook.\n" +
                    "Around a quiet bend lay an abandoned orchard whose old stone wall had collapsed!",
                "The True Source" to
                    "\"Everyone! Come see this!\" Salma called back down the trail.\n" +
                    "\"The fallen stone wall pushed rotted branches and washed-out silt straight into our feeder stream!\"",
                "Working Side by Side" to
                    "Neighbors from every lane—including Uncle Jawad—hurried up carrying shovels and clean gravel.\n" +
                    "\"Bismillah! Let us clear these branches and lay a clean gravel filter bed together!\" Salma led cheerfully.",
                "Clean Water and Clean Speech" to
                    "Two days later, sparkling clear water filled the cedar well once more. The first neighbor bowed his head to Uncle Jawad: \"Forgive us—we blamed you unjustly.\"\n" +
                    "\"All is forgiven,\" Uncle Jawad smiled warmly. \"Today we purified both our water and our speech!\""
            ),
            moral = "Protecting shared water and guarding our tongues from hasty blame keep a community healthy.",
            vocab = listOf(
                VocabSpec("silt", "/sɪlt/", "noun", "fine sand, clay, or soil carried by flowing water", "Heavy rain washed gray silt down the hillside brook."),
                VocabSpec("accusations", "/ˌækjəˈzeɪʃənz/", "noun", "claims that someone has done something wrong", "Salma refused to spread accusations without proof."),
                VocabSpec("spotless", "/ˈspɒtləs/", "adjective", "completely clean, without any dirt or stains", "The potter kept his drying yard spotless and tidy."),
                VocabSpec("unjustly", "/ʌnˈdʒʌstli/", "adverb", "in an unfair manner without good reason", "They apologized to the neighbor they had unjustly blamed.")
            ),
            questions = listOf(
                BookQuestion("Why did villagers suspect the pottery family at first?", listOf("They saw clay in the well", "Rumors spread without checking the upstream source", "The potter admitted it", "The cedar tree fell on his roof"), 1, "People jumped to rumors before anyone walked upstream to inspect the water."),
                BookQuestion("What was actually clouding the spring?", listOf("Pottery dye", "A collapsed orchard wall pushing soil and branches into the feeder brook", "Dry weather alone", "Broken buckets"), 1, "Salma found a collapsed wall in an abandoned orchard upstream blocking the feeder brook."),
                BookQuestion("What twin lesson did the village learn at the end?", listOf("To build taller fences", "To move away from the ridge", "That both clean water and clean speech require care and verification", "To stop making pottery"), 2, "Cleaning the source together taught them to protect shared resources and avoid hasty blame.")
            )
        ),
        createBook(
            level = 5, number = 4,
            title = "The Quiet Seat in the Back",
            setting = "Public Library",
            virtue = "Respect for Elders",
            teaser = "A hurried university student trades places with an elderly reader and uncovers a living archive.",
            chapters = listOf(
                "Midterm Rush" to
                    "Midterm week packed the city library until every bright window desk was claimed.\n" +
                    "Tariq arrived early to secure his favorite sunlit corner for his tough engineering assignment.",
                "Struggling in the Shadow" to
                    "Ten minutes later, a silver-haired elder leaning on a wooden cane paused by the dim rear tables.\n" +
                    "Squinting closely at his leather notebook, he murmured softly, \"My eyes are not what they used to be in this shadow.\"",
                "Remembering Counsel" to
                    "Tariq remembered his father's counsel: always honor gray hair wherever you meet it.\n" +
                    "Immediately, he gathered his binders and walked over with a warm smile.",
                "Trading Places With Courtesy" to
                    "\"Assalamu Alaikum, Uncle! Please take my sunlit corner desk by the window,\" Tariq offered with genuine courtesy.\n" +
                    "\"Wa Alaikum Assalam, my son! Are you sure?\" \"My young eyes do fine at the back table, Uncle—please sit comfortably!\"",
                "A Tough Bridge Diagram" to
                    "At midday, Tariq frowned deeply over a tricky bridge-truss diagram at the rear stool.\n" +
                    "The silver-haired gentleman strolled past and asked kindly, \"May I offer one small geometric hint, young engineer?\"",
                "Three Crisp Lines" to
                    "Taking a pencil, the elder drew three clean load-angle lines—and dissolved an entire hour of confusion in two minutes!\n" +
                    "\"SubhanAllah—how did you solve that so effortlessly?!\" Tariq gasped.",
                "The Master Engineer" to
                    "The smiling librarian leaned over and whispered: \"Tariq, meet Professor Hamdan—the retired chief engineer who actually designed that exact river bridge thirty years ago!\"\n" +
                    "Tariq beamed, realizing quiet courtesy had just introduced him to the finest mentor in the city."
            ),
            moral = "Showing quiet courtesy to elders often opens doors of wisdom no textbook can match.",
            vocab = listOf(
                VocabSpec("squinting", "/ˈskwɪntɪŋ/", "verb", "partially closing one's eyes to see better in poor or bright light", "He was squinting at the fine print in the dim corner."),
                VocabSpec("counsel", "/ˈkaʊnsəl/", "noun", "wise advice given by an experienced person", "Tariq remembered his father's counsel about honoring elders."),
                VocabSpec("courtesy", "/ˈkɜːrtəsi/", "noun", "polite, respectful, and considerate behavior toward others", "Small acts of courtesy make public spaces welcoming for everyone."),
                VocabSpec("dissolved", "/dɪˈzɒlvd/", "verb", "caused a problem or confusion to disappear completely", "One clear diagram dissolved hours of mathematical frustration.")
            ),
            questions = listOf(
                BookQuestion("Why did Tariq give up his sunlit window seat?", listOf("He finished studying", "He saw an elderly visitor struggling in the dim light and wished to honor him", "The librarian asked him to move", "The window was too cold"), 1, "Tariq noticed the older gentleman squinting and gladly offered him the brighter desk."),
                BookQuestion("What problem was Tariq trying to solve at midday?", listOf("A history timeline", "A bridge-truss engineering diagram", "A broken cane", "A missing library book"), 1, "Tariq was working through a challenging bridge-truss diagram for his engineering paper."),
                BookQuestion("Who was the elderly gentleman?", listOf("A newspaper reporter", "Professor Hamdan, the retired chief engineer who designed the bridge", "The library janitor", "Tariq's grandfather"), 1, "He turned out to be the retired chief engineer who had designed that very bridge.")
            )
        ),
        createBook(
            level = 5, number = 5,
            title = "The Orchard Fence",
            setting = "Olive Valley",
            virtue = "Reconciliation",
            teaser = "Two cousins dispute a stone boundary wall until an autumn rainstorm reveals an older marker.",
            chapters = listOf(
                "Adjacent Olive Groves" to
                    "Cousins Bilal and Mansour had inherited adjacent olive groves divided by a dry-stone terrace wall.\n" +
                    "After a lean harvest, Mansour walked up to the wall looking tense.",
                "Three Paces of Soil" to
                    "\"Bilal, this old wall curves three paces onto my orchard! Move it back this week!\" Mansour insisted sharply.\n" +
                    "\"Assalamu Alaikum, cousin! Let us not turn kinship into a fight over three paces of soil,\" Bilal answered calmly.",
                "An Invitation to Figs" to
                    "\"Come share fresh figs tonight, Mansour,\" Bilal offered warmly. \"After the autumn rains pass, we will survey the border fairly together.\"\n" +
                    "Mansour turned away stiffly, still annoyed.",
                "The Torrential Midnight Storm" to
                    "That very midnight, a torrential downpour thundered down the olive valley!\n" +
                    "Peering from his porch, Bilal gasped as rushing floodwater aimed straight at Mansour's fragile new olive saplings!",
                "Digging in the Rain" to
                    "\"Bilal, it is pouring out there!\" called his wife.\n" +
                    "\"If those saplings wash out, Mansour loses five years of work!\" Bilal grabbed two shovels. \"I am digging a drainage trench around his grove right now—Bismillah!\"",
                "Sunrise After the Flood" to
                    "At dawn, Mansour hurried out fearing ruin—and froze speechless! His saplings stood safe behind a deep hand-dug trench while muddy Bilal rested beside the wall.\n" +
                    "\"Bilal... you fought the flood all night to save MY trees?!\" Mansour whispered, his voice breaking.",
                "Grandfather's Boundary Stone" to
                    "Looking down at the washed-clean soil, both men gasped—the flood had uncovered their grandfather's original boundary stone two paces INSIDE Mansour's grove!\n" +
                    "\"SubhanAllah—you were right all along!\" Mansour wept, hugging Bilal tight. \"Let us plant shared almond trees along this border together!\""
            ),
            moral = "Protecting kinship and answering harshness with kindness heals divisions faster than winning an argument.",
            vocab = listOf(
                VocabSpec("inherited", "/ɪnˈherɪtɪd/", "verb", "received property or land from a relative who passed away", "The cousins inherited adjacent groves from their grandfather."),
                VocabSpec("torrential", "/təˈrenʃəl/", "adjective", "falling rapidly in huge, heavy amounts like a flood", "Torrential rain turned the narrow footpath into a stream."),
                VocabSpec("saplings", "/ˈsæplɪŋz/", "noun", "young, slender trees recently planted", "A drainage trench saved the fragile olive saplings."),
                VocabSpec("kinship", "/ˈkɪnʃɪp/", "noun", "family relationship and loyal bond between relatives", "Bilal valued kinship far more than three paces of soil.")
            ),
            questions = listOf(
                BookQuestion("What sparked the disagreement between Bilal and Mansour?", listOf("A broken olive press", "A dispute over where the stone wall between their groves stood", "Missing figs", "A borrowed shovel"), 1, "Mansour believed the stone boundary wall encroached three paces onto his side."),
                BookQuestion("What did Bilal do during the night storm?", listOf("He moved the boundary stones", "He stayed indoors", "He dug a drainage trench in the mud to protect Mansour's young trees", "He called a lawyer"), 2, "Bilal braved the downpour to divert floodwater away from Mansour's saplings."),
                BookQuestion("What surprising fact did the flood reveal at sunrise?", listOf("The grandfather's original boundary stone showed Bilal had actually been right", "The wall was made of marble", "The almond trees had grown overnight", "The river had dried up"), 0, "The rain exposed the original boundary marker, proving Bilal had been right yet chose mercy.")
            )
        ),
        createBook(
            level = 5, number = 6,
            title = "The Baker's Extra Loaf",
            setting = "Old Town Bakery",
            virtue = "Hidden Charity",
            teaser = "A curious journalist investigates why a modest baker always leaves three paper bags on an iron hook at dawn.",
            chapters = listOf(
                "Three Brown Bags at Dawn" to
                    "Every dawn before sunrise, modest baker Idris tucked three warm sesame loaves into plain paper bags.\n" +
                    "Quietly, he hung them on an iron hook outside his side door.",
                "A Journalist's Question" to
                    "Walking to the newsroom, local reporter Huda smiled warmly: \"Assalamu Alaikum, Uncle Idris!\"\n" +
                    "\"I see those three bags every morning, yet nobody pays at your counter—who are they for?\"",
                "Breakfast for Any Neighbor" to
                    "\"Wa Alaikum Assalam, daughter!\" Idris answered gently.\n" +
                    "\"They are simply for whichever neighbor needs warm breakfast before work.\"",
                "The Camera Request" to
                    "Huda lifted her notebook eagerly: \"What a lovely story! May I take your photograph beside the iron hook for Sunday's front page?\"\n" +
                    "Idris smiled softly and politely declined.",
                "Guarding Human Dignity" to
                    "\"Forgive me, Huda, please put your camera away,\" Idris explained kindly.\n" +
                    "\"If headlines point at my side door, proud families facing a hard month will feel too shy to reach for bread. Charity should guard a neighbor's dignity like a quiet curtain!\"",
                "Keeping Her Promise" to
                    "Huda lowered her pen, deeply moved by his wisdom. \"SubhanAllah—you are completely right, Uncle!\"\n" +
                    "True to her word, she never printed a single sentence.",
                "Five Bags on the Hook" to
                    "Next dawn, Huda walked down the alley and stopped with shining eyes—FIVE bags hung on the iron hook instead of three!\n" +
                    "\"Alhamdulillah!\" Idris chuckled softly. \"One of those extra bags is from a carpenter who relied on this hook last winter—quiet mercy teaches other hearts to give!\""
            ),
            moral = "Quiet charity preserves human dignity and inspires others to give without seeking applause.",
            vocab = listOf(
                VocabSpec("modest", "/ˈmɒdɪst/", "adjective", "humble and not boastful or flashy", "Idris ran a modest corner bakery known for warm sesame bread."),
                VocabSpec("declined", "/dɪˈklaɪnd/", "verb", "politely refused an offer or invitation", "He kindly declined the newspaper interview to protect his neighbors."),
                VocabSpec("dignity", "/ˈdɪɡnəti/", "noun", "a person's sense of self-respect and quiet honor", "Discreet giving shields a struggling family's dignity."),
                VocabSpec("relied", "/rɪˈlaɪd/", "verb", "depended on someone or something during a time of need", "A family who once relied on the loaves later contributed their own.")
            ),
            questions = listOf(
                BookQuestion("Why did Idris refuse the newspaper story?", listOf("He disliked reporters", "He feared publicity would embarrass families who needed the bread", "He wanted more money", "He was closing the bakery"), 1, "Idris wanted struggling neighbors to take bread with full dignity and privacy."),
                BookQuestion("How did Huda respond to the baker's request?", listOf("She took secret photos anyway", "She put away her camera and respected his privacy", "She reported him", "She stopped buying bread"), 1, "Huda honored his principle and chose not to publish the story."),
                BookQuestion("What unexpected sight did Huda see the next dawn?", listOf("The hook was empty", "Five bags hung there because other neighbors had quietly joined in giving", "The bakery moved streets", "A large crowd waited outside"), 1, "Other neighbors—including one once helped by Idris—secretly added extra loaves and fruit.")
            )
        ),
        createBook(
            level = 5, number = 7,
            title = "The Delayed Caravan",
            setting = "Desert Waystation",
            virtue = "Patience",
            teaser = "A fractured wagon axle delays a spice merchant's journey, preventing an unseen disaster ahead.",
            chapters = listOf(
                "A Crack on the Road" to
                    "Two leagues past the desert waystation, Merchant Sulaiman's lead spice wagon struck a buried limestone slab.\n" +
                    "CRACK! The thick wooden beam split cleanly in half!",
                "Farid Loses Heart" to
                    "\"Oh no! A fractured axle!\" groaned young driver Farid, kicking the dust.\n" +
                    "\"Now we will miss Friday's coastal spice fair and our entire season is ruined!\"",
                "Calm Over Angry Haste" to
                    "\"Easy, Farid—breathe calmly,\" Sulaiman smiled gently.\n" +
                    "\"Angry haste never mended a single beam. Let us lead the cart back to the waystation carpenter.\"",
                "A Reinforced Oak Beam" to
                    "\"Assalamu Alaikum, Master Carpenter! Could you craft a reinforced oak axle before dawn?\" Sulaiman asked politely, laying fair silver on the bench.\n" +
                    "\"Wa Alaikum Assalam! Your calm manners make my work a joy—it will be stronger than new by midnight, InshaAllah!\"",
                "Stew Under the Stars" to
                    "While the saw hummed warmly, Sulaiman brewed fresh mint tea beside the fire.\n" +
                    "Seeing two weary travelers passing by, he called cheerfully: \"Brothers, please join us and share warm lentil stew!\"",
                "The Canyon at Sunrise" to
                    "At dawn, the repaired caravan rolled smoothly toward the coastal canyon—and pulled up short in stunned silence!\n" +
                    "Towering boulders and muddy watermarks scarred the entire stone ford.",
                "Protection Hidden in Delay" to
                    "\"SubhanAllah! A sudden flash flood roared through this gorge right at sunset yesterday—anyone crossing would have been swept away!\" called the cliff watchman.\n" +
                    "Farid's eyes shone: \"Alhamdulillah! What felt like a terrible setback actually saved our lives!\""
            ),
            moral = "Patience during unexpected delays often hides a mercy we only recognize later.",
            vocab = listOf(
                VocabSpec("fractured", "/ˈfræktʃərd/", "adjective", "cracked or broken cleanly through a solid structure", "The limestone slab left the cart with a fractured axle."),
                VocabSpec("haste", "/heɪst/", "noun", "excessive speed or urgency that causes mistakes", "Sulaiman reminded his driver that angry haste solves nothing."),
                VocabSpec("reinforced", "/ˌriːɪnˈfɔːrst/", "adjective", "strengthened with extra material or support", "The carpenter bolted a reinforced beam beneath the cart."),
                VocabSpec("setback", "/ˈsetbæk/", "noun", "a temporary problem that slows or delays progress", "What seemed like a costly setback actually saved their lives.")
            ),
            questions = listOf(
                BookQuestion("What delayed Sulaiman's spice caravan?", listOf("A sandstorm", "A cracked wooden axle after hitting buried limestone", "A lost camel", "Closed market gates"), 1, "The lead cart struck a buried stone slab and cracked its axle."),
                BookQuestion("How did Sulaiman handle the overnight wait?", listOf("He blamed his driver", "He stayed calm, paid for a solid repair, and shared stew with travelers", "He abandoned the cart", "He rushed ahead on foot"), 1, "He kept his composure, repaired the axle properly, and showed hospitality."),
                BookQuestion("What did they discover at the stone gorge the next morning?", listOf("A flash flood had swept through at the exact time they would have crossed", "The fair was canceled", "Another merchant took their spices", "The road was newly paved"), 0, "The delay kept them safely out of a dangerous flash flood in the canyon.")
            )
        ),
        createBook(
            level = 5, number = 8,
            title = "The Tailor's Measure",
            setting = "Silk Courtyard",
            virtue = "Fairness in Trade",
            teaser = "A meticulous tailor notices a rival merchant's measuring rod has been accidentally chipped short.",
            chapters = listOf(
                "Measuring Indigo Linen" to
                    "In the sunlit silk courtyard, meticulous master tailor Nabil unrolled a bolt of indigo linen bought from young neighbor Rami.\n" +
                    "Carefully, he laid the cloth beside his gleaming brass yardstick.",
                "Three Inches Short" to
                    "\"Master Nabil, look!\" gasped his apprentice. \"There is a three-inch discrepancy on every single yard!\"\n" +
                    "\"Let us march straight to the market warden and expose Rami right now!\"",
                "Noble Etiquette First" to
                    "\"Wait, my son,\" Nabil answered calmly.\n" +
                    "\"Good etiquette teaches us to advise our brother privately first—never shame a young merchant before knowing the truth.\"",
                "Comparing Two Rods" to
                    "When the noon crowd thinned, Nabil strolled quietly to Rami's booth.\n" +
                    "\"Assalamu Alaikum, Rami! May I compare my brass yardstick against your wooden measuring rod for one moment?\"",
                "An Accidental Mistake" to
                    "Side by side, Rami turned pale! \"SubhanAllah! The end-cap splintered last week, and the repairman nailed it three inches short without telling me!\"\n" +
                    "\"I accidentally shortchanged ten families!\" \"Alhamdulillah we spotted it early, brother—now you can make it right,\" Nabil comforted him.",
                "Door-to-Door Honesty" to
                    "That very afternoon, Rami threw out the chipped stick and bought a certified brass ruler.\n" +
                    "He walked door-to-door delivering extra indigo cloth and a transparent handwritten apology to every buyer in his ledger!",
                "Lifelong Partners" to
                    "\"MashaAllah, Rami! A merchant who fixes his own error before anyone notices is trusted for life!\" praised a buyer.\n" +
                    "Word spread across the bazaar—and soon Nabil and Rami became lifelong partners!"
            ),
            moral = "Correcting a brother's mistake privately and restoring fair measure builds lasting trust.",
            vocab = listOf(
                VocabSpec("meticulous", "/məˈtɪkjʊləs/", "adjective", "showing great attention to accuracy and small details", "Nabil was meticulous about checking every yard of linen."),
                VocabSpec("discrepancy", "/dɪˈskrepənsi/", "noun", "an unexpected difference between two figures or measurements", "He spotted a three-inch discrepancy between the cloth and the receipt."),
                VocabSpec("etiquette", "/ˈetɪket/", "noun", "polite and noble rules of conduct in social life", "Good etiquette means offering correction privately rather than humiliating someone."),
                VocabSpec("transparent", "/trænsˈpærənt/", "adjective", "open, honest, and easy to verify without hiding facts", "Rami's transparent apology won the respect of every buyer.")
            ),
            questions = listOf(
                BookQuestion("Why did Rami's linen measure three inches short?", listOf("He tried to cheat buyers", "His wooden yardstick had been repaired incorrectly after splintering", "The cloth shrank in rain", "Nabil's ruler was wrong"), 1, "A hasty repair had shortened Rami's wooden yardstick without his noticing."),
                BookQuestion("How did Nabil choose to address the problem?", listOf("He shouted across the courtyard", "He spoke to Rami quietly in private after the crowd thinned", "He kept quiet and never returned", "He wrote an angry letter"), 1, "Nabil practiced private counsel so Rami could fix the error with honor."),
                BookQuestion("What happened after Rami repaid every customer?", listOf("He went out of business", "He gained the market's admiration and partnered with Nabil", "Customers refused the cloth", "He left the city"), 1, "His honest correction earned deep trust across the whole silk courtyard.")
            )
        ),
        createBook(
            level = 5, number = 9,
            title = "The Rooftop Pigeons",
            setting = "Old Quarter Rooftops",
            virtue = "Mercy to Animals",
            teaser = "A boy rescues an injured white homing pigeon and discovers a silver ring linking it across the bay.",
            chapters = listOf(
                "Earthen Water Bowls" to
                    "High on his limestone rooftop, twelve-year-old Anas refilled cool earthen bowls of fresh water for summer sparrows.\n" +
                    "Suddenly, a snow-white pigeon tumbled right beside his basil pots!",
                "Tangled in Kite String" to
                    "Loose kite string was wound tightly around the vulnerable bird's wing and ankle.\n" +
                    "\"Easy, little friend—do not be afraid,\" Anas whispered gently so he would not alarm it.",
                "Snipping the Line Free" to
                    "With a damp cloth and tiny scissors, Anas carefully snipped every thread and rinsed a small scratch clean.\n" +
                    "Just then, his friend Tariq noticed a tiny silver ring on the pigeon's ankle!",
                "The Lighthouse Emblem" to
                    "\"Whoa, Anas! A rare white homing pigeon—keep it! Nobody across the bay will ever know!\" Tariq cheered.\n" +
                    "Anas shook his head, reading the miniature lighthouse emblem and phone number. \"Someone loves this bird—let us call right away!\"",
                "A Joyful Voice Across the Bay" to
                    "When Anas's father dialed the number, an elderly lighthouse keeper gasped in joy!\n" +
                    "\"SubhanAllah—you found Pearl?! I raise homing pigeons to cheer my bedridden grandson, and he has missed her all week!\"",
                "Saturday's Ferry Visitor" to
                    "That Saturday, the smiling lighthouse keeper ferried across the bay carrying a cedar birdhouse and a small brass telescope.\n" +
                    "\"Assalamu Alaikum, Anas! JazakAllahu khayran for showing gentle mercy to Pearl!\"",
                "Waving Across the Water" to
                    "\"Please keep this telescope, my boy,\" the keeper beamed.\n" +
                    "\"Whenever Pearl circles our lighthouse, look across the bay and wave to your brand-new friend!\""
            ),
            moral = "Gentle mercy toward vulnerable creatures reflects a noble heart and connects distant neighbors.",
            vocab = listOf(
                VocabSpec("earthen", "/ˈɜːrθən/", "adjective", "made of baked clay or natural pottery", "Cool earthen bowls kept drinking water fresh on the sunlit roof."),
                VocabSpec("alarm", "/əˈlɑːrm/", "verb", "to frighten or startle suddenly", "Anas moved gently so he would not alarm the injured pigeon."),
                VocabSpec("emblem", "/ˈembləm/", "noun", "a distinctive symbol or badge representing a place or group", "A miniature lighthouse emblem was stamped on the metal band."),
                VocabSpec("vulnerable", "/ˈvʌlnərəbəl/", "adjective", "weak or easily harmed and in need of care", "Caring for vulnerable creatures is a sign of sincere mercy.")
            ),
            questions = listOf(
                BookQuestion("What had injured the white pigeon?", listOf("A roof cat", "Kite string tangled tightly around its wing and ankle", "Hailstones", "A broken window"), 1, "Loose kite string had wrapped around the pigeon's wing and leg."),
                BookQuestion("Why did Anas refuse to keep the rare pigeon?", listOf("His roof was too small", "He found an owner's band and knew it belonged back home", "The bird was noisy", "His friends disliked it"), 1, "Seeing the aluminum band, Anas knew someone cared for the bird and contacted the owner."),
                BookQuestion("Who owned the white pigeon?", listOf("A pet store", "An elderly lighthouse keeper who raised birds to cheer his grandson", "A school teacher", "A baker"), 1, "The lighthouse keeper across the bay raised pigeons for his bedridden grandson.")
            )
        ),
        createBook(
            level = 5, number = 10,
            title = "The Unsent Apology",
            setting = "Community Calligraphy Class",
            virtue = "Humility",
            teaser = "After snapping at a slower classmate, a proud calligrapher faces a humbling twist at the annual exhibition.",
            chapters = listOf(
                "Walnut Ink on the Draft" to
                    "Dalia was the fastest reed-pen student in the evening calligraphy class.\n" +
                    "One Tuesday, new classmate Maryam bumped the bench, splashing walnut ink across Dalia's exhibition draft!",
                "Harsh Words Spoken" to
                    "\"Oh! Dalia, I am terribly sorry!\" Maryam gasped, grabbing a tissue.\n" +
                    "Losing her temper, Dalia snapped, \"Fine calligraphy takes a steady hand—maybe this class is not for you!\" Maryam packed her pens quietly.",
                "An Empty Seat" to
                    "The next week, Maryam's seat stood empty.\n" +
                    "Looking at her newly finished scroll, Dalia felt no pride—only a heavy, restless conscience.",
                "A Mother's Gentle Wisdom" to
                    "\"Mama, I spoke so harshly to a sweet classmate over a drop of ink,\" Dalia confessed sadly.\n" +
                    "\"Ink washes away, sweetheart, while harsh words bruise the heart,\" her mother replied gently. \"Go ask her forgiveness in person.\"",
                "A Hand-Lettered Card" to
                    "Humbled, Dalia hand-lettered a sincere apology card on her finest linen paper and tucked in a fresh reed pen.\n" +
                    "She walked straight to Maryam's family bookshop.",
                "Forgiven Graciously" to
                    "\"Assalamu Alaikum, Maryam... I am deeply sorry for how I spoke,\" Dalia said earnestly.\n" +
                    "Maryam smiled graciously and poured tea: \"I forgive you completely! My wrist was healing from a fracture—my real craft is stitching leather book covers!\"",
                "Award for Harmony" to
                    "\"SubhanAllah—your bindings are gorgeous! Will you partner with me for the exhibition?\" Dalia marveled.\n" +
                    "Together their crisp calligraphy and stitched bindings captured the judges' Award for Harmony!"
            ),
            moral = "Humility to apologize turns a moment of pride into a bridge of lasting friendship.",
            vocab = listOf(
                VocabSpec("draft", "/dræft/", "noun", "an early version of a piece of writing or artwork", "Walnut ink splattered along the edge of her exhibition draft."),
                VocabSpec("conscience", "/ˈkɒnʃəns/", "noun", "the inner sense of right and wrong that guides behavior", "Her conscience urged her to apologize rather than ignore the hurt."),
                VocabSpec("graciously", "/ˈɡreɪʃəsli/", "adverb", "in a kind, polite, and forgiving manner", "Maryam accepted the apology graciously and offered tea."),
                VocabSpec("harmony", "/ˈhɑːrməni/", "noun", "a pleasing combination of parts working peacefully together", "Their calligraphy and bookbinding created a scroll of true harmony.")
            ),
            questions = listOf(
                BookQuestion("Why did Dalia lose her temper in class?", listOf("She ran out of paper", "Maryam accidentally bumped the table and spilled a drop of ink on Dalia's draft", "The teacher criticized her work", "Her pen broke"), 1, "An accidental bump sent walnut ink onto the border of Dalia's draft."),
                BookQuestion("How did Dalia make amends?", listOf("She ignored Maryam", "She hand-lettered an apology card and visited Maryam in person to ask forgiveness", "She sent a brief text", "She quit the class"), 1, "Dalia humbled herself, created a handwritten apology card, and apologized face-to-face."),
                BookQuestion("What surprising skill did Maryam share afterward?", listOf("She was a talented bookbinder recovering from a wrist injury", "She was the exhibition judge", "She owned the art studio", "She taught music"), 0, "Maryam was a gifted bookbinder whose wrist had been healing from a fracture.")
            )
        )
    )

    // ==================== LEVEL 6 (1400 Headwords — 7 Simple Chapters Each) ====================
    private fun level6Books(): List<GradedBook> = listOf(
        createBook(
            level = 6, number = 1,
            title = "The Watchman's Lantern",
            setting = "Coastal Lighthouse Path",
            virtue = "Reliability",
            teaser = "When fog swallows the cliffside harbor, a teen volunteer notices the backup lantern fuel is missing.",
            chapters = listOf(
                "Fog on the Peninsula" to
                    "Thick autumn sea fog rolled across the rocky peninsula as sixteen-year-old Rami helped check the coastal warning lanterns.\n" +
                    "Cold drizzle made the limestone cliff steps slick.",
                "Tempted to Skip Point Cedar" to
                    "\"Come on, Rami, skip Point Cedar tonight!\" called another helper from the warm boathouse. \"Every night this month has been uneventful!\"\n" +
                    "\"No way, brother,\" Rami smiled, zipping his coat. \"We promised to inspect every post!\"",
                "The Sputtering Wick" to
                    "Climbing to Point Cedar, Rami opened the storm glass—and froze!\n" +
                    "\"Oh no! A hairline crack drained the oil reservoir almost dry!\" The dying flame sputtered weakly.",
                "Foghorns in the Mist" to
                    "From the dark bay below, deep fishing-boat foghorns echoed through the blinding mist!\n" +
                    "\"Hold on, boats—I am coming!\" Rami shouted into the wind.",
                "Race Back to the Boathouse" to
                    "Rami sprinted down the slippery steps, grabbed a sealed spare lantern, and climbed back at top speed.\n" +
                    "He bolted it firmly to Point Cedar's iron bracket—and a bright golden beam pierced the fog!",
                "Safe at the Pier" to
                    "Half an hour later, Rami hurried down to the harbor pier as three fishing boats moored safely in calm water.\n" +
                    "Suddenly, the lead skipper leaped onto the dock and hugged Rami tight!",
                "His Own Elder Brother" to
                    "\"Rami?!\" gasped his own elder brother, Karim. \"Alhamdulillah you were on watch! Our compass died—without Point Cedar's golden light, we would have hit the submerged reef!\"\n" +
                    "\"All praise to Allah you are safe!\" Rami smiled, thankful he never skipped a small duty."
            ),
            moral = "Being reliable in routine duties prepares us to protect others when a crisis arrives unseen.",
            vocab = listOf(
                VocabSpec("peninsula", "/pəˈnɪnsjʊlə/", "noun", "a narrow strip of land jutting out into the sea", "Cold sea mist quickly covered the rocky peninsula."),
                VocabSpec("uneventful", "/ˌʌnɪˈventfəl/", "adjective", "quiet and ordinary, without major incidents", "Weeks of uneventful patrols made some helpers careless."),
                VocabSpec("reservoir", "/ˈrezərvwɑːr/", "noun", "a container or chamber that holds liquid supply", "A tiny crack had emptied the lantern's oil reservoir."),
                VocabSpec("submerged", "/səbˈmɜːrdʒd/", "adjective", "completely hidden beneath the surface of water", "The steady coastal light guided crews clear of the submerged reef.")
            ),
            questions = listOf(
                BookQuestion("Why did other volunteers often skip Point Cedar?", listOf("The path was closed", "Most nights were uneventful and the climb was steep", "The lantern was electric", "No boats sailed there"), 1, "Because routine nights felt quiet, others neglected the farthest cliffside post."),
                BookQuestion("What problem did Rami discover at Point Cedar?", listOf("The glass was missing", "A crack had drained the oil reservoir and the flame was dying", "Seagulls had nested inside", "The bracket had fallen"), 1, "He found the oil reservoir nearly empty and replaced the lantern immediately."),
                BookQuestion("Who turned out to be aboard the lead fishing boat?", listOf("The town mayor", "Rami's own elder brother whose compass had failed", "A lighthouse inspector", "A visiting tourist"), 1, "Rami's elder brother had relied on Point Cedar's light after his compass failed.")
            )
        ),
        createBook(
            level = 6, number = 2,
            title = "The Ledger of Unpaid Debts",
            setting = "Family Spice Warehouse",
            virtue = "Mercy to Debtors",
            teaser = "Clearing his late grandfather's warehouse desk, a young accountant uncovers a leather ledger of forgiven debts.",
            chapters = listOf(
                "The Blue-Ribbon Ledger" to
                    "Sorting his late grandfather's spice warehouse desk, young accountant Hamza pulled a leather ledger tied with faded blue ribbon from the bottom drawer.\n" +
                    "\"Look, Uncle Karim—this might list overdue accounts to help us pay winter bills!\"",
                "Uncle Karim's Quiet Smile" to
                    "\"Open it carefully, Hamza,\" Uncle Karim smiled knowingly.\n" +
                    "\"Your grandfather's bookkeeping was never ordinary.\"",
                "Settled for the Sake of Mercy" to
                    "Page after page listed modest loans of flour, olive oil, and winter coal to struggling widows and injured craftsmen.\n" +
                    "Yet beside nearly every single name stood a crisp red line: 'Settled in full for the sake of mercy.'",
                "The One Unmarked Entry" to
                    "\"SubhanAllah... Grandfather forgave almost every hardship debt!\" Hamza whispered in awe.\n" +
                    "On the final page, only one recent line stayed unmarked—Carpenter Daoud, whose timber shop had burned last autumn.",
                "Finishing Grandfather's Book" to
                    "\"What will you do with that final line, Hamza?\" Uncle Karim asked gently.\n" +
                    "\"I will finish Grandfather's book the way he lived it,\" Hamza smiled. That evening he stamped Daoud's balance settled in full!",
                "The Winter Gale" to
                    "\"May Allah multiply your mercy tenfold, Hamza!\" Daoud blessed him with shining eyes.\n" +
                    "Two weeks later, a fierce winter gale ripped loose the roof beams of Hamza's own spice warehouse!",
                "Mercy Returns at Dawn" to
                    "At sunrise, Hamza stepped into the yard—and froze in emotion as Daoud arrived with four fellow carpenters and a wagon of seasoned cedar timber!\n" +
                    "\"Put your wallet away, Hamza!\" Daoud called cheerfully from the ladder. \"Mercy remembered always returns to build you back up!\""
            ),
            moral = "Easing the burden of someone in hardship plants seeds of brotherhood that outlast wealth.",
            vocab = listOf(
                VocabSpec("ledger", "/ˈledʒər/", "noun", "an account book used to record financial transactions", "The leather ledger recorded thirty years of neighborhood kindness."),
                VocabSpec("overdue", "/ˌoʊvərˈdjuː/", "adjective", "not paid or completed by the expected date", "Hamza initially assumed the book held overdue debts."),
                VocabSpec("settled", "/ˈsetəld/", "adjective", "resolved, paid off, or formally closed", "His grandfather had marked nearly every hardship loan settled."),
                VocabSpec("gale", "/ɡeɪl/", "noun", "a very strong and damaging windstorm", "A winter gale damaged the timber roof of the spice warehouse.")
            ),
            questions = listOf(
                BookQuestion("What did Hamza first expect to find in the blue-ribbon ledger?", listOf("Spice recipes", "Overdue accounts that could bring in money", "Land deeds", "Letters from abroad"), 1, "He initially thought the old ledger contained unpaid debts he needed to collect."),
                BookQuestion("What had Hamza's grandfather written beside almost every entry?", listOf("Double the fee", "Settled in full for the sake of mercy", "Send a collector", "Keep waiting"), 1, "His grandfather had quietly forgiven the hardship debts of struggling neighbors."),
                BookQuestion("How did Daoud respond when a gale damaged Hamza's warehouse roof?", listOf("He sent an invoice", "He arrived with four carpenters and repaired the roof free of charge", "He bought the spices", "He wrote a letter"), 1, "Moved by Hamza's mercy, Daoud brought fellow carpenters and seasoned timber to rebuild the roof.")
            )
        ),
        createBook(
            level = 6, number = 3,
            title = "The Clean Courtyard Challenge",
            setting = "Neighborhood Study Hall",
            virtue = "Public Cleanliness",
            teaser = "A neglected alley behind a youth center hides an astonishing stone fountain beneath years of litter.",
            chapters = listOf(
                "A Neighborhood Eyesore" to
                    "Behind the study hall lay a cluttered stone alley piled high with plastic bottles and tangled weeds.\n" +
                    "\"Guys, let us clean this eyesore and turn it into a shaded reading courtyard!\" suggested sixteen-year-old Yahya.",
                "Unfazed by Teasing" to
                    "\"Haha, seriously, Yahya? That is the city cleaners' job!\" laughed a classmate.\n" +
                    "Completely unfazed, Yahya smiled calmly: \"This is OUR neighborhood—someone has to take the first step!\"",
                "Gloves, Rakes, and Friends" to
                    "Yahya borrowed heavy gloves, rakes, and recycling bags from the caretaker and began clearing trash with three loyal friends.\n" +
                    "By day three, curious classmates began arriving with brooms to join in!",
                "Clang Beneath the Ivy" to
                    "Suddenly—CLANG! Yahya's rake struck solid carved stone hidden behind a thick curtain of dusty ivy!\n" +
                    "\"Hey, everyone! Help me pull back these vines and clear the debris!\"",
                "White Marble Revealed" to
                    "\"SubhanAllah—is that carved white marble?!\" gasped his friend Tariq.\n" +
                    "Sweeping away decades of moss and debris, they uncovered an octagonal nineteenth-century drinking fountain!",
                "Inscribed in Stone" to
                    "Above the brass spout, graceful poetry was inscribed clearly into the marble:\n" +
                    "'Pure water is a gift to every passerby.'",
                "Spring Water Flows Again" to
                    "Two days later, smiling city engineers arrived with tools: \"Assalamu Alaikum! We are reconnecting the fresh spring pipe completely free of charge!\"\n" +
                    "\"Alhamdulillah!\" Yahya cheered as elders and children gathered beside sparkling water in the cleanest courtyard on the street."
            ),
            moral = "Taking responsibility for shared spaces uncovers beauty that laziness hides from an entire neighborhood.",
            vocab = listOf(
                VocabSpec("eyesore", "/ˈaɪsɔːr/", "noun", "something unsightly or messy in a public place", "The littered alley had been a neighborhood eyesore for years."),
                VocabSpec("unfazed", "/ʌnˈfeɪzd/", "adjective", "calm and determined despite criticism or difficulty", "Unfazed by teasing, Yahya kept sweeping the cobblestones."),
                VocabSpec("debris", "/dəˈbriː/", "noun", "scattered waste, rubble, or broken fragments", "They cleared away bags of debris to expose the marble edge."),
                VocabSpec("inscribed", "/ɪnˈskraɪbd/", "adjective", "carved or written permanently into stone or metal", "A graceful verse about generosity was inscribed above the spout.")
            ),
            questions = listOf(
                BookQuestion("How did some classmates react when Yahya proposed cleaning the alley?", listOf("Everyone helped on day one", "They laughed and said city workers should clean it", "They asked for payment", "They built a fence"), 1, "At first, several youths assumed someone else should clean the littered passage."),
                BookQuestion("What did the volunteers uncover behind the overgrown ivy?", listOf("A locked iron gate", "A carved nineteenth-century marble drinking fountain", "A buried bicycle", "A painted mural"), 1, "Beneath moss and debris sat a historic octagonal drinking fountain."),
                BookQuestion("How did the city engineers contribute?", listOf("They closed the alley", "They reconnected the spring water pipe free of charge", "They moved the fountain to a museum", "They fined the club"), 1, "City engineers admired the youths' initiative and restored the clean water flow.")
            )
        ),
        createBook(
            level = 6, number = 4,
            title = "The Missing Manuscript Page",
            setting = "University Archive",
            virtue = "Truthfulness",
            teaser = "A student intern accidentally misfiles a rare botanical page and faces a career-defining test of candor.",
            chapters = listOf(
                "Cataloging Rare Sketches" to
                    "Graduate intern Nadia loved helping catalog nineteenth-century botanical sketches in the university archive.\n" +
                    "Every afternoon, she handled each acid-free folder with quiet care.",
                "Folio Forty-Two Vanishes" to
                    "Counting her folders before Friday closing, Nadia suddenly froze.\n" +
                    "\"Forty, forty-one... forty-three?! Where is Folio Forty-Two—the rare mountain saffron drawing?!\"",
                "The Temptation to Hide It" to
                    "Her heart raced as she checked every scanner tray. If she shifted the spreadsheet numbers quietly, nobody would notice until next semester—after her glowing reference letter was signed!\n" +
                    "\"No, Nadia,\" she told herself firmly. \"A scholar's greatest credential is truthfulness!\"",
                "Knocking on the Archivist's Door" to
                    "Taking a steady breath, Nadia knocked on the chief archivist's door.\n" +
                    "\"Assalamu Alaikum, Dr. Karim. I must report a mistake immediately—Folio Forty-Two went missing during my Friday count.\"",
                "Calm Respect Instead of Anger" to
                    "\"Wa Alaikum Assalam, Nadia! Thank you for telling me right away while the trail is fresh,\" Dr. Karim answered warmly.\n" +
                    "\"Let us inspect the scanner folders together calmly.\"",
                "Hidden by Static Cling" to
                    "Two minutes later, Dr. Karim lifted the wide linen cover of Folio Forty-One and smiled.\n" +
                    "\"Alhamdulillah! Look—thin static cling held Folio Forty-Two safely right inside!\"",
                "A Truthful Custodian" to
                    "Nadia exhaled in immense relief as Dr. Karim beamed: \"Your immediate candor just earned you our autumn lead fellowship!\"\n" +
                    "\"Any library can restore faded ink, Nadia, yet nothing replaces a truthful custodian!\""
            ),
            moral = "Admitting a mistake swiftly with courage earns deeper trust than pretending to be flawless.",
            vocab = listOf(
                VocabSpec("catalog", "/ˈkætəlɒɡ/", "verb", "to record and organize items systematically in a list", "Nadia carefully helped catalog the historic plant drawings."),
                VocabSpec("credential", "/krɪˈdenʃəl/", "noun", "a qualification or quality that proves someone's reliability", "Honesty is a scholar's most enduring credential."),
                VocabSpec("candor", "/ˈkændər/", "noun", "open, honest, and straightforward truthfulness", "The archivist admired Nadia's immediate candor."),
                VocabSpec("custodian", "/kʌˈstoʊdiən/", "noun", "a person entrusted with protecting valuable collections or property", "A rare library depends on a truthful custodian.")
            ),
            questions = listOf(
                BookQuestion("What did Nadia realize at the end of her Friday shift?", listOf("The camera broke", "Folio Forty-Two, a rare saffron sketch, was missing", "She lost her keys", "The archive flooded"), 1, "During her final count, she noticed the saffron botanical sketch was missing."),
                BookQuestion("What choice did Nadia make instead of covering up the gap?", listOf("She went home quietly", "She immediately reported the missing page to the chief archivist", "She drew a replacement", "She blamed another intern"), 1, "Choosing truthfulness over fear, Nadia informed the chief archivist right away."),
                BookQuestion("Where was Folio Forty-Two found?", listOf("In the hallway", "Stuck by static inside the cover of Folio Forty-One", "In Nadia's backpack", "At another university"), 1, "Because she reported it promptly, they quickly spotted it clinging inside Folio Forty-One.")
            )
        ),
        createBook(
            level = 6, number = 5,
            title = "The Guest Who Came Late",
            setting = "Hilltop Farmhouse",
            virtue = "Hospitality",
            teaser = "A tired farming family welcomes an unannounced traveler during a power outage and receives a moving surprise.",
            chapters = listOf(
                "Storm on the Hilltop" to
                    "Thunder rattled the shutters of Farmer Harun's hilltop home, knocking out the valley's lights right at dinner.\n" +
                    "Suddenly, a hesitant knock sounded at the rain-swept porch!",
                "The Stalled Mail Van" to
                    "A soaked postal driver stood shivering in the dark.\n" +
                    "\"Assalamu Alaikum! I hate to trouble you so late—my mail van stalled in the mud on your steep bend!\"",
                "Zero Hesitation" to
                    "\"Wa Alaikum Assalam, brother! Step right inside without a second of hesitation!\" Harun welcomed warmly.\n" +
                    "He immediately brought dry wool socks and a clean warm jacket.",
                "Soup by Olive-Oil Lamplight" to
                    "Maryam ladled out the fullest steaming bowl of lentil soup and fresh flatbread before serving herself.\n" +
                    "\"JazakAllahu khayran! A hot meal on a dark storm night feels like a royal banquet!\" the driver sighed gratefully.",
                "Stories Until the Rain Eased" to
                    "\"A guest always brings blessing into a home,\" Maryam smiled warmly.\n" +
                    "Beside the flickering lamp, they chatted cheerfully about orchards and winter lanes until the storm cleared.",
                "Towing the Van at Dawn" to
                    "At sunrise, Harun hitched his tractor and towed the postal van smoothly onto firm gravel.\n" +
                    "Climbing into his cab, the driver suddenly glanced at Harun's family name on the gatepost and gasped!",
                "The Registered Envelope" to
                    "\"Wait—are you Harun Al-Mansoor?! You could never anticipate what I carried in my pouch last night!\"\n" +
                    "He handed over a crisp registered envelope—a full medical-school scholarship acceptance for Harun's eldest daughter!"
            ),
            moral = "Welcoming a traveler generously brings blessing into a home in ways we never anticipate.",
            vocab = listOf(
                VocabSpec("stalled", "/stɔːld/", "verb", "stopped running suddenly because of engine trouble or mud", "The postal van stalled halfway up the muddy slope."),
                VocabSpec("hesitation", "/ˌhezɪˈteɪʃən/", "noun", "a brief pause caused by doubt or reluctance", "Harun opened his door without a second of hesitation."),
                VocabSpec("ladled", "/ˈleɪdəld/", "verb", "served soup or stew using a deep long-handled spoon", "Maryam ladled steaming lentil soup for their soaked visitor."),
                VocabSpec("anticipate", "/ænˈtɪsɪpeɪt/", "verb", "to expect or foresee something before it happens", "Kindness often brings joy that no host could anticipate.")
            ),
            questions = listOf(
                BookQuestion("Why did the postal driver knock on Harun's door at night?", listOf("He was lost on foot", "His mail van stalled in the storm on the muddy hill", "He wanted to buy bread", "He knew Harun's daughter"), 1, "His postal van had stalled on the muddy bend during the thunderstorm."),
                BookQuestion("How did Harun and Maryam treat their unexpected guest?", listOf("They asked him to wait on the porch", "They gave him dry socks, warm soup, and shelter by lamplight", "They charged him for towing", "They sent him to the village"), 1, "They immediately welcomed him indoors with warmth, dry clothes, and food."),
                BookQuestion("What special item was inside the driver's waterproof pouch?", listOf("A new tractor part", "A medical-school scholarship letter for Harun's eldest daughter", "A map of the valley", "A parcel of olive oil"), 1, "The driver happened to be carrying their daughter's registered scholarship acceptance letter.")
            )
        ),
        createBook(
            level = 6, number = 6,
            title = "The Whispered Rumor",
            setting = "High School Science Hall",
            virtue = "Guarding the Tongue",
            teaser = "When an unfair rumor threatens a transfer student before finals, one classmate chooses verification over gossip.",
            chapters = listOf(
                "Hallway Whispers" to
                    "Two days before the regional science bowl, an unkind whisper raced through the hallway.\n" +
                    "\"Psst, Layla—people say transfer student Omar copied his solar-desalination project from an online journal!\"",
                "Sitting Alone" to
                    "Across the cafeteria, Omar sat completely alone as former teammates looked away.\n" +
                    "Team captain Layla frowned firmly: \"Are we really harming someone's reputation over an unverified whisper?\"",
                "Asking Directly" to
                    "Layla walked straight over to Omar's table with a respectful smile.\n" +
                    "\"Assalamu Alaikum, Omar! People are repeating a rumor—may I look through your lab notebook so we can clear the air with facts?\"",
                "Six Months of Dated Logs" to
                    "\"Wa Alaikum Assalam, Layla! Thank you for asking me directly!\" Omar breathed in relief, opening his thick binder.\n" +
                    "Inside lay six months of hand-drawn salt-condensation trials and dated teacher signatures!",
                "Properly Cited Research" to
                    "\"Look right here,\" Omar pointed. \"I only cited that online journal in my bibliography for background data!\"\n" +
                    "\"SubhanAllah—every single bolt of your prototype is original!\" Layla exclaimed.",
                "Showing the Squad the Truth" to
                    "At afternoon practice, Layla held up Omar's dated logs before the whole team: \"Omar cited that journal properly—he never copied a thing!\"\n" +
                    "The teammate who started the whisper stood up red-faced: \"Omar, please forgive me—I jumped to an unfair conclusion.\"",
                "First Place Together" to
                    "\"I forgive you, brother—let us win this together!\" Omar smiled warmly.\n" +
                    "Reunited in honor, Omar and Layla presented their clean-water prototype and captured First Place!"
            ),
            moral = "Refusing to echo unverified gossip protects innocent reputations and unites communities.",
            vocab = listOf(
                VocabSpec("unverified", "/ˌʌnˈverɪfaɪd/", "adjective", "not yet checked or proven to be true", "Layla refused to repeat unverified claims about her classmate."),
                VocabSpec("cited", "/ˈsaɪtɪd/", "verb", "formally mentioned a source or author as a reference", "Omar properly cited the science article in his bibliography."),
                VocabSpec("prototype", "/ˈproʊtətaɪp/", "noun", "the first working model of a new invention or design", "Their solar clean-water prototype won the judges' praise."),
                VocabSpec("reputation", "/ˌrepjʊˈteɪʃən/", "noun", "the respect and good name a person holds among others", "Careless gossip can wound a person's reputation in minutes.")
            ),
            questions = listOf(
                BookQuestion("What false rumor spread about Omar?", listOf("That he skipped practice", "That he copied his science project from an online journal", "That he broke a lab glass", "That he was leaving school"), 1, "Classmates whispered that he had copied his solar-desalination project."),
                BookQuestion("How did Layla uncover the truth?", listOf("She asked the principal", "She spoke directly to Omar and inspected his dated engineering notebook", "She searched online", "She ignored the team"), 1, "Layla verified the facts directly by reviewing Omar's six months of dated lab logs."),
                BookQuestion("How had the misunderstanding started?", listOf("Someone misread a properly cited reference in Omar's bibliography", "Omar lost his binder", "A judge made an error", "Two projects had the same color"), 0, "A teammate glanced at the bibliography and jumped to a false conclusion.")
            )
        ),
        createBook(
            level = 6, number = 7,
            title = "The Orchard of Two Wells",
            setting = "Valley Agricultural Co-op",
            virtue = "Generosity",
            teaser = "During a scorching drought, a farmer shares his deeper well with rival growers and discovers an underground secret.",
            chapters = listOf(
                "Nine Rainless Weeks" to
                    "By late July, the valley had endured nine scorching rainless weeks.\n" +
                    "Shallow wells ran dry while only farmer Ibrahim's deep limestone well still pumped cool water.",
                "A Selfish Pitch" to
                    "A slick city broker leaned over Ibrahim's fence: \"Lock your gate and sell water at triple price!\"\n" +
                    "\"Let your rivals' pomegranate groves dry out—by autumn you will own the whole market!\"",
                "Deeply Appalled" to
                    "Ibrahim stared at the broker, deeply appalled.\n" +
                    "\"Profiting from my neighbors' thirst during scarcity?! Never! Please leave my orchard, sir.\"",
                "Unlocking the Iron Gate" to
                    "Minutes later, Ibrahim swung his iron gate wide and called out to the worried eastern growers:\n" +
                    "\"Assalamu Alaikum, brothers! Bring your hoses and barrels—every pomegranate tree in this valley drinks free of charge!\"",
                "A Fair Watering Schedule" to
                    "\"Wa Alaikum Assalam! JazakAllahu khayran, Ibrahim—you are saving our families' harvest!\" cheered his neighbors.\n" +
                    "Together they kept a calm dawn-to-dusk schedule through the hottest weeks of summer.",
                "The Geologist's Visit" to
                    "Three weeks later, a university geologist finished testing the valley soil and walked up with a stunned smile.\n" +
                    "\"Assalamu Alaikum, Farmer Ibrahim! Do you know what your generosity just did?\"",
                "The Shared Aquifer" to
                    "\"Those living eastern roots shade the soil like a sponge protecting YOUR own deep limestone aquifer from drying up!\" the geologist revealed.\n" +
                    "\"If their orchards had turned to bare dust, your well would have failed next summer—by saving them, you saved yourself too!\""
            ),
            moral = "Generosity during scarcity strengthens the whole community—including the generous giver.",
            vocab = listOf(
                VocabSpec("endured", "/ɪnˈdjʊərd/", "verb", "suffered through something difficult with patience", "The valley endured nine dry weeks without a drop of rain."),
                VocabSpec("appalled", "/əˈpɔːld/", "adjective", "deeply shocked and disgusted by something unfair or cruel", "Ibrahim was appalled at the idea of profiting from neighbors' loss."),
                VocabSpec("aquifer", "/ˈækwɪfər/", "noun", "an underground layer of rock that holds fresh water", "Healthy surrounding soil helped shield the deep limestone aquifer."),
                VocabSpec("scarcity", "/ˈskeərsəti/", "noun", "a shortage or very limited supply of something needed", "True character shines brightest in times of scarcity.")
            ),
            questions = listOf(
                BookQuestion("What selfish advice did the city broker give Ibrahim?", listOf("To plant wheat instead", "To sell water at triple price and let rival orchards fail", "To move to the city", "To close the co-op"), 1, "The broker urged Ibrahim to profit from the drought while neighbors' crops failed."),
                BookQuestion("What did Ibrahim do instead?", listOf("He sold half his land", "He unlocked his gate and shared water fairly with every neighbor for free", "He kept the well covered", "He bought new pumps"), 1, "Ibrahim created a fair watering schedule so all nearby orchards could survive."),
                BookQuestion("What scientific fact did the geologist reveal?", listOf("Rain was coming tomorrow", "The neighbors' living trees protected the soil moisture feeding Ibrahim's own aquifer", "Gold lay beneath the well", "Pomegranates need no water"), 1, "Healthy surrounding orchards prevented severe soil drying and preserved the shared aquifer.")
            )
        ),
        createBook(
            level = 6, number = 8,
            title = "The Silent Chessboard",
            setting = "Community Senior Center",
            virtue = "Compassion",
            teaser = "A teenage volunteer learns that winning every board game is less meaningful than listening to a lonely elder's story.",
            chapters = listOf(
                "Brisk Wednesday Games" to
                    "Every Wednesday at the senior center, sharp teenager Samer played brisk chess matches against quiet retired postman Mr. Qasim.\n" +
                    "\"Checkmate in twelve moves! Want a quick rematch, Uncle?\" Samer asked eagerly.",
                "A Gaze Out the Window" to
                    "Mr. Qasim only nodded with a reserved sigh.\n" +
                    "His quiet gaze seemed to linger past the chessboard out toward the sunny courtyard garden.",
                "The Coastal Postcard" to
                    "The following Wednesday, Samer spotted an old coastal postcard peeking from Mr. Qasim's coat pocket.\n" +
                    "Instead of starting the chess clock, Samer pushed the timer aside and brewed two cups of mint tea.",
                "Attentive Companionship" to
                    "\"Assalamu Alaikum, Uncle Qasim! Let us forget the clock today,\" Samer smiled with attentive warmth.\n" +
                    "\"What is that beautiful harbor town on your postcard?\"",
                "Forty Years of Letters" to
                    "Mr. Qasim's reserved face lit up! \"Wa Alaikum Assalam, Samer! That is old Port Sidon—for forty years I carried joyful letters down those stone alleys!\"\n" +
                    "For a whole hour, Samer listened warmly without touching a single piece.",
                "The Open Tournament" to
                    "One month later, during the senior center's open tournament, Mr. Qasim sat tall with a bright twinkle in his eyes.\n" +
                    "To everyone's shock, he defeated three confident challengers with brilliant classical sacrifices!",
                "The 1978 Harbor Champion" to
                    "\"SubhanAllah, Uncle Qasim! Where did you learn grandmaster moves like that?!\" Samer laughed.\n" +
                    "\"I won the harbor chess championship in 1978, my boy! I just did not feel like playing my real game until someone sat across from me as a friend!\""
            ),
            moral = "Genuine warmth and attentive listening awaken dignity and joy in people the world overlooks.",
            vocab = listOf(
                VocabSpec("brisk", "/brɪsk/", "adjective", "quick, energetic, and fast-paced", "Samer used to prefer brisk games with little conversation."),
                VocabSpec("linger", "/ˈlɪŋɡər/", "verb", "to stay or rest somewhere longer than usual", "Mr. Qasim's gaze would linger on the old coastal postcard."),
                VocabSpec("reserved", "/rɪˈzɜːrvd/", "adjective", "quiet and slow to reveal one's feelings or thoughts", "Patient kindness melted the elder's reserved manner."),
                VocabSpec("attentive", "/əˈtentɪv/", "adjective", "listening carefully and showing thoughtful care", "Attentive companionship meant far more than a fast match.")
            ),
            questions = listOf(
                BookQuestion("Why did Mr. Qasim seem distracted during his early games with Samer?", listOf("He forgot the rules", "He felt lonely and missed warm companionship", "The room was too bright", "He disliked chess"), 1, "He was quiet and lonely until Samer slowed down and genuinely listened to him."),
                BookQuestion("What changed the friendship between Samer and Mr. Qasim?", listOf("A new chess set", "Samer stopped rushing and asked warmly about Mr. Qasim's postcard and life", "A tournament prize", "A different table"), 1, "Samer chose attentive conversation over hurried victories."),
                BookQuestion("What surprising fact came out at the open tournament?", listOf("Mr. Qasim had once been the 1978 harbor chess champion", "Samer won every game in two minutes", "The tournament was canceled", "Mr. Qasim taught Samer's father"), 0, "Feeling valued again, Mr. Qasim revealed his championship-level skill.")
            )
        ),
        createBook(
            level = 6, number = 9,
            title = "The Broken Fountain Pen",
            setting = "Stationery Shop",
            virtue = "Accountability",
            teaser = "When a schoolboy breaks a display fountain pen by accident, his honest repayment leads to a remarkable mentorship.",
            chapters = listOf(
                "Clatter in the Aisle" to
                    "Inside Uncle Fuad's cozy stationery shop, twelve-year-old Majid reached for a brass compass.\n" +
                    "His backpack strap caught a velvet tray—CLATTER! A handcrafted fountain pen hit the tiles, snapping its gold nib in half!",
                "Nobody Was Watching" to
                    "\"Oh no...\" Majid breathed, glancing down the busy aisle.\n" +
                    "Not a single shopper had noticed—he could easily walk straight out the door.",
                "Emptying His Allowance Tin" to
                    "Taking a brave breath, Majid picked up both pieces, waited at the counter, and emptied his small allowance tin beside them.\n" +
                    "\"Assalamu Alaikum, Uncle Fuad... I accidentally broke this handcrafted pen.\"",
                "Offering Honest Work" to
                    "\"Here is all my allowance—and may I please sweep your shop after school until I pay off the full price?\" Majid asked honestly.\n" +
                    "Uncle Fuad smiled gently: \"True accountability like yours is rare, Majid. Let us keep a fair daily tally.\"",
                "Six Weeks of Learning" to
                    "For six cheerful weeks, Majid swept the shop spotless each afternoon.\n" +
                    "In return, Uncle Fuad happily taught him how to polish gold nibs and blend rich archival inks!",
                "The Final Friday" to
                    "When the final tally mark was settled on Friday, Uncle Fuad slid a wrapped velvet box across the counter.\n" +
                    "\"Open it, my young apprentice!\" he beamed.",
                "Engraved With His Name" to
                    "Majid gasped—inside gleamed the very same handcrafted pen, fitted with a brand-new nib and engraved with Majid's own name!\n" +
                    "\"You earned far more than a pen, Majid,\" Uncle Fuad smiled proudly. \"You proved honor is priceless!\""
            ),
            moral = "Owning up to an unseen accident builds honor and opens opportunities no excuse can buy.",
            vocab = listOf(
                VocabSpec("handcrafted", "/ˈhændkræftɪd/", "adjective", "carefully made by skilled hands rather than machines", "The velvet tray displayed handcrafted calligraphy pens."),
                VocabSpec("tally", "/ˈtæli/", "noun", "a written record or count of work or payments", "Uncle Fuad kept a fair daily tally of Majid's sweeping hours."),
                VocabSpec("archival", "/ɑːrˈkaɪvəl/", "adjective", "high-quality and long-lasting without fading over time", "He learned to prepare archival inks for fine notebooks."),
                VocabSpec("accountability", "/əˌkaʊntəˈbɪləti/", "noun", "willingness to accept responsibility for one's actions", "Majid's honest accountability turned a mistake into mentorship.")
            ),
            questions = listOf(
                BookQuestion("How did the display fountain pen break?", listOf("Majid threw it", "Majid's backpack strap accidentally knocked the velvet tray onto the tiles", "Another customer dropped it", "It arrived broken"), 1, "His backpack strap caught the tray in the crowded aisle."),
                BookQuestion("What did Majid offer to do since nobody saw the accident?", listOf("Leave silently", "Confess immediately and work after school to repay the pen", "Blame the crowd", "Hide the pieces"), 1, "Majid stepped up honestly, emptied his savings, and worked afternoons to repay the cost."),
                BookQuestion("What surprise did Uncle Fuad give Majid on his final Friday?", listOf("A bicycle", "The repaired fountain pen engraved with Majid's name", "Extra allowance", "A bus ticket"), 1, "Uncle Fuad repaired the pen, engraved Majid's name, and gifted it to honor his integrity.")
            )
        ),
        createBook(
            level = 6, number = 10,
            title = "The Promise of the Cedar Seed",
            setting = "Mountain Forestry Station",
            virtue = "Keeping Promises",
            teaser = "A retired forester journeys up a steep ridge to fulfill a thirty-year-old vow to an old friend.",
            chapters = listOf(
                "The Tin on the Mantelpiece" to
                    "For thirty autumns, retired forester Adnan kept a brass tin of cedar cones on his mantelpiece.\n" +
                    "Inside lay a faded vow he and his late friend Yusuf had signed after a wildfire scarred Eagle Ridge.",
                "The Soil Heals at Last" to
                    "\"Assalamu Alaikum, Adnan! Good news—Eagle Ridge soil is finally ready for new saplings!\" announced the forestry clerk.\n" +
                    "\"Alhamdulillah!\" Adnan smiled warmly. \"Tomorrow at dawn, I begin the ascent!\"",
                "Stiff Knees and Loyalty" to
                    "\"Wait, Adnan—you are sixty-eight with stiff knees!\" protested his neighbor as Adnan loaded forty trays onto a mule.\n" +
                    "\"Nobody expects you to keep a thirty-year-old promise alone!\"",
                "The First Spade" to
                    "\"A promise to an old friend never grows old, brother,\" Adnan answered gently.\n" +
                    "\"Even if I only plant forty seedlings today, an enduring forest always starts with the first spade!\"",
                "Footsteps on the Switchbacks" to
                    "Halfway up the windy switchbacks, Adnan paused to catch his breath—and froze in joyful tears!\n" +
                    "Dozens of scouts, hikers, and village farmers came striding up the rocky trail carrying spades and water jugs!",
                "The Twin Framed Vow" to
                    "At the front walked a smiling young woman holding a framed twin copy of the signed promise.\n" +
                    "\"Assalamu Alaikum, Uncle Adnan! I am Layla—Yusuf's granddaughter! My grandfather framed your vow on our wall!\"",
                "One Thousand Cedars Before Sunset" to
                    "\"We brought the whole town to help you plant all one thousand cedars before sunset!\" Layla beamed.\n" +
                    "\"Wa Alaikum Assalam, daughter!\" Adnan wept happily as a thousand spades broke mountain earth together."
            ),
            moral = "A promise kept faithfully across time inspires others to join in building something enduring.",
            vocab = listOf(
                VocabSpec("mantelpiece", "/ˈmæntəlpiːs/", "noun", "a shelf above a fireplace or hearth", "The brass tin sat proudly on Adnan's mantelpiece for decades."),
                VocabSpec("ascent", "/əˈsent/", "noun", "the act of climbing upward toward a summit or high ridge", "He began the rocky ascent to Eagle Ridge at first light."),
                VocabSpec("enduring", "/ɪnˈdjʊərɪŋ/", "adjective", "lasting for a very long time without fading", "Planting native cedars creates an enduring gift for future generations."),
                VocabSpec("striding", "/ˈstraɪdɪŋ/", "verb", "walking with long, purposeful, confident steps", "Volunteers came striding up the trail with spades in hand.")
            ),
            questions = listOf(
                BookQuestion("What promise had Adnan and Yusuf signed thirty years earlier?", listOf("To build a cabin", "To replant one thousand cedars on Eagle Ridge once the soil recovered", "To map the river", "To open a school"), 1, "After a wildfire, the two young rangers vowed to reforest the southern ridge."),
                BookQuestion("Why did friends try to talk Adnan out of the climb?", listOf("The trail was illegal", "He was sixty-eight with stiff knees and decades had passed", "Cedars don't grow there", "The mule was sick"), 1, "They thought age and time excused him from an old promise."),
                BookQuestion("Who led the surprise group of volunteers up the ridge?", listOf("The city mayor", "Yusuf's granddaughter carrying her grandfather's twin copy of the promise", "A television crew", "A logging company"), 1, "Yusuf's granddaughter had kept his framed promise and rallied the community to fulfill it together.")
            )
        )
    )
}
