package com.example.data

/**
 * 400 curated level-graded English vocabulary words for Levels 1–5 (80 words per level, 8 per book).
 * Combined with each book's 4 core story words, every book teaches 12 progressive words
 * (600 words across Levels 1–5; 1,200 total across Levels 1–10).
 */
internal object ExpandedVocabLevels1To5 {

    private fun v(word: String, phonetic: String, pos: String, meaning: String, example: String) =
        VocabSpec(word, phonetic, pos, meaning, example)

    fun allWordsForLevel(level: Int): List<VocabSpec> = when (level) {
        1 -> level1Words
        2 -> level2Words
        3 -> level3Words
        4 -> level4Words
        5 -> level5Words
        else -> emptyList()
    }

    fun extraWordsForBook(level: Int, bookNumber: Int): List<VocabSpec> {
        val pool = allWordsForLevel(level)
        val start = ((bookNumber - 1).coerceIn(0, 9)) * 8
        return if (start + 8 <= pool.size) pool.subList(start, start + 8) else emptyList()
    }

    // ==================== LEVEL 1 (A1 Starter — 80 Everyday Words) ====================
    private val level1Words: List<VocabSpec> = listOf(
        // Book 1
        v("loaf", "/loʊf/", "noun", "A shaped piece of baked bread.", "He carried a warm loaf of bread home."),
        v("counter", "/ˈkaʊn.tər/", "noun", "A long table in a shop where you pay.", "She placed the coins neatly on the counter."),
        v("pocket", "/ˈpɒk.ɪt/", "noun", "A small cloth pouch sewn into clothes.", "He kept his bus ticket safely in his pocket."),
        v("whisper", "/ˈwɪs.pər/", "verb", "To speak very softly.", "They whisper kindly in the quiet library."),
        v("hurry", "/ˈhʌr.i/", "verb", "To move or act quickly.", "Let us hurry before the rain begins."),
        v("cheerful", "/ˈtʃɪr.fəl/", "adjective", "Happy, bright, and smiling.", "Her cheerful greeting made everyone smile."),
        v("mistake", "/mɪˈsteɪk/", "noun", "Something done wrong by accident.", "Saying sorry quickly fixes a small mistake."),
        v("belong", "/bɪˈlɒŋ/", "verb", "To be owned by someone.", "This silver watch does not belong to me."),
        // Book 2
        v("tidy", "/ˈtaɪ.di/", "adjective", "Clean and neatly in order.", "A tidy room helps you think clearly."),
        v("porch", "/pɔːrtʃ/", "noun", "A covered step at the front of a house.", "Shoes lined up neatly on the wooden porch."),
        v("sweep", "/swiːp/", "verb", "To clean a floor using a broom.", "They sweep the stone steps every morning."),
        v("scatter", "/ˈskæt.ər/", "verb", "To throw or spread things all around.", "Wind can scatter dry leaves across the yard."),
        v("fountain", "/ˈfaʊn.tən/", "noun", "A stone basin with fresh flowing water.", "Cool water flowed gently from the garden fountain."),
        v("gate", "/ɡeɪt/", "noun", "An outdoor door in a fence or wall.", "Students smiled as they walked through the gate."),
        v("principal", "/ˈprɪn.sɪ.pəl/", "noun", "The head teacher of a school.", "The principal praised the helpful class."),
        v("gift", "/ɡɪft/", "noun", "Something kind given to another person.", "A good book is a wonderful gift to share."),
        // Book 3
        v("shade", "/ʃeɪd/", "noun", "A cool dark spot blocked from the sun.", "We rested in the cool shade of the tree."),
        v("ache", "/eɪk/", "verb", "To feel a steady dull pain.", "Her knees ache after a long walk."),
        v("woven", "/ˈwoʊ.vən/", "adjective", "Made by crossing reeds or threads tightly.", "Fresh apples filled the woven straw basket."),
        v("grateful", "/ˈɡreɪt.fəl/", "adjective", "Feeling thankful for someone's kindness.", "She felt deeply grateful for her kind neighbor."),
        v("laundry", "/ˈlɔːn.dri/", "noun", "Clean or dirty clothes that need washing.", "They folded warm laundry by the window."),
        v("curtain", "/ˈkɜːr.tən/", "noun", "Hanging cloth that covers a window.", "Morning sunlight peeked behind the curtain."),
        v("humble", "/ˈhʌm.bəl/", "adjective", "Simple, modest, and never proud.", "The humble shopkeeper helped people quietly."),
        v("secret", "/ˈsiː.krət/", "noun", "Something kept hidden from others.", "Kind charity is sweetest when kept a secret."),
        // Book 4
        v("sandal", "/ˈsæn.dəl/", "noun", "A light open shoe worn in warm weather.", "The stone road felt hot under his sandal."),
        v("faint", "/feɪnt/", "adjective", "Very soft, quiet, or weak.", "He heard a faint sound near the garden wall."),
        v("dust", "/dʌst/", "noun", "Tiny dry grains of dirt in the air or ground.", "Wind blew fine dust along the road."),
        v("rinse", "/rɪns/", "verb", "To wash lightly with clean water.", "Always rinse the bowl with fresh water first."),
        v("splash", "/splæʃ/", "noun", "A quick scatter of water drops.", "A cool splash of water felt refreshing."),
        v("throat", "/θroʊt/", "noun", "The inside front part of the neck.", "His throat felt dry under the noon sun."),
        v("melon", "/ˈmel.ən/", "noun", "A large sweet juicy summer fruit.", "They shared slices of sweet cold melon."),
        v("creature", "/ˈkriː.tʃər/", "noun", "Any living animal or bird.", "Showing kindness to every creature brings joy."),
        // Book 5
        v("parlor", "/ˈpɑːr.lər/", "noun", "A cozy sitting room for family and guests.", "Tea was served in Grandmother's parlor."),
        v("shelf", "/ʃelf/", "noun", "A flat board on a wall to hold things.", "The blue ceramic vase stood on the top shelf."),
        v("shatter", "/ˈʃæt.ər/", "verb", "To break suddenly into many small pieces.", "A falling cup can shatter on stone tiles."),
        v("excuse", "/ɪkˈskjuːs/", "noun", "A made-up reason to hide a mistake.", "He chose truth instead of an easy excuse."),
        v("tremble", "/ˈtrem.bəl/", "verb", "To shake slightly from fear or cold.", "His voice began to tremble before he spoke."),
        v("brave", "/breɪv/", "adjective", "Ready to do what is right despite fear.", "Telling the truth takes a brave heart."),
        v("forgive", "/fərˈɡɪv/", "verb", "To stop feeling angry after a mistake.", "Kind elders quickly forgive an honest child."),
        v("glue", "/ɡluː/", "noun", "A sticky liquid that joins broken pieces.", "They fixed the wooden frame with strong glue."),
        // Book 6
        v("bench", "/bentʃ/", "noun", "A long wooden or stone seat outdoors.", "An elderly man rested on the park bench."),
        v("parcel", "/ˈpɑːr.səl/", "noun", "A wrapped package tied with string.", "She carried a heavy paper parcel home."),
        v("polite", "/pəˈlaɪt/", "adjective", "Speaking and acting with respect.", "Polite words open every closed door."),
        v("corner", "/ˈkɔːr.nər/", "noun", "The place where two streets or walls meet.", "The small grocery sits right on the corner."),
        v("crowd", "/kraʊd/", "noun", "A large group of people in one place.", "He stepped aside to let the crowd pass."),
        v("offer", "/ˈɒf.ər/", "verb", "To ask if someone wants help or a gift.", "Good neighbors offer help before being asked."),
        v("smile", "/smaɪl/", "noun", "A warm, happy curve of the lips.", "A warm smile is a simple act of charity."),
        v("relief", "/rɪˈliːf/", "noun", "A calm happy feeling when worry ends.", "She sighed in relief when the bag was found."),
        // Book 7
        v("notebook", "/ˈnoʊt.bʊk/", "noun", "A small book of lined pages for writing.", "He wrote new English words in his notebook."),
        v("pencil", "/ˈpen.səl/", "noun", "A wooden tool used for writing or drawing.", "She sharpened her pencil before class started."),
        v("borrow", "/ˈbɒr.oʊ/", "verb", "To use something for a while and give it back.", "May I borrow your ruler for one minute?"),
        v("return", "/rɪˈtɜːrn/", "verb", "To give or bring something back.", "Always return borrowed books in good shape."),
        v("desk", "/desk/", "noun", "A table where you read or study.", "His books lay neatly stacked on his desk."),
        v("eraser", "/ɪˈreɪ.sər/", "noun", "A small rubber piece to rub out pencil marks.", "She lent her clean eraser to her classmate."),
        v("patient", "/ˈpeɪ.ʃənt/", "adjective", "Able to wait calmly without getting angry.", "Stay patient while waiting your turn in line."),
        v("share", "/ʃer/", "verb", "To let others use or enjoy part of what you have.", "Brothers and sisters love to share sweet dates."),
        // Book 8
        v("garden", "/ˈɡɑːr.dən/", "noun", "A piece of land for growing flowers or fruit.", "Mint and jasmine grew in the family garden."),
        v("seed", "/siːd/", "noun", "A tiny grain that grows into a new plant.", "One small seed can grow into a tall tree."),
        v("soil", "/sɔɪl/", "noun", "The rich dark earth where plants grow.", "They pressed each seed into soft dark soil."),
        v("sprout", "/spraʊt/", "verb", "To begin growing out of the ground.", "Green leaves will sprout after gentle rain."),
        v("branch", "/bræntʃ/", "noun", "An arm of wood growing out of a tree.", "Ripe figs hung heavy on the low branch."),
        v("harvest", "/ˈhɑːr.vɪst/", "noun", "The gathering of ripe fruit or grain.", "Neighbors celebrated the autumn olive harvest."),
        v("watering", "/ˈwɔː.tər.ɪŋ/", "noun", "Pouring fresh water onto thirsty plants.", "Evening watering keeps the herbs green."),
        v("bloom", "/bluːm/", "verb", "To open into bright flowers.", "White jasmine flowers bloom in early spring."),
        // Book 9
        v("lantern", "/ˈlæn.tərn/", "noun", "A lamp with glass sides that you can carry.", "A warm brass lantern lit the stone hallway."),
        v("path", "/pæθ/", "noun", "A narrow walkway through grass or hills.", "They followed the winding stone path home."),
        v("shadow", "/ˈʃæd.oʊ/", "noun", "A dark shape made when light is blocked.", "Long evening shadows stretched across the street."),
        v("glow", "/ɡloʊ/", "verb", "To shine with a soft steady light.", "Warm lights glow inside the neighborhood homes."),
        v("knock", "/nɒk/", "verb", "To tap politely on a door.", "Always knock softly and wait for an answer."),
        v("welcome", "/ˈwel.kəm/", "verb", "To greet a guest warmly.", "We welcome every guest with dates and tea."),
        v("blanket", "/ˈblæŋ.kɪt/", "noun", "A soft warm cover for sleeping.", "She brought a clean wool blanket for Grandma."),
        v("peaceful", "/ˈpiːs.fəl/", "adjective", "Quiet, calm, and free from worry.", "A peaceful evening settled over the village."),
        // Book 10
        v("kettle", "/ˈket.əl/", "noun", "A pot with a spout for boiling water.", "Steam rose softly from the shiny silver kettle."),
        v("tray", "/treɪ/", "noun", "A flat dish for carrying cups and plates.", "She set mint tea carefully on the brass tray."),
        v("tired", "/ˈtaɪərd/", "adjective", "Needing rest after hard work.", "Her mother looked tired after a busy day."),
        v("quietly", "/ˈkwaɪ.ət.li/", "adverb", "With very little sound.", "She cleaned the kitchen quietly before dawn."),
        v("note", "/noʊt/", "noun", "A short friendly written message.", "A kind note waited beside the morning teacup."),
        v("kitchen", "/ˈkɪtʃ.ən/", "noun", "The room where family meals are cooked.", "The kitchen smelled of warm cinnamon tea."),
        v("proud", "/praʊd/", "adjective", "Feeling deeply happy about good work.", "Parents feel proud when children show kindness."),
        v("blessing", "/ˈbles.ɪŋ/", "noun", "Something good and joyful from Allah.", "A loving family is a wonderful blessing.")
    )

