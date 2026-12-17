package com.example.data

import com.example.R

/**
 * Bespoke, 100% halal hand-painted watercolor book illustrations for every single chapter
 * (50 scenes total: 10 stories × 5 chapters) across Level 1 of Wellspoken.
 * Strictly scenery, interiors, architecture, and still-life objects — zero people or animals.
 */
internal object Level1ChapterArtwork {

    private val chaptersByBookAndNumber: Map<Pair<Int, Int>, ChapterWatercolorArt> = mapOf(
        // ==================== BOOK 1: The Extra Coin ====================
        (1 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b1_c1_1797498965813,
            sceneCaption = "Morning light inside the village bakery",
            contentDescription = "Watercolor illustration of a sunlit village bakery counter with freshly baked warm loaves and glowing brick oven"
        ),
        (1 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b1_c2_1797498960994,
            sceneCaption = "Two warm loaves and silver change",
            contentDescription = "Watercolor still life of two warm golden loaves wrapped in parchment beside silver coins on a wooden bakery counter"
        ),
        (1 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b1_c3_1797498992231,
            sceneCaption = "One shiny gold coin among the silver",
            contentDescription = "Watercolor close-up of silver coins and one gleaming geometric-patterned gold coin spread across a clean wooden kitchen table"
        ),
        (1 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b1_c4_1797498965724,
            sceneCaption = "The sunlit stone path back to the bakery",
            contentDescription = "Watercolor illustration of a peaceful village cobblestone lane leading back toward the stone bakery in bright morning light"
        ),
        (1 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b1_c5_1797498991673,
            sceneCaption = "The treasured family gold coin returned",
            contentDescription = "Watercolor still life of a gleaming star-engraved heirloom gold coin resting safely on a linen cloth atop the bakery counter"
        ),

        // ==================== BOOK 2: Clean Hands, Bright Smile ====================
        (2 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b2_c1_1797498965872,
            sceneCaption = "Cool water, crisp linen, and a fresh morning",
            contentDescription = "Watercolor illustration of a sunlit washbasin with clear water, folded white cotton shirt, toothbrush, and soft towel"
        ),
        (2 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b2_c2_1797498966380,
            sceneCaption = "Dry autumn leaves across the school courtyard",
            contentDescription = "Watercolor scene of a breezy school stone courtyard scattered with dry fallen leaves and loose paper pages"
        ),
        (2 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b2_c3_1797498968911,
            sceneCaption = "A blue school bag and a wooden broom on the steps",
            contentDescription = "Watercolor illustration of a blue canvas school bag resting on clean stone school steps beside a traditional wooden broom"
        ),
        (2 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b2_c4_1797498969521,
            sceneCaption = "Baskets and brooms turning clutter into order",
            contentDescription = "Watercolor illustration of woven baskets filled with swept leaves beside wooden brooms on a freshly tidy school walkway"
        ),
        (2 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b2_c5_1797498967889,
            sceneCaption = "A sparkling courtyard and twenty new storybooks",
            contentDescription = "Watercolor illustration of a spotless sunlit school gate with a classic dark car arriving and a neat stack of colorful storybooks"
        ),

        // ==================== BOOK 3: The Secret Dawn Basket ====================
        (3 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b3_c1_1797498993908,
            sceneCaption = "Apples, sweet dates, and warm bread at the blue door",
            contentDescription = "Watercolor illustration of a woven basket filled with red apples, dates, and warm bread sitting on the doorstep of a small blue house at dawn"
        ),
        (3 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b3_c2_1797498993807,
            sceneCaption = "A quiet lane bathed in Friday morning sun",
            contentDescription = "Watercolor illustration of a peaceful shaded neighborhood lane lined with warm plaster cottages and potted flowers"
        ),
        (3 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b3_c3_1797498996387,
            sceneCaption = "Folded laundry by the window at dusk",
            contentDescription = "Watercolor interior scene of neatly folded linen laundry beside an open window looking out at twilight hills"
        ),
        (3 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b3_c4_1797498993640,
            sceneCaption = "First pink light over the shoe mender's lane",
            contentDescription = "Watercolor scene of a tranquil cobbler's doorway and cobblestone lane glowing in the earliest rose-gold light of dawn"
        ),
        (3 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b3_c5_1797498995167,
            sceneCaption = "A quiet charity basket glowing in morning light",
            contentDescription = "Watercolor close-up of a humble woven charity basket of fruit and bread resting peacefully in soft golden sunrise light"
        ),

        // ==================== BOOK 4: Water for a Thirsty Cat ====================
        (4 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b4_c1_1797498994806,
            sceneCaption = "Sunlit summer stones and a cool water bottle",
            contentDescription = "Watercolor illustration of a bright sunlit Mediterranean summer lane with warm brick walls and a glistening bottle of cool water"
        ),
        (4 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b4_c2_1797498998663,
            sceneCaption = "Cool shade beside the dry brick wall",
            contentDescription = "Watercolor scene of a quiet patch of cool afternoon shade along a weathered terracotta brick garden wall"
        ),
        (4 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b4_c3_1797498995420,
            sceneCaption = "Fresh cool water in a clean clay saucer",
            contentDescription = "Watercolor close-up of a freshly rinsed terracotta clay saucer brimming with crystal-clear water on sunlit paving stones"
        ),
        (4 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b4_c4_1797498997105,
            sceneCaption = "The last drop shared on a hot afternoon",
            contentDescription = "Watercolor still life of an emptied glass water bottle beside a brimming clay saucer glistening in dappled shade"
        ),
        (4 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b4_c5_1797498996666,
            sceneCaption = "Sweet summer melon and chilled spring water",
            contentDescription = "Watercolor still life of sliced sweet golden melon and a frosted pitcher of chilled spring water on a shaded market stall"
        ),

        // ==================== BOOK 5: The Broken Blue Vase ====================
        (5 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b5_c1_1797499018343,
            sceneCaption = "Grandmother's cozy parlor and the blue glass vase",
            contentDescription = "Watercolor interior of a cozy sunlit parlor featuring a cobalt blue glass vase on a carved wooden side table and a red ball on the rug"
        ),
        (5 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b5_c2_1797499020967,
            sceneCaption = "Five bright pieces of blue glass on the woven rug",
            contentDescription = "Watercolor illustration of shattered sapphire-blue glass pieces resting neatly on a patterned parlor rug beside a small wooden table"
        ),
        (5 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b5_c3_1797499020244,
            sceneCaption = "White curtains fluttering in the afternoon breeze",
            contentDescription = "Watercolor scene of sheer white parlor curtains billowing softly inward from an open sunlit garden window"
        ),
        (5 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b5_c4_1797499019744,
            sceneCaption = "A wooden brush and dustpan for every shard",
            contentDescription = "Watercolor still life of a tidy hand brush and metal dustpan gathering blue glass shards cleanly from a woven rug"
        ),
        (5 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b5_c5_1797499022923,
            sceneCaption = "Warm afternoon tea in a peaceful parlor",
            contentDescription = "Watercolor illustration of two steaming porcelain teacups and mint leaves on a brass tray in Grandmother's sunlit parlor"
        ),

        // ==================== BOOK 6: The Soft Answer ====================
        (6 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b6_c1_1797499023760,
            sceneCaption = "A rainy Monday morning at the city bus stop",
            contentDescription = "Watercolor scene of a sheltered city bus stop in gentle morning rain with gleaming wet cobblestones and tree-lined pavement"
        ),
        (6 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b6_c2_1797499021928,
            sceneCaption = "Ripples spreading across a deep rainwater puddle",
            contentDescription = "Watercolor close-up of a deep rainwater puddle rippling and splashing across wet grey pavement beside the curb"
        ),
        (6 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b6_c3_1797499022968,
            sceneCaption = "Calm raindrops glistening on green leaves",
            contentDescription = "Watercolor illustration of clear raindrops clinging peacefully to fresh green leaves overlooking a quiet rain-washed street"
        ),
        (6 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b6_c4_1797499023453,
            sceneCaption = "An open umbrella offering shelter from the rain",
            contentDescription = "Watercolor illustration of a classic open navy umbrella resting on a wooden bus-stop bench shielding against soft falling rain"
        ),
        (6 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b6_c5_1797499024276,
            sceneCaption = "Golden sunbeams breaking through rain clouds",
            contentDescription = "Watercolor landscape of warm golden sunlight breaking through clearing silver rain clouds over a sparkling city boulevard"
        ),

        // ==================== BOOK 7: The Seat on the Train ====================
        (7 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b7_c1_1797499048059,
            sceneCaption = "A quiet window seat on the evening train",
            contentDescription = "Watercolor interior of a cozy evening commuter train car with a vacant upholstered window seat and an open study notebook"
        ),
        (7 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b7_c2_1797499048594,
            sceneCaption = "A cloth grocery bag on the evening station platform",
            contentDescription = "Watercolor scene of a warm lamplit train station platform with a woven cloth grocery bag filled with fresh produce waiting by the tracks"
        ),
        (7 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b7_c3_1797499050281,
            sceneCaption = "Overhead train rails above an offered seat",
            contentDescription = "Watercolor illustration of polished brass overhead hand straps and handrails stretching above an inviting commuter train seat"
        ),
        (7 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b7_c4_1797499049777,
            sceneCaption = "Golden twilight gliding past the train window",
            contentDescription = "Watercolor view through a commuter train window showing amber sunset light over peaceful rooftops and hills"
        ),
        (7 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b7_c5_1797499050988,
            sceneCaption = "The saved study notebook by the open train doors",
            contentDescription = "Watercolor illustration of a blue-bound study notebook resting safely on a train platform bench beside glowing station doors"
        ),

        // ==================== BOOK 8: The Borrowed Pencil Box ====================
        (8 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b8_c1_1797499052225,
            sceneCaption = "A bright green tin pencil box in the art room",
            contentDescription = "Watercolor still life of a green enameled tin pencil box resting on a sunlit wooden art classroom desk beside sketchbooks"
        ),
        (8 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b8_c2_1797499051928,
            sceneCaption = "Colored pencils neatly arranged inside the tin",
            contentDescription = "Watercolor close-up of an open green metal pencil box displaying neatly sharpened colored pencils with one bright emerald drawing pencil"
        ),
        (8 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b8_c3_1797499052385,
            sceneCaption = "The loose metal latch and one empty slot",
            contentDescription = "Watercolor still life of the green tin pencil box with its small silver latch unclasped and one noticeably empty pencil space inside"
        ),
        (8 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b8_c4_1797499051770,
            sceneCaption = "A quiet art classroom in late afternoon sun",
            contentDescription = "Watercolor interior of an empty wooden art classroom bathed in golden late-afternoon sunbeams across tidy desks and easels"
        ),
        (8 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b8_c5_1797499053637,
            sceneCaption = "The emerald pencil found beneath the tall shelves",
            contentDescription = "Watercolor close-up of a bright green drawing pencil gleaming on sunlit wooden floorboards beneath tall classroom bookshelves"
        ),

        // ==================== BOOK 9: Two Apples on the Bench ====================
        (9 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b9_c1_1797499118562,
            sceneCaption = "A brown lunch bag under the shady oak tree",
            contentDescription = "Watercolor illustration of a weathered wooden park bench beneath leafy oak branches with a paper lunch bag revealing red and green apples"
        ),
        (9 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b9_c2_1797499118149,
            sceneCaption = "A sunlit bench beside the flower-bordered path",
            contentDescription = "Watercolor scene of a quiet wooden park bench resting along a sunlit flagstone garden path lined with lavender and wildflowers"
        ),
        (9 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b9_c3_1797499117107,
            sceneCaption = "One big red apple and one small green apple",
            contentDescription = "Watercolor still life of a large shiny crimson apple beside a small crisp green apple on a folded linen napkin atop bench slats"
        ),
        (9 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b9_c4_1797499120959,
            sceneCaption = "The crisp, gleaming red apple chosen to share",
            contentDescription = "Watercolor close-up of a large glossy crimson apple with a fresh leaf resting on a folded white cotton cloth on a sunny park bench"
        ),
        (9 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b9_c5_1797499121143,
            sceneCaption = "Two welcoming doors on Cedar Street",
            contentDescription = "Watercolor scene of two side-by-side home doors along a sunlit cedar-lined street with potted jasmine and stacked moving boxes"
        ),

        // ==================== BOOK 10: The Quiet Helper at Home ====================
        (10 to 1) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b10_c1_1797499121058,
            sceneCaption = "Warm golden lentil soup on the family counter",
            contentDescription = "Watercolor interior of a cozy dusk kitchen featuring a steaming earthenware pot of lentil soup, wooden ladle, and stacked ceramic bowls"
        ),
        (10 to 2) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b10_c2_1797499121268,
            sceneCaption = "A cozy woven blanket in quiet evening lamplight",
            contentDescription = "Watercolor interior of a peaceful living room sofa draped with a soft cream wool blanket beside a glowing brass table lamp at dusk"
        ),
        (10 to 3) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b10_c3_1797499122586,
            sceneCaption = "Stacked dinner bowls and a folded striped towel",
            contentDescription = "Watercolor scene of a quiet lamplit kitchen sink counter holding neatly stacked bowls, blue floral porcelain plates, and a striped dish towel"
        ),
        (10 to 4) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b10_c4_1797499122860,
            sceneCaption = "Warm soapy bubbles and glistening clean bowls",
            contentDescription = "Watercolor illustration of a farmhouse kitchen sink filled with pearlescent soapy bubbles beside gleaming dishes drying on a wooden rack"
        ),
        (10 to 5) to ChapterWatercolorArt(
            drawableRes = R.drawable.img_l1_b10_c5_1797499124247,
            sceneCaption = "A gleaming kettle, favorite teacup, and thank-you note",
            contentDescription = "Watercolor morning still life of a copper tea kettle, steaming floral porcelain teacup, fresh mint sprigs, and a twine-tied thank-you card"
        )
    )

    /**
     * Iconic title-matched cover artwork for each Level 1 book in the library & book title page.
     */
    private val coverChapterByBook: Map<Int, Int> = mapOf(
        1 to 3,  // The Extra Coin -> Shiny gold coin
        2 to 3,  // Clean Hands, Bright Smile -> Broom & spotless school steps
        3 to 1,  // The Secret Dawn Basket -> Dawn basket by the blue door
        4 to 3,  // Water for a Thirsty Cat -> Cool water in clean clay saucer
        5 to 1,  // The Broken Blue Vase -> Blue glass vase in cozy parlor
        6 to 4,  // The Soft Answer -> Shared umbrella in morning rain
        7 to 1,  // The Seat on the Train -> Evening commuter train seat
        8 to 1,  // The Borrowed Pencil Box -> Green tin pencil box
        9 to 3,  // Two Apples on the Bench -> Red & green apple on park bench
        10 to 5  // The Quiet Helper at Home -> Spotless morning kitchen & thank-you note
    )

    fun artForChapter(bookNumber: Int, chapterNumber: Int): ChapterWatercolorArt? =
        chaptersByBookAndNumber[bookNumber to chapterNumber]

    fun coverForBook(bookNumber: Int): ChapterWatercolorArt? {
        val coverChapter = coverChapterByBook[bookNumber] ?: 1
        return chaptersByBookAndNumber[bookNumber to coverChapter]
    }
}
