package com.example.data

import com.example.model.BookQuestion
import com.example.model.GradedBook

object BookCatalogLevels9To10 {
    val books: List<GradedBook> = level9Books() + level10Books()

    private fun level9Books(): List<GradedBook> = listOf(
        createBook(
            level = 9, number = 1,
            title = "The Judge's Unsealed Witness",
            setting = "Provincial Appeals Chamber",
            virtue = "Impartial Justice",
            teaser = "A newly appointed magistrate discovers the key land-boundary dispute before his bench involves his own childhood benefactor.",
            chapters = listOf(
                "The Water Dossier" to
                    "Known across the province for scrupulous fairness, Judge Hassan opened a complex hillside water-rights file.\n" +
                    "A wealthy orchard owner wanted to fence off a mountain spring used by nomadic herders.",
                "A Familiar Signature" to
                    "Turning to the plaintiff's signature, Hassan froze in shock.\n" +
                    "\"SubhanAllah... Hajj Mansur?!\" he whispered to his clerk. \"He paid my university tuition twenty years ago!\"",
                "Tuesday's Docket" to
                    "\"Should I schedule the hearing for Tuesday morning, Your Honor?\" asked the clerk.\n" +
                    "\"Wait until morning,\" Hassan replied quietly. \"I need time to examine my own conscience first.\"",
                "An Evening Visitor" to
                    "That evening, a smooth intermediary knocked at Hassan's courtyard gate.\n" +
                    "\"Assalamu Alaikum, Judge Hassan! Surely a favorable ruling for Hajj Mansur simply repays an old debt of gratitude?\"",
                "Gratitude and Justice" to
                    "\"Wa Alaikum Assalam,\" Hassan answered calmly, guarding his oath of impartiality.\n" +
                    "\"Gratitude is repaid from my own pocket and service—never from the water rights of poor herders.\"",
                "The 1890 Registry" to
                    "At dawn, Hassan pulled an aged volume from the public vault: the original 1890 communal water registry.\n" +
                    "Its inked pages clearly guaranteed shared spring access to the herders.",
                "Stepping Aside" to
                    "Hassan signed a formal notice at his desk. \"Clerk, I have recused myself from this bench.\"\n" +
                    "\"Please enter the 1890 communal registry directly into the public record so the independent panel sees every fact.\"",
                "The Panel's Ruling" to
                    "Two days later, the independent panel swiftly upheld the herders' shared access to the mountain spring.\n" +
                    "Expecting painful estrangement, Hassan felt his heart tighten when Hajj Mansur knocked at his porch on Friday.",
                "A Mentor's Embrace" to
                    "\"Assalamu Alaikum, Hajj Mansur...\" Hassan began softly—only for his elderly mentor to wrap him in a proud embrace!\n" +
                    "\"Wa Alaikum Assalam, my noble student! My estate manager filed that claim without showing me the 1890 registry! Seeing your scrupulous impartiality is the finest return on tuition I could ever receive!\""
            ),
            moral = "True loyalty to a mentor honors their highest principles by keeping justice completely free from personal favoritism.",
            vocab = listOf(
                VocabSpec("scrupulous", "/ˈskruːpjʊləs/", "adjective", "extremely careful, honest, and attentive to moral rightness", "Judge Hassan was renowned for scrupulous impartiality."),
                VocabSpec("impartiality", "/ɪmˌpɑːrʃiˈæləti/", "noun", "treating every side equally without favoritism or prejudice", "Public trust rests upon a judge's absolute impartiality."),
                VocabSpec("recused", "/rɪˈkjuːzd/", "verb", "formally stepped aside from judging a case due to personal ties", "He recused himself rather than risk even the appearance of bias."),
                VocabSpec("estrangement", "/ɪˈstreɪndʒmənt/", "noun", "a sad separation or loss of closeness between former friends", "Honesty prevented lasting guilt and healed any risk of estrangement.")
            ),
            questions = listOf(
                BookQuestion("Why did the water-rights case create a deep personal dilemma for Judge Hassan?", listOf("He lived near the spring", "The wealthy plaintiff was Hajj Mansur, who had funded Hassan's university education", "The paperwork was written in Latin", "He disliked herders"), 1, "Hassan owed profound personal gratitude to Hajj Mansur yet owed impartial justice to the public."),
                BookQuestion("How did Judge Hassan resolve the conflict of interest?", listOf("He ruled secretly for Mansur", "He formally recused himself and ensured the original 1890 communal registry entered the record", "He dismissed the case", "He moved cities"), 1, "He stepped aside to preserve impartiality while ensuring the historical truth was transparent."),
                BookQuestion("How did Hajj Mansur react after the herders kept access to the spring?", listOf("He ended their friendship", "He embraced Hassan proudly, admitting his manager had filed the claim without the old registry", "He appealed again", "He left the province"), 1, "Mansur was proud that his former student placed justice above personal favoritism.")
            )
        ),
        createBook(
            level = 9, number = 2,
            title = "The Chronometer of Cordoba",
            setting = "Museum Conservation Wing",
            virtue = "Intellectual Honesty",
            teaser = "An ambitious historian realizes his career-making translation of an Andalusian astrolabe contains a decisive error—the night before publication.",
            chapters = listOf(
                "Four Years of Study" to
                    "For four long years, historian Dr. Adil had spent every evening deciphering faint engravings on a medieval brass water-clock.\n" +
                    "Tomorrow morning, his celebrated book would launch before three hundred international scholars.",
                "A Midnight Knock" to
                    "His central thesis claimed the rare timepiece had been commissioned for a royal Cordoban palace.\n" +
                    "At midnight, graduate researcher Nadia knocked urgently at his study door.",
                "Fresh X-Ray Scans" to
                    "\"Assalamu Alaikum, Dr. Adil!\" Nadia spoke breathlessly.\n" +
                    "\"Our high-resolution x-ray scans of the inner brass gear just finished—you must see this right now!\"",
                "Beneath the Patina" to
                    "Dr. Adil leaned close to the glowing screen showing the hidden rim beneath centuries of green patina.\n" +
                    "Suddenly his breath caught. \"SubhanAllah... look at that crisp signature!\"",
                "An Astronomer of Fez" to
                    "\"It was NOT built in a Cordoban palace, Doctor,\" Nadia whispered softly.\n" +
                    "\"The maker was a humble female astronomer serving a charitable hospital in Fez!\"",
                "A Quiet Temptation" to
                    "\"If I ignore this late scan until after tomorrow's launch, my thesis and my fame stay untouched,\" Dr. Adil murmured.\n" +
                    "For ten long seconds, the lamp ticked quietly on his desk.",
                "Halting the Press" to
                    "Then Dr. Adil shook his head firmly. \"No, Nadia! Classical scholars crossed out their own pages the instant clearer truth appeared.\"\n" +
                    "\"Call the printer at dawn and halt the press!\"",
                "Before Three Hundred Scholars" to
                    "Next morning, Dr. Adil stepped onto the stage and projected the bright x-ray signature across the giant screen.\n" +
                    "\"Assalamu Alaikum, colleagues! Last night, clearer evidence overturned my thesis—this clock belongs to an overlooked astronomer of Fez!\"",
                "Standing Applause" to
                    "Bracing for cold silence, Dr. Adil instead heard thunderous standing applause as senior historians hailed his fearless honesty.\n" +
                    "Thanks to his truthfulness, the humble astronomer of Fez finally received her rightful chapter across textbooks worldwide."
            ),
            moral = "A true seeker of knowledge loves truth more than personal reputation and rejoices when clearer evidence corrects them.",
            vocab = listOf(
                VocabSpec("deciphering", "/dɪˈsaɪfərɪŋ/", "verb", "carefully working out the meaning of faint, ancient, or difficult writing", "He spent four years deciphering the worn brass inscriptions."),
                VocabSpec("patina", "/pəˈtiːnə/", "noun", "a thin surface layer formed on aged bronze or brass over centuries", "X-ray imaging revealed clean letters hidden beneath centuries of patina."),
                VocabSpec("thesis", "/ˈθiːsɪs/", "noun", "a central scholarly argument or claim supported by evidence", "New evidence overturned his original thesis overnight."),
                VocabSpec("hailed", "/heɪld/", "verb", "publicly praised with enthusiasm and deep respect", "Fellow scholars hailed his fearless commitment to historical accuracy.")
            ),
            questions = listOf(
                BookQuestion("What did the x-ray scan reveal beneath the clock's patina?", listOf("A royal seal of Cordoba", "A hidden inscription identifying a modest female astronomer at a charitable hospital in Fez", "Modern repairs", "Missing gears"), 1, "The hidden colophon disproved the palace theory and credited an overlooked astronomer in Fez."),
                BookQuestion("What temptation did Dr. Adil face the night before the launch?", listOf("Selling the clock", "Ignoring the scan to protect his book launch and prestige", "Blaming the graduate student", "Canceling his career"), 1, "He could have quietly suppressed the late scan to avoid admitting his thesis was wrong."),
                BookQuestion("How did the scholarly audience respond to Dr. Adil's public correction?", listOf("They walked out", "They applauded his intellectual honesty and celebrated the newly credited astronomer", "They canceled his funding", "They ignored the scan"), 1, "His truthfulness elevated both his scholarly honor and the true historical maker.")
            )
        ),
        createBook(
            level = 9, number = 3,
            title = "The Quarantined Harbor",
            setting = "Coastal Quarantine Clinic",
            virtue = "Selfless Service",
            teaser = "When a fever strikes an incoming cargo ship, a young physician volunteers aboard while uncovering why the crew fell ill.",
            chapters = listOf(
                "The Yellow Pennant" to
                    "Beyond the stone harbor breakwater, a grain freighter dropped anchor flying the yellow quarantine pennant.\n" +
                    "Half its crew lay burning with sudden fever.",
                "Panic on the Pier" to
                    "\"Tow that plagued ship back into open sea immediately!\" shouted panicked port brokers along the wooden pier.\n" +
                    "Not a single boatman wanted to approach the hull.",
                "Stepping Forward" to
                    "Young physician Dr. Bilal stepped forward holding his clean satchel.\n" +
                    "\"Assalamu Alaikum, brothers! Leaving sick mariners without water violates human mercy. Row me aboard with sterile linens and masks—Bismillah!\"",
                "Care in the Cabins" to
                    "Climbing aboard, Dr. Bilal calmly bathed fevered foreheads, distributed clean drinking water, and disinfected every bunk.\n" +
                    "His gentle composure steadied the frightened crew right away.",
                "Systematic Questions" to
                    "Once every sailor rested hydrated, Dr. Bilal opened his clipboard in the galley for systematic questioning.\n" +
                    "He listed what every crew member ate, drank, and touched over the past three days.",
                "Two Healthy Mechanics" to
                    "\"Wait a moment, Captain!\" Dr. Bilal pointed excitedly at his chart.\n" +
                    "\"Why are your two engine-room mechanics completely healthy when everyone else fell ill?\"",
                "Water Tank Two" to
                    "\"Because those two only drink boiled tea from sealed glass jugs, Doctor!\" the cook answered quickly.\n" +
                    "\"Everyone else drank straight from Water Tank Two!\"",
                "Not a Plague" to
                    "\"Alhamdulillah!\" Dr. Bilal exclaimed. \"This is NOT a contagious epidemic—let us sample Tank Two!\"\n" +
                    "Lab testing swiftly confirmed coastal ballast seepage inside the tank.",
                "The Clinic Maxim" to
                    "Within forty-eight hours of sterile hydration and medicine, every sailor recovered and the grain reached city bakeries.\n" +
                    "Grateful port workers carved Bilal's quiet maxim above the clinic door: 'Mercy guided by cleanliness and careful inquiry conquers fear.'"
            ),
            moral = "Courageous compassion paired with hygiene and calm investigation turns fear into healing.",
            vocab = listOf(
                VocabSpec("pennant", "/ˈpenənt/", "noun", "a long narrow signal flag flown on a ship's mast", "The freighter hoisted the yellow quarantine pennant outside the harbor."),
                VocabSpec("sterile", "/ˈsteraɪl/", "adjective", "completely free from germs and infectious bacteria", "Dr. Bilal packed sterile bandages and clean rehydration salts."),
                VocabSpec("systematic", "/ˌsɪstəˈmætɪk/", "adjective", "organized, methodical, and step-by-step", "His systematic questioning uncovered the exact contaminated water tank."),
                VocabSpec("maxim", "/ˈmæksɪm/", "noun", "a concise, memorable saying expressing a wise guiding truth", "The clinic inscribed his quiet maxim above the intake desk.")
            ),
            questions = listOf(
                BookQuestion("What panicked demand did port brokers make about the sick freighter?", listOf("To burn the grain", "To tow the ship back to sea without fresh supplies", "To arrest the captain", "To close the bakery"), 1, "Fear of plague led brokers to demand pushing the ship away."),
                BookQuestion("How did Dr. Bilal realize the illness was NOT a contagious epidemic?", listOf("The captain guessed", "Two sailors who drank only boiled tea stayed completely healthy while Tank Two drinkers fell ill", "The fever vanished in an hour", "Only the cook was sick"), 1, "Careful observation proved contaminated drinking water in Tank Two was the sole source."),
                BookQuestion("What happened once Tank Two was isolated and clean treatment given?", listOf("The crew recovered in forty-eight hours and the grain reached city bakeries safely", "The ship sank", "Half the city closed", "Bilal resigned"), 0, "Mercy and calm hygiene saved both the mariners and the city's food supply.")
            )
        ),
        createBook(
            level = 9, number = 4,
            title = "The Unspoken Inheritance",
            setting = "Notary Chambers",
            virtue = "Fairness in Inheritance",
            teaser = "When a wealthy merchant leaves an ambiguous side letter, his eldest son protects his younger sisters' rightful shares.",
            chapters = listOf(
                "The Oak Corridor" to
                    "Before the estate reading for late textile merchant Hajj Rashid, an adviser pulled eldest son Salman aside.\n" +
                    "\"Listen closely, Salman—I found an old ambiguous licensing transfer in the files.\"",
                "A Clever Suggestion" to
                    "\"Technically, the profitable main warehouse is listed solely under your personal name,\" the adviser whispered.\n" +
                    "\"Keep it outside the estate before dividing the smaller bank accounts with your three sisters!\"",
                "Looking at the Wall" to
                    "Salman paused and looked up at the framed Qur'anic verse hanging inside his late father's study.\n" +
                    "His father had lived every day by strict fairness.",
                "Refusing Loopholes" to
                    "\"Never,\" Salman answered firmly. \"Our faith forbids us to devour a relative's rightful share through clever legal loopholes.\"\n" +
                    "\"You worked longest in that warehouse—you could legally keep every brick!\" the adviser pressed.",
                "Lawful Yet Unfair" to
                    "\"What is lawful on paper yet unfair to my sisters is poison to my soul,\" Salman replied calmly.\n" +
                    "Without hesitating, he walked straight back to the notary's oak table.",
                "Sharing Every Brick" to
                    "\"Assalamu Alaikum, everyone!\" Salman announced clearly before his sisters and the notary.\n" +
                    "\"Please list the entire main warehouse inside our shared family estate so every sister and brother receives their exact rightful share!\"",
                "Signed in Peace" to
                    "Warm relief filled the room as all four siblings signed the fair division in peaceful unity.\n" +
                    "Not a single harsh word clouded their father's memory.",
                "The Sealed Safe" to
                    "Two days later, the notary unlocked Hajj Rashid's private safe and read his sealed blessing aloud:\n" +
                    "\"'Years ago I put the warehouse license in Salman's name solely for port paperwork, trusting my eldest son to guard his sisters' shares.'\"",
                "Unanimous Trust" to
                    "Tears filled the sisters' eyes as they embraced their brother. \"You honored Father's deepest trust!\"\n" +
                    "Right then, all four siblings unanimously elected Salman managing director of the family company!"
            ),
            moral = "Refusing clever loopholes to protect family rights preserves brotherhood and invites lasting blessing.",
            vocab = listOf(
                VocabSpec("ambiguous", "/æmˈbɪɡjuəs/", "adjective", "unclear or open to more than one interpretation", "The adviser tried to exploit an ambiguous licensing transfer."),
                VocabSpec("loopholes", "/ˈluːphoʊlz/", "noun", "technical gaps in rules used to escape fair moral obligations", "Salman refused to use legal loopholes to diminish his sisters' shares."),
                VocabSpec("devour", "/dɪˈvaʊər/", "verb", "to consume greedily or unjustly take away what belongs to others", "A noble heir refuses to devour a relative's rightful inheritance."),
                VocabSpec("unanimously", "/juːˈnænɪməsli/", "adverb", "with complete agreement from every single person involved", "Grateful for his honor, his siblings unanimously elected him director.")
            ),
            questions = listOf(
                BookQuestion("What unfair shortcut did the business adviser suggest to Salman?", listOf("To sell the building cheaply", "To keep the valuable warehouse solely in his name outside the family inheritance", "To delay the notary meeting", "To move the business abroad"), 1, "The adviser urged Salman to exploit an old licensing transfer to exclude his siblings."),
                BookQuestion("Why did Salman reject the loophole?", listOf("He disliked warehouses", "He honored fair inheritance principles and refused to take his sisters' rightful shares", "The building was empty", "The notary refused"), 1, "Salman valued his conscience and family justice over selfish enrichment."),
                BookQuestion("What did Hajj Rashid's private letter in the safe later reveal?", listOf("The warehouse was rented", "Rashid had only used Salman's name for export licensing, trusting him to share it fairly with his sisters", "The adviser owned half", "A hidden debt existed"), 1, "The father's sealed note confirmed Salman had fulfilled his father's deepest trust.")
            )
        ),
        createBook(
            level = 9, number = 5,
            title = "The Silent Translator",
            setting = "International Relief Port",
            virtue = "Protecting the Vulnerable",
            teaser = "During emergency aid distribution, a volunteer interpreter notices a subtle translation error threatening to cut off an entire mountain district.",
            chapters = listOf(
                "Midnight at the Port" to
                    "Inside the bustling earthquake relief logistics hub, linguistics volunteer Yasmine packed her bag at midnight.\n" +
                    "\"Your shift ended two hours ago, Yasmine—go rest!\" yawned a tired coordinator.",
                "One Last Glance" to
                    "Glancing at a printed dispatch sheet on the desk, Yasmine suddenly stopped.\n" +
                    "\"Wait just one minute!\" she called out sharply, tapping a column.",
                "Two Merged Valleys" to
                    "\"Look at this line—someone merged Upper Wadi-Safar and Lower Safar into ONE district because their names look similar!\" Yasmine said.\n" +
                    "\"Are you sure they are separate places?\" the clerk blinked.",
                "Half an Allocation" to
                    "\"Positive!\" Yasmine explained urgently. \"This mistake cut Upper Wadi-Safar's winter tent and water allocation right in half!\"\n" +
                    "\"And snow is forecast to block the high mountain pass before sunrise!\"",
                "The Topographic Map" to
                    "Yasmine unrolled a crisp topographic map showing the high ridge separating the two valleys.\n" +
                    "\"Ninety families live up there—we cannot wait until morning!\"",
                "Running Through the Rain" to
                    "Clutching her map and dialect notes, Yasmine hurried through the rain straight into the relief hangar.\n" +
                    "\"Assalamu Alaikum, Director! Forgive the midnight interruption—please look at this ridge!\"",
                "Convoy Four" to
                    "Studying Yasmine's topographic map, the director gasped in gratitude. \"Wa Alaikum Assalam! Thank you for catching that!\"\n" +
                    "\"Radio Convoy Four immediately—load full winter tents and water purifiers for Upper Wadi-Safar!\"",
                "Before the Snow" to
                    "An hour before heavy snow sealed the high road, the second supply convoy rolled safely into Upper Wadi-Safar.\n" +
                    "Warm lanterns welcomed the trucks into the village square.",
                "An Embroidered Shawl" to
                    "Weeks later, a hand-embroidered shawl arrived at the port with a note from the village elder:\n" +
                    "\"'JazakAllahu khayran to the attentive voice who became our winter lifeline!'\""
            ),
            moral = "Attentive care in quiet behind-the-scenes work can become a lifeline for distant families.",
            vocab = listOf(
                VocabSpec("logistics", "/ləˈdʒɪstɪks/", "noun", "the detailed planning and coordination of moving supplies and aid", "Relief logistics required flawless accuracy under tight deadlines."),
                VocabSpec("allocation", "/ˌæləˈkeɪʃən/", "noun", "an amount of supplies or resources officially assigned to a group", "A naming error had accidentally cut the upper district's tent allocation in half."),
                VocabSpec("topographic", "/ˌtɒpəˈɡræfɪk/", "adjective", "showing the exact hills, valleys, and elevation of a region", "Yasmine used a topographic map to show the two distinct valleys."),
                VocabSpec("lifeline", "/ˈlaɪflaɪn/", "noun", "vital support that rescues people in serious danger", "Her late-night proofreading became a winter lifeline for the mountain district.")
            ),
            questions = listOf(
                BookQuestion("What dangerous clerical error did Yasmine spot at midnight?", listOf("Broken tents", "Two separate mountain villages had been merged on the list, halving their winter aid", "Missing fuel", "A wrong flight date"), 1, "Similar valley names caused a rushed clerk to cut Upper Wadi-Safar's allocation in half."),
                BookQuestion("What did Yasmine do even though her shift had ended hours earlier?", listOf("She left a note for next week", "She brought a topographic map straight to the relief director to correct the convoy immediately", "She went home to sleep", "She blamed the clerk"), 1, "She stayed late and clearly proved the distinction before snow blocked the pass."),
                BookQuestion("Why was correcting the list that night so urgent?", listOf("Snow was about to seal the mountain road", "The port was closing permanently", "The tents expired", "The helicopters were leaving the country"), 0, "A second convoy reached Upper Wadi-Safar just before winter snow closed the road.")
            )
        ),
        createBook(
            level = 9, number = 6,
            title = "The Wellspring of Patience",
            setting = "Desert Solar Desalination Plant",
            virtue = "Perseverance",
            teaser = "After six failed filter prototypes, an engineer resists falsifying test metrics and discovers a breakthrough in simple sand geometry.",
            chapters = listOf(
                "Crust of White Salt" to
                    "Inside the arid coastal workshop, environmental engineer Dawud stared grimly at his solar desalination unit.\n" +
                    "For the sixth straight trial, white sea salt had crusted the mesh completely shut.",
                "Ten Days to Review" to
                    "\"Dawud, funding review is ten days away!\" urged his anxious partner.\n" +
                    "\"Run Trial Seven with slightly diluted tap water so our graphs look smooth—we can fix the clogging later!\"",
                "Switching Off the Pump" to
                    "Dawud switched off the pump firmly.\n" +
                    "\"Never! Faking tests with diluted water betrays science and fourteen thirsty villages waiting for clean water.\"",
                "Honest Failure" to
                    "\"Then we risk losing our lab!\" his partner sighed.\n" +
                    "\"Better an honest failure than a deceptive success,\" Dawud answered calmly.",
                "Friday by the Shore" to
                    "Seeking quiet clarity after Friday prayers, Dawud walked along the windswept limestone shore.\n" +
                    "He knelt beside a sun-warmed tidal pool watching waves retreat.",
                "Stepped Shell Ridges" to
                    "Suddenly Dawud gasped aloud! \"SubhanAllah—look at those natural stepped shell ridges!\"\n" +
                    "Heavy salty brine was sliding cleanly off the sloped stone steps before a single crust could form!",
                "Back to the Workbench" to
                    "Hurrying back to the workshop, Dawud removed the expensive synthetic mesh.\n" +
                    "In its place, he shaped a simple stepped gravity-drip baffle modeled right on the coastal shells!",
                "Two Hundred Hours" to
                    "On funding review day, the visiting panel inspected the real ocean-water gauge in awe.\n" +
                    "\"Two hundred consecutive hours on raw seawater with ZERO salt clogging?!\" exclaimed the lead engineer.",
                "Clean Water for Fourteen Villages" to
                    "\"MashaAllah, Dawud—how did you solve what giant labs struggled with?!\" the panel asked.\n" +
                    "\"By refusing shortcuts and patiently studying Allah's design along the shore,\" Dawud smiled—winning clean water for fourteen arid villages!"
            ),
            moral = "Refusing shortcuts and observing creation with patience leads to genuine solutions that truly serve humanity.",
            vocab = listOf(
                VocabSpec("arid", "/ˈærɪd/", "adjective", "extremely dry with very little rainfall", "Arid coastal villages urgently needed affordable clean water."),
                VocabSpec("diluted", "/daɪˈluːtɪd/", "adjective", "made weaker by adding plain water to lower salt or strength", "Dawud rejected the dishonest proposal to test with diluted water."),
                VocabSpec("brine", "/braɪn/", "noun", "very salty water left behind after fresh water evaporates", "The stepped baffle let heavy brine drain smoothly without crusting."),
                VocabSpec("consecutive", "/kənˈsekjʊtɪv/", "adjective", "following one after another continuously without interruption", "The new unit operated cleanly for two hundred consecutive hours.")
            ),
            questions = listOf(
                BookQuestion("What dishonest shortcut did Dawud's partner suggest before the funding review?", listOf("To buy a rival's unit", "To test the filter with diluted tap water so the charts looked better", "To cancel the review", "To hide the lab"), 1, "The partner wanted to fake better results rather than face honest seawater testing."),
                BookQuestion("Where did Dawud find inspiration for his seventh prototype?", listOf("In a luxury resort", "By observing how layered coastal limestone and shells drained tidal pools naturally", "In an old patent", "From an investor"), 1, "Walking along the coast showed him a natural stepped drainage geometry."),
                BookQuestion("What happened during the real seawater test on review day?", listOf("It clogged in two hours", "It ran smoothly for two hundred consecutive hours without clogging", "The sun never shone", "The investors left"), 1, "Honest perseverance produced a real breakthrough serving fourteen villages.")
            )
        ),
        createBook(
            level = 9, number = 7,
            title = "The Forgiven Rival",
            setting = "Historic Spice Guild",
            virtue = "Magnanimity",
            teaser = "When a former competitor who tried to ruin his bakery faces foreclosure, a baker quietly buys out the mortgage to save his family.",
            chapters = listOf(
                "Five Years Earlier" to
                    "Five years ago, rival baker Nadir had spread false rumors about Yusuf's flour that nearly closed Yusuf's little shop.\n" +
                    "Patiently, Yusuf rebuilt through pure ingredients and honest weights.",
                "An Overextended Chain" to
                    "Meanwhile, Nadir's overextended chain of shops had collapsed under heavy debt.\n" +
                    "One chilly November morning, a friend burst into Yusuf's bakery waving a public auction flyer.",
                "Poetic Justice?" to
                    "\"Ha! Poetic justice, Yusuf!\" his friend laughed.\n" +
                    "\"Nadir's last shop—and the apartment upstairs where his elderly mother and children live—gets auctioned at noon!\"",
                "A Quiet Heart" to
                    "Yusuf did not smile for even one second.\n" +
                    "\"Wait—his elderly mother and little children will lose their roof right before winter?\" Yusuf asked softly.",
                "Rising Above Vengeance" to
                    "\"Come on, Yusuf—he nearly ruined you five years ago!\" his friend protested.\n" +
                    "\"Vengeance only shrinks the heart, brother,\" Yusuf replied gently, unlocking his savings box.",
                "Walking to the Hall" to
                    "\"True magnanimity lifts a fallen rival when he has nowhere left to turn,\" Yusuf said.\n" +
                    "\"Please watch the oven—I am walking to the auction hall.\"",
                "The Interest-Free Lease" to
                    "Through an impartial notary, Yusuf quietly bought out the building's debt.\n" +
                    "He sent Nadir a fair, interest-free lease so his family kept their home while repaying at their own pace.",
                "Knocking Before Dawn" to
                    "Weeks later, Nadir learned who had rescued them and knocked at Yusuf's bakery before dawn with streaming tears.\n" +
                    "\"Assalamu Alaikum, Yusuf... after all the enmity I showed you, you sheltered my mother and children? Forgive me!\"",
                "Two Aprons at the Oven" to
                    "\"Wa Alaikum Assalam, Nadir! Yesterday is gone,\" Yusuf smiled warmly, handing him a clean flour apron.\n" +
                    "\"Let us bake warm morning rolls together for the neighborhood schoolboys this winter!\""
            ),
            moral = "Magnanimity repays past injury with mercy, transforming bitter enmity into lasting brotherhood.",
            vocab = listOf(
                VocabSpec("overextended", "/ˌoʊvərɪkˈstendɪd/", "adjective", "having taken on more debt or expansion than one can safely manage", "Nadir's overextended business collapsed under heavy debt."),
                VocabSpec("vengeance", "/ˈvendʒəns/", "noun", "revenge or punishment inflicted in return for a past wrong", "Yusuf chose mercy over the bitter pleasure of vengeance."),
                VocabSpec("magnanimity", "/ˌmæɡnəˈnɪməti/", "noun", "lofty generosity and forgiveness toward a former rival", "Yusuf's quiet magnanimity melted years of rivalry."),
                VocabSpec("enmity", "/ˈenməti/", "noun", "deep-seated hostility or bitterness between opponents", "Kindness turned long enmity into sincere friendship.")
            ),
            questions = listOf(
                BookQuestion("How had Nadir wronged Yusuf five years earlier?", listOf("He stole Yusuf's oven", "He spread false rumors about Yusuf's flour purity", "He broke Yusuf's window", "He hired Yusuf's son"), 1, "Nadir had spread unfair rumors that nearly ruined Yusuf's bakery."),
                BookQuestion("What did Yusuf do when Nadir's family home faced auction?", listOf("He celebrated with friends", "He quietly bought the debt and offered Nadir an interest-free lease so his family could stay", "He turned it into a warehouse", "He ignored the notice"), 1, "Rising above vengeance, Yusuf sheltered Nadir's elderly mother and children."),
                BookQuestion("How did Nadir respond after discovering who had saved his home?", listOf("He moved away silently", "He came at dawn to seek forgiveness and partnered with Yusuf to feed local schoolboys", "He started new rumors", "He refused the lease"), 1, "Yusuf's magnanimity transformed enmity into shared community service.")
            )
        ),
        createBook(
            level = 9, number = 8,
            title = "The Uncut Cypress",
            setting = "Hillside Housing Development",
            virtue = "Mercy to Creation",
            teaser = "An urban planner redesigns an entire eco-housing blueprint at personal expense to spare a 300-year-old nesting cypress.",
            chapters = listOf(
                "The Red Ribbon" to
                    "Walking the sunlit hillside planned for family townhouses, architect Iman stopped beneath a towering cypress.\n" +
                    "A bright red ribbon was tied around its trunk, marking the three-hundred-year-old tree for felling.",
                "Looking Up" to
                    "\"Foreman! Wait—look up through my binoculars!\" Iman called urgently.\n" +
                    "\"There are three active white stork nests woven right in that crown!\"",
                "Forty-Eight Hours" to
                    "\"Those storks have returned here for village children for generations,\" Iman said.\n" +
                    "\"Sorry, Engineer,\" the foreman sighed. \"Bulldozers roll in forty-eight hours unless the town gets a redrawn street and drainage blueprint.\"",
                "A Bold Promise" to
                    "\"Forty-eight hours? Then I will redraw every single pipe and curb myself—at zero extra cost to the town!\" Iman declared.\n" +
                    "The foreman blinked in surprise and agreed to wait.",
                "Two Sleepless Nights" to
                    "\"Iman, that is two sleepless nights of drafting just to save one tree!\" worried her assistant.\n" +
                    "\"Not just a tree—a living sanctuary!\" Iman smiled, brewing fresh mint tea beside her compasses.",
                "Curving the Road" to
                    "Hour after hour, Iman recalculated water slopes, curbs, and footpaths.\n" +
                    "By Monday dawn, her new blueprint curved the road gracefully around the ancient trunk into a shaded circular pocket park!",
                "Stone Benches and Shade" to
                    "She added stone benches, wild rosemary borders, and a cool public drinking fountain right beneath the wide green branches.\n" +
                    "Carrying the rolled plans, she walked straight into the town council chamber.",
                "Every Hand Raised" to
                    "When Iman unrolled her curved sanctuary design, elderly residents wiped away happy tears.\n" +
                    "\"All in favor of Architect Iman's curved park?\" asked the chairperson—and every single hand rose unanimously!",
                "Wings Over the Square" to
                    "Even the lead builder grinned: \"Honestly, Iman, that shaded cypress circle will cool every townhouse all summer long!\"\n" +
                    "Every spring since, white storks wheel peacefully above laughing children reading beneath the uncut tree."
            ),
            moral = "Respecting the creatures and trees that share our land turns ordinary construction into a sanctuary of mercy.",
            vocab = listOf(
                VocabSpec("felling", "/ˈfelɪŋ/", "noun", "the act of cutting down a tree", "A red ribbon marked the ancient cypress for felling."),
                VocabSpec("blueprint", "/ˈbluːprɪnt/", "noun", "a detailed architectural drawing and plan for building", "Iman reworked the entire housing blueprint over two nights."),
                VocabSpec("unanimously", "/juːˈnænɪməsli/", "adverb", "agreed upon by every single member without opposition", "The council voted unanimously to save the nesting tree."),
                VocabSpec("sanctuary", "/ˈsæŋktʃuəri/", "noun", "a safe, peaceful haven for people or wildlife", "The curved pocket park became a peaceful sanctuary for families and storks.")
            ),
            questions = listOf(
                BookQuestion("Why did architect Iman want to save the eastern cypress tree?", listOf("It belonged to her family", "It was three hundred years old and held three active stork nests loved by local children", "It blocked sunlight", "It was made of rare metal"), 1, "Iman spotted nesting storks in the ancient tree and refused to destroy their home."),
                BookQuestion("What sacrifice did Iman make to spare the tree?", listOf("She paused the whole town", "She worked two straight nights redrawing roads and drainage without charging extra fees", "She bought a crane", "She moved the nests"), 1, "She redesigned the entire access curve and drainage herself within forty-eight hours."),
                BookQuestion("How did the curved pocket park benefit the new neighborhood?", listOf("It added natural shade, cooler summer air, and a beloved gathering square", "It reduced the number of houses in half", "It increased traffic", "It delayed spring"), 0, "Saving the tree created a cool, welcoming heart for the entire community.")
            )
        ),
        createBook(
            level = 9, number = 9,
            title = "The Whisper in the Margins",
            setting = "Heritage Restoration Lab",
            virtue = "Honoring Ancestors",
            teaser = "Cleaning soot from a historic mosque library beam reveals a humble carpenter's prayer that rewrites a famous city chronicle.",
            chapters = listOf(
                "High on the Scaffolding" to
                    "High on the wooden scaffolding of the four-hundred-year-old study hall, historian Dr. Miriam brushed dark lamp soot off the central cedar keystone beam.\n" +
                    "Suddenly her brush stopped—and she gasped!",
                "Angled Light" to
                    "\"Tariq! Bring the angled raking lamp up here right away!\" Miriam called down to her student.\n" +
                    "\"There is crisp Arabic calligraphy carved along the upper edge where nobody on the floor could ever see it!\"",
                "Not the Governor" to
                    "\"Wait—does it praise the famous wealthy governor from the guidebooks?\" Tariq asked excitedly as he climbed up.\n" +
                    "\"Look closer, Tariq,\" Miriam whispered softly.",
                "Transcribing the Words" to
                    "Carefully, Miriam transcribed every graceful letter into her notebook under the bright beam.\n" +
                    "Her voice grew deeply moved as she read the translation aloud.",
                "Carved in Silence" to
                    "\"'Carved in silence by poor mason Ibrahim and three orphan apprentices—not for earthly praise, but so seekers of beneficial knowledge may sit beneath safe shade.'\"\n" +
                    "Both scholars stood quiet in awe.",
                "The Copper Tube" to
                    "\"SubhanAllah—look inside this tiny carved notch!\" Tariq exclaimed.\n" +
                    "Gently, he slid out a sealed little copper tube hidden beside the timber.",
                "Wages Before Sunset" to
                    "Unrolling the spotless parchment inside, they found a complete mason's wage ledger.\n" +
                    "Every single stonecutter and apprentice had received full, fair pay before sunset every single day!",
                "A Plaque at Floor Level" to
                    "\"Let us leave Mason Ibrahim's high carving completely untouched,\" Miriam smiled warmly.\n" +
                    "\"And let us place a crystal-clear plaque down at floor level so visiting children learn his story too!\"",
                "Pure Intention" to
                    "On reopening day, a young girl read the plaque aloud and asked, \"Why did Mason Ibrahim carve where nobody could see?\"\n" +
                    "\"Because pure intention never chases applause, sweetheart,\" Miriam smiled. \"Honest labor for Allah's pleasure shelters generations silently!\""
            ),
            moral = "Work crafted with pure intention and fair wages endures in blessing long after earthly applause vanishes.",
            vocab = listOf(
                VocabSpec("keystone", "/ˈkiːstoʊn/", "noun", "the central wedge-shaped stone or beam locking an arch together", "Hidden calligraphy rested along the highest keystone beam."),
                VocabSpec("transcribed", "/trænˈskraɪbd/", "verb", "copied spoken words or old inscriptions accurately into written text", "Miriam carefully transcribed every letter under angled light."),
                VocabSpec("beneficial", "/ˌbenɪˈfɪʃəl/", "adjective", "producing lasting good, wisdom, or practical help", "The hall was built to shelter seekers of beneficial knowledge."),
                VocabSpec("intention", "/ɪnˈtenʃən/", "noun", "the sincere inner purpose behind an action", "Pure intention gives humble craftsmanship timeless nobility.")
            ),
            questions = listOf(
                BookQuestion("What did Dr. Miriam find while cleaning soot from the highest keystone beam?", listOf("Gold coins", "Hidden calligraphy carved by poor mason Ibrahim and his orphan apprentices", "A crack in the roof", "The governor's portrait"), 1, "A humble inscription revealed the unnamed artisans who built the dome sincerely."),
                BookQuestion("What was inside the small copper tube near the carving?", listOf("A map", "A wage ledger proving every worker had been paid fairly before sunset each day", "Keys to the cellar", "Dry herbs"), 1, "The spotless ledger documented fair, prompt payment to every craftsman."),
                BookQuestion("Why had mason Ibrahim carved his note high where visitors could not see it?", listOf("He ran out of space below", "He worked with sincere intention for lasting benefit rather than earthly praise", "It was a mistake", "The governor hid it"), 1, "He sought sincere reward and safe shade for students rather than public fame.")
            )
        ),
        createBook(
            level = 9, number = 10,
            title = "The Last Lantern of the Pass",
            setting = "Highland Mountain Clinic",
            virtue = "Steadfastness",
            teaser = "A retired country doctor thinks nobody remembers his forty years of quiet house calls—until a snowstorm proves otherwise.",
            chapters = listOf(
                "Latching the Bag" to
                    "At seventy-two, highland doctor Dr. Saleh latched his worn leather bag inside the small clinic he had served for forty steadfast years.\n" +
                    "Thick white snowflakes began tapping softly against the windowpanes.",
                "A Quiet Doubt" to
                    "\"All the young families move down to the bright metropolis, Amin,\" Saleh sighed softly to his old nurse.\n" +
                    "\"Sometimes I wonder whether forty quiet winters on this ridge left any trace at all.\"",
                "Wait and See" to
                    "Amin smiled warmly as he folded clean gauze on the counter.\n" +
                    "\"Just wait and see, Doctor. Hearts remember kindness longer than you think.\"",
                "Darkness on the Pass" to
                    "At dusk, an early blizzard snapped the highland power lines, plunging the valley into dark stillness.\n" +
                    "Dr. Saleh lit a lone kerosene lamp and smiled sadly. \"Looks like the snow canceled our little farewell tea.\"",
                "Lights on the Trails" to
                    "Ten minutes later, Saleh leaned close to the frosted glass and gasped!\n" +
                    "\"Amin—come look! Dozens of warm bobbing lanterns are climbing all three snowy mountain trails toward our porch!\"",
                "Knocks at the Porch" to
                    "Moments later, stamping off snow, over a hundred smiling neighbors filled the timber clinic by candlelight!\n" +
                    "Grandmothers carried steaming pots of lentil broth and hot ginger tea.",
                "Familiar Faces" to
                    "\"Assalamu Alaikum, Dr. Saleh!\" laughed a tall civil engineer. \"You stayed awake all night curing my fever when I was five!\"\n" +
                    "One after another, grown children he had healed clasped his hands warmly.",
                "Three Young Doctors" to
                    "Then three newly graduated physicians stepped forward holding a framed parchment.\n" +
                    "\"Because of your steadfast love for these hills, Dr. Saleh, the three of us formed a permanent medical rotation—your clinic will stay open forever!\"",
                "A Flame That Never Goes Out" to
                    "Tears of overflowing gratitude rolled down Dr. Saleh's cheeks.\n" +
                    "\"Alhamdulillah!\" he whispered, looking around the lantern-lit room. \"My little lantern on the pass will never go out!\""
            ),
            moral = "Steadfast service to ordinary neighbors plants seeds of love that blossom across generations.",
            vocab = listOf(
                VocabSpec("metropolis", "/məˈtrɒpəlɪs/", "noun", "a very large, busy major city", "Many younger families had moved down to the bustling metropolis."),
                VocabSpec("bobbing", "/ˈbɒbɪŋ/", "verb", "moving gently up and down rhythmically", "Warm bobbing lanterns climbed steadily through the snowfall."),
                VocabSpec("steadfast", "/ˈstedfæst/", "adjective", "firm, loyal, and unwavering through decades of duty", "His steadfast devotion inspired a new generation of mountain doctors."),
                VocabSpec("rotation", "/roʊˈteɪʃən/", "noun", "a regular shared schedule where people take turns fulfilling a duty", "Three young physicians organized a permanent clinic rotation.")
            ),
            questions = listOf(
                BookQuestion("What quiet doubt did Dr. Saleh feel as he retired at seventy-two?", listOf("He forgot medicine", "He wondered whether forty quiet years in the small ridge clinic had left a lasting mark", "He disliked snow", "He lost his bag"), 1, "Seeing youth move to the city, he wondered if his quiet decades mattered."),
                BookQuestion("What happened after the blizzard cut the power on his farewell night?", listOf("Everyone stayed home", "Over a hundred grateful villagers hiked up the snowy trails carrying lanterns to honor him", "The clinic roof leaked", "A bus arrived"), 1, "Neighbors braved the snowstorm by lantern light to gather around their beloved doctor."),
                BookQuestion("What extraordinary gift did three newly graduated doctors present to Dr. Saleh?", listOf("A gold watch", "A permanent pledge to rotate shifts so his highland clinic stays open forever", "A ticket abroad", "A new car"), 1, "Inspired by his example, three young doctors vowed to carry his clinic forward.")
            )
        )
    )