    // ==================== LEVEL 2 (A1+ Elementary — 80 Everyday Story Words) ====================
    private val level2Words: List<VocabSpec> = listOf(
        // Book 1
        v("cedar", "/ˈsiː.dər/", "noun", "A strong sweet-smelling wood.", "The sailor carried a smooth cedar box."),
        v("knot", "/nɒt/", "noun", "String or rope tied tightly together.", "He checked the blue knot to keep it secure."),
        v("guard", "/ɡɑːrd/", "verb", "To watch over and keep something safe.", "A faithful clerk will guard every parcel."),
        v("slip", "/slɪp/", "verb", "To slide out of place by accident.", "The loose ribbon began to slip off the lid."),
        v("crack", "/kræk/", "noun", "A narrow opening or split.", "Light peeked through a tiny crack in the wood."),
        v("clerk", "/klɜːrk/", "noun", "A person who keeps records in an office.", "The honest clerk organized every shipping ledger."),
        v("promise", "/ˈprɒm.ɪs/", "noun", "A serious word that you will do something.", "Keeping a promise builds lasting trust."),
        v("shipping", "/ˈʃɪp.ɪŋ/", "noun", "Sending goods by boats or trucks.", "The harbor shipping office opened at sunrise."),
        // Book 2
        v("cinnamon", "/ˈsɪn.ə.mən/", "noun", "A warm sweet brown cooking spice.", "Hot tea tasted lovely with a stick of cinnamon."),
        v("saffron", "/ˈsæf.rən/", "noun", "A rare golden-red spice used in rice.", "A small jar of saffron sat on the top shelf."),
        v("stall", "/stɔːl/", "noun", "A small open shop booth at a market.", "The spice stall drew shoppers from every lane."),
        v("walnut", "/ˈwɔːl.nʌt/", "noun", "A crisp nut inside a hard round shell.", "Fresh walnuts filled the woven market basket."),
        v("ledge", "/ledʒ/", "noun", "A narrow shelf sticking out from a wall.", "A squirrel scurried along the stone ledge."),
        v("nudge", "/nʌdʒ/", "verb", "To push something gently.", "A small breeze can nudge a light paper cup."),
        v("apologize", "/əˈpɒl.ə.dʒaɪz/", "verb", "To say sorry sincerely.", "The shoppers paused to apologize to the boy."),
        v("suspicion", "/səˈspɪʃ.ən/", "noun", "Guessing someone did wrong without proof.", "Good manners teach us to avoid suspicion."),
        // Book 3
        v("muddy", "/ˈmʌd.i/", "adjective", "Covered with wet soft dirt.", "Rain left muddy tracks near the doorway."),
        v("boot", "/buːt/", "noun", "A sturdy shoe covering the ankle.", "He brushed dried earth off each leather boot."),
        v("puddle", "/ˈpʌd.əl/", "noun", "A small pool of rainwater on the ground.", "Children stepped neatly around the deep puddle."),
        v("towel", "/ˈtaʊ.əl/", "noun", "A soft cloth used for drying.", "She handed him a dry cotton towel."),
        v("slippery", "/ˈslɪp.ər.i/", "adjective", "Wet and easy to slide on.", "Stone steps get slippery during mountain rain."),
        v("steady", "/ˈsted.i/", "adjective", "Firm, calm, and not shaking.", "He offered a steady hand to the elder."),
        v("cheer", "/tʃɪr/", "verb", "To make someone feel happier.", "Warm soup helped cheer the cold travelers."),
        v("neighbor", "/ˈneɪ.bər/", "noun", "Someone who lives right near your home.", "Checking on a neighbor brings community warmth."),
        // Book 4
        v("ticket", "/ˈtɪk.ɪt/", "noun", "A printed slip allowing entry or travel.", "Keep your train ticket ready for the conductor."),
        v("platform", "/ˈplæt.fɔːrm/", "noun", "The raised walkway beside train tracks.", "Passengers waited calmly on the stone platform."),
        v("seat", "/siːt/", "noun", "A chair or place to sit.", "He stood up to offer his seat to an elder."),
        v("luggage", "/ˈlʌɡ.ɪdʒ/", "noun", "Bags and suitcases taken on a trip.", "She lifted the light luggage onto the rack."),
        v("station", "/ˈsteɪ.ʃən/", "noun", "A building where trains or buses stop.", "The morning bell rang across the bus station."),
        v("elderly", "/ˈel.dər.li/", "adjective", "Older in age and deserving extra care.", "Young people respect every elderly traveler."),
        v("kindness", "/ˈkaɪnd.nəs/", "noun", "Warm, caring behavior toward others.", "Small acts of kindness brighten long journeys."),
        v("journey", "/ˈdʒɜːr.ni/", "noun", "A trip from one place to another.", "A friendly chat makes any journey shorter."),
        // Book 5
        v("umbrella", "/ʌmˈbrel.ə/", "noun", "A folding cover that shields you from rain.", "He opened a wide blue umbrella for two."),
        v("drizzle", "/ˈdrɪz.əl/", "noun", "Light, fine falling rain.", "A cool morning drizzle watered the courtyard."),
        v("shelter", "/ˈʃel.tər/", "noun", "A covered place that protects from weather.", "They waited under the stone shelter together."),
        v("shiver", "/ˈʃɪv.ər/", "verb", "To shake slightly from chilly air.", "Cold wind made the little sparrow shiver."),
        v("scarf", "/skɑːrf/", "noun", "A warm strip of cloth worn around the neck.", "She wrapped a soft wool scarf tightly."),
        v("grateful", "/ˈɡreɪt.fəl/", "adjective", "Warmly thankful for help.", "The soaked walker felt grateful for dry shelter."),
        v("stride", "/straɪd/", "verb", "To walk with long confident steps.", "They stride briskly along the shining street."),
        v("rainbow", "/ˈreɪn.boʊ/", "noun", "A bright arch of colors after rain.", "A clear rainbow curved above the wet roofs."),
        // Book 6
        v("recipe", "/ˈres.ə.pi/", "noun", "A list of steps for cooking a dish.", "Grandmother shared her secret soup recipe."),
        v("simmer", "/ˈsɪm.ər/", "verb", "To cook gently just below boiling.", "Let the lentil soup simmer slowly on low heat."),
        v("ladle", "/ˈleɪ.dəl/", "noun", "A deep spoon with a long handle for soup.", "She used a brass ladle to fill each bowl."),
        v("portion", "/ˈpɔːr.ʃən/", "noun", "A serving or share of food.", "They sent a warm portion to the family next door."),
        v("aroma", "/əˈroʊ.mə/", "noun", "A delicious, inviting smell.", "The rich aroma of cumin drifted down the hall."),
        v("flavor", "/ˈfleɪ.vər/", "noun", "The particular taste of food.", "Fresh lemon gave the soup a bright flavor."),
        v("generous", "/ˈdʒen.ər.əs/", "adjective", "Happy to give freely to others.", "A generous heart never feels poor."),
        v("feast", "/fiːst/", "noun", "A joyful special meal shared together.", "Simple bread and soup felt like a feast."),
        // Book 7
        v("library", "/ˈlaɪ.brer.i/", "noun", "A quiet place filled with books to borrow.", "Sunlight warmed the wooden tables of the library."),
        v("chapter", "/ˈtʃæp.tər/", "noun", "One main section of a storybook.", "She finished reading a thrilling chapter before bed."),
        v("bookmark", "/ˈbʊk.mɑːrk/", "noun", "A strip placed in a book to save your page.", "He tucked a green ribbon bookmark into page ten."),
        v("borrower", "/ˈbɒr.oʊ.ər/", "noun", "A person who checks out a book.", "Every careful borrower keeps pages spotless."),
        v("margin", "/ˈmɑːr.dʒɪn/", "noun", "The blank edge around printed text.", "Never scribble ink in a library book margin."),
        v("curious", "/ˈkjʊr.i.əs/", "adjective", "Eager to learn and discover new things.", "Curious readers ask thoughtful questions."),
        v("volume", "/ˈvɒl.juːm/", "noun", "A single bound book.", "She placed the heavy volume back on the shelf."),
        v("discover", "/dɪˈskʌv.ər/", "verb", "To find something surprising or new.", "You can discover new worlds inside every book."),
        // Book 8
        v("wallet", "/ˈwɒl.ɪt/", "noun", "A small folding case for money and cards.", "He noticed a brown leather wallet near the curb."),
        v("receipt", "/rɪˈsiːt/", "noun", "A small paper showing what was paid.", "The grocery receipt had the shop's phone number."),
        v("owner", "/ˈoʊ.nər/", "noun", "The person to whom something belongs.", "They worked hard to find the true owner."),
        v("address", "/əˈdres/", "noun", "The street and house number of a place.", "A neat card inside listed the home address."),
        v("trust", "/trʌst/", "noun", "Firm belief that someone is honest.", "Returning lost property earns deep trust."),
        v("reward", "/rɪˈwɔːrd/", "noun", "Something good received for a good deed.", "He declined money, seeking Allah's reward instead."),
        v("honesty", "/ˈɒn.ə.sti/", "noun", "Living truthfully in words and deeds.", "Honesty brings calm sleep every single night."),
        v("respect", "/rɪˈspekt/", "noun", "High regard and polite care for others.", "True character earns lasting respect."),
        // Book 9
        v("bicycle", "/ˈbaɪ.sɪ.kəl/", "noun", "A two-wheeled vehicle powered by pedals.", "He oiled the chain of his blue bicycle."),
        v("pedal", "/ˈped.əl/", "noun", "The foot lever that moves a bicycle.", "Press each pedal smoothly up the gentle hill."),
        v("tire", "/taɪər/", "noun", "The rubber ring around a wheel.", "A tiny thorn left the back tire flat."),
        v("pump", "/pʌmp/", "noun", "A tool that pushes air into a tire.", "His friend brought a hand pump right away."),
        v("wrench", "/rentʃ/", "noun", "A metal tool for turning bolts and nuts.", "Uncle tightened the loose wheel with a wrench."),
        v("balance", "/ˈbæl.əns/", "noun", "Staying steady without tipping over.", "Practice helps you keep smooth balance."),
        v("teamwork", "/ˈtiːm.wɜːrk/", "noun", "Working happily together toward one goal.", "Great teamwork fixed the bike in five minutes."),
        v("cheer", "/tʃɪr/", "noun", "A joyful shout of encouragement.", "Friends let out a bright cheer as he rode off."),
        // Book 10
        v("clock", "/klɒk/", "noun", "A device that shows the time of day.", "The wall clock chimed softly at sunrise."),
        v("chime", "/tʃaɪm/", "verb", "To make a clear, pleasant bell sound.", "Silver bells chime gently on the hour."),
        v("punctual", "/ˈpʌŋk.tʃu.əl/", "adjective", "Arriving right on time.", "A punctual friend respects everyone's schedule."),
        v("schedule", "/ˈʃed.juːl/", "noun", "A plan of times for daily tasks.", "Writing a clear schedule prevents rushing."),
        v("early", "/ˈɜːr.li/", "adverb", "Before the expected time.", "Arriving five minutes early feels calm."),
        v("delay", "/dɪˈleɪ/", "noun", "A wait that makes something later.", "A brief delay taught them steady patience."),
        v("prepare", "/prɪˈper/", "verb", "To get ready ahead of time.", "Prepare your school bag the night before."),
        v("calmly", "/ˈkɑːm.li/", "adverb", "In a peaceful, unhurried way.", "She handled the busy morning calmly.")
    )

