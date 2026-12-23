package com.example.data

/**
 * 400 curated level-graded English vocabulary words for Levels 6–10 (80 words per level, 8 per book).
 * Combined with Levels 1–5 and core story words, Wellspoken teaches 1,200 progressive English words.
 */
internal object ExpandedVocabLevels6To10 {

    private fun v(word: String, phonetic: String, pos: String, meaning: String, example: String) =
        VocabSpec(word, phonetic, pos, meaning, example)

    fun allWordsForLevel(level: Int): List<VocabSpec> = when (level) {
        6 -> level6Words
        7 -> level7Words
        8 -> level8Words
        9 -> level9Words
        10 -> level10Words
        else -> emptyList()
    }

    fun extraWordsForBook(level: Int, bookNumber: Int): List<VocabSpec> {
        val pool = allWordsForLevel(level)
        val start = ((bookNumber - 1).coerceIn(0, 9)) * 8
        return if (start + 8 <= pool.size) pool.subList(start, start + 8) else emptyList()
    }

    // ==================== LEVEL 6 (B1+ Upper Bridge — 80 Words) ====================
    private val level6Words: List<VocabSpec> = listOf(
        // Book 1
        v("watchman", "/ˈwɒtʃ.mən/", "noun", "A night guardian who keeps a neighborhood safe.", "The watchman walked the quiet lanes till dawn."),
        v("lantern-lit", "/ˈlæn.tərn lɪt/", "adjective", "Gently illuminated by warm lanterns.", "They strolled down the lantern-lit archway."),
        v("alertness", "/əˈlɜːrt.nəs/", "noun", "Quick, sharp awareness of what is happening.", "His quiet alertness prevented a fire near the pier."),
        v("suspicious", "/səˈspɪʃ.əs/", "adjective", "Appearing unusual and needing a careful check.", "Smoke curling from a shut shed looked suspicious."),
        v("douse", "/daʊs/", "verb", "To pour water quickly to put out flames.", "Neighbors rushed to douse the smoldering embers."),
        v("ember", "/ˈem.bər/", "noun", "A small glowing piece of hot charcoal.", "One stray ember can spark dry straw."),
        v("gratitude", "/ˈɡræt.ɪ.tjuːd/", "noun", "Deep thankfulness for protection or help.", "The shopkeepers expressed heartfelt gratitude."),
        v("commend", "/kəˈmend/", "verb", "To praise someone publicly for good work.", "The elders rose to commend his swift action."),
        // Book 2
        v("manuscript", "/ˈmæn.jʊ.skrɪpt/", "noun", "A hand-written book or historical document.", "The leather case protected a fragile manuscript."),
        v("curator", "/kjʊˈreɪ.tər/", "noun", "An expert who cares for museum collections.", "The curator examined the binding with white gloves."),
        v("authentic", "/ɔːˈθen.tɪk/", "adjective", "Real, genuine, and not a copy.", "Watermarks proved the ancient folio was authentic."),
        v("provenance", "/ˈprɒv.ə.nəns/", "noun", "The recorded history of where an item came from.", "Careful records confirmed the scroll's provenance."),
        v("forger", "/ˈfɔːr.dʒər/", "noun", "Someone who tries to make fake documents.", "Sharp ink analysis caught the clever forger."),
        v("folio", "/ˈfoʊ.li.oʊ/", "noun", "A large folded sheet in an old book.", "She gently turned each numbered parchment folio."),
        v("catalogue", "/ˈkæt.əl.ɒɡ/", "verb", "To list and organize items systematically.", "Volunteers helped catalogue three hundred books."),
        v("scholarship", "/ˈskɒl.ər.ʃɪp/", "noun", "Serious, careful academic learning.", "Honest scholarship never hides inconvenient facts."),
        // Book 3
        v("reservoir", "/ˈrez.ə.vwɑːr/", "noun", "A large basin storing water for a town.", "Winter rains filled the highland reservoir."),
        v("sluice", "/sluːs/", "noun", "A sliding gate controlling water flow.", "He opened the cedar sluice evenly for every field."),
        v("quota", "/ˈkwoʊ.tə/", "noun", "A fair fixed share assigned to each person.", "Each orchard received its honest water quota."),
        v("tamper", "/ˈtæm.pər/", "verb", "To interfere secretly in a dishonest way.", "Nobody dared tamper with the village water gate."),
        v("allocate", "/ˈæl.ə.keɪt/", "verb", "To divide and share resources fairly.", "Fair leaders allocate water based on real need."),
        v("equitable", "/ˈek.wɪ.tə.bəl/", "adjective", "Just, balanced, and fair to all sides.", "Their equitable plan satisfied upstream and downstream farms."),
        v("scarcity", "/ˈsker.sə.ti/", "noun", "A time when vital supplies run low.", "Dry seasons test fairness during water scarcity."),
        v("abundance", "/əˈbʌn.dəns/", "noun", "A rich, overflowing supply.", "Careful sharing turns scarcity into abundance."),
        // Book 4
        v("ferry", "/ˈfer.i/", "noun", "A boat that carries passengers across water.", "The dawn ferry crossed the misty strait smoothly."),
        v("moor", "/mʊr/", "verb", "To tie a boat securely to a dock.", "Sailors moor their vessels firmly before a squall."),
        v("squall", "/skwɔːl/", "noun", "A sudden sharp burst of wind and rain.", "Dark clouds signaled an afternoon sea squall."),
        v("helm", "/helm/", "noun", "The steering wheel or tiller of a boat.", "The seasoned captain kept a steady hand on the helm."),
        v("beacon", "/ˈbiː.kən/", "noun", "A bright signal light guiding boats home.", "The harbor beacon flashed clearly through sea spray."),
        v("cargo", "/ˈkɑːr.ɡoʊ/", "noun", "Goods carried by ship or truck.", "Dry tarps shielded the flour cargo from spray."),
        v("navigate", "/ˈnæv.ɪ.ɡeɪt/", "verb", "To steer safely along a planned course.", "She learned to navigate rocky coves by compass."),
        v("haven", "/ˈheɪ.vən/", "noun", "A safe, peaceful shelter from danger.", "The quiet cove offered a welcome haven."),
        // Book 5
        v("appraise", "/əˈpreɪz/", "verb", "To judge the honest value of an item.", "An upright jeweler will appraise stones fairly."),
        v("gemstone", "/ˈdʒem.stoʊn/", "noun", "A precious cut mineral like emerald or ruby.", "A clear green gemstone caught the morning light."),
        v("flawless", "/ˈflɔː.ləs/", "adjective", "Completely free of defects or cracks.", "The crystal lens was polished nearly flawless."),
        v("deception", "/dɪˈsep.ʃən/", "noun", "Tricking someone by hiding the truth.", "Trade built on deception collapses quickly."),
        v("integrity", "/ɪnˈteɡ.rə.ti/", "noun", "Unbroken honesty even when profit tempts you.", "His integrity turned strangers into lifelong clients."),
        v("candor", "/ˈkæn.dər/", "noun", "Refreshing honesty without hiding flaws.", "Buyers deeply admired the merchant's candor."),
        v("valuation", "/ˌvæl.juˈeɪ.ʃən/", "noun", "A fair stated price of something's worth.", "He wrote an honest valuation on the slip."),
        v("patron", "/ˈpeɪ.trən/", "noun", "A loyal customer or supporter of craft.", "Word spread quickly among every market patron."),
        // Book 6
        v("quarry", "/ˈkwɒr.i/", "noun", "A hillside site where building stone is cut.", "Pale limestone came from the northern quarry."),
        v("mason", "/ˈmeɪ.sən/", "noun", "A skilled builder who shapes and lays stone.", "The master mason fitted every arch without gaps."),
        v("keystone", "/ˈkiː.stoʊn/", "noun", "The central top stone locking an arch firm.", "Trust acts like the keystone of a family."),
        v("plumb", "/plʌm/", "adjective", "Perfectly straight and vertical.", "A weighted string checked that the wall stood plumb."),
        v("carve", "/kɑːrv/", "verb", "To cut delicate designs into stone or wood.", "Artisans carve geometric rosettes around the doorway."),
        v("courtyard", "/ˈkɔːrt.jɑːrd/", "noun", "An open sunlit garden framed by arches.", "Pomegranates ripened inside the quiet courtyard."),
        v("symmetrical", "/sɪˈmet.rɪ.kəl/", "adjective", "Balanced equally on both sides.", "The archway showed crisp symmetrical proportions."),
        v("monument", "/ˈmɒn.jʊ.mənt/", "noun", "A lasting work honoring something noble.", "The school fountain became a monument to service."),
        // Book 7
        v("dispensary", "/dɪˈspen.sər.i/", "noun", "A clinic room where medicines are prepared.", "Clean glass jars lined the community dispensary."),
        v("dosage", "/ˈdoʊ.sɪdʒ/", "noun", "The exact safe amount of medicine to take.", "She double-checked every label and dosage."),
        v("antiseptic", "/ˌæn.tiˈsep.tɪk/", "adjective", "Keeping wounds clean and free of germs.", "He kept every cloth spotless and antiseptic."),
        v("triage", "/ˈtriː.ɑːʒ/", "noun", "Deciding who needs urgent care first.", "Calm triage helped the clinic treat everyone swiftly."),
        v("recuperate", "/rɪˈkuː.pə.reɪt/", "verb", "To regain strength after illness.", "Quiet rest helped the traveler recuperate fully."),
        v("compassionate", "/kəmˈpæʃ.ə.nət/", "adjective", "Caring deeply and gently for those in pain.", "A compassionate healer listens with full patience."),
        v("diligent", "/ˈdɪl.ɪ.dʒənt/", "adjective", "Thorough, careful, and steadily hardworking.", "The diligent nurse checked temperatures on time."),
        v("solace", "/ˈsɒl.ɪs/", "noun", "Gentle comfort during worry or sorrow.", "Warm words offered solace to anxious families."),
        // Book 8
        v("caravanserai", "/ˌkær.əˈvæn.sə.raɪ/", "noun", "A historic courtyard inn for road travelers.", "Merchants rested safely inside the caravanserai."),
        v("wayfarer", "/ˈweɪ.fer.ər/", "noun", "A person traveling on foot along a road.", "Hot tea always awaited every tired wayfarer."),
        v("provision", "/prəˈvɪʒ.ən/", "noun", "Food and supplies prepared for a trip.", "They packed dates and flatbread as road provision."),
        v("hospitality", "/ˌhɒs.pɪˈtæl.ə.ti/", "noun", "Generous warmth offered to guests.", "True hospitality welcomes rich and poor alike."),
        v("refuge", "/ˈref.juːdʒ/", "noun", "A safe shelter from storm or hardship.", "The stone inn offered refuge from winter winds."),
        v("lantern", "/ˈlæn.tərn/", "noun", "A shielded flame guiding night travelers.", "One bright lantern hung over the open gate."),
        v("gratify", "/ˈɡræt.ɪ.faɪ/", "verb", "To bring warm pleasure and satisfaction.", "Hearing kind prayers seemed to gratify the host."),
        v("kinship", "/ˈkɪn.ʃɪp/", "noun", "A warm bond of shared humanity.", "Shared bread built instant kinship among strangers."),
        // Book 9
        v("council", "/ˈkaʊn.səl/", "noun", "A group chosen to make fair local decisions.", "The village council met under the shade tree."),
        v("petition", "/pəˈtɪʃ.ən/", "noun", "A polite formal request signed by neighbors.", "Families brought a calm petition for a crosswalk."),
        v("deliberate", "/dɪˈlɪb.ə.reɪt/", "verb", "To think through options carefully before deciding.", "Elders deliberate calmly before passing a rule."),
        v("consensus", "/kənˈsen.səs/", "noun", "General agreement reached by everyone.", "Patient listening produced a warm consensus."),
        v("impartial", "/ɪmˈpɑːr.ʃəl/", "adjective", "Fair and neutral, favoring no single side.", "Every community needs an impartial listener."),
        v("grievance", "/ˈɡriː.vəns/", "noun", "A fair complaint about an unfair problem.", "She presented her grievance politely and clearly."),
        v("remedy", "/ˈrem.ə.di/", "verb", "To put right something that went wrong.", "The town acted swiftly to remedy the broken bridge."),
        v("civic", "/ˈsɪv.ɪk/", "adjective", "Relating to caring for one's town and neighbors.", "Cleaning the park showed proud civic spirit."),
        // Book 10
        v("chronometer", "/krəˈnɒm.ɪ.tər/", "noun", "An ultra-accurate timepiece for navigation.", "The brass chronometer ticked with steady grace."),
        v("pendulum", "/ˈpen.djʊ.ləm/", "noun", "A swinging weight that keeps a clock steady.", "The long brass pendulum kept perfect rhythm."),
        v("gears", "/ɡɪrz/", "noun", "Toothed wheels that turn together inside machines.", "Tiny oiled gears moved smoothly without friction."),
        v("meticulous", "/məˈtɪk.jʊ.ləs/", "adjective", "Showing extreme care for tiny details.", "Meticulous work turned brass into living art."),
        v("synchronize", "/ˈsɪŋ.krə.naɪz/", "verb", "To set clocks so they show the exact same time.", "They synchronize the town square clock at noon."),
        v("precision", "/prɪˈsɪʒ.ən/", "noun", "Exactness and clean control.", "Watchmaking rewards steady hands and precision."),
        v("craft", "/kræft/", "noun", "A skilled trade practiced with excellence.", "He passed his honored craft to three pupils."),
        v("excellence", "/ˈek.səl.əns/", "noun", "Doing every task to the highest standard.", "Ihsan means striving for excellence in all deeds.")
    )

