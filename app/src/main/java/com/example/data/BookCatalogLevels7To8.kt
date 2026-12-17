package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

object BookCatalogLevels7To8 {
    val books: List<GradedBook> = level7Books() + level8Books()

    private fun level7Books(): List<GradedBook> = listOf(
        createBook(
            level = 7, number = 1,
            title = "The Barometer of Mount Qaf",
            setting = "Highland Weather Observatory",
            virtue = "Vigilance for Others",
            teaser = "A junior meteorologist spots a hairline mercury drop that senior colleagues dismiss—just before valley shepherds head out.",
            chapters = listOf(
                "A Quiet Morning" to
                    "High above the terraced valleys, junior meteorologist Khalid tapped the brass barometer inside the stone observatory.\n" +
                    "\"Assalamu Alaikum, Tariq! Come look at this mercury column!\"\n" +
                    "\"Wa Alaikum Assalam, Khalid! What is wrong?\" Tariq asked with a yawn.",
                "An Abrupt Drop" to
                    "\"We just logged an abrupt pressure plunge in twenty minutes!\" Khalid said.\n" +
                    "Tariq glanced out at the sunlit hills and laughed. \"Look how serene the valley sky is! That old rubber seal leaks every autumn.\"",
                "Refusing to Guess" to
                    "\"Maybe,\" Khalid answered quietly, \"or maybe a storm is hiding behind the north ridge.\"\n" +
                    "\"School buses and valley shepherds are already out there, Tariq. I cannot gamble with their safety.\"",
                "Checking Three Gauges" to
                    "Khalid tested three backup gauges along the stone wall. Every single needle had dropped sharply.\n" +
                    "\"Bismillah,\" he whispered, pulling on his wool coat. \"I am climbing the tower to check the wind dials myself.\"",
                "Wind on the Tower" to
                    "Up on the iron anemometer platform, an icy northern gust slapped Khalid's face.\n" +
                    "\"SubhanAllah—the wind just shifted north and tripled in speed!\" he gasped, hurrying back down the ladder.",
                "Calling the Valley" to
                    "Khalid grabbed the radio microphone. \"Highland Ridge Council, do you copy? This is Khalid at Mount Qaf Observatory!\"\n" +
                    "\"An abrupt hail squall is sweeping over the north pass—please recall all school buses and shelter every flock immediately!\"",
                "The Shelter Bells" to
                    "\"Copy that, Khalid!\" crackled the village dispatcher. \"JazakAllahu khayran—we are ringing the shelter bells right now!\"\n" +
                    "Two hours later, fierce hail hammered the pass—while every bus sat parked and every sheep rested safe indoors.",
                "Letters of Gratitude" to
                    "Next morning, the chief director walked in holding thank-you letters from four highland villages. \"Assalamu Alaikum, Khalid—forgive me for doubting you.\"\n" +
                    "\"Wa Alaikum Assalam, sir! Alhamdulillah everyone stayed safe,\" Khalid smiled.\n" +
                    "\"Your diligence and vigilance saved four villages,\" the director beamed. \"Monday you start as our Lead Forecaster!\""
            ),
            moral = "Quiet diligence in verifying warning signs is an act of mercy toward everyone who depends on our work.",
            vocab = listOf(
                VocabSpec("serene", "/səˈriːn/", "adjective", "calm, peaceful, and untroubled in appearance", "Although the valley sky looked serene, pressure was dropping fast."),
                VocabSpec("abrupt", "/əˈbrʌpt/", "adjective", "sudden and unexpected", "The barometer showed an abrupt fall in atmospheric pressure."),
                VocabSpec("diligence", "/ˈdɪlɪdʒəns/", "noun", "careful, persistent, and conscientious effort", "Khalid's diligence saved four highland villages from the hailstorm."),
                VocabSpec("vigilance", "/ˈvɪdʒɪləns/", "noun", "watchful alertness to spot danger or prevent harm", "True service requires constant vigilance even on calm afternoons.")
            ),
            questions = listOf(
                BookQuestion("Why did Khalid's colleague initially dismiss the barometer reading?", listOf("The sky looked calm and he blamed an old seal", "The electricity was out", "Khalid misread the numbers", "It was winter"), 0, "Because the weather still looked serene, his colleague assumed the instrument was faulty."),
                BookQuestion("How did Khalid verify the incoming storm?", listOf("He waited until hail began", "He cross-checked three gauges and inspected the tower instruments", "He guessed from the clouds", "He called a radio station"), 1, "Khalid carefully double-checked multiple gauges before issuing warnings."),
                BookQuestion("What was the result of Khalid's warning?", listOf("Villagers ignored him", "Every school bus and shepherd flock reached shelter before the hail hit", "The storm missed the valley", "The observatory closed"), 1, "His prompt radio alerts ensured everyone sheltered safely before the squall struck.")
            )
        ),
        createBook(
            level = 7, number = 2,
            title = "The Bookbinder's Watermark",
            setting = "Old Quarter Bindery",
            virtue = "Honoring Scholars",
            teaser = "Restoring a water-damaged family Qur'an cover, a young craftsman uncovers a nineteenth-century scholar's forgotten margin note.",
            chapters = listOf(
                "A Cloth-Wrapped Book" to
                    "In his cedar-scented bindery, young restorer Munir welcomed an elderly neighbor holding a damp volume.\n" +
                    "\"Assalamu Alaikum, Munir! A cellar leak loosened my great-uncle's heirloom dictionary of classical Arabic roots,\" she said softly.",
                "A Gentle Promise" to
                    "\"Wa Alaikum Assalam, Auntie! Never apologize for bringing a treasured heirloom,\" Munir smiled warmly.\n" +
                    "\"I will steam away every bit of decayed paste and stitch the leather spine strong again.\"",
                "Steaming the Spine" to
                    "That afternoon, Munir carefully lifted the damp inner endpaper to scrape off the decayed glue.\n" +
                    "Suddenly his hands stopped. Pale, graceful calligraphy shimmered on a hidden flyleaf stamped with a crescent watermark!",
                "A Hidden Biography" to
                    "Munir held his magnifier close and gasped softly. \"SubhanAllah—I know this handwriting!\"\n" +
                    "It was an unpublished biographical draft written by a famed nineteenth-century lexicographer!",
                "The Dealer's Whisper" to
                    "A visiting antique dealer browsing nearby leaned over and whistled. \"That single page is worth a small fortune, Munir!\"\n" +
                    "\"Slip it into my briefcase right now and hand the old lady back her plain dictionary—she will never know!\"",
                "Guarding a Trust" to
                    "Munir slid the delicate page safely into a clean archival sleeve and stood tall.\n" +
                    "\"Never, sir! Everything entering my shop is a sacred trust. Please leave my bindery at once.\"",
                "An Honest Appraisal" to
                    "Next morning, Munir carried the rare leaf to the university library for an official appraisal.\n" +
                    "\"MashaAllah!\" the head archivist exclaimed. \"This is a priceless scholar's draft!\"",
                "The Public Gift" to
                    "Two days later, Munir returned both the rebound dictionary and the certified manuscript. \"Assalamu Alaikum, Auntie—look what slept inside your spine!\"\n" +
                    "Tears of joy shone in her eyes. \"I will donate this page to the city library today—stipulating one strict condition: they must hire YOU to restore their entire historic wing!\""
            ),
            moral = "Guarding what is entrusted to our hands brings honor far richer than any secret profit.",
            vocab = listOf(
                VocabSpec("heirloom", "/ˈeərluːm/", "noun", "a valuable or treasured object passed down through generations", "She brought her family's heirloom dictionary for careful repair."),
                VocabSpec("decayed", "/dɪˈkeɪd/", "adjective", "weakened or broken down slowly by age or moisture", "Munir gently removed the decayed glue from the leather spine."),
                VocabSpec("appraisal", "/əˈpreɪzəl/", "noun", "an expert assessment of the true worth or quality of something", "He obtained an honest university appraisal before returning the page."),
                VocabSpec("stipulating", "/ˈstɪpjʊleɪtɪŋ/", "verb", "stating a clear requirement as part of an agreement", "She donated the page while stipulating that Munir lead the restoration.")
            ),
            questions = listOf(
                BookQuestion("What did Munir uncover beneath the dictionary's loose endpaper?", listOf("A map of treasure", "An unpublished manuscript leaf by a renowned nineteenth-century scholar", "A bank check", "Pressed flowers"), 1, "He found a rare handwritten biographical sketch hidden as a reinforcing flyleaf."),
                BookQuestion("What unethical idea did the visiting antique dealer suggest?", listOf("To burn the page", "To secretly keep the valuable flyleaf while returning only the dictionary", "To paint over the watermark", "To charge triple"), 1, "The dealer urged Munir to conceal the discovery for personal profit."),
                BookQuestion("How did Munir's honesty bless his own craft?", listOf("The woman gifted him gold", "She donated the manuscript and insisted the library hire Munir to restore its historic wing", "He bought the dealer's shop", "He moved abroad"), 1, "Her gratitude led to a prestigious restoration contract for the entire historic library wing.")
            )
        ),
        createBook(
            level = 7, number = 3,
            title = "The Aqueduct of Stone Arches",
            setting = "Rural Irrigation Board",
            virtue = "Justice",
            teaser = "When downstream farms lose water pressure, a junior civil engineer discovers an illegal hidden valve—belonging to her own relative.",
            chapters = listOf(
                "Cracked Furrows" to
                    "At the southern end of the valley, civil engineer Amina stood beside a weary farmer looking at dry soil.\n" +
                    "\"Assalamu Alaikum, Engineer Amina! Upstream groves are emerald green, yet our four poorest hamlets barely get a trickle!\"",
                "Walking Every Meter" to
                    "\"Wa Alaikum Assalam, Uncle! Past inspectors stayed in their cars,\" Amina said, lacing her boots.\n" +
                    "\"Today I will audit every single meter of this five-mile stone aqueduct on foot!\"",
                "The Sudden Drop" to
                    "Five miles upstream beside a tall cypress hedge, Amina checked her flow meter and stopped short.\n" +
                    "\"SubhanAllah—the water flow drops by a third right behind these branches!\" she whispered.",
                "Behind the Cypress" to
                    "Parting the thick leaves, Amina found a concealed brass bypass pipe diverting public water into a private orchard.\n" +
                    "Looking up at the stone gate, her heart sank. The orchard belonged to her father's wealthy cousin, Uncle Marwan!",
                "An Evening Visit" to
                    "That evening, Uncle Marwan stepped smoothly into Amina's parlor. \"Assalamu Alaikum, dear niece! Why stir up trouble over one little pipe?\"\n" +
                    "\"Surely family loyalty means softening your official report, Amina!\"",
                "Standing for Truth" to
                    "\"Wa Alaikum Assalam, Uncle,\" Amina answered with calm respect. \"True loyalty never helps a relative take water from struggling neighbors.\"\n" +
                    "\"Tomorrow I must report the exact facts—and then help you build a legal rainwater cistern instead.\"",
                "Water Returns South" to
                    "Amina filed her honest audit, closed the concealed bypass, and drew clean plans for Marwan's hillside cistern.\n" +
                    "Within weeks, sparkling water rushed back down into all four southern hamlets!",
                "A Humbled Uncle" to
                    "One quiet Thursday, Uncle Marwan knocked softly at Amina's office. \"Assalamu Alaikum, Amina—our new cistern is full to the brim, Alhamdulillah!\"\n" +
                    "\"And more importantly, your courage helped reform my conscience before greed hardened my heart.\""
            ),
            moral = "Standing firmly for justice—even when it involves relatives—protects the weak and reforms the wrongdoer.",
            vocab = listOf(
                VocabSpec("audit", "/ˈɔːdɪt/", "verb", "to officially examine and verify records or systems for accuracy", "Amina was assigned to audit the valley's public water channels."),
                VocabSpec("concealed", "/kənˈsiːld/", "adjective", "deliberately hidden from ordinary view", "A concealed brass pipe was siphoning off public water."),
                VocabSpec("diverting", "/daɪˈvɜːrtɪŋ/", "verb", "redirecting water, funds, or attention away from its proper path", "The hidden valve had been diverting a third of the downstream supply."),
                VocabSpec("reform", "/rɪˈfɔːrm/", "verb", "to improve someone's conduct or correct an unfair system", "Courageous justice can reform a mistake before it causes deeper harm.")
            ),
            questions = listOf(
                BookQuestion("Why were the four southern hamlets short of irrigation water?", listOf("The river dried completely", "A concealed private bypass pipe was diverting public water upstream", "Their pipes were too narrow", "They stopped farming"), 1, "Amina discovered an illegal bypass diverting nearly a third of the aqueduct's flow."),
                BookQuestion("Why was Amina's decision especially difficult?", listOf("The pipe belonged to her own influential relative, Uncle Marwan", "She lost her flow meter", "Nobody lived downstream", "It was raining heavily"), 0, "Uncle Marwan expected family ties to persuade her to hide the violation."),
                BookQuestion("How did Uncle Marwan eventually respond to Amina's firm fairness?", listOf("He left the region", "He thanked her humbly for protecting his conscience and used a legal cistern", "He filed a complaint", "He stopped speaking to her"), 1, "Seeing the southern farms recover, Marwan thanked Amina for helping him do what was right.")
            )
        ),
        createBook(
            level = 7, number = 4,
            title = "The Night Shift Pharmacist",
            setting = "City Hospital Pharmacy",
            virtue = "Carefulness & Purity",
            teaser = "During a busy midnight shift, a junior pharmacist notices a single misprinted dosage decimal that nobody else caught.",
            chapters = listOf(
                "Midnight Orders" to
                    "Under bright midnight lights in the hospital pharmacy, junior pharmacist Safiya kept her stainless counter immaculate.\n" +
                    "\"Speed it up, Safiya!\" yawned a tired coworker. \"You read every slip like a diamond contract!\"",
                "No Wasted Minutes" to
                    "Safiya wiped her dispensing tray clean and smiled calmly.\n" +
                    "\"Every label holds a human life, brother. Cleanliness and carefulness are never wasted minutes.\"",
                "The Urgent Slip" to
                    "At 2:15 a.m., an urgent pediatric prescription printed out for a feverish toddler in Room 408.\n" +
                    "Safiya tilted the paper right under her bright desk lamp—and froze.",
                "A Tiny Smudge" to
                    "\"Wait a second!\" Safiya whispered urgently. \"Look at this faint ink smudge obscuring the space before the five!\"\n" +
                    "\"Does this say 5 milligrams or 0.5 milligrams?\"",
                "Refusing to Rush" to
                    "\"Looks like 5 to me—just fill it fast!\" yawned her colleague.\n" +
                    "\"Never guess with a child's medicine,\" Safiya said firmly, picking up the hospital phone right away.",
                "Paging the Doctor" to
                    "\"Assalamu Alaikum, Doctor! This is Safiya in Pharmacy,\" she spoke clearly.\n" +
                    "\"Could you please verify the exact pediatric dose for Room 408 out loud?\"",
                "Ten Times Too Much" to
                    "Two minutes later, the attending pediatrician hurried down looking pale with shock. \"SubhanAllah, Safiya—thank you!\"\n" +
                    "\"The true dose is 0.5 milligrams—ten times smaller than that smudged printout! You just saved that little boy's life!\"",
                "A New Standard" to
                    "At dawn, the toddler's fever broke safely, and his tearful father prayed warmly for Safiya.\n" +
                    "On Monday, the hospital director announced: \"Safiya's clean two-step verbal verification protocol is now mandatory in every ward!\""
            ),
            moral = "Cleanliness, unhurried precision, and humble courage to double-check protect the sacred trust of human life.",
            vocab = listOf(
                VocabSpec("immaculate", "/ɪˈmækjʊlət/", "adjective", "perfectly clean, neat, and free from any flaw or mess", "Safiya kept every dispensing counter immaculate throughout her shift."),
                VocabSpec("obscuring", "/əbˈskjʊərɪŋ/", "verb", "hiding or making something difficult to see clearly", "An ink smudge was obscuring the crucial decimal point."),
                VocabSpec("pediatric", "/ˌpiːdiˈætrɪk/", "adjective", "relating to the medical care of infants and children", "She double-checked the pediatric prescription before preparing it."),
                VocabSpec("protocol", "/ˈproʊtəkɒl/", "noun", "an official system of careful rules and procedures", "The entire hospital adopted her two-step verification protocol.")
            ),
            questions = listOf(
                BookQuestion("Why did tired colleagues sometimes tease Safiya?", listOf("She arrived late", "She insisted on spotless counters and checking every label twice", "She worked only daytime shifts", "She forgot patient names"), 1, "Her coworkers thought her careful double-checking slowed down the busy night shift."),
                BookQuestion("What dangerous error did Safiya catch at 2:15 a.m.?", listOf("An expired bottle", "A smudge hiding a decimal point that made a child's dose look ten times larger", "A missing signature", "The wrong patient's room"), 1, "A faint smudge made 0.5 mg appear as 5 mg on an urgent pediatric prescription."),
                BookQuestion("What lasting change resulted from her alertness?", listOf("The printer was thrown away", "The hospital introduced Safiya's clean two-step verification protocol across every ward", "Night shifts ended", "She changed careers"), 1, "Her conscientious habit became a hospital-wide safety standard.")
            )
        ),
        createBook(
            level = 7, number = 5,
            title = "The Telescope Under Cloudless Skies",
            setting = "University Astronomy Dome",
            virtue = "Sharing Credit",
            teaser = "When a student team tracks a rare crescent sighting and comet path, the team leader refuses to take sole credit.",
            chapters = listOf(
                "Cold Nights on the Roof" to
                    "For four chilly winter months, astrophysics student Rayyan led a three-student team calibrating the rooftop telescope.\n" +
                    "\"My fingers are numb, Rayyan—is the comet still on screen?\" asked Yusuf from the brass mounts.",
                "Razor-Sharp Frames" to
                    "\"Alhamdulillah! Look at these razor-sharp frames, Zahra!\" Rayyan cheered.\n" +
                    "\"Your intricate lens-alignment code completely stopped the mirror wobble!\"",
                "Teamwork in the Frost" to
                    "Quiet sophomore Zahra smiled shyly from her laptop.\n" +
                    "\"We could never have done it without Yusuf tuning the mounts in freezing wind and you leading every night!\"",
                "The Morning Email" to
                    "Next morning, Rayyan opened an email from the national astronomy symposium—and frowned.\n" +
                    "The booklet invited their discovery for the keynote lecture, listing ONLY Rayyan's name as sole author.",
                "Calling the Organizer" to
                    "Rayyan dialed Dr. Farouk right away. \"Assalamu Alaikum, Doctor! Thank you for inviting our work.\"\n" +
                    "\"However, your notice lists only my name so the brochure looks sleeker. I cannot accept that.\"",
                "Three Names or None" to
                    "\"You are turning down a solo keynote stage?!\" Dr. Farouk asked in amazement.\n" +
                    "\"Yes, sir,\" Rayyan replied steadily. \"Zahra wrote the intricate code and Yusuf tuned the mounts. Either all three of us stand together, or I step aside.\"",
                "Under the Dome Lights" to
                    "Impressed by his integrity, the symposium turned the keynote into a three-student spotlight.\n" +
                    "Rayyan, Zahra, and Yusuf presented their sky charts side by side to warm applause.",
                "A Surprising Grant" to
                    "Afterward, the National Space Fellowship director approached them smiling. \"Assalamu Alaikum, team! I am awarding research grants to ALL THREE of you!\"\n" +
                    "\"True scientific breakthroughs belong to leaders who honor every teammate's labor!\""
            ),
            moral = "Giving honest credit to quieter partners reflects true nobility and lifts an entire team higher.",
            vocab = listOf(
                VocabSpec("calibrating", "/ˈkælɪbreɪtɪŋ/", "verb", "adjusting a scientific instrument accurately for reliable readings", "They spent four months calibrating the dome's wide-field telescope."),
                VocabSpec("intricate", "/ˈɪntrɪkət/", "adjective", "very detailed, complex, and carefully structured", "Zahra wrote intricate alignment software to stabilize the mirrors."),
                VocabSpec("keynote", "/ˈkiːnoʊt/", "noun", "the main, featured speech at a conference or gathering", "Rayyan declined to give the keynote speech without his teammates."),
                VocabSpec("breakthroughs", "/ˈbreɪkθruːz/", "noun", "important sudden discoveries or major advances", "Lasting scientific breakthroughs grow from honest teamwork.")
            ),
            questions = listOf(
                BookQuestion("What crucial contribution had sophomore Zahra made to the project?", listOf("She booked the conference", "She wrote the intricate lens-alignment code that stopped mirror wobble", "She painted the dome", "She wrote press releases"), 1, "Zahra's precise alignment software made the razor-sharp sky readings possible."),
                BookQuestion("Why did Rayyan challenge the symposium organizer's invitation?", listOf("He wanted a longer speech", "He refused to accept sole credit when his teammates built the success together", "He disliked public speaking", "He preferred summer dates"), 1, "Rayyan insisted Zahra and the technician be honored as equal co-authors."),
                BookQuestion("What unexpected reward followed Rayyan's fairness?", listOf("The telescope was sold", "The head of the national space fellowship awarded research grants to all three students", "The lecture was moved online", "Only Rayyan received a medal"), 1, "A fellowship director in the audience admired their integrity and funded all three.")
            )
        ),
        createBook(
            level = 7, number = 6,
            title = "The Ferryman's Stray Envelope",
            setting = "Strait Passenger Ferry",
            virtue = "Returning Trusts",
            teaser = "A deckhand finds a soaked passport wallet on a stormy crossing and traces its owner before an international flight.",
            chapters = listOf(
                "Stormy Crossing" to
                    "Heavy autumn swells splashed salt spray across the ferry deck as passengers hurried down the gangplank.\n" +
                    "Sweeping beneath a wooden bench, deckhand Murad spotted a navy waterproof pouch wedged behind a slat.",
                "Calling the Captain" to
                    "\"Captain! Please come look what I just found!\" Murad called without opening it alone.\n" +
                    "Together they zipped it open and found a passport, an international boarding pass, and cash for a semester's tuition!",
                "Ninety Minutes Left" to
                    "\"SubhanAllah—look at the departure time, Murad!\" the captain exclaimed.\n" +
                    "\"His international flight boards in less than ninety minutes!\"",
                "The Witness Log" to
                    "\"Let us count every single bill into the ship's witness book right now, Captain,\" Murad said urgently.\n" +
                    "\"If this sits in lost-and-found until Monday, that student loses both his flight and his semester!\"",
                "Into the Rain" to
                    "The captain signed the log swiftly. \"Good heart, Murad! Take your scooter straight to the airport departures hall—and ride safely!\"\n" +
                    "\"Bismillah! On my way, Captain!\"",
                "Gate Twelve" to
                    "Rain-soaked and breathless, Murad sprinted to the departures desk just as a tearful medical student was being turned away.\n" +
                    "\"Assalamu Alaikum! Are you Bilal Mansoor?!\" Murad panted, holding out the sealed pouch.",
                "Safe and Dry" to
                    "\"Wa Alaikum Assalam! Yes—Alhamdulillah!\" Bilal wept in relief. \"My passport and my tuition—every single bill is here!\"\n" +
                    "Beside him, Bilal's silver-haired grandfather stared closely at Murad's brass name badge.",
                "A Father's Legacy" to
                    "\"Son... are you Kareem Al-Bahri's boy?\" the grandfather asked with glistening eyes.\n" +
                    "\"Twenty years ago your late father paid my ferry fare during a flood. Tonight you carried forward his exact legacy of honor!\""
            ),
            moral = "Going the extra mile to return a lost trust honors our family's name and lifts another's future.",
            vocab = listOf(
                VocabSpec("swells", "/swelz/", "noun", "large rolling waves moving across open water", "Autumn swells splashed salt spray over the ferry deck."),
                VocabSpec("gangplank", "/ˈɡæŋplæŋk/", "noun", "a movable wooden ramp used to walk on and off a boat", "Passengers hurried down the gangplank into the waiting buses."),
                VocabSpec("tuition", "/tjuːˈɪʃən/", "noun", "money paid for university or college instruction", "The pouch carried cash carefully saved for semester tuition."),
                VocabSpec("legacy", "/ˈleɡəsi/", "noun", "something noble handed down from an earlier generation", "Murad carried forward his father's legacy of integrity.")
            ),
            questions = listOf(
                BookQuestion("Why didn't Murad simply drop the navy pouch into lost-and-found?", listOf("The bin was locked", "He saw the student's international flight left in under ninety minutes", "He forgot where the office was", "The ferry was sinking"), 1, "Seeing the urgent boarding time, Murad raced to deliver it in person."),
                BookQuestion("What safeguard did Murad take before leaving the ferry?", listOf("He took a photo alone", "He reported the find to the captain and logged every bill in the witness book", "He left the cash behind", "He asked another passenger to carry it"), 1, "He documented the contents transparently with the captain as witness."),
                BookQuestion("What moving family connection came to light at the airport?", listOf("They lived on the same street", "Murad's late father had once helped the student's grandfather during a flood", "They attended the same school", "The grandfather captained the ferry"), 1, "The student's grandfather recognized Murad's family name from an act of kindness years before.")
            )
        ),
        createBook(
            level = 7, number = 7,
            title = "The Indigo Vat",
            setting = "Artisan Textile Dye-House",
            virtue = "Stewardship of Earth",
            teaser = "A young textile designer refuses cheap chemical dyes that pollute the river—and revives an ancient plant recipe.",
            chapters = listOf(
                "A Bright Shortcut" to
                    "Inside her family's riverside dye-house, Farida met a salesman pitching neon synthetic dye powders.\n" +
                    "\"These synthetic powders cut your dyeing time in half, Farida!\" he smiled smoothly.",
                "After Dark" to
                    "He lowered his voice. \"Just drain the rinse troughs into the willow river after dark so downstream fishermen never see the foam!\"\n" +
                    "Farida set the sample jar right back onto his tray.",
                "Refusing Hidden Harm" to
                    "\"No, thank you, sir,\" Farida said firmly. \"I will never earn a single coin by contaminating our neighbors' river.\"\n" +
                    "The salesman shrugged and walked out the gate.",
                "An Anxious Apprentice" to
                    "\"Farida, without cheaper dye we might lose the big overseas wholesale order!\" worried her young apprentice.\n" +
                    "\"Then we trust Allah and work smarter with true stewardship,\" Farida answered warmly.",
                "Walnuts and Indigo" to
                    "She lifted baskets of walnut hulls, pomegranate rinds, and natural indigo leaves.\n" +
                    "\"Watch—when we settle natural plant rinse water in clean clay basins, we can irrigate our mulberry trees with zero harm!\"",
                "The Lab Report" to
                    "Six weeks later, glowing scarves dried softly in the breeze.\n" +
                    "Farida packed them carefully alongside an honest river-purity lab report and mailed them overseas.",
                "An Unexpected Visitor" to
                    "Bracing for a polite cancellation because pure scarves cost more, Farida gasped when the international buyer walked straight into her studio!\n" +
                    "\"Assalamu Alaikum, Farida! We did not fly here to cancel—we came to TRIPLE your contract!\"",
                "Sparkling Rivers" to
                    "\"Triple it?!\" Farida blinked in astonishment.\n" +
                    "\"Our flagship cultural museums hunted all year for a dye-house that leaves rivers clean,\" the buyer beamed. \"Your stewardship won the finest partnership in the world!\""
            ),
            moral = "Refusing hidden harm to creation preserves the earth and attracts partners who value genuine excellence.",
            vocab = listOf(
                VocabSpec("synthetic", "/sɪnˈθetɪk/", "adjective", "made artificially from chemicals rather than natural plants", "She rejected synthetic powders that would poison the river."),
                VocabSpec("contaminating", "/kənˈtæmɪneɪtɪŋ/", "verb", "making water, air, or land impure and harmful", "Contaminating a public stream for profit was unthinkable to Farida."),
                VocabSpec("stewardship", "/ˈstjuːərdʃɪp/", "noun", "responsible care and protection of resources entrusted to us", "True craftsmanship includes stewardship of water and soil."),
                VocabSpec("flagship", "/ˈflæɡʃɪp/", "adjective", "the most important, finest, or leading branch of an organization", "Flagship cultural museums praised her pure botanical scarves.")
            ),
            questions = listOf(
                BookQuestion("Why did the supplier tell Farida to drain the synthetic rinse troughs at night?", listOf("Water pressure was higher at night", "To hide toxic chemical foam from downstream fishermen", "The river froze by day", "It saved electricity"), 1, "The cheap synthetic dye would have polluted the stream used by neighbors."),
                BookQuestion("How did Farida dye her scarves instead?", listOf("She stopped dyeing cloth", "She revived natural botanical dyes and filtered rinse water for her garden trees", "She used food coloring", "She moved away from the river"), 1, "She used walnut hulls, pomegranate rinds, and natural indigo in clean settling basins."),
                BookQuestion("How did the international buyer react to her higher-priced pure samples?", listOf("They canceled immediately", "They flew in and tripled the contract because museums wanted genuinely river-safe textiles", "They asked for synthetic dye", "They never replied"), 1, "Her commitment to clean creation won a far larger and more prestigious partnership.")
            )
        ),
        createBook(
            level = 7, number = 8,
            title = "The Glasshouse of Rare Figs",
            setting = "Botanical Conservatory",
            virtue = "Humility in Knowledge",
            teaser = "A renowned professor cannot save a dying heritage fig tree until he listens to an unassuming grounds gardener.",
            chapters = listOf(
                "Falling Yellow Leaves" to
                    "Inside the glass conservatory, renowned botanist Dr. Bassam frowned as the century-old white fig tree dropped more yellow leaves.\n" +
                    "\"Double the imported mineral mix and run the misting timers longer!\" he told his assistants.",
                "A Quiet Shake of the Head" to
                    "\"My textbook formulas never fail,\" Dr. Bassam murmured.\n" +
                    "Nearby, unassuming elderly groundsman Uncle Saeed crumbled a clod of soil between his fingers and shook his head softly.",
                "Setting Pride Aside" to
                    "Catching that quiet gesture, Dr. Bassam lowered his clipboard and walked over respectfully.\n" +
                    "\"Assalamu Alaikum, Uncle Saeed! My charts are failing this tree—please tell me what your eyes see.\"",
                "Cold Spray on Warm Bark" to
                    "Uncle Saeed smiled kindly. \"Wa Alaikum Assalam, Doctor! Feel this trunk.\"\n" +
                    "\"Those noon spray nozzles soak cold tap water onto warm bark and trap rot.\"",
                "Choking Clay" to
                    "\"Now press your thumb into the ground here,\" Uncle Saeed added gently.\n" +
                    "\"Below the surface, the deep roots are choking beneath hard, compacted clay!\"",
                "Working Side by Side" to
                    "\"SubhanAllah—I never even felt the soil by hand!\" Dr. Bassam admitted humbly. \"Please guide us, Uncle!\"\n" +
                    "Together they spent the afternoon aerating the compacted root bed with clean river sand.",
                "Second Spring" to
                    "They switched to gentle dawn watering around the outer rim.\n" +
                    "By spring, sweet silver-green figs clustered thick across every branch!",
                "First to the Podium" to
                    "At the annual conservatory lecture, Dr. Bassam smiled toward the front row.\n" +
                    "\"Before I show a single slide, please welcome Uncle Saeed to the podium first—true wisdom begins when a scholar is humble enough to learn from anyone!\""
            ),
            moral = "Knowledge blossoms when pride steps aside and we honor practical wisdom wherever it lives.",
            vocab = listOf(
                VocabSpec("conservatory", "/kənˈsɜːrvətɔːri/", "noun", "a glass-roofed building where rare plants are grown and studied", "The heritage fig tree stood at the heart of the glass conservatory."),
                VocabSpec("unassuming", "/ˌʌnəˈsjuːmɪŋ/", "adjective", "modest, quiet, and not trying to draw attention to oneself", "The unassuming groundsman noticed what complex sensors missed."),
                VocabSpec("compacted", "/kəmˈpæktɪd/", "adjective", "pressed tightly together until air and water cannot pass easily", "Compacted clay was choking the tree's deeper roots."),
                VocabSpec("aerating", "/ˈeəreɪtɪŋ/", "verb", "loosening soil so fresh air and water can reach plant roots", "Aerating the soil with clean sand revived the dying tree.")
            ),
            questions = listOf(
                BookQuestion("Why was the century-old white fig tree failing?", listOf("Too little sunlight", "Cold midday spraying caused rot while compacted clay suffocated the deep roots", "Insects ate the bark", "It had no fertilizer"), 1, "The automated system watered poorly while the soil below had hardened around the roots."),
                BookQuestion("What turning point saved the tree?", listOf("Buying stronger fertilizer", "Dr. Bassam set aside his pride and genuinely listened to Uncle Saeed's advice", "Moving the tree outdoors", "Replacing the glass roof"), 1, "When the professor listened humbly to the experienced gardener, they fixed the true cause."),
                BookQuestion("How did Dr. Bassam honor Uncle Saeed at the annual lecture?", listOf("He sent him a note", "He invited Uncle Saeed onto the podium first to recognize his wisdom", "He took full credit", "He named a nozzle after him"), 1, "He publicly honored the groundsman's wisdom in front of the entire audience.")
            )
        ),
        createBook(
            level = 7, number = 9,
            title = "The Borrowed Violin Case",
            setting = "Youth Calligraphy & Craft Fair",
            virtue = "Restoring Honor",
            teaser = "A carpenter's son is falsely suspected when a display case disappears at a craft fair, until an unexpected witness speaks up.",
            chapters = listOf(
                "An Empty Velvet Stand" to
                    "After lunch at the regional craft fair, shouts rose beside master woodworker Mr. Dawood's booth.\n" +
                    "His prized inlaid walnut chest had vanished right off its velvet pedestal!",
                "A Hasty Finger" to
                    "An anxious fair steward pointed straight at sixteen-year-old Luqman. \"Hey—you there, boy!\"\n" +
                    "\"I saw you hovering over those joints an hour ago! Where did you hide that chest?!\"",
                "Remembering His Father" to
                    "Dozens of visitors turned to stare, and Luqman's heart pounded fast.\n" +
                    "Then he remembered his father's lesson: answer false blame with calm composure, never angry shouts.",
                "Opening His Bag" to
                    "\"Assalamu Alaikum, sir,\" Luqman answered in a steady, dignified voice.\n" +
                    "He unzipped his canvas bag completely open on the table. \"Here are my tools and my pass—I only admired Mr. Dawood's joinery.\"",
                "A Practical Idea" to
                    "\"Please,\" Luqman added politely, \"could we check the loading-bay logbook to see which delivery carts left during lunch?\"\n" +
                    "Master Dawood watched the calm teenager with quiet admiration.",
                "The Hurrying Courier" to
                    "Just then, a polite delivery courier hurried in from the courtyard cradling the inlaid walnut chest in soft felt!\n" +
                    "\"Assalamu Alaikum, everyone! So sorry for the scare!\"",
                "A Simple Mix-Up" to
                    "\"A kind volunteer loaded this onto our museum-shuttle cart by mistake, thinking the show had closed early!\" the courier explained.\n" +
                    "Deeply humbled, the steward bowed his head. \"Forgive me, Luqman—I judged you without proof!\"",
                "A Master's Invitation" to
                    "\"All is forgiven, sir,\" Luqman smiled gently.\n" +
                    "Mr. Dawood stepped forward beaming: \"Any young man who keeps such dignified composure under fire belongs in my workshop—will you be my summer apprentice?\""
            ),
            moral = "Calm dignity and truthful patience clear an innocent name far better than angry shouting.",
            vocab = listOf(
                VocabSpec("inlaid", "/ˌɪnˈleɪd/", "adjective", "decorated by setting fine pieces of wood or shell flush into a surface", "The inlaid walnut chest displayed intricate geometric stars."),
                VocabSpec("steward", "/ˈstjuːərd/", "noun", "an official responsible for overseeing order at an event", "The nervous steward jumped to a hasty conclusion."),
                VocabSpec("composure", "/kəmˈpoʊʒər/", "noun", "calm self-control during stress or unfair pressure", "Luqman's steady composure impressed every master craftsman watching."),
                VocabSpec("dignified", "/ˈdɪɡnɪfaɪd/", "adjective", "calm, respectful, and worthy of honor", "He responded to false suspicion in a dignified manner.")
            ),
            questions = listOf(
                BookQuestion("Why did the fair steward falsely suspect Luqman?", listOf("Luqman ran away", "Luqman had admired the inlaid chest earlier and stood nearby", "Someone saw him take it", "He forgot his pass"), 1, "The steward made a hasty guess simply because Luqman had admired the joinery earlier."),
                BookQuestion("How did Luqman react to the public accusation?", listOf("He shouted back", "He stayed calm, opened his bag transparently, and suggested checking the loading logbook", "He left the fair", "He blamed Mr. Dawood"), 1, "Luqman answered with calm composure and practical facts."),
                BookQuestion("What had actually happened to the inlaid walnut chest?", listOf("It was never brought to the fair", "A volunteer accidentally loaded it onto the museum shuttle cart thinking the show had ended", "A storm damaged it", "Mr. Dawood hid it"), 1, "A courier promptly returned it after realizing a volunteer had packed it early by mistake.")
            )
        ),
        createBook(
            level = 7, number = 10,
            title = "The Alpine Shelter Log",
            setting = "Mountain Rescue Cabin",
            virtue = "Leaving Things Better",
            teaser = "Lost hikers survive a sudden whiteout because a stranger restocked a remote shelter's firewood months earlier.",
            chapters = listOf(
                "September Sunshine" to
                    "On a sunny September morning at North Ridge Shelter, trail mapper Tarek swept the hearth spotless.\n" +
                    "Then he split twice as much dry birch firewood as he had burned the night before.",
                "The Mountain Ethic" to
                    "\"Why chop extra kindling for strangers when nobody is watching?\" asked his hiking partner.\n" +
                    "\"That is the mountain ethic, brother,\" Tarek smiled, writing a warm note in the logbook. \"Leave every refuge better than you found it.\"",
                "Three Months Later" to
                    "In December, Tarek hiked the high pass with his young nephew Sami under gray clouds.\n" +
                    "Suddenly, three hours early, a fierce whiteout swallowed the trail!",
                "Waist-Deep Snow" to
                    "\"Hold tight to my coat, Sami!\" Tarek shouted over the roaring wind.\n" +
                    "\"Uncle Tarek, my fingers are freezing—I can barely see the rocks!\"",
                "A Dark Outline" to
                    "Tarek squinted through swirling flakes and pointed ahead. \"Alhamdulillah! Look at that dark silhouette!\"\n" +
                    "\"That is North Ridge Shelter—just twenty more steps!\"",
                "Pushing Open the Door" to
                    "\"What if there is no dry wood inside?!\" Sami shivered as they pushed open the frosted timber door.\n" +
                    "Inside, both of them gasped in joyful relief!",
                "Dry Birch and Soup" to
                    "Beside the iron stove rose a tall, neat stack of bone-dry birch kindling, sealed matches, and two tins of lentil soup!\n" +
                    "Minutes later, bright flames crackled and warm soup steamed in their mugs.",
                "Full Circle" to
                    "Sami opened the logbook and read a fresh autumn note aloud: \"'To whoever stocked this hearth in September—your kind note taught me how to leave a shelter better, so I doubled the stack!'\"\n" +
                    "Tarek smiled through warm tears. \"Alhamdulillah, Sami! One quiet good deed just came full circle to keep us warm tonight!\""
            ),
            moral = "Good deeds left quietly along the road inspire chains of mercy that may shelter us when we least expect it.",
            vocab = listOf(
                VocabSpec("ethic", "/ˈeθɪk/", "noun", "a guiding moral principle that shapes conduct", "Tarek lived by the mountain ethic of leaving every cabin cleaner and fuller."),
                VocabSpec("whiteout", "/ˈwaɪtaʊt/", "noun", "a severe snowstorm in which heavy snow hides the horizon", "A sudden whiteout erased the rocky trail markers within minutes."),
                VocabSpec("kindling", "/ˈkɪndlɪŋ/", "noun", "small dry sticks used to start a warming fire quickly", "Dry birch kindling caught flame right away inside the stove."),
                VocabSpec("silhouette", "/ˌsɪluˈet/", "noun", "the dark outline of a shape seen against light or snow", "They spotted the cabin's wooden silhouette through swirling snow.")
            ),
            questions = listOf(
                BookQuestion("What habit did Tarek practice at every mountain refuge cabin?", listOf("Carving his initials on walls", "Leaving the hearth spotless and replacing twice the firewood he used", "Locking the door", "Taking extra tins home"), 1, "He always swept the cabin and restocked extra dry firewood for future travelers."),
                BookQuestion("What happened to Tarek and his nephew in December?", listOf("They lost their map in summer", "An early blizzard trapped them on the pass until they reached North Ridge Shelter", "They broke a ski", "They met a bear"), 1, "A sudden whiteout forced them to shelter inside North Ridge Cabin."),
                BookQuestion("Why was the cabin stocked with dry kindling and soup?", listOf("Park rangers lived there", "Another hiker read Tarek's September log note and was inspired to double the stack", "Tarek's nephew left it", "A helicopter dropped it"), 1, "Tarek's earlier unseen example had inspired another hiker to continue the chain of generosity.")
            )
        )
    )