    // ==================== LEVEL 3 (A2 Foundation — 80 Natural Conversation Words) ====================
    private val level3Words: List<VocabSpec> = listOf(
        // Book 1
        v("secondhand", "/ˌsek.əndˈhænd/", "adjective", "Previously owned and sold again cheaply.", "He found a warm secondhand wool coat."),
        v("breezy", "/ˈbriː.zi/", "adjective", "Cool and lightly windy.", "The train platform felt brisk and breezy."),
        v("envelope", "/ˈen.və.loʊp/", "noun", "A folded paper cover for a letter.", "A neat ink name sat on the envelope."),
        v("donation", "/doʊˈneɪ.ʃən/", "noun", "Something given freely to help others.", "The shop logged every weekly donation."),
        v("ledger", "/ˈledʒ.ər/", "noun", "A book where careful records are kept.", "The manager opened the neat paper ledger."),
        v("carriage", "/ˈkær.ɪdʒ/", "noun", "One passenger car of a train.", "Warm light glowed inside the evening carriage."),
        v("fare", "/fer/", "noun", "The price paid for a train or bus ride.", "He bought an evening return fare."),
        v("beaming", "/ˈbiː.mɪŋ/", "adjective", "Smiling with wide, bright joy.", "The beaming father thanked him warmly."),
        // Book 2
        v("palm", "/pɑːm/", "noun", "A tall tree that grows dates in warm lands.", "Green palm fronds swayed above the spring."),
        v("rim", "/rɪm/", "noun", "The outer circular edge of a well or cup.", "Cool stone formed the well's wide rim."),
        v("bark", "/bɑːrk/", "noun", "The rough outer skin of a tree trunk.", "Wind blew tiny bits of bark across the sand."),
        v("planks", "/plæŋks/", "noun", "Long flat boards of cut wood.", "The carpenter cut smooth cedar planks."),
        v("flagstone", "/ˈflæɡ.stoʊn/", "noun", "A flat paving stone laid on the ground.", "They swept every flagstone clean before dusk."),
        v("gleam", "/ɡliːm/", "verb", "To shine softly with reflected light.", "A silver bangle began to gleam in the sun."),
        v("midwife", "/ˈmɪd.waɪf/", "noun", "A trained helper who cares for mothers.", "The village midwife smiled with joyful tears."),
        v("spotless", "/ˈspɒt.ləs/", "adjective", "Completely clean without a single speck.", "The courtyard looked spotless by sunset."),
        // Book 3
        v("timber", "/ˈtɪm.bər/", "noun", "Wood prepared for building houses.", "Fresh cedar timber stacked neatly outside."),
        v("beam", "/biːm/", "noun", "A thick long piece of wood supporting a roof.", "A strong beam keeps the porch safe."),
        v("flaw", "/flɔː/", "noun", "A hidden weakness or defect.", "An honest builder never hides a wood flaw."),
        v("sturdy", "/ˈstɜːr.di/", "adjective", "Strongly built and hard to break.", "They crafted a sturdy table for the school."),
        v("craftsman", "/ˈkræfts.mən/", "noun", "A skilled worker who makes things by hand.", "A true craftsman takes pride in unseen work."),
        v("measure", "/ˈmeʒ.ər/", "verb", "To find the exact size or length.", "Measure twice before cutting the cedar board."),
        v("varnish", "/ˈvɑːr.nɪʃ/", "noun", "A clear coat that protects polished wood.", "Smooth varnish gave the door a warm shine."),
        v("reputation", "/ˌrep.jʊˈteɪ.ʃən/", "noun", "What people know and trust about you.", "Honest work builds an unshakable reputation."),
        // Book 4
        v("orchard", "/ˈɔːr.tʃərd/", "noun", "A field planted with fruit trees.", "Sunlight filtered through the apricot orchard."),
        v("ripe", "/raɪp/", "adjective", "Fully grown and sweet to eat.", "They picked ripe peaches into wicker baskets."),
        v("crate", "/kreɪt/", "noun", "A slatted wooden box for shipping fruit.", "Each wooden crate was weighed fairly."),
        v("scale", "/skeɪl/", "noun", "A device used to weigh goods accurately.", "The brass scale balanced smoothly at zero."),
        v("fairness", "/ˈfer.nəs/", "noun", "Treating every buyer and seller equally.", "Fairness in trade brings lasting blessings."),
        v("bargain", "/ˈbɑːr.ɡɪn/", "noun", "A good deal agreed upon politely.", "Both merchants smiled at their fair bargain."),
        v("wholesome", "/ˈhoʊl.səm/", "adjective", "Healthy, pure, and good for body and soul.", "Wholesome fruit nourished the village families."),
        v("abundant", "/əˈbʌn.dənt/", "adjective", "Plentiful and more than enough.", "Rain brought an abundant autumn harvest."),
        // Book 5
        v("compass", "/ˈkʌm.pəs/", "noun", "A tool whose needle points north.", "The pocket compass guided them through fog."),
        v("trail", "/treɪl/", "noun", "A rough footpath through hills or woods.", "They stayed carefully on the marked trail."),
        v("mist", "/mɪst/", "noun", "A thin cloud hovering close to the ground.", "Morning mist rose softly above the valley."),
        v("ridge", "/rɪdʒ/", "noun", "The narrow top edge along a hill.", "From the ridge, they saw the village lights."),
        v("echo", "/ˈek.oʊ/", "noun", "A sound bouncing back from cliffs or walls.", "His friendly call sent a clear echo back."),
        v("cautious", "/ˈkɔː.ʃəs/", "adjective", "Careful to avoid danger or mistakes.", "Cautious steps kept everyone safe on wet rock."),
        v("guide", "/ɡaɪd/", "verb", "To lead someone safely along a path.", "He stayed back to guide the younger hikers."),
        v("summit", "/ˈsʌm.ɪt/", "noun", "The highest peak of a mountain.", "Cool wind greeted them at the rocky summit."),
        // Book 6
        v("loom", "/luːm/", "noun", "A wooden frame used for weaving cloth.", "Bright wool threads stretched across the loom."),
        v("pattern", "/ˈpæt.ərn/", "noun", "A repeated decorative design.", "She wove a geometric star pattern neatly."),
        v("thread", "/θred/", "noun", "A thin twisted strand of cotton or silk.", "Golden thread bordered the woven rug."),
        v("dye", "/daɪ/", "noun", "Natural color used to tint cloth.", "Pomegranate peels made a warm amber dye."),
        v("fabric", "/ˈfæb.rɪk/", "noun", "Woven cloth used for garments or rugs.", "Soft cotton fabric felt cool in summer."),
        v("stitch", "/stɪtʃ/", "noun", "One neat loop of thread sewn by needle.", "Every tiny stitch showed patient skill."),
        v("artisan", "/ˈɑːr.tɪ.zən/", "noun", "A talented maker of handmade goods.", "The village artisan taught young apprentices."),
        v("heritage", "/ˈher.ɪ.tɪdʒ/", "noun", "Valuable traditions passed down over time.", "Weaving preserved the town's rich heritage."),
        // Book 7
        v("bridge", "/brɪdʒ/", "noun", "A structure built to cross a river.", "The stone bridge linked two friendly towns."),
        v("stream", "/striːm/", "noun", "A small lively flowing river.", "Clear snowmelt sang down the mountain stream."),
        v("current", "/ˈkʌr.ənt/", "noun", "The steady forward flow of water.", "Spring rain made the river current swift."),
        v("boulder", "/ˈboʊl.dər/", "noun", "A very large rounded rock.", "Water splashed around a mossy gray boulder."),
        v("repair", "/rɪˈper/", "verb", "To fix something broken or worn.", "Villagers gathered early to repair the rail."),
        v("coop", "/kuːp/", "noun", "A clean wooden shelter for hens.", "They mended the latch on the wooden coop."),
        v("volunteer", "/ˌvɒl.ənˈtɪr/", "verb", "To offer help freely without pay.", "Teens gladly volunteer to paint the community hall."),
        v("unity", "/ˈjuː.nɪ.ti/", "noun", "Standing together in harmony and care.", "Unity turns heavy chores into joyful work."),
        // Book 8
        v("apotheke", "/əˈpɒθ.ə.ki/", "noun", "A traditional herbal remedy shop.", "Dried mint hung neatly in the herbal shop."),
        v("herbal", "/ˈhɜːr.bəl/", "adjective", "Made from natural healing plants.", "Warm herbal tea soothed her tired throat."),
        v("soothe", "/suːð/", "verb", "To calm pain, worry, or discomfort.", "Kind words soothe an anxious heart."),
        v("remedy", "/ˈrem.ə.di/", "noun", "A helpful treatment or solution.", "Honey and warm ginger make a classic remedy."),
        v("mortar", "/ˈmɔːr.tər/", "noun", "A heavy stone bowl for crushing spices.", "He ground cardamom in a brass mortar."),
        v("label", "/ˈleɪ.bəl/", "noun", "A neat paper tag naming what is inside.", "Every glass jar carried a clear ink label."),
        v("careful", "/ˈker.fəl/", "adjective", "Paying close attention to stay safe.", "Be careful when pouring hot chamomile tea."),
        v("recover", "/rɪˈkʌv.ər/", "verb", "To become strong and healthy again.", "Rest helped the neighbor recover swiftly."),
        // Book 9
        v("journal", "/ˈdʒɜːr.nəl/", "noun", "A personal book of daily thoughts.", "She wrote three grateful thoughts in her journal."),
        v("sketch", "/sketʃ/", "noun", "A quick simple pencil drawing.", "He drew a neat sketch of the courtyard arch."),
        v("inkwell", "/ˈɪŋk.wel/", "noun", "A small glass jar holding writing ink.", "A brass inkwell rested beside his reed pen."),
        v("calligraphy", "/kəˈlɪɡ.rə.fi/", "noun", "Beautiful artistic handwriting.", "Graceful calligraphy framed the school hall."),
        v("headline", "/ˈhed.laɪn/", "noun", "The bold title of a news story.", "The student paper printed an inspiring headline."),
        v("interview", "/ˈɪn.tər.vjuː/", "verb", "To ask someone questions to learn their story.", "She asked to interview the retired baker."),
        v("accurate", "/ˈæk.jʊ.rət/", "adjective", "Exact, true, and free from error.", "Always check facts to keep reports accurate."),
        v("publish", "/ˈpʌb.lɪʃ/", "verb", "To print and share writing with readers.", "They hoped to publish the village chronicle."),
        // Book 10
        v("compassion", "/kəmˈpæʃ.ən/", "noun", "Deep warm sympathy that moves you to help.", "Compassion led him to share his warm coat."),
        v("guest", "/ɡest/", "noun", "A visitor welcomed into your home.", "Honoring a guest is a cherished tradition."),
        v("hospitality", "/ˌhɒs.pɪˈtæl.ə.ti/", "noun", "Warm, generous care shown to visitors.", "The village was famous for its hospitality."),
        v("courtesy", "/ˈkɜːr.tə.si/", "noun", "Polite, thoughtful grace in speech.", "Speaking with courtesy calms tense moments."),
        v("gratitude", "/ˈɡræt.ɪ.tjuːd/", "noun", "A thankful heart expressed in words and deeds.", "Daily gratitude multiplies quiet happiness."),
        v("serene", "/səˈriːn/", "adjective", "Calm, clear, and deeply peaceful.", "The courtyard fountain sounded serene at dusk."),
        v("sincere", "/sɪnˈsɪr/", "adjective", "Genuine, truthful, and from the heart.", "A sincere apology heals wounded feelings."),
        v("harmony", "/ˈhɑːr.mə.ni/", "noun", "Living together in peace and agreement.", "Kind neighbors live in lasting harmony.")
    )