    // ==================== LEVEL 7 (B2 Upper-Intermediate — 80 Words) ====================
    private val level7Words: List<VocabSpec> = listOf(
        // Book 1
        v("barometer", "/bəˈrɒm.ɪ.tər/", "noun", "An instrument that measures air pressure to predict weather.", "The brass barometer signaled a sudden pressure drop."),
        v("anemometer", "/ˌæn.ɪˈmɒm.ɪ.tər/", "noun", "A spinning gauge that measures wind speed.", "The tower anemometer spun rapidly in the gust."),
        v("meteorologist", "/ˌmiː.ti.əˈrɒl.ə.dʒɪst/", "noun", "A scientist who studies and forecasts weather.", "The young meteorologist checked every reading twice."),
        v("forecast", "/ˈfɔːr.kɑːst/", "noun", "A careful prediction of upcoming weather.", "His accurate forecast saved four valley villages."),
        v("plunge", "/plʌndʒ/", "noun", "A sudden sharp drop downward.", "He logged an abrupt pressure plunge in minutes."),
        v("dispatcher", "/dɪˈspætʃ.ər/", "noun", "A coordinator who sends urgent alerts and vehicles.", "The village dispatcher rang the shelter bells immediately."),
        v("verify", "/ˈver.ɪ.faɪ/", "verb", "To confirm facts through independent checks.", "He climbed the tower to verify the wind shift."),
        v("commendation", "/ˌkɒm.enˈdeɪ.ʃən/", "noun", "Official praise for brave or diligent service.", "Four councils sent letters of warm commendation."),
        // Book 2
        v("bindery", "/ˈbaɪn.də.ri/", "noun", "A workshop where books are stitched and restored.", "Cedar oil perfumed the peaceful old bindery."),
        v("flyleaf", "/ˈflaɪ.liːf/", "noun", "A blank protective page at the start of a book.", "Fine ink shimmered on the hidden flyleaf."),
        v("watermark", "/ˈwɔː.tər.mɑːrk/", "noun", "A faint emblem pressed into paper during making.", "A crescent watermark authenticated the century."),
        v("lexicographer", "/ˌlek.sɪˈkɒɡ.rə.fər/", "noun", "A scholar who writes and compiles dictionaries.", "It was a draft by a renowned lexicographer."),
        v("archival", "/ɑːrˈkaɪ.vəl/", "adjective", "Safe for preserving priceless documents long-term.", "He slipped the page into a clean archival sleeve."),
        v("custodian", "/kʌsˈtoʊ.di.ən/", "noun", "A trusted guardian of valuable heritage.", "An honest craftsman acts as a faithful custodian."),
        v("restoration", "/ˌres.təˈreɪ.ʃən/", "noun", "Carefully returning an aged object to health.", "He led the restoration of the historic library wing."),
        v("unblemished", "/ʌnˈblem.ɪʃt/", "adjective", "Pure, spotless, and free of dishonesty.", "His unblemished trust earned the university's respect."),
        // Book 3
        v("aqueduct", "/ˈæk.wɪ.dʌkt/", "noun", "A stone channel carrying water over distance.", "The hillside aqueduct fed three valley orchards."),
        v("engineer", "/ˌen.dʒɪˈnɪr/", "noun", "A specialist who designs safe structures.", "The civil engineer inspected the bridge piers."),
        v("gradient", "/ˈɡreɪ.di.ənt/", "noun", "The gentle slope of a channel or road.", "A smooth gradient kept water flowing steadily."),
        v("sediment", "/ˈsed.ɪ.mənt/", "noun", "Fine sand or silt settled at the bottom.", "Clearing river sediment kept the intake pure."),
        v("integrity", "/ɪnˈteɡ.rə.ti/", "noun", "Structural strength as well as moral honesty.", "They tested the dam's structural integrity before winter."),
        v("blueprint", "/ˈbluː.prɪnt/", "noun", "An exact engineering drawing.", "She checked every pillar against the blueprint."),
        v("sustainable", "/səˈsteɪ.nə.bəl/", "adjective", "Able to continue healthily for generations.", "Sustainable irrigation protects both soil and springs."),
        v("steward", "/ˈstjuː.ərd/", "verb", "To manage shared land or water wisely.", "Engineers steward water for future generations."),
        // Book 4
        v("pharmacist", "/ˈfɑːr.mə.sɪst/", "noun", "A licensed specialist who prepares safe medicine.", "The calm pharmacist noticed the mismatched label."),
        v("compound", "/ˈkɒm.paʊnd/", "verb", "To mix ingredients with exact scientific care.", "He took care to compound the herbal syrup cleanly."),
        v("verify", "/ˈver.ɪ.faɪ/", "verb", "To double-check before releasing anything.", "She paused to verify the doctor's handwritten note."),
        v("precaution", "/prɪˈkɔː.ʃən/", "noun", "A smart safety step taken ahead of time.", "One extra precaution protected a child's health."),
        v("protocol", "/ˈproʊ.tə.kɒl/", "noun", "A clear step-by-step safety rule.", "Following clinic protocol prevents avoidable errors."),
        v("conscientious", "/ˌkɒn.ʃiˈen.ʃəs/", "adjective", "Doing every duty with deep care and honor.", "Conscientious workers never rush vital checks."),
        v("reassure", "/ˌriː.əˈʃʊr/", "verb", "To calm someone's fear with clear truth.", "Her gentle voice helped reassure the worried parent."),
        v("welfare", "/ˈwel.fer/", "noun", "Health, safety, and daily wellbeing.", "Public welfare always outweighs quick profit."),
        // Book 5
        v("cartographer", "/kɑːrˈtɒɡ.rə.fər/", "noun", "A skilled maker of accurate maps.", "The cartographer marked every mountain spring clearly."),
        v("topography", "/təˈpɒɡ.rə.fi/", "noun", "The natural hills, valleys, and shape of land.", "Knowing local topography kept hikers off cliffs."),
        v("landmark", "/ˈlænd.mɑːrk/", "noun", "A clear feature that helps you know where you are.", "The ancient olive tree served as a key landmark."),
        v("compassion", "/kəmˈpæʃ.ən/", "noun", "Kindness paired with practical action.", "He shared his map out of genuine compassion."),
        v("expedition", "/ˌek.spəˈdɪʃ.ən/", "noun", "An organized journey of study or discovery.", "The highland expedition cataloged rare wild herbs."),
        v("accurate", "/ˈæk.jʊ.rət/", "adjective", "Completely faithful to real measurements.", "Accurate charts protect every mountain traveler."),
        v("terrain", "/təˈreɪn/", "noun", "The physical ground surface of an area.", "Steep rocky terrain required sturdy boots."),
        v("corridor", "/ˈkɒr.ɪ.dɔːr/", "noun", "A safe narrow pass between two regions.", "The green valley corridor connected both towns."),
        // Book 6
        v("auditor", "/ˈɔː.dɪ.tər/", "noun", "An independent checker of public accounts.", "The fair auditor praised the spotless charity books."),
        v("endowment", "/ɪnˈdaʊ.mənt/", "noun", "A lasting charitable fund supporting good works.", "A civic endowment funded the free library."),
        v("fiduciary", "/fɪˈdjuː.ʃər.i/", "adjective", "Bound by law and honor to guard others' funds.", "Trustees hold a solemn fiduciary duty."),
        v("ledger", "/ˈledʒ.ər/", "noun", "A complete register of income and spending.", "Every single coin matched the public ledger."),
        v("transparency", "/trænsˈpær.ən.si/", "noun", "Complete openness so anyone can verify truth.", "Financial transparency builds deep community faith."),
        v("allocation", "/ˌæl.əˈkeɪ.ʃən/", "noun", "Fair distribution of funds to real needs.", "Smart allocation brought books to rural classrooms."),
        v("beneficiary", "/ˌben.ɪˈfɪʃ.ər.i/", "noun", "A person who receives support from a trust.", "Every student became a beneficiary of the endowment."),
        v("probity", "/ˈproʊ.bə.ti/", "noun", "Strict honesty and uprightness in public trust.", "Her financial probity inspired the entire city."),
        // Book 7
        v("mediator", "/ˈmiː.di.eɪ.tər/", "noun", "A neutral peacemaker guiding fair talks.", "The mediator invited both guilds to share tea."),
        v("arbitrate", "/ˈɑːr.bɪ.treɪt/", "verb", "To hear both sides and decide fairly.", "Elders asked the retired judge to arbitrate."),
        v("deadlock", "/ˈded.lɒk/", "noun", "A standstill where neither side will budge.", "One gentle question broke the week-long deadlock."),
        v("concession", "/kənˈseʃ.ən/", "noun", "A willing compromise offered for peace.", "A small mutual concession saved both workshops."),
        v("stipulate", "/ˈstɪp.jʊ.leɪt/", "verb", "To state a clear fair term in writing.", "They chose to stipulate shared market mornings."),
        v("amity", "/ˈæm.ɪ.ti/", "noun", "Peaceful friendship between groups.", "Amity returned to the harbor by Friday noon."),
        v("forbearance", "/fɔːrˈber.əns/", "noun", "Patient self-control when provoked.", "Forbearance cools anger before it spreads."),
        v("resolution", "/ˌrez.əˈluː.ʃən/", "noun", "A firm, lasting settlement of a conflict.", "Everyone signed the fair resolution gladly."),
        // Book 8
        v("observant", "/əbˈzɜːr.vənt/", "adjective", "Quick to notice small important details.", "An observant reader catches hidden clues early."),
        v("deduce", "/dɪˈdjuːs/", "verb", "To figure out truth logically from evidence.", "She was able to deduce how the leak began."),
        v("hypothesis", "/haɪˈpɒθ.ə.sɪs/", "noun", "A thoughtful idea waiting to be tested.", "He tested his hypothesis calmly before speaking."),
        v("evidence", "/ˈev.ɪ.dəns/", "noun", "Clear facts that prove what happened.", "Never judge a matter without solid evidence."),
        v("corroborate", "/kəˈrɒb.ə.reɪt/", "verb", "To confirm a fact with a second source.", "Two independent notes corroborate her account."),
        v("scrutiny", "/ˈskruː.tɪ.ni/", "noun", "Close, careful inspection of every detail.", "Truth always welcomes honest scrutiny."),
        v("revelation", "/ˌrev.əˈleɪ.ʃən/", "noun", "A surprising discovery of hidden truth.", "The missing ledger brought a joyful revelation."),
        v("vindicate", "/ˈvɪn.dɪ.keɪt/", "verb", "To prove an unfairly blamed person innocent.", "Clear proof arrived to vindicate the apprentice."),
        // Book 9
        v("orchardist", "/ˈɔːr.tʃər.dɪst/", "noun", "A grower who tends fruit trees with care.", "The wise orchardist planted shade trees for travelers."),
        v("cultivate", "/ˈkʌl.tɪ.veɪt/", "verb", "To nurture plants or noble habits steadily.", "Cultivate patience and gratitude every morning."),
        v("pruning", "/ˈpruː.nɪŋ/", "noun", "Trimming dry branches so trees grow stronger.", "Winter pruning brought sweeter spring figs."),
        v("bountiful", "/ˈbaʊn.tɪ.fəl/", "adjective", "Giving generously in large amounts.", "The orchard yielded a bountiful autumn crop."),
        v("pollen", "/ˈpɒl.ən/", "noun", "Fine golden dust that helps blossoms bear fruit.", "Spring bees carried pollen across the valley."),
        v("conservation", "/ˌkɒn.sərˈveɪ.ʃən/", "noun", "Protecting nature from waste or harm.", "Water conservation keeps desert towns green."),
        v("regenerate", "/rɪˈdʒen.ə.reɪt/", "verb", "To renew and bring back healthy life.", "Compost helped regenerate the tired hillside soil."),
        v("abundance", "/əˈbʌn.dəns/", "noun", "Rich plenty shared warmly with others.", "Generous stewardship invites lasting abundance."),
        // Book 10
        v("pedagogy", "/ˈped.ə.ɡɒdʒ.i/", "noun", "The thoughtful art of teaching others well.", "Kind pedagogy makes hard subjects feel welcoming."),
        v("curriculum", "/kəˈrɪk.jʊ.ləm/", "noun", "The planned sequence of lessons in a school.", "Stories enriched the school's English curriculum."),
        v("articulate", "/ɑːrˈtɪk.jʊ.lət/", "adjective", "Able to express ideas clearly and gracefully.", "Reading daily helps learners become articulate."),
        v("illuminate", "/ɪˈluː.mɪ.neɪt/", "verb", "To make a difficult idea bright and clear.", "A good story can illuminate timeless ethics."),
        v("mentorship", "/ˈmen.tər.ʃɪp/", "noun", "Patient guidance offered to younger learners.", "Grateful students passed their mentorship forward."),
        v("humility", "/hjuːˈmɪl.ɪ.ti/", "noun", "Modest awareness that there is always more to learn.", "True knowledge always deepens humility."),
        v("exemplar", "/ɪɡˈzem.plɑːr/", "noun", "A shining model worth following.", "Her kindness made her a quiet exemplar."),
        v("aspire", "/əˈspaɪər/", "verb", "To aim high toward a noble goal.", "Young scholars aspire to serve their communities.")
    )

