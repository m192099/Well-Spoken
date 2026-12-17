package com.example.data

import androidx.annotation.DrawableRes
import com.example.R
import com.example.model.BookChapter
import com.example.model.GradedBook

data class ChapterWatercolorArt(
    @DrawableRes val drawableRes: Int,
    val sceneCaption: String,
    val contentDescription: String
)

object ChapterArtworkCatalog {

    private val bakeryArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_bakery_1797492100375,
        sceneCaption = "A sunlit stone bakery",
        contentDescription = "Watercolor painting of a sunlit stone bakery counter with warm sesame loaves and woven baskets"
    )

    private val courtyardArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_courtyard_1797492103175,
        sceneCaption = "A quiet limestone courtyard",
        contentDescription = "Watercolor painting of a tranquil limestone courtyard with a marble water fountain, olive trees, and jasmine"
    )

    private val libraryArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_library_1797492103037,
        sceneCaption = "The heritage study hall",
        contentDescription = "Watercolor painting of a quiet library desk with leather-bound books, brass lantern, and reed calligraphy pens"
    )

    private val harborArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_harbor_1797492137267,
        sceneCaption = "A calm coastal harbor at dawn",
        contentDescription = "Watercolor painting of a calm coastal harbor, stone lighthouse, wooden fishing boats, and antique brass compass"
    )

    private val mountainsArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_mountains_1797492135978,
        sceneCaption = "The highland valley and stone bridge",
        contentDescription = "Watercolor painting of a sunlit mountain valley with terraced olive groves, stone arch bridge, and cedar trees"
    )

    private val bazaarArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_bazaar_1797492136163,
        sceneCaption = "A vaulted heritage bazaar",
        contentDescription = "Watercolor painting of a sunlit vaulted bazaar arcade with folded silk cloth, spice baskets, and brass balance scale"
    )

    private val orchardArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_orchard_1797498454185,
        sceneCaption = "A terraced olive and fig orchard",
        contentDescription = "Watercolor painting of a sunlit terraced olive and fig orchard with dry-stone garden walls, harvest basket, and clay amphorae"
    )

    private val observatoryArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_observatory_1797498455229,
        sceneCaption = "The sandstone observatory at dusk",
        contentDescription = "Watercolor painting of a carved sandstone observatory balcony arch overlooking twilight hills with a brass telescope and astrolabe"
    )

    private val oasisArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_oasis_1797498454174,
        sceneCaption = "A tranquil desert oasis at dawn",
        contentDescription = "Watercolor painting of a peaceful palm oasis reflecting in a clear stone cistern with a brass lantern on sandstone steps"
    )

    private val apothecaryArt = ChapterWatercolorArt(
        drawableRes = R.drawable.img_wc_apothecary_1797498457847,
        sceneCaption = "The sunlit herbal apothecary",
        contentDescription = "Watercolor painting of a spotless historical apothecary shelf with amber glass jars, brass balance scale, mortar, and dried mint"
    )

    private val allPlates: List<ChapterWatercolorArt> = listOf(
        bakeryArt,
        courtyardArt,
        libraryArt,
        harborArt,
        mountainsArt,
        bazaarArt,
        orchardArt,
        observatoryArt,
        oasisArt,
        apothecaryArt
    )

    /**
     * Bespoke Nano Banana watercolor heritage medallion badges for levels & milestones.
     */
    @DrawableRes
    fun medallionForLevel(levelNumber: Int): Int = when ((levelNumber - 1).coerceAtLeast(0) % 4) {
        0 -> R.drawable.img_badge_lantern_1797498384958
        1 -> R.drawable.img_badge_compass_1797498385108
        2 -> R.drawable.img_badge_quill_1797498386298
        else -> R.drawable.img_badge_dome_1797498387582
    }

    fun coverArtForBook(book: GradedBook): ChapterWatercolorArt {
        if (book.levelNumber == 1) {
            Level1ChapterArtwork.coverForBook(book.bookNumber)?.let { return it }
        }
        val text = "${book.settingContext} ${book.title}".lowercase()
        return matchArtByKeywords(text) ?: allPlates[(book.levelNumber * 3 + book.bookNumber) % allPlates.size]
    }

    /**
     * Picks a fitting halal watercolor scene (strictly scenery & objects, zero people/animals).
     * Level 1 features 50 bespoke chapter-specific illustrations matched directly to each chapter's
     * dialogue; Levels 2–10 rotate thoughtfully across 10 curated watercolor plates.
     */
    fun artForChapter(book: GradedBook, chapter: BookChapter): ChapterWatercolorArt {
        if (book.levelNumber == 1) {
            Level1ChapterArtwork.artForChapter(book.bookNumber, chapter.chapterNumber)?.let { return it }
        }

        val primary = coverArtForBook(book)
        if (chapter.chapterNumber == 1) return primary

        val primaryIdx = allPlates.indexOfFirst { it.drawableRes == primary.drawableRes }.coerceAtLeast(0)
        val prevIdx = (primaryIdx + (chapter.chapterNumber - 2)) % allPlates.size

        // Check chapter-specific scenery clues first if different from immediate previous plate
        val chapterText = "${chapter.heading} ${chapter.body}".lowercase()
        val chapterMatch = matchArtByKeywords(chapterText)
        if (chapterMatch != null && chapterMatch.drawableRes != allPlates[prevIdx].drawableRes) {
            return chapterMatch
        }

        return allPlates[(primaryIdx + (chapter.chapterNumber - 1)) % allPlates.size]
    }

    private fun matchArtByKeywords(text: String): ChapterWatercolorArt? {
        return when {
            containsAny(text, "bak", "bread", "loaf", "flour", "kitchen", "pastry", "oven", "cafe", "tea", "soup", "stew", "meal", "dinner", "breakfast") ->
                bakeryArt

            containsAny(text, "apothecary", "pharmacy", "hospital", "clinic", "herb", "mint", "remedy", "medicine", "ointment", "lab", "mortar", "balm", "tea leaf") ->
                apothecaryArt

            containsAny(text, "observatory", "telescope", "star", "moon", "crescent", "astron", "astrolabe", "sky", "night watch", "lantern tower", "constellation", "horizon") ->
                observatoryArt

            containsAny(text, "oasis", "desert", "caravan", "palm", "dune", "date", "traveler", "spring water", "journey", "camp", "sand") ->
                oasisArt

            containsAny(text, "orchard", "olive", "fig", "pomegranate", "harvest", "lemon", "grove", "terrace", "vineyard", "farm", "seed", "crop") ->
                orchardArt

            containsAny(text, "harbor", "sea", "coast", "port", "boat", "ferry", "lighthouse", "bay", "island", "sail", "ship", "compass", "pearl", "maritime", "fish", "dock", "pier", "waterfront") ->
                harborArt

            containsAny(text, "bazaar", "market", "shop", "silk", "spice", "saffron", "tailor", "scale", "merchant", "stall", "cloth", "fabric", "dye", "textile", "ceramic", "potter", "tile", "carpenter", "craft", "workshop", "caravanserai", "warehouse", "exchange", "store") ->
                bazaarArt

            containsAny(text, "library", "book", "archive", "manuscript", "school", "academy", "class", "desk", "scribe", "calligraphy", "pen", "ink", "study", "lecture", "judge", "notary", "court", "museum", "office", "chamber", "debate", "treasury", "stationery", "bindery") ->
                libraryArt

            containsAny(text, "mountain", "valley", "ridge", "hill", "bridge", "river", "stream", "forest", "cedar", "alpine", "snow", "train", "pass", "gorge", "canyon", "aqueduct", "road", "trail", "village", "hamlet", "highland", "cypress") ->
                mountainsArt

            containsAny(text, "courtyard", "fountain", "well", "garden", "cistern", "alley", "street", "neighborhood", "neighbor", "home", "house", "porch", "rooftop", "park", "tree", "spring", "mosque", "citadel", "greenhouse", "conservatory") ->
                courtyardArt

            else -> null
        }
    }

    private fun containsAny(text: String, vararg keywords: String): Boolean =
        keywords.any { text.contains(it) }
}