    // ==================== LEVEL 4 (A2+ Pre-Intermediate — 80 Story & Dialogue Words) ====================
    private val level4Words: List<VocabSpec> = listOf(
        // Book 1
        v("hesitate", "/ˈhez.ɪ.teɪt/", "verb", "To pause briefly before deciding.", "Do not hesitate to speak up for fairness."),
        v("clasp", "/klæsp/", "noun", "A small metal catch that closes a box.", "The brass clasp clicked tightly shut."),
        v("mutter", "/ˈmʌt.ər/", "verb", "To speak in a low, unclear voice.", "He began to mutter before taking a calm breath."),
        v("insist", "/ɪnˈsɪst/", "verb", "To state firmly and refuse to give in.", "She had to insist on returning the extra change."),
        v("witness", "/ˈwɪt.nəs/", "noun", "Someone who sees an event happen.", "A fair witness tells only the exact truth."),
        v("verify", "/ˈver.ɪ.faɪ/", "verb", "To check carefully that something is true.", "Always verify a rumor before repeating it."),
        v("resolve", "/rɪˈzɒlv/", "verb", "To find a calm, fair solution.", "Honest dialogue helped resolve the dispute."),
        v("relieved", "/rɪˈliːvd/", "adjective", "Happy and calm after worry passes.", "Everyone felt relieved once the truth emerged."),
        // Book 2
        v("caravan", "/ˈkær.ə.væn/", "noun", "A group of travelers journeying together.", "The trading caravan rested beside the oasis."),
        v("canteen", "/kænˈtiːn/", "noun", "A portable flask for carrying drinking water.", "He refilled each traveler's water canteen."),
        v("horizon", "/həˈraɪ.zən/", "noun", "The distant line where earth meets sky.", "Gold light spread along the desert horizon."),
        v("shelter", "/ˈʃel.tər/", "verb", "To protect someone from storm or heat.", "Thick stone walls shelter guests from desert winds."),
        v("rations", "/ˈræʃ.ənz/", "noun", "Carefully measured supplies of food.", "They shared their travel rations fairly."),
        v("beacon", "/ˈbiː.kən/", "noun", "A guiding light visible from far away.", "The hilltop lantern served as a bright beacon."),
        v("endure", "/ɪnˈdjʊr/", "verb", "To stay strong through difficulty.", "Patience helps travelers endure steep roads."),
        v("triumph", "/ˈtraɪ.ʌmf/", "noun", "A joyful victory won through perseverance.", "Reaching the pass together felt like a triumph."),
        // Book 3
        v("apprentice", "/əˈpren.tɪs/", "noun", "A beginner learning a craft from a master.", "The young apprentice sanded every joint smoothly."),
        v("chisel", "/ˈtʃɪz.əl/", "noun", "A sharp tool used to carve wood or stone.", "He shaped the cedar curve with a fine chisel."),
        v("blueprint", "/ˈbluː.prɪnt/", "noun", "A detailed plan drawn before building.", "They checked every measurement on the blueprint."),
        v("precision", "/prɪˈsɪʒ.ən/", "noun", "Exact care and accuracy in work.", "The clockmaker worked with quiet precision."),
        v("shortcut", "/ˈʃɔːrt.kʌt/", "noun", "A faster way that sometimes skips quality.", "Never take a dishonest shortcut in your craft."),
        v("durable", "/ˈdjʊr.ə.bəl/", "adjective", "Built to stay strong for many years.", "Seasoned oak makes a durable doorway."),
        v("mastery", "/ˈmæs.tər.i/", "noun", "Deep, complete skill gained by practice.", "Patient daily effort leads to true mastery."),
        v("signature", "/ˈsɪɡ.nə.tʃər/", "noun", "A maker's personal mark of pride.", "Clean finishing was the workshop's signature."),
        // Book 4
        v("parcel", "/ˈpɑːr.səl/", "noun", "A neatly bundled shipment or gift.", "The courier delivered the sealed parcel on time."),
        v("courier", "/ˈkʊr.i.ər/", "noun", "A messenger who carries important letters.", "The reliable courier rode through morning mist."),
        v("dispatch", "/dɪˈspætʃ/", "verb", "To send a message or package promptly.", "They dispatch urgent letters before noon."),
        v("seal", "/siːl/", "verb", "To close tightly with wax or a stamp.", "He pressed wax to seal the official scroll."),
        v("route", "/ruːt/", "noun", "The planned road from start to finish.", "Snow forced them to choose a safer route."),
        v("detour", "/ˈdiː.tʊr/", "noun", "A longer side path around a blocked road.", "The muddy detour still led safely to town."),
        v("punctuality", "/ˌpʌŋk.tʃuˈæl.ə.ti/", "noun", "The habit of always being on time.", "Punctuality shows respect for other people."),
        v("dependable", "/dɪˈpen.də.bəl/", "adjective", "Always trustworthy and steady.", "Everyone praised the dependable young rider."),
        // Book 5
        v("gossip", "/ˈɡɒs.ɪp/", "noun", "Unkind talk about people behind their backs.", "Refusing gossip protects friendships and honor."),
        v("rumor", "/ˈruː.mər/", "noun", "An unconfirmed story passed from person to person.", "One hasty rumor can hurt an innocent name."),
        v("clarify", "/ˈklær.ɪ.faɪ/", "verb", "To explain clearly so confusion disappears.", "A calm question helped clarify the misunderstanding."),
        v("defend", "/dɪˈfend/", "verb", "To speak up to protect someone fairly.", "True friends defend you when you are absent."),
        v("dignity", "/ˈdɪɡ.nɪ.ti/", "noun", "Quiet self-respect and noble bearing.", "He answered harsh words with calm dignity."),
        v("reconcile", "/ˈrek.ən.saɪl/", "verb", "To make peace and become friends again.", "Both neighbors chose to reconcile before sunset."),
        v("forgive", "/fərˈɡɪv/", "verb", "To let go of resentment warmly.", "Choosing to forgive frees your own heart."),
        v("courage", "/ˈkʌr.ɪdʒ/", "noun", "Inner strength to stand up for what is right.", "Speaking gently yet firmly takes real courage."),
        // Book 6
        v("harvest", "/ˈhɑːr.vɪst/", "verb", "To gather ripe crops from the field.", "Families gathered to harvest golden wheat."),
        v("granary", "/ˈɡræn.ər.i/", "noun", "A dry storehouse for keeping grain safe.", "The stone granary stayed cool all summer."),
        v("surplus", "/ˈsɜːr.pləs/", "noun", "Extra supply beyond what you need.", "They shared their grain surplus with neighbors."),
        v("drought", "/draʊt/", "noun", "A long dry spell with very little rain.", "Careful saving protected the town during drought."),
        v("irrigate", "/ˈɪr.ɪ.ɡeɪt/", "verb", "To bring water through channels to crops.", "Stone canals irrigate the terraced olive groves."),
        v("fertile", "/ˈfɜːr.taɪl/", "adjective", "Rich soil that grows healthy plants well.", "River silt kept the valley floor fertile."),
        v("steward", "/ˈstjuː.ərd/", "noun", "Someone trusted to care wisely for resources.", "Every farmer is a steward of the land."),
        v("prosper", "/ˈprɒs.pər/", "verb", "To grow well and thrive happily.", "Fair towns prosper when people help one another."),
        // Book 7
        v("lighthouse", "/ˈlaɪt.haʊs/", "noun", "A tall coastal tower that warns ships.", "The coastal lighthouse swept its beam through fog."),
        v("harbor", "/ˈhɑːr.bər/", "noun", "A calm sheltered bay for boats.", "Fishing boats anchored safely in the harbor."),
        v("tide", "/taɪd/", "noun", "The regular rise and fall of sea water.", "The evening tide crept up the rocky shore."),
        v("anchor", "/ˈæŋ.kər/", "noun", "A heavy iron hook that holds a boat still.", "Sailors lowered the iron anchor near the pier."),
        v("pier", "/pɪr/", "noun", "A wooden walkway built out over water.", "Lanterns glowed along the quiet harbor pier."),
        v("drift", "/drɪft/", "verb", "To float slowly with wind or water.", "A loose rowboat began to drift toward the rocks."),
        v("rescue", "/ˈres.kjuː/", "verb", "To save someone or something from danger.", "Quick teamwork helped rescue the wooden skiff."),
        v("vigilant", "/ˈvɪdʒ.ɪ.lənt/", "adjective", "Alert and carefully watching for trouble.", "The vigilant keeper spotted the frayed rope."),
        // Book 8
        v("archive", "/ˈɑːr.kaɪv/", "noun", "A collection of important historical records.", "Old city deeds rested inside the stone archive."),
        v("scroll", "/skroʊl/", "noun", "A rolled sheet of paper with writing.", "A neat ribbon tied the historical scroll."),
        v("preserve", "/prɪˈzɜːrv/", "verb", "To protect something so it lasts safely.", "Clean cedar chests preserve delicate manuscripts."),
        v("ink", "/ɪŋk/", "noun", "Colored liquid used for writing.", "Deep walnut ink stayed clear after a century."),
        v("dedication", "/ˌded.ɪˈkeɪ.ʃən/", "noun", "Loyal, wholehearted commitment to a task.", "Her quiet dedication saved the town chronicle."),
        v("curate", "/kjʊˈreɪt/", "verb", "To select and care for items thoughtfully.", "He helped curate the heritage book display."),
        v("chronicle", "/ˈkrɒn.ɪ.kəl/", "noun", "A written story of events in time order.", "The village chronicle honored humble builders."),
        v("legacy", "/ˈleɡ.ə.si/", "noun", "Good work that continues helping future people.", "Teaching others leaves a bright legacy."),
        // Book 9
        v("debate", "/dɪˈbeɪt/", "noun", "A respectful discussion of different views.", "The student debate stayed polite and lively."),
        v("persuade", "/pərˈsweɪd/", "verb", "To convince someone with clear reasons.", "Calm facts persuade better than loud voices."),
        v("listen", "/ˈlɪs.ən/", "verb", "To pay close attention to another speaker.", "Wise leaders listen carefully before replying."),
        v("respectful", "/rɪˈspekt.fəl/", "adjective", "Showing polite honor toward others.", "Keep a respectful tone even when disagreeing."),
        v("compromise", "/ˈkɒm.prə.maɪz/", "noun", "A fair middle ground where both sides agree.", "They reached a smart compromise everyone liked."),
        v("insight", "/ˈɪn.saɪt/", "noun", "A clear, deep understanding of a problem.", "Her quiet insight solved the scheduling clash."),
        v("eloquent", "/ˈel.ə.kwənt/", "adjective", "Speaking clearly, gracefully, and persuasively.", "His eloquent closing earned warm applause."),
        v("modest", "/ˈmɒd.ɪst/", "adjective", "Not boasting about your own achievements.", "She stayed modest even after winning first place."),
        // Book 10
        v("mentor", "/ˈmen.tər/", "noun", "A wise, experienced guide who teaches you.", "Every young learner treasures a patient mentor."),
        v("counsel", "/ˈkaʊn.səl/", "noun", "Thoughtful, trustworthy advice.", "He sought his grandfather's wise counsel."),
        v("reflect", "/rɪˈflekt/", "verb", "To think quietly and deeply about something.", "Pause each evening to reflect with gratitude."),
        v("habit", "/ˈhæb.ɪt/", "noun", "Something you do regularly every day.", "Reading ten pages daily is a golden habit."),
        v("discipline", "/ˈdɪs.ɪ.plɪn/", "noun", "Steady self-control that keeps you on track.", "Gentle discipline turns dreams into real skill."),
        v("character", "/ˈkær.ɪk.tər/", "noun", "The inner moral qualities that define you.", "Noble character shines brightest under pressure."),
        v("noble", "/ˈnoʊ.bəl/", "adjective", "Honorable, generous, and high-minded.", "Forgiving a rival is a truly noble choice."),
        v("wisdom", "/ˈwɪz.dəm/", "noun", "Using knowledge with kindness and good judgment.", "True wisdom always walks beside humility.")
    )