    // ==================== LEVEL 8 (B2+ Fluent Reader — 80 Words) ====================
    private val level8Words: List<VocabSpec> = listOf(
        // Book 1
        v("dilemma", "/dɪˈlem.ə/", "noun", "A difficult choice between two weighty paths.", "He faced a quiet dilemma between profit and fairness."),
        v("rectify", "/ˈrek.tɪ.faɪ/", "verb", "To correct an unfair mistake completely.", "She moved swiftly to rectify the billing error."),
        v("magnanimous", "/mæɡˈnæn.ɪ.məs/", "adjective", "Generous and forgiving toward a rival.", "His magnanimous pardon stunned the courtroom."),
        v("testimony", "/ˈtes.tɪ.mə.ni/", "noun", "A formal truthful statement of what happened.", "Her clear testimony cleared the innocent merchant."),
        v("overturn", "/ˌoʊ.vərˈtɜːrn/", "verb", "To reverse an unfair earlier decision.", "Fresh evidence helped overturn the harsh penalty."),
        v("redress", "/rɪˈdres/", "noun", "Fair correction for a wrong suffered.", "The council granted full redress to the family."),
        v("principled", "/ˈprɪn.sɪ.pəld/", "adjective", "Guided firmly by high moral standards.", "Principled courage protects the vulnerable."),
        v("exonerate", "/ɪɡˈzɒn.ə.reɪt/", "verb", "To clear someone completely from false blame.", "The receipt arrived to exonerate the courier."),
        // Book 2
        v("mercantile", "/ˈmɜːr.kən.taɪl/", "adjective", "Relating to merchants and fair trade.", "The harbor had a proud mercantile tradition."),
        v("monopoly", "/məˈnɒp.ə.li/", "noun", "Unfair control of an entire market by one seller.", "He refused to join an unfair flour monopoly."),
        v("hoarding", "/ˈhɔːr.dɪŋ/", "noun", "Secretly hiding needed goods to raise prices.", "Islamic ethics strictly forbid food hoarding."),
        v("fair-minded", "/ˌferˈmaɪn.dɪd/", "adjective", "Judging people and trade without bias.", "Fair-minded traders keep markets trustworthy."),
        v("underwrite", "/ˌʌn.dərˈraɪt/", "verb", "To support and guarantee a helpful project.", "Merchants joined to underwrite the community well."),
        v("solvency", "/ˈsɒl.vən.si/", "noun", "Having enough honest funds to pay all debts.", "Careful records protected the workshop's solvency."),
        v("reputable", "/ˈrep.jʊ.tə.bəl/", "adjective", "Widely respected for honest dealing.", "A reputable name outlives every quick gain."),
        v("barakah", "/ˈbær.ə.kə/", "noun", "Lasting divine blessing and quiet increase.", "Honest weights invite barakah into every home."),
        // Book 3
        v("whistleblower", "/ˈwɪs.əl.bloʊ.ər/", "noun", "Someone brave enough to report unsafe wrongdoing.", "The quiet inspector became an honest whistleblower."),
        v("compliance", "/kəmˈplaɪ.əns/", "noun", "Following safety rules faithfully.", "Strict compliance kept every bridge girder safe."),
        v("negligence", "/ˈneɡ.lɪ.dʒəns/", "noun", "Careless failure to perform a vital duty.", "He refused to stay silent about safety negligence."),
        v("safeguard", "/ˈseɪf.ɡɑːrd/", "noun", "A clear rule designed to prevent harm.", "Double checks act as a vital safeguard."),
        v("repercussion", "/ˌriː.pərˈkʌʃ.ən/", "noun", "An unintended consequence of an action.", "Cutting corners carries serious repercussions."),
        v("steadfast", "/ˈsted.fæst/", "adjective", "Firm and loyal even under heavy pressure.", "She stayed steadfast despite angry warnings."),
        v("accountability", "/əˌkaʊn.təˈbɪl.ə.ti/", "noun", "Willingness to answer honestly for your actions.", "Accountability turns good intentions into safe results."),
        v("commendable", "/kəˈmen.də.bəl/", "adjective", "Worthy of genuine respect and praise.", "His commendable honesty saved travelers from harm."),
        // Book 4
        v("sanctuary", "/ˈsæŋk.tʃu.er.i/", "noun", "A calm protected refuge for people or nature.", "The cedar grove became a peaceful sanctuary."),
        v("watershed", "/ˈwɔː.tər.ʃed/", "noun", "High land draining rainwater into a valley.", "Protecting the watershed kept streams clear."),
        v("erosion", "/ɪˈroʊ.ʒən/", "noun", "Slow wearing away of soil by wind or water.", "Tree roots prevented hillside soil erosion."),
        v("reforest", "/ˌriːˈfɒr.ɪst/", "verb", "To plant new trees where woods were lost.", "Youth groups gathered to reforest the ridge."),
        v("ecosystem", "/ˈiː.koʊ.sɪs.təm/", "noun", "A living community of plants, water, and creatures.", "Every spring nourishes a delicate ecosystem."),
        v("interdependent", "/ˌɪn.tər.dɪˈpen.dənt/", "adjective", "Relying closely on one another to thrive.", "Upstream and downstream villages are interdependent."),
        v("custodianship", "/kʌsˈtoʊ.di.ən.ʃɪp/", "noun", "Caring guardianship of land and water.", "True custodianship honors generations yet unborn."),
        v("verdant", "/ˈvɜːr.dənt/", "adjective", "Lush, fresh, and brightly green.", "Five summers later, the hillside turned verdant."),
        // Book 5
        v("reconciliation", "/ˌrek.ən.sɪl.iˈeɪ.ʃən/", "noun", "Healing a rift and restoring warm peace.", "A single humble letter opened reconciliation."),
        v("animosity", "/ˌæn.ɪˈmɒs.ə.ti/", "noun", "Bitter hostility between former friends.", "Patience melted years of quiet animosity."),
        v("olive-branch", "/ˈɒl.ɪv bræntʃ/", "noun", "A warm gesture offering peace.", "Sharing dates at dawn was a sincere olive-branch."),
        v("humility", "/hjuːˈmɪl.ɪ.ti/", "noun", "Setting pride aside to do what is right.", "Humility makes the first step toward peace easy."),
        v("forgiving", "/fərˈɡɪv.ɪŋ/", "adjective", "Willing to pardon and move forward warmly.", "A forgiving spirit sleeps without bitterness."),
        v("empathize", "/ˈem.pə.θaɪz/", "verb", "To step into another person's shoes kindly.", "Once they began to empathize, tension vanished."),
        v("cordiality", "/ˌkɔːr.dʒiˈæl.ə.ti/", "noun", "Warm, genuine politeness and goodwill.", "Cordiality returned to the courtyard gatherings."),
        v("amends", "/əˈmendz/", "noun", "Fair actions taken to heal a past wrong.", "He gladly made full amends without excuses."),
        // Book 6
        v("philanthropy", "/fɪˈlæn.θrə.pi/", "noun", "Generous giving that uplifts whole communities.", "Quiet philanthropy built the village reading room."),
        v("discreet", "/dɪˈskriːt/", "adjective", "Respecting privacy without boasting.", "Discreet charity honors the receiver's dignity."),
        v("indigent", "/ˈɪn.dɪ.dʒənt/", "adjective", "Facing real hardship and needing support.", "The winter fund quietly helped indigent elders."),
        v("compassion", "/kəmˈpæʃ.ən/", "noun", "Tender care that acts immediately.", "Compassion sees need before anyone asks."),
        v("sustenance", "/ˈsʌs.tə.nəns/", "noun", "Wholesome food and daily essentials.", "Warm bread provided daily sustenance for travelers."),
        v("self-effacing", "/ˌself.ɪˈfeɪ.sɪŋ/", "adjective", "Modestly avoiding praise or spotlight.", "The self-effacing donor slipped away before dawn."),
        v("benevolent", "/bəˈnev.ə.lənt/", "adjective", "Kind-hearted and dedicated to doing good.", "A benevolent neighbor transforms an entire street."),
        v("munificence", "/mjuːˈnɪf.ɪ.səns/", "noun", "Extraordinary, open-handed generosity.", "Her quiet munificence funded ten scholarships."),
        // Book 7
        v("discourse", "/ˈdɪs.kɔːrs/", "noun", "Thoughtful, structured discussion of ideas.", "Courteous discourse sharpens every mind."),
        v("nuance", "/ˈnjuː.ɑːns/", "noun", "A subtle, important shade of meaning.", "Good listeners notice every nuance in tone."),
        v("fallacy", "/ˈfæl.ə.si/", "noun", "A mistaken claim built on faulty logic.", "She politely uncovered the hidden fallacy."),
        v("cogent", "/ˈkoʊ.dʒənt/", "adjective", "Clear, logical, and deeply convincing.", "His cogent summary united the whole hall."),
        v("counterpoint", "/ˈkaʊn.tər.pɔɪnt/", "noun", "A respectful opposing view that adds balance.", "She offered a thoughtful counterpoint with a smile."),
        v("rebuttal", "/rɪˈbʌt.əl/", "noun", "A calm factual answer to an objection.", "His brief rebuttal relied on verified records."),
        v("eloquence", "/ˈel.ə.kwəns/", "noun", "Graceful, clear, moving expression.", "True eloquence pairs clarity with sincerity."),
        v("equitable", "/ˈek.wɪ.tə.bəl/", "adjective", "Balanced and fair to every participant.", "The debate ended with an equitable proposal."),
        // Book 8
        v("treatise", "/ˈtriː.tɪs/", "noun", "A careful book exploring one subject deeply.", "The scholar penned a concise treatise on optics."),
        v("empirical", "/ɪmˈpɪr.ɪ.kəl/", "adjective", "Based on real testing and direct observation.", "Empirical experiments replaced old guesswork."),
        v("prism", "/ˈprɪz.əm/", "noun", "Clear glass that splits white light into colors.", "Sunlight through a prism painted the stone wall."),
        v("refraction", "/rɪˈfræk.ʃən/", "noun", "The gentle bending of light through glass or water.", "He measured refraction angles with steady patience."),
        v("apparatus", "/ˌæp.əˈreɪ.təs/", "noun", "Carefully built tools for an experiment.", "Clean brass apparatus filled the bright study."),
        v("rigor", "/ˈrɪɡ.ər/", "noun", "Thorough, disciplined accuracy in study.", "Scientific rigor requires testing every claim twice."),
        v("breakthrough", "/ˈbreɪk.θruː/", "noun", "An exciting sudden leap in understanding.", "Months of calm notes led to a breakthrough."),
        v("acknowledge", "/əkˈnɒl.ɪdʒ/", "verb", "To give fair credit openly to others.", "Noble scholars always acknowledge their helpers."),
        // Book 9
        v("stewardship", "/ˈstjuː.ərd.ʃɪp/", "noun", "Ethical care of something entrusted to you.", "Public trust demands spotless stewardship."),
        v("custody", "/ˈkʌs.tə.di/", "noun", "Protective safekeeping of a valuable item.", "The heirloom seal remained safe in his custody."),
        v("fidelity", "/fɪˈdel.ə.ti/", "noun", "Unwavering loyalty to truth and promises.", "Fidelity to one's word shines in hard times."),
        v("unflinching", "/ʌnˈflɪn.tʃɪŋ/", "adjective", "Steady and brave without backing down.", "Her unflinching honesty inspired the whole team."),
        v("conscientious", "/ˌkɒn.ʃiˈen.ʃəs/", "adjective", "Guided by careful moral awareness.", "Conscientious service never cuts hidden corners."),
        v("uphold", "/ʌpˈhoʊld/", "verb", "To defend and maintain a fair standard.", "Every guild member swore to uphold fair weights."),
        v("unimpeachable", "/ˌʌn.ɪmˈpiː.tʃə.bəl/", "adjective", "Beyond doubt in honesty and character.", "His unimpeachable record ended all suspicion."),
        v("trustworthy", "/ˈtrʌst.wɜːr.ði/", "adjective", "Reliable and deserving complete confidence.", "Becoming trustworthy is life's finest title."),
        // Book 10
        v("perennial", "/pəˈren.i.əl/", "adjective", "Enduring and renewed season after season.", "Honesty and mercy are perennial virtues."),
        v("compass", "/ˈkʌm.pəs/", "noun", "An inner guide pointing toward what is right.", "A sound moral compass steadies every choice."),
        v("equanimity", "/ˌek.wəˈnɪm.ə.ti/", "noun", "Graceful calm during sudden storms.", "She answered sharp criticism with equanimity."),
        v("magnanimity", "/ˌmæɡ.nəˈnɪm.ə.ti/", "noun", "Greatness of soul shown through forgiveness.", "Magnanimity turns former rivals into allies."),
        v("rectitude", "/ˈrek.tɪ.tjuːd/", "noun", "Straight, unwavering moral uprightness.", "He led the provincial council with quiet rectitude."),
        v("altruistic", "/ˌæl.truˈɪs.tɪk/", "adjective", "Motivated purely by care for others.", "Altruistic deeds ripple far beyond sight."),
        v("luminous", "/ˈluː.mɪ.nəs/", "adjective", "Radiant, clear, and inspiring.", "Her luminous kindness lifted the entire room."),
        v("transcend", "/trænˈsend/", "verb", "To rise nobly above petty anger or greed.", "True wisdom helps us transcend small quarrels.")
    )