    private fun level10Books(): List<GradedBook> = listOf(
        createBook(
            level = 10, number = 1,
            title = "The Scribe of Kairouan",
            setting = "Ancient Manuscript House",
            virtue = "Precision & Integrity",
            teaser = "A master calligrapher discovers a subtle copying error in a prized medical treatise and walks thirty miles to recall every distributed copy.",
            chapters = listOf(
                "Checking the Master Copy" to
                    "In Kairouan's quiet House of Wisdom, master scribe Abdur-Rahman reviewed his master copy of a newly dispatched herbal eye-salve compendium.\n" +
                    "At folio ninety, his hand froze and his face turned pale.",
                "One Tiny Dot" to
                    "\"SubhanAllah! Fetch my sandals immediately, Tariq!\" Abdur-Rahman called to his apprentice.\n" +
                    "\"One misplaced diacritic mark turned a gentle soothing herb into a burning astringent root!\"",
                "Twelve Copies Gone" to
                    "\"And twelve traveling physicians carried copies out of the city three days ago!\" Abdur-Rahman said urgently.\n" +
                    "Tariq gasped. \"Three days ago?! They are miles down the caravan road by now!\"",
                "The Apprentice's Plea" to
                    "\"Wait, Master!\" Tariq pleaded. \"Skilled physicians will surely spot the context!\"\n" +
                    "\"Chasing twelve travelers across the desert will tarnish your spotless name for flawlessness!\"",
                "Eyesight Above Praise" to
                    "Abdur-Rahman strapped on his brass ink-case firmly.\n" +
                    "\"A single child losing eyesight outweighs a thousand years of earthly praise, Tariq! Pack twelve clean correction slips!\"",
                "Into the Dust" to
                    "\"Bismillah!\" Abdur-Rahman stepped onto the sunlit caravan road under a blazing sky.\n" +
                    "At the first village inn and the second oasis well, he caught eleven physicians and corrected every single page by hand.",
                "Thirty Miles South" to
                    "Footsore and dusty thirty miles out, Abdur-Rahman reached the third oasis inn at dusk.\n" +
                    "Hurrying into the courtyard, he saw the twelfth physician measuring dried roots into a mortar for a little boy!",
                "Just in Time" to
                    "\"Assalamu Alaikum, Doctor—stop! Please check folio ninety!\" Abdur-Rahman panted, holding out the crisp correction slip.\n" +
                    "\"I misplaced one diacritic dot—that root is harshly astringent!\"",
                "Tears of Awe" to
                    "The physician lowered his pestle and stared in stunned gratitude.\n" +
                    "\"Wa Alaikum Assalam! You walked thirty miles across the sand to save one child's eyes?! That humility is the true pinnacle of scholarship!\"",
                "The Correction Seal" to
                    "Abdur-Rahman stamped his tiny correction seal neatly in the margin and blessed the little boy.\n" +
                    "Ever after, scholars across the Maghreb treasured manuscripts bearing that small correction seal above every other book."
            ),
            moral = "Courageously hunting down our own errors to protect others is the pinnacle of scholarly honor.",
            vocab = listOf(
                VocabSpec("compendium", "/kəmˈpendiəm/", "noun", "a comprehensive, carefully organized collection of expert knowledge", "He transcribed a renowned medical compendium on herbal healing."),
                VocabSpec("diacritic", "/ˌdaɪəˈkrɪtɪk/", "noun", "a tiny mark placed above or below a letter that changes its sound or meaning", "One misplaced diacritic altered the name of a medicinal plant."),
                VocabSpec("astringent", "/əˈstrɪndʒənt/", "adjective", "sharp, harsh, and stinging to delicate skin or eyes", "The misread dot could have substituted a harsh astringent root."),
                VocabSpec("pinnacle", "/ˈpɪnəkəl/", "noun", "the highest and noblest point of achievement or character", "Correcting one's own mistake openly is the pinnacle of integrity.")
            ),
            questions = listOf(
                BookQuestion("What alarming mistake did Abdur-Rahman spot three days after sending out twelve books?", listOf("A torn leather cover", "A single misplaced diacritic changed a gentle eye herb into a harsh astringent root", "Missing page numbers", "Wrong author name"), 1, "One tiny dot altered a medical recipe in a way that could harm a patient's eyes."),
                BookQuestion("Why did Abdur-Rahman reject his apprentice's advice to stay silent?", listOf("He wanted exercise", "He valued a single patient's eyesight far above his own reputation for perfection", "He forgot the physicians' names", "The books were unpaid"), 1, "He placed human safety completely ahead of pride."),
                BookQuestion("How did the scholarly world view Abdur-Rahman afterward?", listOf("They stopped buying his books", "They prized his correction seal above all others as proof of fearless honesty", "They fined him", "They closed the library"), 1, "His humility made his seal the most trusted guarantee of integrity across the region.")
            )
        ),
        createBook(
            level = 10, number = 2,
            title = "The Governor's Two Candles",
            setting = "Provincial Treasury",
            virtue = "Public Accountability",
            teaser = "A visiting envoy puzzles over why a righteous provincial governor blows out one wax candle and lights another the instant their conversation turns personal.",
            chapters = listOf(
                "Arrival at Dusk" to
                    "Arriving after sunset to inspect the prosperous mountain province, Envoy Tariq stepped into Governor Umar ibn Mansur's modest whitewashed office.\n" +
                    "A single tall beeswax candle lit the simple oak desk.",
                "A Warm Greeting" to
                    "\"Assalamu Alaikum, Governor Umar!\" Envoy Tariq greeted warmly.\n" +
                    "\"The capital sent me to learn how your treasury ended famine without raising a single tax.\"",
                "Opening the Ledgers" to
                    "\"Wa Alaikum Assalam, Envoy! Sit beside this ledger,\" Governor Umar smiled.\n" +
                    "\"Let us review every bridge repair and every widow's stipends down to the last copper dirham.\"",
                "Spotless Accounts" to
                    "For a full hour, they checked granary receipts, canal repairs, and student stipends.\n" +
                    "Every single line balanced to perfection.",
                "Closing the Books" to
                    "Closing the final leather ledger, Envoy Tariq leaned back and smiled like an old friend.\n" +
                    "\"Now that official business is done, dear brother—how are your elderly mother and children faring this winter?\"",
                "A Sudden Pause" to
                    "Before answering a single syllable, Governor Umar raised two fingers and gently snuffed out the tall beeswax candle!\n" +
                    "The office fell into soft twilight.",
                "Striking the Flint" to
                    "Reaching into his personal desk drawer, Governor Umar pulled out a stubby little tallow candle and struck a spark of flint.\n" +
                    "A modest new flame flickered to life between them.",
                "An Astonished Envoy" to
                    "\"Forgive my curiosity, Governor!\" Envoy Tariq blinked in surprise.\n" +
                    "\"Why did you extinguish one candle only to light another right in the middle of our sentence?\"",
                "Two Different Waxes" to
                    "Governor Umar smiled peacefully. \"The first candle was bought from the public treasury—its light is lawful only for the citizens' affairs.\"\n" +
                    "\"The instant we chat about my private family, I must burn wax bought from my own modest wages!\"",
                "The Dawn Report" to
                    "Deeply humbled, Envoy Tariq wrote one famous sentence in his dawn report to the capital:\n" +
                    "\"'I have found the bedrock of this province's abundance—its governor guards a single drop of public wax as fiercely as a vault of gold!'\""
            ),
            moral = "Scrupulous separation between public trust and private benefit is the bedrock of righteous leadership.",
            vocab = listOf(
                VocabSpec("envoy", "/ˈenvɔɪ/", "noun", "an official representative sent on a diplomatic or inspection mission", "The capital dispatched Envoy Tariq to audit the thriving province."),
                VocabSpec("stipends", "/ˈstaɪpendz/", "noun", "regular modest payments supporting students, widows, or public servants", "Every widow's stipend was recorded transparently in the ledger."),
                VocabSpec("snuffed", "/snʌft/", "verb", "extinguished a candle flame cleanly with fingers or a cap", "He promptly snuffed out the treasury candle before private talk began."),
                VocabSpec("bedrock", "/ˈbedrɒk/", "noun", "the solid, unshakable foundation on which everything rests", "Scrupulous honesty is the bedrock of lasting civic prosperity.")
            ),
            questions = listOf(
                BookQuestion("Why did Governor Umar extinguish the first candle before answering about his family?", listOf("The room was too bright", "The first candle belonged to the public treasury and could only be used for official civic work", "The wick ran out", "He disliked beeswax"), 1, "He refused to burn even a drop of publicly funded wax for personal conversation."),
                BookQuestion("What did the governor light instead for private conversation?", listOf("An oil chandelier", "A small personal candle purchased from his own modest earnings", "A lantern from the street", "Nothing at all"), 1, "He lit his own privately bought tallow candle the instant official work ended."),
                BookQuestion("What conclusion did Envoy Tariq report to the capital?", listOf("The governor needed more candles", "The province prospered because its leader guarded public funds down to a single drop of wax", "Taxes should increase", "The ledgers were incomplete"), 1, "Tariq recognized that microscopic integrity in leadership produces widespread public blessing.")
            )
        ),
        createBook(
            level = 10, number = 3,
            title = "The Cistern Beneath the Courtyard",
            setting = "Historic Desert Citadel",
            virtue = "Foresight & Cleanliness",
            teaser = "During a three-year regional drought, a small hillside town survives effortlessly thanks to an ancient hygiene covenant.",
            chapters = listOf(
                "Thirty Dry Months" to
                    "Surveying four drought-stricken districts, hydrologist Dr. Rami stepped into the sparkling limestone lanes of Al-Safa.\n" +
                    "To his amazement, silver olive leaves shimmered beside clear stone fountains!",
                "A Striking Paradox" to
                    "\"Assalamu Alaikum, Hajj Salim! Please solve this remarkable paradox for me!\" Dr. Rami smiled.\n" +
                    "\"Every town around you ran out of potable water after thirty months of scant rain—yet your gardens are green!\"",
                "Look Up First" to
                    "\"Wa Alaikum Assalam, Doctor!\" the elderly caretaker chuckled warmly.\n" +
                    "\"Before looking down at our wells, come climb up and look at our rooftops!\"",
                "Lime-Washed Terraces" to
                    "Standing on a bright rooftop terrace, Hajj Salim tapped the spotless white floor.\n" +
                    "\"By our century-old town covenant, every household lime-washes its roof sparkling clean before autumn's first shower!\"",
                "Sand and Charcoal" to
                    "\"Follow the gutter down here,\" Hajj Salim pointed.\n" +
                    "\"Even scant showers pass through layered sand-and-charcoal settling boxes straight into vaulted underground cisterns!\"",
                "Zero Litter" to
                    "\"And not a single speck of litter is allowed anywhere near our channels,\" Hajj Salim added proudly.\n" +
                    "\"SubhanAllah—here, cleanliness is never merely cosmetic; it is literally survival!\" Dr. Rami whispered in awe.",
                "Testing the Cistern" to
                    "Lowering a clean glass jar into the cool courtyard cistern, Dr. Rami dipped his digital purity meter inside.\n" +
                    "His eyes widened as the reading settled.",
                "Zero Electricity" to
                    "\"This potable water rivals a million-dollar treatment plant—using zero electricity!\" Dr. Rami exclaimed.\n" +
                    "\"Your ancestors built a masterpiece of foresight and hygiene!\"",
                "Sharing the Blueprint" to
                    "\"Would your town council allow neighboring dry districts to copy your filters?\" Rami asked eagerly.\n" +
                    "\"Allow them?!\" Hajj Salim beamed warmly.",
                "Twenty Districts Taught Free" to
                    "\"Send twenty districts here next week, Doctor!\" Hajj Salim smiled.\n" +
                    "\"Our masons will teach every single town our lime-wash and charcoal plans free of charge, InshaAllah!\""
            ),
            moral = "Disciplined personal and civic cleanliness is an act of wisdom that safeguards life across generations.",
            vocab = listOf(
                VocabSpec("potable", "/ˈpoʊtəbəl/", "adjective", "clean and completely safe for human drinking", "Al-Safa preserved potable rainwater through three dry years."),
                VocabSpec("scant", "/skænt/", "adjective", "very small in amount or barely sufficient", "Even scant autumn showers were captured cleanly without waste."),
                VocabSpec("cosmetic", "/kɒzˈmetɪk/", "adjective", "concerned only with surface appearance rather than deep usefulness", "Here, spotless rooftops were vital for survival rather than merely cosmetic."),
                VocabSpec("paradox", "/ˈpærədɒks/", "noun", "a surprising situation that seems contradictory at first glance", "A lush hillside amid severe drought presented a striking paradox.")
            ),
            questions = listOf(
                BookQuestion("What puzzled hydrologist Dr. Rami about the town of Al-Safa?", listOf("Its buildings were made of glass", "It maintained clean drinking water and green gardens despite thirty months of severe drought", "It had a giant river", "Nobody lived there"), 1, "While surrounding towns ran dry, Al-Safa remained clean, hydrated, and green."),
                BookQuestion("How did Al-Safa keep its rainwater cisterns pure without electricity?", listOf("Through chemical tablets", "By lime-washing roofs every autumn, filtering through sand and charcoal, and keeping streets spotless", "By boiling the cisterns", "By importing bottled water"), 1, "Generations of civic cleanliness and natural filtration kept their underground reservoirs pure."),
                BookQuestion("What did the people of Al-Safa do with their water-harvesting methods?", listOf("They patented and hid them", "They generously taught twenty neighboring districts to adopt the clean system", "They sold water at high prices", "They closed the cisterns"), 1, "They shared their wisdom freely to help neighboring communities endure future droughts.")
            )
        ),
        createBook(
            level = 10, number = 4,
            title = "The Witness Who Refused to Embellish",
            setting = "Maritime Arbitration Court",
            virtue = "Unvarnished Truth",
            teaser = "Even a tiny exaggeration would win a shipwrecked sailor huge damages—yet his refusal to bend a single detail uncovers the real culprit.",
            chapters = listOf(
                "Outside the Courtroom" to
                    "Outside the maritime arbitration court, twelve shipwrecked sailors waited anxiously for their unpaid wages.\n" +
                    "Insurers were withholding compensation while alleging careless navigation near Cape Silver.",
                "A Whispered Suggestion" to
                    "A slick lawyer pulled veteran helmsman Idris into an empty corner.\n" +
                    "\"Listen, Idris—just tell the judge the harbor beacon stayed pitch-black for ten full minutes before we struck the shoals!\"",
                "Easy Money?" to
                    "\"One tiny exaggeration guarantees full pay for all twelve families!\" the lawyer whispered.\n" +
                    "Idris looked straight into the lawyer's eyes and shook his head calmly.",
                "Thirty Seconds Only" to
                    "\"No, counselor,\" Idris answered steadily.\n" +
                    "\"The harbor light did NOT go black for ten minutes—it flickered dimly for exactly thirty seconds.\"",
                "Refusing a Lie" to
                    "\"Think of your children's bread! Who will notice nine minutes in a dark gale?!\" the lawyer groaned.\n" +
                    "\"Allah knows—and I will never buy one loaf of bread for my children with a fabricated sentence!\" Idris declared firmly.",
                "Taking the Stand" to
                    "\"Call Helmsman Idris!\" announced the bailiff from the courtroom doors.\n" +
                    "With steady steps and a clear conscience, Idris walked up to the witness stand.",
                "Unvarnished Facts" to
                    "Under oath, Idris gave his plain, unvarnished account:\n" +
                    "\"At 11:42 p.m., the Cape Silver beacon did not black out—it flickered dimly for thirty rhythmic seconds.\"",
                "A Sudden Cry" to
                    "Instantly, the senior harbor engineer leaped up from the gallery! \"Your Honor—stop the hearing!\"\n" +
                    "Every head in the courtroom turned toward him in amazement.",
                "The Generator Fault" to
                    "\"A rhythmic thirty-second dim flicker is the EXACT failure signature of our unmaintained generator circuit—NOT crew error!\" the engineer exclaimed.\n" +
                    "\"Had the witness claimed a ten-minute blackout, our automated logs would have disproved him completely!\"",
                "Full Restitution" to
                    "Because Idris spoke the exact, unvarnished truth, every single sailor won full restitution.\n" +
                    "And that very week, harbor crews permanently repaired the faulty coastal beacon for every future ship!"
            ),
            moral = "Refusing even a convenient exaggeration honors truth—and often reveals the exact detail that secures real justice.",
            vocab = listOf(
                VocabSpec("alleging", "/əˈledʒɪŋ/", "verb", "claiming formally without yet proving that someone did wrong", "Insurers withheld pay while alleging crew carelessness."),
                VocabSpec("fabricated", "/ˈfæbrɪkeɪtɪd/", "adjective", "invented falsely to deceive others", "Idris refused to win compensation through a fabricated detail."),
                VocabSpec("unvarnished", "/ʌnˈvɑːrnɪʃt/", "adjective", "plain, direct, and completely honest without exaggeration", "His unvarnished account matched the engineering fault exactly."),
                VocabSpec("restitution", "/ˌrestɪˈtjuːʃən/", "noun", "fair repayment or restoration for a wrongful loss", "Every sailor received full restitution for their lost livelihood.")
            ),
            questions = listOf(
                BookQuestion("What small lie did the lawyer urge helmsman Idris to tell?", listOf("That the ship never sailed", "That the harbor beacon went completely dark for ten minutes instead of flickering for thirty seconds", "That the sea was calm", "That another ship hit them"), 1, "The lawyer wanted a slight exaggeration to make the compensation case seem easier."),
                BookQuestion("Why would telling that 'helpful' lie actually have ruined the sailors' case?", listOf("Nobody listened to Idris", "Automated logs would have disproved a ten-minute blackout, whereas the true thirty-second flicker matched a real generator fault", "The lawyer forgot the date", "The beacon was brand new"), 1, "Idris's exact truth pointed straight to the real mechanical failure in the harbor generator."),
                BookQuestion("What double victory resulted from Idris's unvarnished honesty?", listOf("The sailors received full restitution and the faulty harbor beacon was permanently repaired", "Only Idris was paid", "The lawyer won an award", "The harbor closed"), 0, "Honesty restored the crews' livelihoods and made the coast safer for future ships.")
            )
        ),
        createBook(
            level = 10, number = 5,
            title = "The Physician's Unpaid Debt",
            setting = "Teaching Hospital Grand Rounds",
            virtue = "Gratitude & Humility",
            teaser = "A world-famous surgeon pauses an international awards ceremony to honor an illiterate village midwife sitting quietly in the back row.",
            chapters = listOf(
                "Glittering Chandeliers" to
                    "Under glittering chandeliers at the international medical congress, diplomats and medical dignitaries filled the marble auditorium.\n" +
                    "Warm applause welcomed renowned pediatric surgeon Dr. Zainab to receive the lifetime gold medal for neonatal care.",
                "A Whispered Question" to
                    "\"Which famed European teaching hospital shaped your remarkable skill, Dr. Zainab?\" whispered the smiling conference chair.\n" +
                    "Dr. Zainab smiled gently and stepped to the wooden lectern.",
                "Setting Notes Aside" to
                    "Instead of reading her printed speech, Dr. Zainab set the pages down and looked all the way to the rear balcony.\n" +
                    "A quiet hush spread across the front rows.",
                "A Cotton Shawl" to
                    "\"Assalamu Alaikum, esteemed dignitaries!\" Dr. Zainab spoke warmly into the microphone.\n" +
                    "\"Before speaking of universities, please turn and honor my very first teacher in medicine—Khalti Halima, sitting quietly in that cotton shawl at the back!\"",
                "Shy Blushes" to
                    "Soft spotlights turned gently toward an elderly village woman smiling shyly.\n" +
                    "\"Oh, Zainab, habibti—no need to spotlight an old woman who never saw a schoolroom!\" Khalti Halima whispered.",
                "Forty Winters Ago" to
                    "\"Forty winters ago during a blinding mountain snowstorm,\" Dr. Zainab recounted with glistening eyes,\n" +
                    "\"Khalti Halima walked four miles through freezing sleet to reach my mother's cottage!\"",
                "Boiled Clean Linen" to
                    "\"With zero fancy machines, she boiled every linen cloth meticulously and saved infant Zainab's life!\"\n" +
                    "Not a single person in the hall stirred.",
                "The Silver Bracelet" to
                    "\"And twelve years later, when my family could not afford schoolbooks,\" Dr. Zainab continued softly,\n" +
                    "\"Khalti Halima sold her own wedding silver bracelet so I could buy my first science textbooks!\"",
                "Walking Down the Aisle" to
                    "Stepping down from the stage, Dr. Zainab walked the entire marble aisle straight to the back row.\n" +
                    "Gently, she lifted the heavy gold medal over Khalti Halima's neck and kissed her weathered hand.",
                "Three Hundred Standing" to
                    "\"Every baby saved in my neonatal clinics is your harvest, Auntie!\" Dr. Zainab smiled through joyful tears.\n" +
                    "Three hundred of the world's finest physicians rose to their feet in tearful, thunderous applause."
            ),
            moral = "True greatness never forgets the humble hands that sacrificed quietly to lift us when we were small.",
            vocab = listOf(
                VocabSpec("neonatal", "/ˌniːoʊˈneɪtəl/", "adjective", "relating to the medical care of newborn infants", "Dr. Zainab pioneered clean neonatal clinics across remote villages."),
                VocabSpec("dignitaries", "/ˈdɪɡnɪteriz/", "noun", "important officials or respected leaders attending a formal event", "Ambassadors and medical dignitaries filled the front rows."),
                VocabSpec("lectern", "/ˈlektərn/", "noun", "a tall slanted stand holding a speaker's notes onstage", "She set aside her prepared notes at the wooden lectern."),
                VocabSpec("meticulously", "/məˈtɪkjʊləsli/", "adverb", "with extreme care, thoroughness, and precision", "Khalti Halima boiled and sterilized every cloth meticulously.")
            ),
            questions = listOf(
                BookQuestion("Who did the dignitaries expect Dr. Zainab to credit in her acceptance speech?", listOf("A famous European teaching hospital", "A mountain midwife", "Her neighbors", "A bookshop"), 0, "The audience assumed a famous international university had shaped her success."),
                BookQuestion("How had Khalti Halima helped Zainab twice in her childhood?", listOf("She drove her to school", "She saved infant Zainab during a snowstorm and later sold her silver bracelet to buy Zainab's science books", "She built a hospital", "She taught her French"), 1, "Halima saved her life at birth with spotless care and later sacrificed her bracelet for Zainab's education."),
                BookQuestion("What moving gesture did Dr. Zainab perform at the ceremony?", listOf("She mailed a thank-you card", "She walked to the back row and placed her lifetime gold medal around Khalti Halima's neck", "She declined the award", "She spoke for only one second"), 1, "She honored the humble woman publicly before three hundred applauding physicians.")
            )
        ),
        createBook(
            level = 10, number = 6,
            title = "The Pact of the Two Orchards",
            setting = "Borderland River Valley",
            virtue = "Peacemaking",
            teaser = "After decades of bitter feud between two neighboring villages over a grazing meadow, two grandmothers end the division through one unexpected invitation.",
            chapters = listOf(
                "Forty Silent Years" to
                    "For forty long years, an inherited grazing dispute kept Upper Dar and Lower Dar divided across their narrow stone footbridge.\n" +
                    "Neighbors on opposite banks rarely spoke or traded.",
                "A Cruel April Frost" to
                    "One spring morning, a sudden late frost blackened every almond blossom in Lower Dar.\n" +
                    "Meanwhile, Upper Dar's sheltered southern hills escaped completely untouched.",
                "Forty Loaves of Bread" to
                    "In Upper Dar, young Rami watched his grandmother kneading huge mounds of dough before dawn.\n" +
                    "\"Grandmother, why are you baking forty loaves of warm anise bread?\" he asked.",
                "Pride Cannot Feed Families" to
                    "\"Because our neighbors across the river just lost their crop, my boy,\" elder Umm Kareem answered firmly.\n" +
                    "\"Old pride has no right to starve living families!\"",
                "Across the Silent Bridge" to
                    "Carrying steaming baskets of warm bread and jars of olives, Umm Kareem walked calmly across the stone footbridge.\n" +
                    "Both riverbanks fell completely silent watching her cross.",
                "Knocking at the Courtyard" to
                    "Umm Kareem knocked gently at the wooden gate of Lower Dar's respected matriarch, Umm Tariq.\n" +
                    "\"Assalamu Alaikum, Sister Umm Tariq!\" she greeted softly.",
                "Melting Forty Years of Ice" to
                    "\"Our southern slope was spared the frost—please share our bread and harvest until your trees bloom again!\" Umm Kareem smiled.\n" +
                    "Tears filled Umm Tariq's eyes. \"Wa Alaikum Assalam! Step inside—forty years of ice just melted with one greeting of peace!\"",
                "Mint Tea at Noon" to
                    "Over fragrant mint tea that afternoon, both wise grandmothers invited elders from opposite sides of the river.\n" +
                    "Quietly, everyone took seats around the same courtyard carpet.",
                "Letting Go of Grievances" to
                    "\"Listen well, children!\" Umm Tariq declared warmly.\n" +
                    "\"Old grievances from dead pride hold zero claim over our grandchildren!\"",
                "Rebuilding the Parapet" to
                    "\"Let us rebuild our bridge's crumbling stone parapet together before autumn!\" Umm Kareem smiled.\n" +
                    "By harvest season, shared Friday market stalls and children's laughter bridged both banks in joyful unity!"
            ),
            moral = "One courageous step of generosity across a divide can thaw decades of inherited bitterness.",
            vocab = listOf(
                VocabSpec("inherited", "/ɪnˈherɪtɪd/", "adjective", "passed down automatically from older generations without fresh reason", "Children had grown up carrying an inherited suspicion across the river."),
                VocabSpec("matriarch", "/ˈmeɪtriɑːrk/", "noun", "a deeply respected elder woman who guides a family or community", "Umm Tariq was honored as Lower Dar's wisest matriarch."),
                VocabSpec("grievances", "/ˈɡriːvənsɪz/", "noun", "old complaints or resentments over past wrongs", "The two grandmothers refused to pass old grievances to their grandchildren."),
                VocabSpec("parapet", "/ˈpærəpɪt/", "noun", "a low protective stone wall running along the edge of a bridge", "Both villages repaired the bridge's stone parapet side by side.")
            ),
            questions = listOf(
                BookQuestion("Why had the stone footbridge stood nearly unused for forty years?", listOf("It had collapsed", "An old grazing dispute had hardened into generational suspicion between the two villages", "The river was too wide", "A toll was charged"), 1, "Decades of pride kept neighbors from greeting or trading across the bridge."),
                BookQuestion("What sparked Umm Kareem to walk across the bridge?", listOf("A festival", "A late frost ruined Lower Dar's almond crop and she refused to let pride stop her from sharing food", "She lost a goat", "The mayor ordered her"), 1, "Compassion during her neighbors' hardship overcame forty years of silence."),
                BookQuestion("How did the two villages cement their new peace by autumn?", listOf("They signed a court order", "They rebuilt the bridge's parapet together and started a shared Friday market", "They built a second bridge", "They moved away"), 1, "Working and trading side by side healed the divide for future generations.")
            )
        ),
        createBook(
            level = 10, number = 7,
            title = "The Silent Watchmaker of Fez",
            setting = "Medina Clock Tower",
            virtue = "Excellence Without Pride",
            teaser = "A world-renowned horologist visits Fez seeking the master who kept a 500-year-old brass clock running—and meets an unexpected craftsman.",
            chapters = listOf(
                "A Visitor From Geneva" to
                    "Traveling all the way from Geneva, renowned horologist Professor Lindholm stood beneath Fez's five-hundred-year-old water clock.\n" +
                    "He timed the brass chime against his Swiss chronometer in pure astonishment.",
                "Asking the Tea Seller" to
                    "\"Excuse me, friend!\" Lindholm asked the nearby tea seller.\n" +
                    "\"This sixteenth-century timepiece keeps flawless solar accuracy! Which titled museum director maintains it?\"",
                "Under the Stone Arch" to
                    "The tea seller smiled and pointed to a sunlit arch where a slender, soft-spoken man in a clean linen coat filed a tiny brass pin.\n" +
                    "\"That is Ustadh Idris!\"",
                "Feather and Almond Oil" to
                    "\"He climbs the tower every dawn with a goose feather and pure almond oil,\" the tea seller said warmly.\n" +
                    "\"In thirty-eight years, he has never once engraved his own name on a single gear.\"",
                "Climbing the Cedar Stairs" to
                    "Greeting Ustadh Idris respectfully, Professor Lindholm asked permission to climb the narrow cedar staircase beside him.\n" +
                    "Inside the dim wooden chamber, giant bronze wheels turned with silent grace.",
                "Through the Jeweler's Loupe" to
                    "Lifting his magnifying loupe, Professor Lindholm inspected the deepest interior wheel—and gasped aloud!\n" +
                    "\"Incredible! Ustadh Idris, look at this hidden underside!\"",
                "Mirror-Polished Bronze" to
                    "\"Even this buried rim—which no human eye will inspect for another hundred years—is smoothly beveled and polished like a silver mirror!\"\n" +
                    "\"Alhamdulillah, it turns cleanly without friction,\" Idris murmured humbly.",
                "An Earnest Question" to
                    "\"Forgive my curiosity, Master,\" Professor Lindholm asked earnestly.\n" +
                    "\"Why have you lavished thirty-eight years of perfection on hidden metal no tourist will ever applaud?\"",
                "True Ihsan" to
                    "Ustadh Idris gazed peacefully across the sunlit rooftops of Fez and answered tranquilly:\n" +
                    "\"Because true excellence is never an ornament performed for spectators, Professor.\"",
                "The Truest Master" to
                    "\"It is the quiet devotion a craftsman owes to the One who sees even the hidden underside of every gear!\" Idris smiled.\n" +
                    "Bowing his head in deep respect, the famous horologist knew he had met the truest master alive."
            ),
            moral = "True excellence (ihsan) polishes even the unseen details, seeking perfection for its own noble sake rather than applause.",
            vocab = listOf(
                VocabSpec("horologist", "/hɒˈrɒlədʒɪst/", "noun", "a master specialist in the art and science of timekeeping instruments", "A visiting Swiss horologist marveled at the ancient courtyard clock."),
                VocabSpec("beveled", "/ˈbevəld/", "adjective", "shaped with a smooth, precisely angled decorative edge", "Even hidden bronze teeth were smoothly beveled and gleaming."),
                VocabSpec("lavished", "/ˈlævɪʃt/", "verb", "gave generous time, care, or attention unstintingly", "Idris lavished patient precision on gears nobody else would ever inspect."),
                VocabSpec("tranquilly", "/ˈtræŋkwɪli/", "adverb", "in a deeply calm, serene, and peaceful manner", "The quiet craftsman answered the professor tranquilly.")
            ),
            questions = listOf(
                BookQuestion("What stunned Professor Lindholm when he inspected the inside of the 500-year-old clock?", listOf("It ran on batteries", "Even the hidden underside of the innermost gear was polished and beveled to mirror perfection", "It was made of gold", "It stopped every Friday"), 1, "Idris crafted unseen inner parts with the exact same devotion as visible ones."),
                BookQuestion("Why had Ustadh Idris never engraved his own name on the gears?", listOf("He forgot his tools", "He practiced quiet devotion without seeking personal fame", "It was forbidden", "He only worked there for a week"), 1, "He cared for the public timepiece for thirty-eight years purely out of love of excellence."),
                BookQuestion("How did Ustadh Idris define true excellence?", listOf("Winning competitions", "Respecting the One who sees even the hidden underside of every gear, not performing for spectators", "Working as fast as possible", "Charging high fees"), 1, "He taught that true ihsan shines brightest where no human spectator looks.")
            )
        ),
        createBook(
            level = 10, number = 8,
            title = "The Unreturned Pearl",
            setting = "Red Sea Pearl Exchange",
            virtue = "Scrupulous Honesty",
            teaser = "A retired diver discovers a priceless pearl tucked inside a secondhand sea-chest bought at an estate sale—and traces its rightful heirs.",
            chapters = listOf(
                "The Estate Auction" to
                    "At a quiet harbor estate auction, retired pearl diver Hajj Sulaiman bought a weathered camphor sea-chest for twenty coins.\n" +
                    "Back in his sunlit courtyard, he began scrubbing decades of sea salt off the sturdy timber.",
                "A Hidden Click" to
                    "Pressing firmly against a warped corner panel—CLICK!\n" +
                    "A concealed wooden drawer sprang open right beneath the floorboard!",
                "The Luminous Pearl" to
                    "\"SubhanAllah! Grandfather, look!\" gasped his grandson Omar.\n" +
                    "Resting on faded red silk lay an extraordinarily large, luminous natural pearl!",
                "A Brittle Note" to
                    "Tucked beside the pearl was a brittle handwritten note.\n" +
                    "It bore the name and coastal village of the late sea captain's widowed daughter, two towns south.",
                "The Neighbor's Advice" to
                    "Overhearing the excited voices, a neighbor leaned across the garden wall grinning.\n" +
                    "\"Mabrook, Sulaiman! Your auction receipt makes everything inside that chest legally permissible for you to keep!\"",
                "Beyond Bare Rules" to
                    "Hajj Sulaiman gently closed the silk box and shook his head calmly.\n" +
                    "\"No, my friend—scrupulous honesty asks not merely what is legally permissible, but what is genuinely fair before Allah.\"",
                "Catching the Morning Bus" to
                    "\"I paid twenty coins for seasoned wood, never for an orphan family's forgotten reserve!\" Sulaiman said firmly.\n" +
                    "\"Come, Omar—pack our satchel! We catch the morning bus south!\"",
                "Knocking at Dusk" to
                    "Next afternoon, Hajj Sulaiman knocked politely at the widowed daughter's modest door and held out the silk box.\n" +
                    "\"Assalamu Alaikum, daughter! We found your late father's luminous pearl inside his old sea-chest—it belongs strictly to you!\"",
                "An Urgent Winter" to
                    "Overwhelmed with grateful tears, she whispered, \"Wa Alaikum Assalam! SubhanAllah!\"\n" +
                    "\"My father saved this pearl for a family emergency—and my little son needs urgent surgery this very winter! Please, Uncle, take half its value!\"",
                "Richer in Peace" to
                    "\"Not a single coin, daughter—just remember us in your prayers!\" Sulaiman beamed warmly.\n" +
                    "Riding home beside Omar, the old diver felt wealthier in peace than any pearl merchant on the Red Sea."
            ),
            moral = "Scrupulous honesty asks not merely what is legally permissible, but what is genuinely fair before conscience.",
            vocab = listOf(
                VocabSpec("luminous", "/ˈluːmɪnəs/", "adjective", "glowing softly with pure, radiant natural beauty", "A luminous pearl rested untouched inside the secret camphor drawer."),
                VocabSpec("brittle", "/ˈbrɪtəl/", "adjective", "dry, aged, and easily cracked or torn", "A brittle handwritten slip identified the late captain's daughter."),
                VocabSpec("permissible", "/pərˈmɪsəbəl/", "adjective", "technically allowed by formal rules or law", "True character looks beyond what is barely permissible to what is noble."),
                VocabSpec("scrupulous", "/ˈskruːpjʊləs/", "adjective", "strictly conscientious and unwilling to keep anything doubtful", "Sulaiman's scrupulous return funded a child's lifesaving surgery.")
            ),
            questions = listOf(
                BookQuestion("What did Hajj Sulaiman find inside the weathered camphor sea-chest?", listOf("Old fishing nets", "A secret drawer holding a priceless natural pearl and a note naming the late captain's daughter", "Silver spoons", "A nautical map"), 1, "Cleaning the chest popped open a hidden drawer containing a luminous pearl and a note."),
                BookQuestion("Why did Sulaiman refuse to keep the pearl even though neighbors said he legally bought the chest?", listOf("He disliked jewelry", "He knew he had only paid for timber and refused to keep an orphan family's forgotten reserve", "The pearl was cracked", "The auctioneer called him"), 1, "His conscience told him the auction price covered only the wood chest, not a hidden family treasure."),
                BookQuestion("How did returning the pearl arrive at a crucial moment?", listOf("It funded urgent surgery for the late captain's grandson that very winter", "It bought a new ship", "It built a lighthouse", "It paid harbor taxes"), 0, "The timely return provided the exact means needed for the grandson's medical recovery.")
            )
        ),
        createBook(
            level = 10, number = 9,
            title = "The Sanctuary of the Cedar Library",
            setting = "Mountain Retreat Library",
            virtue = "Stewardship of Wisdom",
            teaser = "When wildfire races toward an old mountain town, rival youths unite in a human chain to rescue centuries of community books and elders alike.",
            chapters = listOf(
                "Glowing Embers" to
                    "Glowing pine embers drifted across the amber sky as wildfire crept down the ridge above Cedar Town.\n" +
                    "Alarmed residents hurried toward their cars in the narrow square.",
                "Stepping Onto the Fountain" to
                    "Schoolteacher Bilal stepped calmly onto the stone fountain and raised his voice clearly.\n" +
                    "\"Assalamu Alaikum, neighbors—hold fast! Do not panic!\"",
                "Human Life First" to
                    "\"Human life always stands above stone and ink!\" Bilal called firmly.\n" +
                    "\"Every driver with a sturdy car—let us make sure every single resident of the elder-care cottage is evacuated safely down to the valley hall!\"",
                "Every Elder Safe" to
                    "\"Count on us, Ustadh Bilal!\" shouted young drivers right away.\n" +
                    "Twenty minutes later, a runner waved happily from the road: \"Alhamdulillah! Every elder and pet is safely down in the valley!\"",
                "Saving the Library" to
                    "\"Now—who will help save our century-old community library?!\" Bilal called out.\n" +
                    "Sixty neighbors—including rival teenagers who rarely spoke—rushed immediately to the cedar doors!",
                "The Human Chain" to
                    "Shoulder to shoulder, they formed a brisk human chain stretching from the wooden shelves straight to fireproof steel vans.\n" +
                    "Box after box glided hand to hand without a single drop.",
                "Irreplaceable Pages" to
                    "\"Pass those Braille volumes carefully!\" called one teen.\n" +
                    "\"Here come the irreplaceable village chronicles!\" answered his former rival, grinning through the smoke.",
                "The Wind Shifts" to
                    "At midnight, the mountain wind shifted north.\n" +
                    "Exhausted firefighters held the stone perimeter wall, sparing BOTH the elder cottage and the cedar library completely!",
                "Golden Sunrise" to
                    "At sunrise, soot-streaked neighbors cheered across the quiet square.\n" +
                    "\"Not a single soul injured—and not one irreplaceable book lost!\" beamed the fire chief.",
                "Lasting Solidarity" to
                    "\"Let us keep this solidarity alive all year!\" suggested one of the teens, founding Cedar Town's Volunteer Preparedness Council.\n" +
                    "Noble manners practiced in calm seasons had become unbreakable unity in crisis."
            ),
            moral = "Putting human life first and uniting in disciplined service turns moments of crisis into lasting solidarity.",
            vocab = listOf(
                VocabSpec("embers", "/ˈembərz/", "noun", "glowing bits of burning wood carried upward by wind", "Glowing pine embers drifted across the amber evening sky."),
                VocabSpec("evacuated", "/ɪˈvækjʊeɪtɪd/", "verb", "moved people safely out of a dangerous area in an orderly way", "Volunteers evacuated every elder before rescuing a single book."),
                VocabSpec("irreplaceable", "/ˌɪrɪˈpleɪsəbəl/", "adjective", "so rare or precious that it can never be replaced if lost", "A human chain saved irreplaceable community manuscripts and Braille books."),
                VocabSpec("solidarity", "/ˌsɒlɪˈdærəti/", "noun", "strong unity and mutual support within a community", "Calm leadership forged deep neighborhood solidarity.")
            ),
            questions = listOf(
                BookQuestion("What clear priority did schoolteacher Bilal set as the wildfire approached?", listOf("Save the library books first", "Evacuate every elderly resident and animal safely first before rescuing books", "Wait for rain", "Pack personal cars only"), 1, "Bilal ensured every human life was safe before organizing the book rescue chain."),
                BookQuestion("How did sixty neighbors rescue the library's collections quickly?", listOf("They used wheelbarrows alone", "They formed a disciplined human chain passing volumes hand to hand into fireproof vans", "They buried the books", "They moved them to the roof"), 1, "Cooperating seamlessly, rival youths and neighbors passed every precious book to safety."),
                BookQuestion("What lasting legacy came out of that night?", listOf("The town moved away", "Not a person or book was lost, and residents created a permanent Volunteer Preparedness Council", "The library closed", "Trees stopped growing"), 1, "Courageous unity protected the town and strengthened community brotherhood permanently.")
            )
        ),
        createBook(
            level = 10, number = 10,
            title = "The Garden of Four Hundred Words",
            setting = "Coastal Heritage Academy",
            virtue = "Lifelong Wisdom & Good Speech",
            teaser = "At an academy graduation, a beloved retiring headmaster reveals the secret thread connecting every story his students ever read.",
            chapters = listOf(
                "Lanterns and Jasmine" to
                    "Warm lanterns glowed beneath fragrant jasmine vines as graduates, parents, and gray-haired alumni gathered in the coastal courtyard.\n" +
                    "Tonight marked beloved Headmaster Ustadh Ibrahim's final farewell address.",
                "The Mysterious Cedar Box" to
                    "\"Look at the podium—he finally brought out the locked cedar box!\" whispered graduating senior Layla.\n" +
                    "\"Every class since Level One has wondered what treasure sits inside those chronicles!\" smiled her classmate Omar.",
                "A Warm Greeting" to
                    "Stepping forward with a gentle smile, Ustadh Ibrahim greeted the courtyard.\n" +
                    "\"Assalamu Alaikum, dear alumni, parents, and graduating scholars!\"",
                "Opening the Clasp" to
                    "\"For ten levels you have read with patience and heart,\" Ustadh Ibrahim smiled.\n" +
                    "\"Tonight I finally unlock the brass clasp!\"",
                "Two Modest Gifts" to
                    "A hushed stillness fell across the garden as he lifted out—NOT a golden trophy, but an olive-wood mirror and a crisp blank notebook!\n" +
                    "\"Wait, Ustadh—a mirror and an empty book?!\" Omar asked in friendly astonishment.",
                "Speech Is a Garden" to
                    "\"Yes, my dear readers!\" Ustadh Ibrahim beamed warmly.\n" +
                    "\"Every word you mastered across ten levels was never merely ink for passing exams—speech is a living garden.\"",
                "Words That Heal" to
                    "\"Truthful words heal wounded hearts, clean habits honor our neighbors, and patient mercy turns strangers into kin,\" he spoke softly.\n" +
                    "\"And sincere goodness outlives our names long after we depart.\"",
                "The Olive-Wood Mirror" to
                    "Holding up the modest olive-wood mirror beneath the lanterns, he smiled.\n" +
                    "\"This mirror reminds you to examine your own heart before judging anyone else.\"",
                "Level Eleven" to
                    "Then he raised the clean blank notebook high.\n" +
                    "\"And this blank book is Level Eleven—the living story you will write tomorrow through your own noble character!\"",
                "Only Just Begun" to
                    "Rising in joyful, lingering applause beneath the glowing lanterns, every graduate smiled.\n" +
                    "They knew the finest book in the entire library had only just begun."
            ),
            moral = "Mastering language finds its highest beauty when noble words blossom into truthful, merciful character in daily life.",
            vocab = listOf(
                VocabSpec("alumni", "/əˈlʌmnaɪ/", "noun", "former students who have graduated from a school or academy", "Generations of grateful alumni returned for the headmaster's final evening."),
                VocabSpec("chronicles", "/ˈkrɒnɪkəlz/", "noun", "rich, detailed narratives recording memorable events and lives", "Students progressed from simple fables to inspiring chronicles of character."),
                VocabSpec("clasp", "/klɑːsp/", "noun", "a small metal fastener holding a box or book securely closed", "Ustadh Ibrahim opened the brass clasp of the mysterious cedar box."),
                VocabSpec("outlives", "/ˌaʊtˈlɪvz/", "verb", "continues to shine and benefit others long after one's own lifetime", "Sincere kindness and truthful speech create a blessing that outlives us.")
            ),
            questions = listOf(
                BookQuestion("What two unexpected objects did Ustadh Ibrahim pull from the sealed cedar box?", listOf("A gold medal and a diploma", "An olive-wood mirror and a clean blank notebook", "A compass and a quill", "Ten library keys"), 1, "He revealed a mirror for self-reflection and a blank notebook symbolizing each reader's future."),
                BookQuestion("What did the headmaster call 'Level Eleven'?", listOf("An extra exam", "The living story each graduate writes through truthful, merciful daily character", "A dictionary", "A secret shelf"), 1, "He taught that real fluency shines when mastered words become lived noble character."),
                BookQuestion("What unifying lesson tied all ten levels of stories together?", listOf("Speed reading wins prizes", "Language reaches its highest beauty when paired with honesty, cleanliness, mercy, and sincere conduct", "History never repeats", "Only scholars can be kind"), 1, "Noble speech and upright character elevate every reader and every community.")
            )
        )
    )
}