    // ==================== LEVEL 5 (B1 Intermediate — 80 Expressive Narrative Words) ====================
    private val level5Words: List<VocabSpec> = listOf(
        // Book 1
        v("calibrate", "/ˈkæl.ɪ.breɪt/", "verb", "To adjust an instrument for exact accuracy.", "Zayd learned to calibrate delicate brass compasses."),
        v("pivot", "/ˈpɪv.ət/", "noun", "The central pin on which a needle turns.", "Dust had slowed the compass needle's pivot."),
        v("parchment", "/ˈpɑːrtʃ.mənt/", "noun", "Fine thick paper used for special documents.", "An official parchment lay tucked beneath the dial."),
        v("temptation", "/tempˈteɪ.ʃən/", "noun", "A strong pull to do something wrong.", "Firm principles help you resist sudden temptation."),
        v("intact", "/ɪnˈtækt/", "adjective", "Complete, whole, and untouched.", "He returned the wax seal completely intact."),
        v("guild", "/ɡɪld/", "noun", "An association of skilled craftsmen.", "The harbor guild honored trustworthy artisans."),
        v("maritime", "/ˈmær.ɪ.taɪm/", "adjective", "Connected with the sea and shipping.", "He became keeper of the maritime clockhouse."),
        v("oath", "/oʊθ/", "noun", "A solemn promise to uphold a duty.", "A craftsman's oath protects every client's trust."),
        // Book 2
        v("blizzard", "/ˈblɪz.ərd/", "noun", "A heavy snowstorm with biting wind.", "A sudden blizzard halted the mountain express."),
        v("satchel", "/ˈsætʃ.əl/", "noun", "A sturdy leather shoulder bag.", "A lone leather satchel rested on the bench."),
        v("timetable", "/ˈtaɪm.teɪ.bəl/", "noun", "A printed schedule of times and stops.", "A handwritten clinic timetable lay inside."),
        v("physician", "/fɪˈzɪʃ.ən/", "noun", "A medical doctor who treats patients.", "The exhausted physician breathed a sigh of relief."),
        v("vial", "/vaɪ.əl/", "noun", "A small glass bottle holding medicine.", "Every chilled vial remained safe inside the case."),
        v("commuter", "/kəˈmjuː.tər/", "noun", "Someone who travels regularly between places.", "Warm tea comforted every cold commuter."),
        v("discreet", "/dɪˈskriːt/", "adjective", "Careful to keep private matters protected.", "He stayed discreet while verifying the bag's owner."),
        v("prompt", "/prɒmpt/", "adjective", "Done quickly without wasting time.", "Prompt action protected dozens of mountain patients."),
        // Book 3
        v("architect", "/ˈɑːr.kɪ.tekt/", "noun", "A designer of buildings and arches.", "The young architect studied every weight-bearing arch."),
        v("mortar", "/ˈmɔːr.tər/", "noun", "Lime paste that binds building stones.", "Fresh lime mortar sealed the courtyard stonework."),
        v("foundation", "/faʊnˈdeɪ.ʃən/", "noun", "The solid base supporting a structure.", "Honesty is the foundation of every lasting home."),
        v("reinforce", "/ˌriː.ɪnˈfɔːrs/", "verb", "To make a structure stronger and safer.", "They chose to reinforce the cracked stone pillar."),
        v("inspection", "/ɪnˈspek.ʃən/", "noun", "A thorough safety check.", "The bridge passed its spring inspection easily."),
        v("conscience", "/ˈkɒn.ʃəns/", "noun", "The inner voice guiding right from wrong.", "His conscience would not allow a hidden flaw."),
        v("commission", "/kəˈmɪʃ.ən/", "noun", "An official order to create important work.", "The town council offered him a new commission."),
        v("enduring", "/ɪnˈdjʊr.ɪŋ/", "adjective", "Lasting strongly through many decades.", "Careful workmanship creates enduring beauty."),
        // Book 4
        v("ledger", "/ˈledʒ.ər/", "noun", "A formal account book of money and goods.", "Every silver coin was noted in the ledger."),
        v("audit", "/ˈɔː.dɪt/", "noun", "A careful review of financial records.", "A surprise audit revealed her spotless honesty."),
        v("discrepancy", "/dɪˈskrep.ən.si/", "noun", "An unexpected difference between two figures.", "She spotted a small discrepancy in the receipt."),
        v("transparent", "/trænsˈpær.ənt/", "adjective", "Open, clear, and hiding nothing.", "Transparent records earn everyone's confidence."),
        v("reimburse", "/ˌriː.ɪmˈbɜːrs/", "verb", "To pay back money owed fairly.", "He insisted on a receipt to reimburse the buyer."),
        v("treasurer", "/ˈtreʒ.ər.ər/", "noun", "The person trusted with community funds.", "The neighborhood elected her as group treasurer."),
        v("scruple", "/ˈskruː.pəl/", "noun", "A careful feeling about doing what is right.", "He handled charity funds with utmost scruple."),
        v("accountable", "/əˈkaʊn.tə.bəl/", "adjective", "Responsible for explaining your actions.", "Good leaders stay accountable to those they serve."),
        // Book 5
        v("reconcile", "/ˈrek.ən.saɪl/", "verb", "To restore peace after an argument.", "A gentle meal helped the brothers reconcile."),
        v("grudge", "/ɡrʌdʒ/", "noun", "Old anger held onto for too long.", "Letting go of a grudge lightens the heart."),
        v("misstep", "/ˈmɪs.step/", "noun", "An accidental error in judgment.", "He admitted his misstep with calm humility."),
        v("mediator", "/ˈmiː.di.eɪ.tər/", "noun", "A fair peacemaker who helps two sides talk.", "Uncle served as a patient mediator between them."),
        v("empathy", "/ˈem.pə.θi/", "noun", "Understanding another person's feelings deeply.", "Empathy turns sharp words into gentle listening."),
        v("cordial", "/ˈkɔːr.dʒəl/", "adjective", "Warm, polite, and genuinely friendly.", "Their cordial greeting surprised the whole street."),
        v("gesture", "/ˈdʒes.tʃər/", "noun", "A thoughtful action showing care.", "Bringing fresh figs was a kind gesture of peace."),
        v("kinship", "/ˈkɪn.ʃɪp/", "noun", "Warm family closeness and loyalty.", "Keeping ties of kinship brings deep barakah."),
        // Book 6
        v("anonymous", "/əˈnɒn.ɪ.məs/", "adjective", "Given or done without revealing your name.", "An anonymous envelope paid the winter fuel bill."),
        v("benefactor", "/ˈben.ɪ.fæk.tər/", "noun", "A kind giver who supports people in need.", "The town never guessed who their benefactor was."),
        v("dignified", "/ˈdɪɡ.nɪ.faɪd/", "adjective", "Showing calm pride and self-respect.", "Quiet charity keeps receivers feeling dignified."),
        v("stipend", "/ˈstaɪ.pend/", "noun", "A regular allowance supporting a student.", "The modest stipend covered books and housing."),
        v("discreetly", "/dɪˈskriːt.li/", "adverb", "Quietly without drawing public attention.", "She placed the grocery basket discreetly by dusk."),
        v("alleviate", "/əˈliː.vi.eɪt/", "verb", "To ease hardship or heavy worry.", "One thoughtful act can alleviate a heavy burden."),
        v("selfless", "/ˈsel.fləs/", "adjective", "Caring for others ahead of yourself.", "Selfless service leaves a lasting glow."),
        v("blessing", "/ˈbles.ɪŋ/", "noun", "Quiet abundance and peace in life.", "Hidden kindness returns as unexpected blessing."),
        // Book 7
        v("botanist", "/ˈbɒt.ə.nɪst/", "noun", "A scientist who studies plants and trees.", "The young botanist cataloged desert medicinal herbs."),
        v("specimen", "/ˈspes.ɪ.mən/", "noun", "A single sample studied carefully.", "She pressed each dried leaf specimen neatly."),
        v("graft", "/ɡræft/", "verb", "To join a healthy shoot onto another tree.", "He learned how to graft sweet fig branches."),
        v("nursery", "/ˈnɜːr.sər.i/", "noun", "A garden where young saplings are raised.", "The village nursery gifted olive saplings freely."),
        v("canopy", "/ˈkæn.ə.pi/", "noun", "The leafy overhead shade of tall trees.", "A green canopy cooled the summer walkway."),
        v("pollinate", "/ˈpɒl.ɪ.neɪt/", "verb", "To carry pollen so blossoms form fruit.", "Honeybees gently pollinate the spring orchard."),
        v("sustain", "/səˈsteɪn/", "verb", "To keep healthy and alive over time.", "Clean springs sustain the entire highland valley."),
        v("thrive", "/θraɪv/", "verb", "To grow vigorously and flourish.", "With patience and water, young seedlings thrive."),
        // Book 8
        v("astronomer", "/əˈstrɒn.ə.mər/", "noun", "A scholar who studies stars and planets.", "The astronomer charted the crescent moon rise."),
        v("astrolabe", "/ˈæs.trə.leɪb/", "noun", "An ancient brass tool for measuring stars.", "Fine arcs were etched onto the brass astrolabe."),
        v("crescent", "/ˈkres.ənt/", "noun", "The curved thin shape of a new moon.", "A silver crescent shone above the minaret."),
        v("constellation", "/ˌkɒn.stəˈleɪ.ʃən/", "noun", "A recognizable group of stars in the sky.", "Travelers navigated by a bright northern constellation."),
        v("observatory", "/əbˈzɜːr.və.tər.i/", "noun", "A high place built for watching the sky.", "Cool breezes swept the hilltop observatory."),
        v("calculate", "/ˈkæl.kjʊ.leɪt/", "verb", "To work out numbers accurately.", "She learned to calculate sunset times cleanly."),
        v("curiosity", "/ˌkjʊr.iˈɒs.ə.ti/", "noun", "Eager desire to understand how things work.", "Healthy curiosity fuels lifelong learning."),
        v("wonder", "/ˈwʌn.dər/", "noun", "Deep awe at the beauty of creation.", "Stargazing filled the students with quiet wonder."),
        // Book 9
        v("diplomat", "/ˈdɪp.lə.mæt/", "noun", "A skilled peacemaker representing a group.", "A calm diplomat listens twice before speaking."),
        v("treaty", "/ˈtriː.ti/", "noun", "A formal agreement for fair cooperation.", "Both trading towns signed a fair water treaty."),
        v("clause", "/klɔːz/", "noun", "One specific rule inside an agreement.", "He read every clause aloud so nothing stayed hidden."),
        v("negotiate", "/nɪˈɡoʊ.ʃi.eɪt/", "verb", "To talk calmly to reach a fair deal.", "They met at dawn to negotiate market hours."),
        v("mutual", "/ˈmjuː.tʃu.əl/", "adjective", "Shared equally by both sides.", "Good trade rests on mutual respect."),
        v("candor", "/ˈkæn.dər/", "noun", "Honest, open, straightforward speech.", "Her calm candor earned the council's trust."),
        v("accord", "/əˈkɔːrd/", "noun", "Peaceful agreement between communities.", "The two villages celebrated their water accord."),
        v("stewardship", "/ˈstjuː.ərd.ʃɪp/", "noun", "Responsible, ethical care of shared gifts.", "True leadership is humble stewardship."),
        // Book 10
        v("perseverance", "/ˌpɜːr.sɪˈvɪr.əns/", "noun", "Steady effort that refuses to quit.", "Perseverance turned a slow start into fluency."),
        v("resilience", "/rɪˈzɪl.jəns/", "noun", "Strength to bounce back after setbacks.", "Calm faith builds quiet resilience."),
        v("milestone", "/ˈmaɪl.stoʊn/", "noun", "An important point reached on a journey.", "Finishing fifty stories is a proud milestone."),
        v("endeavor", "/ɪnˈdev.ər/", "noun", "A sincere, purposeful effort.", "May every noble endeavor bring good fruit."),
        v("altruism", "/ˈæl.tru.ɪ.zəm/", "noun", "Unselfish care for others' wellbeing.", "Altruism strengthens every neighborhood."),
        v("equanimity", "/ˌek.wəˈnɪm.ə.ti/", "noun", "Calm steadiness of mind under stress.", "He met unexpected news with equanimity."),
        v("fortitude", "/ˈfɔːr.tɪ.tjuːd/", "noun", "Quiet bravery during long trials.", "Fortitude keeps your principles steady."),
        v("flourish", "/ˈflʌr.ɪʃ/", "verb", "To blossom and succeed richly.", "Communities flourish where truthfulness rules.")
    )
}