    // ==================== LEVEL 9 (C1 Advanced — 80 Refined Literary Words) ====================
    private val level9Words: List<VocabSpec> = listOf(
        // Book 1
        v("magistrate", "/ˈmædʒ.ɪ.streɪt/", "noun", "A local judge who administers fair law.", "The magistrate reviewed the land registry carefully."),
        v("dossier", "/ˈdɒs.i.eɪ/", "noun", "A complete file of documents on one case.", "He read every page inside the water dossier."),
        v("plaintiff", "/ˈpleɪn.tɪf/", "noun", "The person bringing a formal claim to court.", "The plaintiff turned out to be his childhood mentor."),
        v("intermediary", "/ˌɪn.tərˈmiː.di.ər.i/", "noun", "A go-between carrying messages between two sides.", "Judge Hassan politely dismissed the smooth intermediary."),
        v("registry", "/ˈredʒ.ɪ.stri/", "noun", "An official historical book of public records.", "The 1890 registry guaranteed shared water rights."),
        v("communal", "/kəˈmjuː.nəl/", "adjective", "Shared fairly by the entire community.", "The mountain spring was a protected communal trust."),
        v("jurisdiction", "/ˌdʒʊr.ɪsˈdɪk.ʃən/", "noun", "Official authority to judge a legal matter.", "He kept his jurisdiction free from favoritism."),
        v("precedent", "/ˈpres.ɪ.dənt/", "noun", "A fair earlier ruling that guides future cases.", "His recusal set an admirable civic precedent."),
        // Book 2
        v("patina", "/pəˈtiː.nə/", "noun", "A soft aged sheen formed naturally on old brass.", "X-rays revealed fine engraving beneath green patina."),
        v("thesis", "/ˈθiː.sɪs/", "noun", "A scholar's main reasoned argument in a book.", "Clearer evidence overturned his four-year thesis."),
        v("inscription", "/ɪnˈskrɪp.ʃən/", "noun", "Words finely carved or etched into metal or stone.", "A tiny inscription named the true clockmaker."),
        v("candid", "/ˈkæn.dɪd/", "adjective", "Brave, open, and completely truthful.", "Colleagues applauded his candid correction on stage."),
        v("corroboration", "/kəˌrɒb.əˈreɪ.ʃən/", "noun", "Solid confirmation from fresh evidence.", "The high-resolution scan gave clear corroboration."),
        v("erratum", "/ɪˈrɑː.təm/", "noun", "An honest published correction of an error.", "He halted the press rather than hide an erratum."),
        v("renown", "/rɪˈnaʊn/", "noun", "Widespread respect earned through excellence.", "Truth mattered more to him than personal renown."),
        v("attribution", "/ˌæt.rɪˈbjuː.ʃən/", "noun", "Giving proper credit to the true creator.", "The astronomer of Fez received rightful attribution."),
        // Book 3
        v("chronicle", "/ˈkrɒn.ɪ.kəl/", "verb", "To record historical events truthfully.", "She set out to chronicle the harbor guild's history."),
        v("palimpsest", "/ˈpæl.ɪmp.sest/", "noun", "An old parchment showing faint earlier writing beneath.", "Soft light revealed a verse beneath the palimpsest."),
        v("colophon", "/ˈkɒl.ə.fɒn/", "noun", "A scribe's closing note naming date and place.", "The book's colophon named its humble copyist."),
        v("veracity", "/vəˈræs.ə.ti/", "noun", "Faithful devotion to exact factual truth.", "Every historian guards the veracity of sources."),
        v("meticulous", "/məˈtɪk.jʊ.ləs/", "adjective", "Painstakingly careful with every detail.", "Meticulous cross-checking saved the translation."),
        v("elucidate", "/ɪˈluː.sɪ.deɪt/", "verb", "To make a complex passage crystal clear.", "Margin notes helped elucidate the rare idiom."),
        v("compendium", "/kəmˈpen.di.əm/", "noun", "A rich collected volume of essential knowledge.", "The library housed a botanical compendium."),
        v("unbiased", "/ʌnˈbaɪ.əst/", "adjective", "Free from personal prejudice or slant.", "Unbiased inquiry honors truth above ego."),
        // Book 4
        v("stewardship", "/ˈstjuː.ərd.ʃɪp/", "noun", "Wise, accountable care for a public trust.", "True authority is a test of stewardship."),
        v("proviso", "/prəˈvaɪ.zoʊ/", "noun", "A clear safeguarding condition in a deed.", "The founder added a proviso protecting free access."),
        v("trusteeship", "/trʌsˈtiː.ʃɪp/", "noun", "Holding property solely for others' benefit.", "She guarded the school endowment in pure trusteeship."),
        v("bequest", "/bɪˈkwest/", "noun", "A generous gift left to serve future generations.", "The scholar's library was a public bequest."),
        v("unencumbered", "/ˌʌn.ɪnˈkʌm.bərd/", "adjective", "Free from hidden strings or selfish debt.", "Her donation arrived pure and unencumbered."),
        v("covenant", "/ˈkʌv.ə.nənt/", "noun", "A sacred, binding pledge of mutual faithfulness.", "Honoring a covenant builds unbreakable trust."),
        v("disinterested", "/dɪsˈɪn.trɪs.tɪd/", "adjective", "Completely free from selfish personal gain.", "Disinterested counsel is rare and priceless."),
        v("exemplary", "/ɪɡˈzem.plər.i/", "adjective", "So good it serves as an inspiring model.", "Her exemplary fairness calmed the entire assembly."),
        // Book 5
        v("conciliatory", "/kənˈsɪl.i.ə.tər.i/", "adjective", "Aimed gently at making peace and healing anger.", "His conciliatory tone lowered voices instantly."),
        v("forbearance", "/fɔːrˈber.əns/", "noun", "Dignified patience when someone speaks harshly.", "Forbearance is strength held under wise control."),
        v("clemency", "/ˈklem.ən.si/", "noun", "Merciful kindness when you hold power to punish.", "Choosing clemency won a lifelong loyal friend."),
        v("rapprochement", "/ˌræp.rɒʃˈmɒ̃/", "noun", "A warm renewal of peaceful relations.", "Quiet dialogue brought a lasting rapprochement."),
        v("magnanimous", "/mæɡˈnæn.ɪ.məs/", "adjective", "Nobly generous in forgiving an opponent.", "A magnanimous heart never gloats in victory."),
        v("redemptive", "/rɪˈdemp.tɪv/", "adjective", "Bringing healing, growth, and fresh hope.", "Honest apology carries quiet redemptive grace."),
        v("demeanor", "/dɪˈmiː.nər/", "noun", "Outward calm manner and polite bearing.", "His serene demeanor steadied the worried crowd."),
        v("graciousness", "/ˈɡreɪ.ʃəs.nəs/", "noun", "Warm, polished kindness toward everyone.", "Graciousness elevates every human encounter."),
        // Book 6
        v("apothecary", "/əˈpɒθ.ə.kər.i/", "noun", "A traditional master of medicinal herbs.", "The apothecary recorded every dosage with precision."),
        v("botanical", "/bəˈtæn.ɪ.kəl/", "adjective", "Derived from or studying living plants.", "Detailed botanical sketches filled the ledger."),
        v("panacea", "/ˌpæn.əˈsiː.ə/", "noun", "A claimed cure-all for every illness.", "Honest healers warn against any false panacea."),
        v("salubrious", "/səˈluː.bri.əs/", "adjective", "Clean, fresh, and promoting good health.", "Highland air felt crisp and salubrious."),
        v("convalesce", "/ˌkɒn.vəˈles/", "verb", "To rest quietly and recover full health.", "A sunlit courtyard helped patients convalesce."),
        v("alleviation", "/əˌliː.viˈeɪ.ʃən/", "noun", "The welcome easing of pain or distress.", "Every healer works for the alleviation of suffering."),
        v("scrupulous", "/ˈskruː.pjʊ.ləs/", "adjective", "Exacting and morally thorough.", "Scrupulous hygiene kept the hospital spotless."),
        v("solicitous", "/səˈlɪs.ɪ.təs/", "adjective", "Deeply attentive and caring toward another.", "Her solicitous visits cheered the elderly poet."),
        // Book 7
        v("meridian", "/məˈrɪd.i.ən/", "noun", "An imaginary north-south line across the earth.", "Astronomers measured noon along the meridian."),
        v("equinox", "/ˈiː.kwɪ.nɒks/", "noun", "The day when light and night stand equal.", "Spring gardens bloomed right after the equinox."),
        v("zenith", "/ˈziː.nɪθ/", "noun", "The highest point directly overhead in the sky.", "At noon the sun neared its bright zenith."),
        v("celestial", "/səˈles.tʃəl/", "adjective", "Belonging to the heavens and stars.", "Sailors trusted celestial charts across open seas."),
        v("calibration", "/ˌkæl.ɪˈbreɪ.ʃən/", "noun", "Fine-tuning an instrument to perfect truth.", "Daily calibration kept the sundial exact."),
        v("parallax", "/ˈpær.ə.læks/", "noun", "An apparent shift seen from two viewpoints.", "Accounting for parallax sharpened star distance notes."),
        v("contemplation", "/ˌkɒn.temˈpleɪ.ʃən/", "noun", "Quiet, grateful reflection on creation.", "Night skies invite deep contemplation."),
        v("precision", "/prɪˈsɪʒ.ən/", "noun", "Exactness born of patient discipline.", "Every brass ring reflected masterful precision."),
        // Book 8
        v("architectural", "/ˌɑːr.kɪˈtek.tʃər.əl/", "adjective", "Relating to the art and craft of building.", "The vaulted dome showed serene architectural grace."),
        v("buttress", "/ˈbʌt.rəs/", "noun", "A sturdy outer support strengthening a wall.", "Stone buttresses steadied the hillside library."),
        v("acoustics", "/əˈkuː.stɪks/", "noun", "How cleanly sound travels inside a room.", "Careful dome acoustics carried a whisper clearly."),
        v("tessellation", "/ˌtes.əˈleɪ.ʃən/", "noun", "Interlocking geometric tiles with zero gaps.", "Blue ceramic tessellation framed the fountain."),
        v("proportion", "/prəˈpɔːr.ʃən/", "noun", "Harmonious balance between parts of a whole.", "Classical proportion gives rooms a calm spirit."),
        v("endurance", "/ɪnˈdjʊr.əns/", "noun", "Strength to stand firm across centuries.", "Good limestone and honest mortar grant endurance."),
        v("artisanry", "/ˈɑːr.tɪ.zən.ri/", "noun", "Devoted handcraft of exceptional beauty.", "Every carved lintel reflected patient artisanry."),
        v("edifice", "/ˈed.ɪ.fɪs/", "noun", "A grand, dignified public building.", "The library stood as a welcoming civic edifice."),
        // Book 9
        v("jurisprudence", "/ˌdʒʊr.ɪsˈpruː.dəns/", "noun", "The wise study and philosophy of fair law.", "Classical jurisprudence prizes mercy alongside justice."),
        v("equity", "/ˈek.wɪ.ti/", "noun", "Fairness that honors the spirit of justice.", "True equity listens closely to the quietest voice."),
        v("probity", "/ˈproʊ.bə.ti/", "noun", "Unshakable honesty in leadership.", "Citizens cherished the council's moral probity."),
        v("redress", "/rɪˈdres/", "verb", "To make right an injustice promptly.", "A just leader moves swiftly to redress harm."),
        v("impartiality", "/ɪmˌpɑːr.ʃiˈæl.ə.ti/", "noun", "Equal justice untouched by rank or wealth.", "Impartiality is the crown of every court."),
        v("conscientious", "/ˌkɒn.ʃiˈen.ʃəs/", "adjective", "Guided by deep personal responsibility.", "Conscientious service protects community peace."),
        v("statute", "/ˈstætʃ.uːt/", "noun", "A clear written law established for all.", "The water statute safeguarded nomadic herders."),
        v("rectitude", "/ˈrek.tɪ.tjuːd/", "noun", "Moral straightness that never bends for favor.", "His quiet rectitude outshone every flatterer."),
        // Book 10
        v("erudition", "/ˌer.jʊˈdɪʃ.ən/", "noun", "Deep, wide learning carried with grace.", "True erudition stays warm and approachable."),
        v("perspicacity", "/ˌpɜːr.spɪˈkæs.ə.ti/", "noun", "Sharp, clear-sighted wisdom in understanding.", "Her perspicacity spotted the hidden clue."),
        v("sagacity", "/səˈɡæs.ə.ti/", "noun", "Sound practical judgment honed by experience.", "Elders admired his calm sagacity under stress."),
        v("alacrity", "/əˈlæk.rə.ti/", "noun", "Cheerful, eager readiness to help.", "He answered the call for aid with alacrity."),
        v("munificent", "/mjuːˈnɪf.ɪ.sənt/", "adjective", "Remarkably generous and open-hearted.", "Their munificent gift endowed a free clinic."),
        v("equable", "/ˈek.wə.bəl/", "adjective", "Calm, even-tempered, and never easily ruffled.", "An equable temper brings peace to every home."),
        v("venerable", "/ˈven.ər.ə.bəl/", "adjective", "Deeply respected for age, wisdom, and goodness.", "Students rose to greet the venerable teacher."),
        v("resplendent", "/rɪˈsplen.dənt/", "adjective", "Shining with refined, uplifting beauty.", "Morning light left the courtyard resplendent.")
    )