    private fun level8Books(): List<GradedBook> = listOf(
        createBook(
            level = 8, number = 1,
            title = "The Architect's Flaw",
            setting = "Civic Bridge Construction",
            virtue = "Moral Courage",
            teaser = "Days before a grand bridge ribbon-cutting, a structural engineer discovers subtle hairline fatigue in a supporting pier.",
            chapters = listOf(
                "One Extra Scan" to
                    "Four days before the televised opening of the school-district suspension bridge, lead engineer Younus ran one last voluntary ultrasound scan on Pier Three.\n" +
                    "Suddenly his green monitor line spiked sharply.",
                "A Hollow Echo" to
                    "\"Hold everything!\" Younus called the site contractor over. \"Look at this internal echo—there is an empty void deep inside Pier Three!\"\n" +
                    "The contractor waved it off. \"Banners are already hung, Younus! Sign the clearance!\"",
                "The Threat of Cost" to
                    "\"Delaying Saturday's ceremony triggers huge penalties and ruins your firm's prestige!\" the contractor warned sharply.\n" +
                    "Younus folded his scan printout quietly and walked back to his office.",
                "Midnight Blueprints" to
                    "Alone at midnight, Younus looked at the bridge drawings and pictured thousands of schoolchildren crossing in winter rain.\n" +
                    "\"What is prestige worth if even one child is ever harmed?\" he whispered firmly.",
                "The Safety Halt" to
                    "Younus dialed the municipal safety board right away. \"Assalamu Alaikum, Director! This is Engineer Younus.\"\n" +
                    "\"I am ordering an immediate safety halt on Pier Three until we core-drill it at dawn.\"",
                "Dawn Core Drilling" to
                    "At sunrise, steel drills bit deep into Pier Three—and instantly vindicated Younus!\n" +
                    "A defective winter concrete pour had left a dangerous hollow right beneath the main anchor plate.",
                "Solid Reinforcement" to
                    "For three weeks, crews pumped high-strength grout and steel bars until Pier Three stood rock solid.\n" +
                    "On the rescheduled morning, laughing families walked safely across the gleaming span.",
                "Chief Inspector" to
                    "At the ribbon-cutting, the governor shook Younus's hand warmly. \"Assalamu Alaikum, Chief Inspector!\"\n" +
                    "\"Wise cities entrust their bridges to the engineer who fears hidden harm more than public criticism!\""
            ),
            moral = "Moral courage refuses to conceal a hidden flaw, even when speaking truth carries a personal cost.",
            vocab = listOf(
                VocabSpec("void", "/vɔɪd/", "noun", "an empty hollow space inside a solid structure", "The ultrasound scan detected a hidden void inside Pier Three."),
                VocabSpec("prestige", "/preˈstiːʒ/", "noun", "public admiration, status, or reputation for success", "He refused to protect his prestige at the expense of children's safety."),
                VocabSpec("vindicated", "/ˈvɪndɪkeɪtɪd/", "verb", "proved someone's difficult warning or judgment to be completely right", "Core drilling immediately vindicated Younus's decision to pause opening day."),
                VocabSpec("defective", "/dɪˈfektɪv/", "adjective", "faulty or not meeting safe standards", "A defective batch of concrete had weakened the hidden anchor.")
            ),
            questions = listOf(
                BookQuestion("What did Younus uncover four days before the bridge opening?", listOf("Torn silk banners", "A hidden internal hollow inside Pier Three during a voluntary scan", "Missing paint", "A scheduling error"), 1, "His extra ultrasound check revealed a dangerous internal void in Pier Three."),
                BookQuestion("Why did the contractor urge Younus to sign off anyway?", listOf("To avoid delay penalties and embarrassment before the ceremony", "The scan machine was broken", "Nobody would use the bridge", "The bridge was temporary"), 0, "The contractor feared financial penalties and public delay more than hidden risk."),
                BookQuestion("How did the story end for Younus?", listOf("He was dismissed", "Core drilling proved him right, the bridge was reinforced, and he became provincial chief inspector", "The bridge was demolished", "He left engineering"), 1, "His integrity protected thousands and earned him the province's highest safety post.")
            )
        ),
        createBook(
            level = 8, number = 2,
            title = "The Silk Merchant's Scale",
            setting = "Historic Trade Caravanserai",
            virtue = "Precision in Fairness",
            teaser = "A traveling auditor notices an old balance scale always tilts slightly in the buyer's favor—and uncovers its story.",
            chapters = listOf(
                "Morning Inspection" to
                    "Walking through the sun-striped vaulted bazaar, guild auditor Rasheed tested every trader's balance scale.\n" +
                    "At elderly saffron merchant Hajj Othman's stall, Rasheed set down his certified iron weight and raised an eyebrow.",
                "A Surprising Tilt" to
                    "\"Assalamu Alaikum, Hajj Othman! Wait a minute—your brass balance is slightly off!\" Rasheed said.\n" +
                    "\"Wa Alaikum Assalam, son! Is it shorting my buyers?\" Hajj Othman asked immediately.",
                "In the Buyer's Favor" to
                    "\"No—just the opposite!\" Rasheed laughed in astonishment.\n" +
                    "\"Your scale deliberately dips toward the customer, giving an extra pinch of costly saffron every single time!\"",
                "Cardamom Tea" to
                    "Hajj Othman poured two fragrant cups of cardamom tea and smiled peacefully.\n" +
                    "\"Sit with me, Rasheed. In a breezy vaulted market, human eyes can misread a hair's breadth.\"",
                "Peace of Conscience" to
                    "\"So you weighted it generous on purpose?\" Rasheed marveled.\n" +
                    "\"Yes,\" Hajj Othman said softly. \"I would far rather meet my Lord having given one extra thread of saffron than carry an unjust speck on my conscience.\"",
                "Wholesalers in Line" to
                    "All week, Rasheed watched wholesalers from three provinces walk straight past cheaper booths to queue at Hajj Othman's stall.\n" +
                    "Every single buyer paid his full asking price without one second of haggling!",
                "Truer Than Gold" to
                    "\"Why do you never bargain here?\" Rasheed asked a smiling buyer.\n" +
                    "\"Because Hajj Othman's word and measure are truer than gold!\" the merchant beamed.",
                "The Guild's Lesson" to
                    "At the annual trade assembly, Rasheed lifted Hajj Othman's brass scale high.\n" +
                    "\"Remember this forever, traders—generosity in measure never impoverishes an honest merchant; it builds trust nothing can shake!\""
            ),
            moral = "Choosing generosity over narrow calculation brings blessing to one's livelihood and peace to one's heart.",
            vocab = listOf(
                VocabSpec("vaulted", "/ˈvɔːltɪd/", "adjective", "built with high arched stone ceilings", "Sunlight slanted across the vaulted bazaar courtyard."),
                VocabSpec("deliberately", "/dɪˈlɪbərətli/", "adverb", "intentionally and on purpose", "The old trader deliberately erred on the side of generosity."),
                VocabSpec("haggling", "/ˈhæɡlɪŋ/", "verb", "arguing back and forth over a price", "Loyal buyers paid his fair price without haggling."),
                VocabSpec("impoverishes", "/ɪmˈpɒvərɪʃɪz/", "verb", "makes poor or drains away wealth", "Honest generosity never impoverishes a merchant of integrity.")
            ),
            questions = listOf(
                BookQuestion("What surprised guild official Rasheed about Hajj Othman's scale?", listOf("It was broken", "It consistently gave every customer slightly more saffron than paid for", "It cheated buyers", "It was made of wood"), 1, "Unlike dishonest scales, Othman's balance gently favored the buyer."),
                BookQuestion("Why did Hajj Othman keep his weight slightly generous?", listOf("He could not read numbers", "He wanted to be certain he never shortchanged a single buyer by accident", "He disliked saffron", "The guild forced him"), 1, "He preferred giving slightly extra rather than risking even a tiny injustice."),
                BookQuestion("How did this practice affect Hajj Othman's business?", listOf("He went bankrupt", "Wholesalers from three provinces lined up to buy from him without haggling", "Only children visited him", "He closed his booth"), 1, "His reputation for absolute fairness drew loyal buyers from far beyond the city.")
            )
        ),
        createBook(
            level = 8, number = 3,
            title = "The Clean Stream Pact",
            setting = "Industrial Valley Town",
            virtue = "Community Stewardship",
            teaser = "When a riverside olive mill and local fishermen clash over waste, a young mediator designs a zero-waste miracle.",
            chapters = listOf(
                "Angry Voices" to
                    "Inside the crowded town hall, riverside fishermen and olive-mill owners argued sharply.\n" +
                    "\"Every November, dark bitter runoff keeps seeping from your presses and killing our silver trout!\" cried the senior fisherman.",
                "A Hard Choice" to
                    "\"Hauling waste tankers over the mountain road would bankrupt every family mill!\" shouted the chief miller back.\n" +
                    "Neither side saw any way forward.",
                "A Calm Mediator" to
                    "\"Assalamu Alaikum, brothers—may I share one new idea?\" stepped forward agricultural graduate Maysa, acting as a calm mediator.\n" +
                    "The hall grew quiet as she unrolled a neat diagram on the table.",
                "From Waste to Gold" to
                    "\"What if bitter olive runoff stops being waste and becomes golden fertilizer?\" Maysa asked warmly.\n" +
                    "The chief miller looked deeply skeptical. \"How could small mills afford fancy factories?\"",
                "Straw and Wood Ash" to
                    "\"No factories needed, Uncle!\" Maysa smiled.\n" +
                    "\"Just shallow stone evaporation terraces lined with straw and wood ash—turning every drop into odor-free compost for our fig groves!\"",
                "The November Test" to
                    "Still skeptical, the largest mill tried Maysa's terraces for one November harvest.\n" +
                    "By winter, NOT A SINGLE DROP of dark runoff had touched the stream!",
                "Leaping Trout" to
                    "By spring, the senior fisherman strode into the town square grinning ear to ear.\n" +
                    "\"SubhanAllah! Silver trout are leaping in the clear reeds again!\"",
                "Shared Prosperity" to
                    "\"And my fig harvest jumped twenty percent thanks to your compost!\" cheered the miller, shaking the fisherman's hand.\n" +
                    "Together they signed the Clean Stream Pact—celebrating shared prosperity born from wise cooperation."
            ),
            moral = "When we seek solutions that care for both neighbors and nature, rivalry transforms into cooperation.",
            vocab = listOf(
                VocabSpec("seeping", "/ˈsiːpɪŋ/", "verb", "leaking or flowing slowly through small openings", "Dark runoff had been seeping into the clear river each autumn."),
                VocabSpec("mediator", "/ˈmiːdieɪtər/", "noun", "a fair person who helps opposing groups reach peaceful agreement", "Maysa acted as a calm mediator between fishermen and mill owners."),
                VocabSpec("skeptical", "/ˈskeptɪkəl/", "adjective", "doubtful and hesitant to believe something will work", "Though initially skeptical, the mill owner tested her clean terrace plan."),
                VocabSpec("prosperity", "/prɒˈsperəti/", "noun", "healthy growth, wellbeing, and shared success", "Clean water and rich compost brought prosperity to the whole valley.")
            ),
            questions = listOf(
                BookQuestion("What caused the conflict between the olive mills and the fishermen?", listOf("Noise from trucks", "Bitter olive-mill runoff was harming fish in the river", "Fishermen blocked the road", "Olive prices dropped"), 1, "Seasonal mill runoff polluted the stream and drove away downstream fish."),
                BookQuestion("How did Maysa solve the problem without bankrupting the mills?", listOf("She closed all the mills", "She built affordable evaporation terraces that turned runoff into rich orchard fertilizer", "She built a tall wall", "She moved the fish"), 1, "Her straw-and-ash evaporation beds converted waste cleanly into valuable compost."),
                BookQuestion("What double benefit appeared by the following spring?", listOf("Trout returned to the clean river and local orchards gained richer fertilizer", "Only the mills profited", "Fishing stopped", "The river dried up"), 0, "Both river life and local farms flourished under the Clean Stream Pact.")
            )
        ),
        createBook(
            level = 8, number = 4,
            title = "The Forged Signature",
            setting = "Municipal Heritage Office",
            virtue = "Truth Over Bribery",
            teaser = "A junior land clerk notices a subtle ink discrepancy on a deed aimed at demolishing a neighborhood orphanage garden.",
            chapters = listOf(
                "Five Minutes to Close" to
                    "Five minutes before closing on Thursday, a sleek developer slid an urgent demolition deed onto clerk Jawad's oak counter.\n" +
                    "\"Stamp this fast—the trustees of Al-Rahma Orphanage already agreed to sell their pomegranate garden for our parking garage!\"",
                "Stiff Ink" to
                    "Jawad examined the signature carefully and frowned.\n" +
                    "\"Wait a moment, sir. The elderly head trustee's signature usually flows smoothly—this ink looks stiff and hesitant.\"",
                "Twenty-Four Hours" to
                    "\"I need twenty-four hours to verify this with the orphanage in person,\" Jawad said politely.\n" +
                    "The developer did not blink—he quietly slid a thick cash envelope beneath Jawad's ledger.",
                "Righteous Indignation" to
                    "\"No need to waste your evening—call this an overtime courtesy,\" the developer whispered.\n" +
                    "Righteous indignation rose in Jawad's chest as he pushed the envelope straight back: \"Keep your money, sir! I will never sell out orphans' shade!\"",
                "Logging the Attempt" to
                    "Jawad logged the bribe attempt with his supervisor immediately.\n" +
                    "Then he grabbed his jacket and drove straight to Al-Rahma Orphanage before sunset.",
                "A Bewildered Elder" to
                    "Showing the deed to the elderly head trustee, Jawad watched him grow completely bewildered.\n" +
                    "\"SubhanAllah! I was in a hospital ninety miles away on the date stamped here—I NEVER signed away our children's garden!\"",
                "Stopped in Time" to
                    "\"Alhamdulillah we checked in person, Uncle!\" Jawad breathed in relief.\n" +
                    "Medical records proved the forgery right away, and the corrupt developer faced justice.",
                "A Permanent Covenant" to
                    "Within days, the city council sealed a permanent heritage covenant protecting the orphanage's pomegranate garden forever.\n" +
                    "That afternoon, laughing children picked ripe red fruit under safe green shade."
            ),
            moral = "Rejecting bribery and verifying suspicious claims shields the defenseless from quiet injustice.",
            vocab = listOf(
                VocabSpec("trustees", "/trʌˈstiːz/", "noun", "people legally responsible for guarding a charity or institution", "The orphanage trustees had never agreed to sell the garden."),
                VocabSpec("indignation", "/ˌɪndɪɡˈneɪʃən/", "noun", "righteous anger triggered by unfair or corrupt behavior", "Jawad felt deep indignation when offered a secret bribe."),
                VocabSpec("bewildered", "/bɪˈwɪldərd/", "adjective", "completely puzzled and astonished", "The head trustee was bewildered to see his forged signature."),
                VocabSpec("covenant", "/ˈkʌvənənt/", "noun", "a solemn, binding legal promise or protection", "A permanent civic covenant protected the children's garden.")
            ),
            questions = listOf(
                BookQuestion("What made Jawad pause before stamping the urgent demolition permit?", listOf("The paper was torn", "The elderly head trustee's signature looked stiff and unusual", "It was past five o'clock", "The developer forgot his ID"), 1, "Jawad noticed the trustee's handwriting did not match his usual fluid signature."),
                BookQuestion("How did Jawad respond when offered an 'overtime courtesy' envelope?", listOf("He accepted it politely", "He pushed it back firmly, logged it, and visited the orphanage to verify", "He hid the deed", "He called a newspaper"), 1, "Jawad refused the bribe outright and checked directly with the orphanage."),
                BookQuestion("How did the trustee prove the deed was forged?", listOf("He had been hospitalized ninety miles away on the date the deed was supposedly signed", "He never owned a pen", "The garden had no trees", "The stamp was blue"), 0, "Medical records proved the trustee could not have signed the document on that date.")
            )
        ),
        createBook(
            level = 8, number = 5,
            title = "The Prodigal Apprentice",
            setting = "Ceramic Tile Studio",
            virtue = "Forgiveness & Second Chances",
            teaser = "After a former apprentice quits in pride and fails abroad, master potter Luqman welcomes him back without a word of reproach.",
            chapters = listOf(
                "Untying the Apron" to
                    "After five years learning turquoise ceramic tiling from master potter Ustadh Karim, proud young Faris untied his apron before a big commission.\n" +
                    "\"I have outgrown this tiny kiln, Ustadh!\" Faris boasted sharply.",
                "A Proud Boast" to
                    "\"Within one year, my modern factory in the capital will eclipse your whole studio!\" Faris declared.\n" +
                    "Ustadh Karim looked at him with quiet sorrow. \"Go in peace, my son—this door stays open whenever you need it.\"",
                "Eighteen Hard Months" to
                    "In the capital, hasty shortcuts and dishonest partners left Faris's venture bankrupt.\n" +
                    "His pride lay completely shattered.",
                "Rain in the Lane" to
                    "One rainy evening, too ashamed to knock, Faris stood outside the familiar lane just to see the warm orange glow of Karim's kiln.\n" +
                    "Suddenly, the wooden door swung wide open.",
                "Warm Shoulders" to
                    "Ustadh Karim stepped right into the rain and clasped both of Faris's shoulders warmly!\n" +
                    "\"Assalamu Alaikum, Faris! Welcome home, my son—come inside for hot sage tea!\"",
                "Not One Word of Reproach" to
                    "\"Ustadh... are you not angry with me?\" Faris whispered brokenly.\n" +
                    "\"Not a single word of reproach lives in this house,\" Karim smiled gently. \"True mercy nurtures healing, never scolding.\"",
                "A Crisp Linen Apron" to
                    "Instead of lecturing, Karim handed Faris a fresh linen apron.\n" +
                    "\"I have a delicate cracked turquoise panel waiting for steady hands. Will you help me restore it?\"",
                "Keeping the Door Open" to
                    "\"JazakAllahu khayran, Ustadh! I will work with patience and humility every day!\" Faris replied with grateful tears.\n" +
                    "Years later, Faris led the beloved studio himself—keeping that same warm door open for every struggling apprentice."
            ),
            moral = "Merciful forgiveness without reproach heals wounded pride and nurtures a nobler character.",
            vocab = listOf(
                VocabSpec("eclipse", "/ɪˈklɪps/", "verb", "to overshadow or outshine someone else's achievement", "In youthful pride, Faris boasted he would eclipse his mentor."),
                VocabSpec("reproach", "/rɪˈproʊtʃ/", "noun", "harsh blame or scolding for a past mistake", "Ustadh Karim welcomed Faris home without a single word of reproach."),
                VocabSpec("shattered", "/ˈʃætərd/", "adjective", "completely broken emotionally or physically", "Failure left his arrogance shattered, yet opened his heart to humility."),
                VocabSpec("nurtures", "/ˈnɜːrtʃərz/", "verb", "cares for and helps something good grow stronger over time", "Mercy nurtures loyalty far more deeply than harsh scolding.")
            ),
            questions = listOf(
                BookQuestion("Why had Faris originally left Ustadh Karim's workshop?", listOf("He moved for family health", "Pride made him believe he had outgrown his mentor and would overshadow him", "Karim asked him to leave", "The kiln broke"), 1, "Faris left abruptly in pride right before a major commission."),
                BookQuestion("How did Ustadh Karim treat Faris when he returned humbled after failing?", listOf("He lectured him for an hour", "He welcomed him warmly with tea and handed him a clean apron without reproach", "He closed the door", "He charged him fees"), 1, "Karim showed immediate mercy and gave Faris purposeful work without shaming him."),
                BookQuestion("How did Karim's forgiveness shape Faris's future?", listOf("He left again", "He became a humble, grateful master who kept an open door for struggling apprentices", "He stopped making tiles", "He sold the kiln"), 1, "Experiencing unmerited mercy transformed Faris into a compassionate mentor himself.")
            )
        ),
        createBook(
            level = 8, number = 6,
            title = "The Silent Benefactor of Ward Four",
            setting = "Children's Hospital",
            virtue = "Sincerity Without Fame",
            teaser = "A hospital administrator searches for the anonymous donor funding children's braces—and is stunned by the discovery.",
            chapters = listOf(
                "First Monday of the Month" to
                    "On the first Monday of the month, the billing clerk handed hospital director Dr. Lina another crisp white envelope.\n" +
                    "\"SubhanAllah—six whole years without missing a single month!\" Dr. Lina marveled.",
                "No Receipt Needed" to
                    "Inside lay exact cash for a needy child's walking braces and one brief note: 'For a child's steady steps—no receipt needed.'\n" +
                    "\"Who is this generous anonymous benefactor?\" Dr. Lina wondered. \"I would love to honor them at our gala!\"",
                "A Tiny Clue" to
                    "The clerk held the corner of the envelope near the lamp.\n" +
                    "\"Wait, Doctor—look closely! Tiny flecks of fresh pine sawdust!\"",
                "Staying Discreet" to
                    "Staying completely discreet, Dr. Lina glanced down the courtyard path.\n" +
                    "Only one person was walking back toward the basement workshop: Uncle Dawood, the hospital's humble carpenter!",
                "The Basement Workshop" to
                    "Minutes later, she knocked softly at his sawdust-scented door. \"Assalamu Alaikum, Uncle Dawood! May I speak with you privately?\"\n" +
                    "\"Wa Alaikum Assalam, Dr. Lina! Did a ward table come loose again?\" he smiled cheerfully.",
                "Cedar Spice Boxes" to
                    "When Dr. Lina gently showed him the pine-dusted envelope, Uncle Dawood blushed deeply.\n" +
                    "\"Please, Doctor—keep my secret! I carve cedar spice boxes on weekends so every extra coin helps a child walk tall.\"",
                "Forty Years of Gratitude" to
                    "\"Kind doctors helped my own little daughter walk forty years ago,\" Uncle Dawood whispered warmly.\n" +
                    "Tears shone in Dr. Lina's eyes. \"May Allah accept your pure sincerity, Uncle Dawood!\"",
                "A Solemn Promise" to
                    "\"Not a single soul at the gala will hear your name—that is my solemn promise,\" Dr. Lina smiled.\n" +
                    "From then on, whenever she passed the basement shop, she bowed her head in silent awe of the richest heart in the building."
            ),
            moral = "The purest generosity asks for neither spotlight nor applause, seeking only the quiet joy of helping others walk tall.",
            vocab = listOf(
                VocabSpec("anonymous", "/əˈnɒnɪməs/", "adjective", "done or given by someone whose name is kept secret", "An anonymous donor quietly paid for children's walking braces."),
                VocabSpec("benefactor", "/ˈbenɪfæktər/", "noun", "a person who gives money or practical help to a worthy cause", "Dr. Lina assumed the benefactor must be a wealthy business leader."),
                VocabSpec("discreet", "/dɪˈskriːt/", "adjective", "careful and respectful of privacy without drawing attention", "She remained discreet so Uncle Dawood's privacy stayed intact."),
                VocabSpec("sincerity", "/sɪnˈserəti/", "noun", "pure honesty of intention without seeking praise", "His hidden charity radiated rare sincerity.")
            ),
            questions = listOf(
                BookQuestion("What arrived at the children's hospital on the first Monday of each month?", listOf("Boxes of toys", "An anonymous envelope paying for needy children's walking braces", "Medical textbooks", "Fresh flowers"), 1, "Anonymous envelopes funded orthopedic braces for families who could not afford them."),
                BookQuestion("What tiny clue led Dr. Lina to discover the donor's identity?", listOf("A signed check", "Fine pine sawdust clinging to the corner of the envelope", "A security camera", "A phone call"), 1, "Pine sawdust linked the envelope to the hospital's basement carpenter."),
                BookQuestion("Why did Uncle Dawood fund the braces from his weekend woodworking?", listOf("He wanted an award", "In gratitude because doctors had helped his own daughter walk forty years earlier", "He had no expenses", "The director asked him"), 1, "He gave quietly out of lifelong gratitude for his daughter's recovery.")
            )
        ),
        createBook(
            level = 8, number = 7,
            title = "The Two Letters from Granada",
            setting = "Family Estate Library",
            virtue = "Honoring Parents",
            teaser = "Sorting his late mother's travel trunk, a busy doctor uncovers unsent postcards that transform how he values family time.",
            chapters = listOf(
                "Between Surgeries" to
                    "Surgeon Tariq worked tireless shifts at the city clinic, answering his mother's Friday call between operations.\n" +
                    "\"Assalamu Alaikum, habibi! The lemon tree is blooming—might you visit for tea this weekend?\"",
                "Always Next Weekend" to
                    "\"Wa Alaikum Assalam, Mama! I sent extra money for the gardener,\" Tariq said gently.\n" +
                    "\"I promise I will come next weekend right after this surgical conference!\"",
                "An Unannounced Drive" to
                    "Next Friday morning, the conference was suddenly postponed.\n" +
                    "Smiling brightly, Tariq drove home unannounced to surprise his mother!",
                "The Cedar Keepsake Box" to
                    "After joyful hugs and lunch, Tariq helped tidy her attic trunk and noticed a green-ribboned cedar box.\n" +
                    "\"Mama, what are all these pressed white lemon blossoms inside?\" he asked.",
                "Cookies in the Freezer" to
                    "His mother smiled shyly. \"Just little prayers I wrote on the Fridays you had to work, my son.\"\n" +
                    "\"And I always keep fresh almond cookies in the freezer just in case you make it.\"",
                "Uncomplaining Notes" to
                    "Tariq read her gentle, uncomplaining notes—every single page praying for his strength without one word of blame.\n" +
                    "Quiet tears filled his eyes.",
                "Nothing Replaces Presence" to
                    "Tariq wrapped his arms tightly around his mother. \"Forgive me, Mama! Money buys comfort, yet nothing replaces sitting right beside you!\"\n" +
                    "\"You are a good son, Tariq—your patients need you too,\" she patted his cheek warmly.",
                "Every Alternate Friday" to
                    "That very evening, Tariq called his clinic chief and changed his surgical schedule permanently.\n" +
                    "\"Starting this month, every alternate Friday belongs strictly to my mother under the lemon tree—InshaAllah I will never postpone love again!\""
            ),
            moral = "Honoring parents means offering our unhurried presence and affection today, not postponing love until tomorrow.",
            vocab = listOf(
                VocabSpec("tireless", "/ˈtaɪərləs/", "adjective", "working with endless energy and little rest", "Tariq worked tireless hospital shifts while postponing family visits."),
                VocabSpec("unannounced", "/ˌʌnəˈnaʊnst/", "adverb", "arriving without giving advance warning", "He drove to the coastal town unannounced on a free Friday."),
                VocabSpec("uncomplaining", "/ˌʌnkəmˈpleɪnɪŋ/", "adjective", "patiently enduring disappointment without bitterness", "Her uncomplaining notes moved him more than any lecture."),
                VocabSpec("alternate", "/ɔːlˈtɜːrnət/", "adjective", "happening every second week or taking turns regularly", "He arranged his schedule to spend every alternate Friday at home.")
            ),
            questions = listOf(
                BookQuestion("How had Tariq previously tried to show care for his mother?", listOf("By visiting weekly", "By sending generous money while repeatedly postponing visits", "By writing long letters", "By inviting her to conferences"), 1, "He provided financially but kept delaying personal visits because of work."),
                BookQuestion("What did Tariq find inside the cedar keepsake box?", listOf("Unpaid bills", "Pressed lemon blossoms and gentle, uncomplaining notes praying for him on Fridays he missed", "Old passports", "Hospital diplomas"), 1, "His mother quietly saved blossoms and warm prayers whenever he couldn't come."),
                BookQuestion("How did the discovery change Tariq's life?", listOf("He quit medicine", "He permanently adjusted his schedule to spend every alternate Friday with his mother", "He moved abroad", "He threw away the box"), 1, "He realized loving presence cannot wait and prioritized regular unhurried time with her.")
            )
        ),
        createBook(
            level = 8, number = 8,
            title = "The Cedar Violinist's Silence",
            setting = "Regional Youth Debate",
            virtue = "Restraint & Dignity",
            teaser = "When an opponent uses cheap personal mockery during a televised debate, a student wins the hall through serene grace.",
            chapters = listOf(
                "Clean Numbers" to
                    "Under bright spotlights at the national civic debate finals, seventeen-year-old Safwan presented his clean-energy figures calmly.\n" +
                    "\"As the municipal audit proves, rural solar clinics cut power costs by forty percent,\" he concluded politely.",
                "A Biting Rebuttal" to
                    "Across the stage, his polished private-school opponent had no answer for the numbers.\n" +
                    "Instead, he smirked and prepared a sharp rebuttal built purely on sarcasm.",
                "Mockery in the Spotlight" to
                    "\"Perhaps our guest from the hills should mend his patched wool jacket and polish his village accent before lecturing us!\" the opponent sneered.\n" +
                    "Shocked gasps swept across the auditorium!",
                "Refusing the Bait" to
                    "Safwan's teammate whispered furiously, \"Hit him back right now! Mock his fancy school!\"\n" +
                    "Safwan took one slow, calm breath and shook his head gently.",
                "Strength in Restraint" to
                    "\"No, brother,\" Safwan murmured quietly. \"True strength shows restraint and disarms hostility without stooping to insults.\"\n" +
                    "He walked peacefully back to the podium.",
                "Grandmother's Hands" to
                    "\"My wool jacket was mended by my grandmother's honest hands,\" Safwan smiled warmly.\n" +
                    "\"And my accent carries the mountain springs that taught me to care for clean energy. Now, may we return to serving citizens who need solar clinics?\"",
                "Thunderous Applause" to
                    "For one second the hall stood completely still—then the entire auditorium rose in thunderous applause!\n" +
                    "Even the senior judges nodded with deep admiration.",
                "A Humbled Opponent" to
                    "Backstage afterward, the rival debater walked up with bowed head. \"Assalamu Alaikum, Safwan—forgive my cheap sarcasm.\"\n" +
                    "\"Your dignified restraint taught me more about real leadership than ten trophies!\""
            ),
            moral = "Answering mockery with calm dignity disarms hostility and commands genuine respect.",
            vocab = listOf(
                VocabSpec("rebuttal", "/rɪˈbʌtəl/", "noun", "a reasoned reply that challenges an opposing argument", "Safwan's polite rebuttal relied purely on verified facts."),
                VocabSpec("sarcasm", "/ˈsɑːrkæzəm/", "noun", "sharp, mocking remarks meant to belittle someone", "The opponent resorted to sarcasm when his numbers failed."),
                VocabSpec("restraint", "/rɪˈstreɪnt/", "noun", "calm self-control that holds back anger or harsh retaliation", "Safwan's gracious restraint won the admiration of the judges."),
                VocabSpec("disarms", "/dɪsˈɑːrmz/", "verb", "removes hostility or turns away anger peacefully", "Quiet dignity disarms insults far more effectively than shouting.")
            ),
            questions = listOf(
                BookQuestion("Why did the opposing debater mock Safwan's jacket and accent?", listOf("He misread his notes", "Safwan's clean data had dismantled his policy argument", "The microphone broke", "They knew each other"), 1, "Unable to beat Safwan's facts, the rival resorted to personal mockery."),
                BookQuestion("How did Safwan respond at the microphone?", listOf("He insulted the rival's school", "He honored his grandmother's mending calmly and steered focus back to serving citizens", "He walked off stage", "He stayed silent"), 1, "Safwan answered with proud humility and brought the debate back to substance."),
                BookQuestion("What happened backstage after the debate?", listOf("The judges disqualified both", "The rival debater apologized sincerely and admired Safwan's leadership", "The trophy broke", "Safwan refused to shake hands"), 1, "Safwan's restraint moved even his opponent to apologize with respect.")
            )
        ),
        createBook(
            level = 8, number = 9,
            title = "The Counterfeit Saffron",
            setting = "Port Customs Laboratory",
            virtue = "Consumer Protection",
            teaser = "A young food chemist spots dyed corn silk disguised as premium saffron and protects hundreds of honest growers.",
            chapters = listOf(
                "Holiday Crates" to
                    "At the port customs lab, food chemist Rania lifted a jar labeled 'Grade-One Highland Saffron' and paused.\n" +
                    "\"Just stamp it cleared, Rania!\" called a clerk pointing at the tall shipping backlog.",
                "Too Bright, Too Cheap" to
                    "\"Wait a second, sir,\" Rania said thoughtfully.\n" +
                    "\"Look how unnaturally neon-red these strands look—and the price is half of any real highland harvest!\"",
                "Staying After Sunset" to
                    "\"Let me stay after sunset and run a quick warm-water infusion test,\" Rania offered.\n" +
                    "As evening fell, she dropped five strands into a clear beaker of warm water.",
                "Bleeding Red Dye" to
                    "Within three seconds, Rania gasped and called the night supervisor over!\n" +
                    "\"SubhanAllah—look! Real saffron releases soft golden amber slowly, while these strands bled harsh red industrial dye instantly!\"",
                "Dyed Corn Silk" to
                    "Checking under her microscope, Rania confirmed the truth: \"It is bleached corn silk sprayed with unsafe pigment!\"\n" +
                    "\"Two whole tons of counterfeit spice?!\" the supervisor exclaimed. \"Write the halt order immediately!\"",
                "Stopped Before Dawn" to
                    "Before sunrise, Rania's lab report stopped all two tons of counterfeit saffron from reaching a single family kitchen.\n" +
                    "The shipping broker's scam ended on the spot.",
                "A Visitor With a Basket" to
                    "Two weeks later, a smiling elderly farmer walked into the customs lobby holding a woven reed basket.\n" +
                    "\"Assalamu Alaikum, Chemist Rania! I represent our highland saffron cooperative.\"",
                "Honest Harvests" to
                    "\"For two years cheap fakes undercut our farmers until we nearly lost our fields,\" he beamed warmly. \"Because you checked that crate, our pure harvest sold at a fair price!\"\n" +
                    "\"Wa Alaikum Assalam, Uncle! Alhamdulillah—protecting honest families and growers is why I love this lab!\""
            ),
            moral = "Conscientious care in hidden inspections guards public health and defends honest laborers from deceit.",
            vocab = listOf(
                VocabSpec("backlog", "/ˈbæklɒɡ/", "noun", "a pile-up of unfinished work waiting to be processed", "Holiday shipping created a heavy inspection backlog at the port."),
                VocabSpec("infusion", "/ɪnˈfjuːʒən/", "noun", "liquid obtained by steeping herbs or spices in warm water", "A warm-water infusion immediately exposed the artificial dye."),
                VocabSpec("counterfeit", "/ˈkaʊntərfɪt/", "adjective", "fake and deliberately made to imitate something genuine", "Two tons of counterfeit saffron were stopped at customs."),
                VocabSpec("undercut", "/ˌʌndərˈkʌt/", "verb", "to sell something unfairly cheaply so honest competitors suffer", "Fake spices had undercut authentic mountain growers for two years.")
            ),
            questions = listOf(
                BookQuestion("What first made Rania suspicious of the saffron shipment?", listOf("The crates were wet", "The strands looked overly vivid and the price was unrealistically low", "The label was torn", "It smelled of mint"), 1, "Both the unnaturally bright color and bargain price raised her alert."),
                BookQuestion("What did the warm-water test prove?", listOf("The saffron was pure", "The strands were dyed corn silk bleeding unsafe artificial pigment", "The water was too cold", "It was cinnamon"), 1, "Unlike real saffron, the fake strands instantly bled harsh red dye."),
                BookQuestion("Who benefited besides local families from Rania's inspection?", listOf("The shipping broker", "Honest highland saffron farmers who had been undercut by fakes", "A paint factory", "Airport staff"), 1, "Stopping the counterfeit load protected both consumers and honest mountain farmers.")
            )
        ),
        createBook(
            level = 8, number = 10,
            title = "The Well-Kept Key",
            setting = "Historic Waqf Bookstore",
            virtue = "Faithful Guardianship",
            teaser = "When a city developer tries to close an old endowment bookstore, a quiet librarian produces an astonishing century-old charter.",
            chapters = listOf(
                "Notice on the Cedar Door" to
                    "One frosty morning outside Dar Al-Ilm, the century-old endowment reading room, worried students crowded around a fresh legal notice.\n" +
                    "\"Ustadh Salim, look!\" cried a medical student.",
                "Threat of Boutiques" to
                    "\"A real estate developer claims no surviving charter protects our free library—he wants to turn it into luxury boutiques!\"\n" +
                    "Seventy-year-old custodian Ustadh Salim smiled peacefully and tapped his polished brass key.",
                "Wait Ten Minutes" to
                    "\"Do not despair, my children,\" Ustadh Salim said calmly. \"Step inside and give me ten minutes.\"\n" +
                    "He walked straight to the spotless cedar archive cabinet he had dusted and oiled for forty-two years.",
                "Drawer Four" to
                    "Sliding open Drawer Four, Ustadh Salim lifted out a linen-wrapped parchment stamped with the embossed 1924 city seal.\n" +
                    "\"SubhanAllah—it looks completely pristine!\" gasped the student.",
                "Faithful Daily Care" to
                    "\"Every deed and ledger has stayed dry and ordered here since my very first morning,\" Ustadh Salim smiled gently.\n" +
                    "\"Come—let us carry this straight to the municipal court!\"",
                "Inside the Courtroom" to
                    "The judge unrolled the pristine 1924 charter and read every line with visible respect.\n" +
                    "\"This endowment dedicates Dar Al-Ilm in perpetual public trust exclusively for free scholarship!\"",
                "Upheld Forever" to
                    "\"Commercial conversion is forbidden forever—the charter is upheld!\" the judge ruled firmly.\n" +
                    "Cheers echoed outside beneath the stone arches!",
                "Ready for the Storm" to
                    "\"Ustadh Salim, how did you keep fragile paper safe through forty-two years and floods?!\" asked a beaming student.\n" +
                    "\"My children,\" he chuckled warmly, \"when you guard a trust with love every ordinary day, it stands unshakable when the storm arrives!\""
            ),
            moral = "Faithful daily stewardship of knowledge and public trusts preserves blessings for generations yet unborn.",
            vocab = listOf(
                VocabSpec("endowment", "/ɪnˈdaʊmənt/", "noun", "property or funds dedicated permanently to public charity or education", "The historic endowment funded free textbooks for neighborhood students."),
                VocabSpec("pristine", "/ˈprɪstiːn/", "adjective", "kept in spotless, original, undamaged condition", "Decades of careful storage kept the 1924 charter pristine."),
                VocabSpec("perpetual", "/pərˈpetʃuəl/", "adjective", "continuing forever without an expiration date", "The founder placed the reading room in perpetual public trust."),
                VocabSpec("upheld", "/ʌpˈheld/", "verb", "officially confirmed and protected a lawful rule or right", "The judge warmly upheld the century-old educational charter.")
            ),
            questions = listOf(
                BookQuestion("Why did the developer think he could convert Dar Al-Ilm into luxury shops?", listOf("The building was empty", "He claimed no surviving legal charter protected its public educational use", "Ustadh Salim agreed to sell", "Books were no longer read"), 1, "He assumed the original 1924 endowment paperwork had been lost over the decades."),
                BookQuestion("How was Ustadh Salim able to find the 1924 charter in ten minutes?", listOf("He guessed where it was", "He had kept the archive spotless, dry, and neatly organized for forty-two years", "A student mailed it", "It hung on the front door"), 1, "His lifelong faithful care kept every document preserved and instantly retrievable."),
                BookQuestion("What did the court rule after reviewing the pristine charter?", listOf("The shops could open upstairs", "The endowment was upheld forever for free public education", "The books had to move", "A new vote was needed"), 1, "The judge confirmed the building remained dedicated permanently to free learning.")
            )
        )
    )
}