    // ==================== LEVEL 10 (C1+ Mastery — 80 Eloquent Mastery Words) ====================
    private val level10Words: List<VocabSpec> = listOf(
        // Book 1
        v("polymath", "/ˈpɒl.i.mæθ/", "noun", "A scholar skilled across many fields of knowledge.", "The quiet polymath wrote on medicine, stars, and ethics."),
        v("translucent", "/trænzˈluː.sənt/", "adjective", "Letting soft clear light pass gently through.", "Morning rays glowed through translucent alabaster."),
        v("exegesis", "/ˌek.sɪˈdʒiː.sɪs/", "noun", "Careful, disciplined explanation of a classic text.", "His clear exegesis bridged scholars across regions."),
        v("synthesis", "/ˈsɪn.θə.sɪs/", "noun", "Weaving separate insights into one clear whole.", "Her treatise achieved a brilliant synthesis of ideas."),
        v("dialectic", "/ˌdaɪ.əˈlek.tɪk/", "noun", "Thoughtful dialogue seeking truth through questions.", "Respectful dialectic sharpened every student's mind."),
        v("axiom", "/ˈæk.si.əm/", "noun", "A foundational truth accepted as clear and sound.", "Fair measure is a timeless axiom of honest trade."),
        v("correlate", "/ˈkɒr.ə.leɪt/", "verb", "To connect two facts clearly and accurately.", "They correlate rainfall records with valley harvests."),
        v("luminosity", "/ˌluː.mɪˈnɒs.ə.ti/", "noun", "Radiant clarity of mind or light.", "Her prose shone with calm luminosity."),
        // Book 2
        v("magnanimity", "/ˌmæɡ.nəˈnɪm.ə.ti/", "noun", "Noble generosity in pardoning a rival.", "His magnanimity ended a twenty-year family feud."),
        v("recompense", "/ˈrek.əm.pens/", "noun", "Fair repayment or gracious reward.", "He sought spiritual recompense rather than applause."),
        v("unassailable", "/ˌʌn.əˈseɪ.lə.bəl/", "adjective", "Too solid and truthful to be shaken.", "Her unassailable honesty silenced every rumor."),
        v("benevolence", "/bəˈnev.ə.ləns/", "noun", "Active goodwill wishing the best for all.", "Quiet benevolence guided every decision he made."),
        v("forbearing", "/fɔːrˈber.ɪŋ/", "adjective", "Patient and restrained in the face of error.", "A forbearing teacher builds confident learners."),
        v("clemency", "/ˈklem.ən.si/", "noun", "Mercy shown from a position of strength.", "The governor chose clemency over rigid punishment."),
        v("nobility", "/noʊˈbɪl.ɪ.ti/", "noun", "True greatness measured by character, not rank.", "Real nobility lives in humble daily service."),
        v("serenity", "/səˈren.ə.ti/", "noun", "Deep, untroubled peace of the heart.", "Contentment clothes the soul in quiet serenity."),
        // Book 3
        v("verisimilitude", "/ˌver.ɪ.sɪˈmɪl.ɪ.tjuːd/", "noun", "The vivid ring of genuine, lifelike truth.", "Lively dialogue gave the chronicle crisp verisimilitude."),
        v("panegyric", "/ˌpæn.ɪˈdʒɪr.ɪk/", "noun", "Excessive public flattery or praise.", "The humble judge politely declined every panegyric."),
        v("sycophant", "/ˈsɪk.ə.fænt/", "noun", "Someone who flatters leaders for selfish gain.", "Wise rulers prefer honest critics over any sycophant."),
        v("candor", "/ˈkæn.dər/", "noun", "Fearless, polite truthfulness.", "He valued his adviser's respectful candor."),
        v("unvarnished", "/ʌnˈvɑːr.nɪʃt/", "adjective", "Plain, direct, and completely honest.", "Give me the unvarnished facts so we may act wisely."),
        v("discerning", "/dɪˈsɜːr.nɪŋ/", "adjective", "Showing sharp, thoughtful good judgment.", "A discerning reader separates wisdom from noise."),
        v("perspicuous", "/pərˈspɪk.ju.əs/", "adjective", "Expressed with effortless, shining clarity.", "Her perspicuous speech moved the whole assembly."),
        v("incorruptible", "/ˌɪn.kəˈrʌp.tə.bəl/", "adjective", "Impossible to sway with bribes or favors.", "An incorruptible clerk is a city's greatest treasure."),
        // Book 4
        v("waqf", "/wɑːkf/", "noun", "A permanent charitable endowment serving the public.", "The historic waqf funded water fountains and schools."),
        v("perpetuity", "/ˌpɜːr.pəˈtjuː.ə.ti/", "noun", "Enduring without end for all future generations.", "The orchard was dedicated in perpetuity for travelers."),
        v("fiduciary", "/fɪˈdjuː.ʃər.i/", "noun", "A guardian bound by honor to protect another's trust.", "Every trustee acts as a faithful fiduciary."),
        v("almoner", "/ˈɑːl.mə.nər/", "noun", "A trusted distributor of charity to families in need.", "The gentle almoner delivered baskets before dawn."),
        v("eleemosynary", "/ˌel.ɪˈmɒs.ɪ.nər.i/", "adjective", "Dedicated wholly to charitable service.", "Her eleemosynary spirit built two village clinics."),
        v("provident", "/ˈprɒv.ɪ.dənt/", "adjective", "Wisely preparing ahead for future lean years.", "Provident planning saved the valley during drought."),
        v("beneficence", "/bəˈnef.ɪ.səns/", "noun", "Doing active, practical good for others.", "Quiet beneficence outlasts stone monuments."),
        v("patrimony", "/ˈpæt.rɪ.mə.ni/", "noun", "A cherished heritage passed down to all.", "Clean rivers are our shared natural patrimony."),
        // Book 5
        v("aphorism", "/ˈæf.ə.rɪz.əm/", "noun", "A short, memorable sentence packed with wisdom.", "Grandfather's favorite aphorism praised quiet patience."),
        v("parable", "/ˈpær.ə.bəl/", "noun", "A simple story that teaches a deep moral truth.", "One clear parable illuminates more than a lecture."),
        v("allegory", "/ˈæl.ə.ɡɒr.i/", "noun", "A layered story whose images reflect inner character.", "The garden served as a gentle allegory for gratitude."),
        v("eloquent", "/ˈel.ə.kwənt/", "adjective", "Speaking with grace, warmth, and clear power.", "Kind actions are more eloquent than grand speeches."),
        v("cadence", "/ˈkeɪ.dəns/", "noun", "The pleasing natural rhythm of spoken words.", "Listen to the calm cadence of classical prose."),
        v("resonance", "/ˈrez.ə.nəns/", "noun", "Deep lasting meaning that echoes in the heart.", "Sincere stories carry timeless human resonance."),
        v("evocative", "/ɪˈvɒk.ə.tɪv/", "adjective", "Bringing vivid memories and scenes to life.", "His evocative description made us smell cedar rain."),
        v("poignant", "/ˈpɔɪn.jənt/", "adjective", "Deeply touching and moving to the heart.", "The reunion offered a poignant closing twist."),
        // Book 6
        v("astute", "/əˈstjuːt/", "adjective", "Quick, sharp, and wise in reading a situation.", "Her astute question uncovered the missing ledger."),
        v("circumspect", "/ˈsɜːr.kəm.spekt/", "adjective", "Careful to weigh every consequence before acting.", "A circumspect leader checks facts before judging."),
        v("prudent", "/ˈpruː.dənt/", "adjective", "Wise, balanced, and thoughtful about the future.", "Prudent saving ensured every family had winter fuel."),
        v("judicious", "/dʒuːˈdɪʃ.əs/", "adjective", "Showing sound, fair, well-balanced judgment.", "A judicious compromise healed the market dispute."),
        v("deliberation", "/dɪˌlɪb.əˈreɪ.ʃən/", "noun", "Unrushed, careful thought before a decision.", "Calm deliberation prevents hasty regrets."),
        v("prescient", "/ˈpreʃ.ənt/", "adjective", "Seeing future needs wisely before they arrive.", "Her prescient warning safeguarded the autumn harvest."),
        v("sagacious", "/səˈɡeɪ.ʃəs/", "adjective", "Deeply wise and clear-sighted.", "Neighbors trusted the sagacious retired teacher."),
        v("equipoise", "/ˈek.wɪ.pɔɪz/", "noun", "Perfect inner balance and steady poise.", "He walked through praise and blame with equipoise."),
        // Book 7
        v("concord", "/ˈkɒŋ.kɔːrd/", "noun", "Peaceful unity and warm agreement.", "Concord returned across both highland towns."),
        v("amnesty", "/ˈæm.nə.sti/", "noun", "A gracious pardon wiping clean past debts or faults.", "The council declared a gentle amnesty for late fees."),
        v("redress", "/rɪˈdres/", "noun", "Fair restoration after an unintended wrong.", "Swift redress restored trust across the bazaar."),
        v("reparative", "/rɪˈpær.ə.tɪv/", "adjective", "Working to heal and rebuild what was damaged.", "Reparative kindness mends fractured neighborhoods."),
        v("solidarity", "/ˌsɒl.ɪˈdær.ə.ti/", "noun", "Standing together loyally in times of need.", "Flood relief revealed remarkable town solidarity."),
        v("fellowship", "/ˈfel.oʊ.ʃɪp/", "noun", "Warm companionship united by shared noble aims.", "The reading circle offered joyful fellowship."),
        v("altruism", "/ˈæl.tru.ɪ.zəm/", "noun", "Pure concern for others' happiness.", "Quiet altruism is the heartbeat of a good city."),
        v("concordance", "/kənˈkɔːr.dəns/", "noun", "Harmony and careful alignment of words and deeds.", "His life showed pure concordance of word and deed."),
        // Book 8
        v("calligrapher", "/kəˈlɪɡ.rə.fər/", "noun", "A master artist of graceful hand-lettering.", "The calligrapher prepared walnut ink at sunrise."),
        v("illumination", "/ɪˌluː.mɪˈneɪ.ʃən/", "noun", "Fine gold leaf artwork framing classic manuscripts.", "Delicate floral illumination bordered the opening page."),
        v("burnish", "/ˈbɜːr.nɪʃ/", "verb", "To polish smooth until softly gleaming.", "She used agate stone to burnish the paper sheet."),
        v("parchment", "/ˈpɑːrtʃ.mənt/", "noun", "Fine durable writing sheet made to last centuries.", "Clean ink rested gracefully on pale parchment."),
        v("symmetry", "/ˈsɪm.ə.tri/", "noun", "Exact, restful harmony of matching shapes.", "Geometric symmetry brought calm to the arch."),
        v("exquisite", "/ɪkˈskwɪz.ɪt/", "adjective", "Crafted with rare delicacy and beauty.", "Every brass lantern showed exquisite workmanship."),
        v("enduring", "/ɪnˈdjʊr.ɪŋ/", "adjective", "Standing strong and inspiring across ages.", "Sincere art leaves an enduring gift for others."),
        v("masterwork", "/ˈmæs.tər.wɜːrk/", "noun", "A person's finest, most devoted achievement.", "The restored library became his lifelong masterwork."),
        // Book 9
        v("steadfastness", "/ˈsted.fæst.nəs/", "noun", "Unwavering loyalty to truth in all seasons.", "Steadfastness keeps your heart anchored in storms."),
        v("intrepid", "/ɪnˈtrep.ɪd/", "adjective", "Calmly fearless when standing for justice.", "The intrepid clerk guarded the town archive."),
        v("indomitable", "/ɪnˈdɒm.ɪ.tə.bəl/", "adjective", "Unable to be discouraged from doing good.", "Her indomitable patience inspired every pupil."),
        v("unwavering", "/ʌnˈweɪ.vər.ɪŋ/", "adjective", "Steady, resolute, and never shifting with fashion.", "He held an unwavering commitment to fair measure."),
        v("valiant", "/ˈvæl.jənt/", "adjective", "Brave and noble in protecting others.", "Speaking gentle truth to power is valiant."),
        v("fortitude", "/ˈfɔːr.tɪ.tjuːd/", "noun", "Quiet strength of soul through long trials.", "Fortitude turns hard chapters into wisdom."),
        v("persevering", "/ˌpɜːr.sɪˈvɪr.ɪŋ/", "adjective", "Continuing patiently until the goal is won.", "Persevering learners master every stage."),
        v("radiant", "/ˈreɪ.di.ənt/", "adjective", "Shining with warm joy and inner peace.", "Truthful living leaves the conscience radiant."),
        // Book 10
        v("wisdom", "/ˈwɪz.dəm/", "noun", "Placing every word and deed in its rightful place.", "The House of Wisdom welcomed every earnest seeker."),
        v("enlightenment", "/ɪnˈlaɪ.tən.mənt/", "noun", "Clear, uplifting insight into truth and purpose.", "True enlightenment pairs learning with humble service."),
        v("gratitude", "/ˈɡræt.ɪ.tjuːd/", "noun", "Constant thankfulness that opens the heart.", "Gratitude turns ordinary days into quiet feasts."),
        v("sincerity", "/sɪnˈser.ə.ti/", "noun", "Pure intention free from showing off.", "Sincerity gives even the smallest deed immense weight."),
        v("excellence", "/ˈek.səl.əns/", "noun", "Devoted mastery offered in service of good.", "Strive for excellence even when no eye watches."),
        v("compassion", "/kəmˈpæʃ.ən/", "noun", "Merciful love extended to all creation.", "Compassion is the highest language of the heart."),
        v("legacy", "/ˈleɡ.ə.si/", "noun", "Goodness that continues benefiting others after you.", "Kind words and shared knowledge form a lasting legacy."),
        v("fulfillment", "/fʊlˈfɪl.mənt/", "noun", "Deep, peaceful joy from living with purpose.", "Serving others brings lasting fulfillment.")
    )
}
