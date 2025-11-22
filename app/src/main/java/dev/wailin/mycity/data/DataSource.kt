package dev.wailin.mycity.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CoffeeMaker
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Nightlife
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Storefront
import dev.wailin.mycity.model.Category
import dev.wailin.mycity.model.Recommendation


// Helper to make rating look varied
private fun r(d: Double) = d
private fun thumb(id: Int) = "https://picsum.photos/seed/$id/600/400"

class DataSource {
    val categories = listOf(
        Category(
            id = 1,
            name = "Coffee Shops",
            icon = Icons.Default.CoffeeMaker,
            description = "Beans, brews, and cozy corners."
        ),
        Category(
            id = 2,
            name = "Restaurants",
            icon = Icons.Default.Restaurant,
            description = "From street eats to fine dining."
        ),
        Category(
            id = 3,
            name = "Parks",
            icon = Icons.Default.Park,
            description = "Green escapes around Yangon."
        ),
        Category(
            id = 4,
            name = "Museums",
            icon = Icons.Default.Museum,
            description = "History and culture highlights."
        ),
        Category(
            id = 5,
            name = "Nightlife",
            icon = Icons.Default.Nightlife,
            description = "Bars, lounges, and late-night spots."
        ),
        Category(
            id = 6,
            name = "Markets",
            icon = Icons.Default.Storefront,
            description = "Local bazaars and shopping streets."
        )
    )

    val recommendations = listOf(
        // Coffee Shops (id=1) — 10 items (101–110)
        Recommendation(
            id = 101,
            categoryId = 1,
            title = "Bahan Brew",
            shortDescription = "Specialty pour-overs and cold brew taps.",
            thumbnailUrl = thumb(101),
            rating = r(4.6),
            ratingCount = 214,
            description = "Minimalist cafe with single-origin beans and quiet seating."
        ),
        Recommendation(
            id = 102,
            categoryId = 1,
            title = "Dagon Drip",
            shortDescription = "Hand-drip bar with tasting flights.",
            thumbnailUrl = thumb(102),
            rating = r(4.3),
            ratingCount = 138,
            description = "Try the three-cup sampler for a quick origin tour."
        ),
        Recommendation(
            id = 103,
            categoryId = 1,
            title = "Yangon Roastery",
            shortDescription = "In-house roasts and pastries.",
            thumbnailUrl = thumb(103),
            rating = r(4.7),
            ratingCount = 512,
            description = "Fresh roasts daily; croissants sell out early."
        ),
        Recommendation(
            id = 104,
            categoryId = 1,
            title = "Latha Latte Lab",
            shortDescription = "Experimental latte menu.",
            thumbnailUrl = thumb(104),
            rating = r(4.1),
            ratingCount = 76,
            description = "Try the sesame latte or ginger spice."
        ),
        Recommendation(
            id = 105,
            categoryId = 1,
            title = "Shwedagon Sip",
            shortDescription = "View of the pagoda at sunset.",
            thumbnailUrl = thumb(105),
            rating = r(4.8),
            ratingCount = 845,
            description = "Rooftop espresso bar with golden hour vibes."
        ),
        Recommendation(
            id = 106,
            categoryId = 1,
            title = "Chinatown Chemex",
            shortDescription = "Brew bar and community table.",
            thumbnailUrl = thumb(106),
            rating = r(4.2),
            ratingCount = 201,
            description = "Shared tables and weekly cupping sessions."
        ),
        Recommendation(
            id = 107,
            categoryId = 1,
            title = "Rangoon Roast Corner",
            shortDescription = "Dark roasts and dense cakes.",
            thumbnailUrl = thumb(107),
            rating = r(3.9),
            ratingCount = 59,
            description = "Cozy nook; limited seats but strong coffee."
        ),
        Recommendation(
            id = 108,
            categoryId = 1,
            title = "Heritage Grounds",
            shortDescription = "Colonial-style interior.",
            thumbnailUrl = thumb(108),
            rating = r(4.5),
            ratingCount = 320,
            description = "Classic ambiance with jazz playlist."
        ),
        Recommendation(
            id = 109,
            categoryId = 1,
            title = "Inya Lake Espresso",
            shortDescription = "Lakeside espresso and snacks.",
            thumbnailUrl = thumb(109),
            rating = r(4.0),
            ratingCount = 112,
            description = "Great for after-lake walks; limited parking."
        ),
        Recommendation(
            id = 110,
            categoryId = 1,
            title = "Golden Bean Cart",
            shortDescription = "Pop-up coffee cart.",
            thumbnailUrl = thumb(110),
            rating = r(3.8),
            ratingCount = 33,
            description = "Find them near parks on weekends."
        ),

        // Restaurants (id=2) — 12 items (201–212)
        Recommendation(
            id = 201,
            categoryId = 2,
            title = "Bogyoke Bistro",
            shortDescription = "Fusion Burmese plates.",
            thumbnailUrl = thumb(201),
            rating = r(4.6),
            ratingCount = 671,
            description = "Modern takes on mohinga and tea leaf salads."
        ),
        Recommendation(
            id = 202,
            categoryId = 2,
            title = "Dala Diner",
            shortDescription = "Riverside comfort food.",
            thumbnailUrl = thumb(202),
            rating = r(4.1),
            ratingCount = 245,
            description = "Hearty bowls and grilled skewers."
        ),
        Recommendation(
            id = 203,
            categoryId = 2,
            title = "Shan Table",
            shortDescription = "Noodles and herbal broths.",
            thumbnailUrl = thumb(203),
            rating = r(4.7),
            ratingCount = 824,
            description = "Signature: Shan noodles with crispy garlic."
        ),
        Recommendation(
            id = 204,
            categoryId = 2,
            title = "Lanmadaw Grill",
            shortDescription = "Skewer heaven.",
            thumbnailUrl = thumb(204),
            rating = r(4.2),
            ratingCount = 301,
            description = "Charcoal grilled meats and veggies."
        ),
        Recommendation(
            id = 205,
            categoryId = 2,
            title = "Inya Lake Seafood",
            shortDescription = "Fresh catch daily.",
            thumbnailUrl = thumb(205),
            rating = r(4.4),
            ratingCount = 522,
            description = "Butter prawns and lime chili squid."
        ),
        Recommendation(
            id = 206,
            categoryId = 2,
            title = "The Heritage Thali",
            shortDescription = "Burmese-Indian thali sets.",
            thumbnailUrl = thumb(206),
            rating = r(4.3),
            ratingCount = 194,
            description = "Great vegetarian options."
        ),
        Recommendation(
            id = 207,
            categoryId = 2,
            title = "Downtown Dumplings",
            shortDescription = "Steamed and pan-fried.",
            thumbnailUrl = thumb(207),
            rating = r(4.0),
            ratingCount = 156,
            description = "Try the chili vinegar dip."
        ),
        Recommendation(
            id = 208,
            categoryId = 2,
            title = "Pagoda View Eatery",
            shortDescription = "Rooftop views.",
            thumbnailUrl = thumb(208),
            rating = r(4.5),
            ratingCount = 612,
            description = "Reserve sunset seats in advance."
        ),
        Recommendation(
            id = 209,
            categoryId = 2,
            title = "Nyein Noodle House",
            shortDescription = "House-made noodles.",
            thumbnailUrl = thumb(209),
            rating = r(3.9),
            ratingCount = 99,
            description = "Chewy texture, light broths."
        ),
        Recommendation(
            id = 210,
            categoryId = 2,
            title = "Colonial Club",
            shortDescription = "Classic set menus.",
            thumbnailUrl = thumb(210),
            rating = r(4.6),
            ratingCount = 480,
            description = "White-tablecloth ambiance."
        ),
        Recommendation(
            id = 211,
            categoryId = 2,
            title = "Kandawgyi Kitchen",
            shortDescription = "Lake-side family spot.",
            thumbnailUrl = thumb(211),
            rating = r(4.1),
            ratingCount = 210,
            description = "Spacious seating and kid-friendly."
        ),
        Recommendation(
            id = 212,
            categoryId = 2,
            title = "Tamarind Lane",
            shortDescription = "Citrus-forward Burmese dishes.",
            thumbnailUrl = thumb(212),
            rating = r(4.3),
            ratingCount = 173,
            description = "Zesty salads and grilled fish."
        ),

        // Parks (id=3) — 6 items (301–306)
        Recommendation(
            id = 301,
            categoryId = 3,
            title = "Inya Lake Park",
            shortDescription = "Sunset strolls and joggers.",
            thumbnailUrl = thumb(301),
            rating = r(4.7),
            ratingCount = 1502,
            description = "Wide paths, breezy evenings."
        ),
        Recommendation(
            id = 302,
            categoryId = 3,
            title = "Kandawgyi Nature Park",
            shortDescription = "Boardwalk along the water.",
            thumbnailUrl = thumb(302),
            rating = r(4.6),
            ratingCount = 1203,
            description = "Great for photos; wooden planks can be uneven."
        ),
        Recommendation(
            id = 303,
            categoryId = 3,
            title = "People’s Park",
            shortDescription = "Family-friendly lawns.",
            thumbnailUrl = thumb(303),
            rating = r(4.2),
            ratingCount = 684,
            description = "Weekend picnics and casual rides."
        ),
        Recommendation(
            id = 304,
            categoryId = 3,
            title = "Mya Kyun Thar Park",
            shortDescription = "Local hangout by the lake.",
            thumbnailUrl = thumb(304),
            rating = r(4.0),
            ratingCount = 332,
            description = "Shaded benches and snack stalls."
        ),
        Recommendation(
            id = 305,
            categoryId = 3,
            title = "Mahabandoola Garden",
            shortDescription = "Independence monument views.",
            thumbnailUrl = thumb(305),
            rating = r(4.1),
            ratingCount = 411,
            description = "Central lawn in downtown."
        ),
        Recommendation(
            id = 306,
            categoryId = 3,
            title = "Thuwunna Youth Park",
            shortDescription = "Sports and casual runs.",
            thumbnailUrl = thumb(306),
            rating = r(3.8),
            ratingCount = 198,
            description = "Track loops and open fields."
        ),

        // Museums (id=4) — 5 items (401–405)
        Recommendation(
            id = 401,
            categoryId = 4,
            title = "National Museum of Myanmar",
            shortDescription = "Royal regalia and art.",
            thumbnailUrl = thumb(401),
            rating = r(4.4),
            ratingCount = 890,
            description = "Large halls; plan 2–3 hours."
        ),
        Recommendation(
            id = 402,
            categoryId = 4,
            title = "Bogyoke Aung San Museum",
            shortDescription = "Historic residence.",
            thumbnailUrl = thumb(402),
            rating = r(4.5),
            ratingCount = 455,
            description = "Insight into Myanmar’s independence leader."
        ),
        Recommendation(
            id = 403,
            categoryId = 4,
            title = "Thaketa Planetarium",
            shortDescription = "Retro space exhibits.",
            thumbnailUrl = thumb(403),
            rating = r(3.9),
            ratingCount = 210,
            description = "Old-school charm; check showtimes."
        ),
        Recommendation(
            id = 404,
            categoryId = 4,
            title = "Yangon City Hall Gallery",
            shortDescription = "Civic history displays.",
            thumbnailUrl = thumb(404),
            rating = r(4.0),
            ratingCount = 133,
            description = "Small but informative."
        ),
        Recommendation(
            id = 405,
            categoryId = 4,
            title = "Railway Museum Annex",
            shortDescription = "Train memorabilia.",
            thumbnailUrl = thumb(405),
            rating = r(3.7),
            ratingCount = 98,
            description = "Great for rail enthusiasts."
        ),

        // Nightlife (id=5) — 8 items (501–508)
        Recommendation(
            id = 501,
            categoryId = 5,
            title = "Downtown Speakeasy",
            shortDescription = "Hidden entrance, loud flavors.",
            thumbnailUrl = thumb(501),
            rating = r(4.6),
            ratingCount = 562,
            description = "Try the lemongrass highball."
        ),
        Recommendation(
            id = 502,
            categoryId = 5,
            title = "Rooftop 19",
            shortDescription = "City skyline cocktails.",
            thumbnailUrl = thumb(502),
            rating = r(4.5),
            ratingCount = 740,
            description = "Sunset reservations recommended."
        ),
        Recommendation(
            id = 503,
            categoryId = 5,
            title = "Lanmadaw Lounge",
            shortDescription = "Chill beats and low lights.",
            thumbnailUrl = thumb(503),
            rating = r(4.2),
            ratingCount = 321,
            description = "Sofa seating; late close on weekends."
        ),
        Recommendation(
            id = 504,
            categoryId = 5,
            title = "Irrawaddy Bar",
            shortDescription = "River breeze and live sets.",
            thumbnailUrl = thumb(504),
            rating = r(4.1),
            ratingCount = 210,
            description = "Acoustic nights on Fridays."
        ),
        Recommendation(
            id = 505,
            categoryId = 5,
            title = "Neon Alley",
            shortDescription = "Dance floor and neon art.",
            thumbnailUrl = thumb(505),
            rating = r(3.9),
            ratingCount = 189,
            description = "Upbeat playlists, busy after 10."
        ),
        Recommendation(
            id = 506,
            categoryId = 5,
            title = "Shwedagon After Dark",
            shortDescription = "Cocktails with a view.",
            thumbnailUrl = thumb(506),
            rating = r(4.3),
            ratingCount = 276,
            description = "Outdoor terrace, cool nights."
        ),
        Recommendation(
            id = 507,
            categoryId = 5,
            title = "The Velvet Room",
            shortDescription = "Classic cocktails, velvet booths.",
            thumbnailUrl = thumb(507),
            rating = r(4.4),
            ratingCount = 330,
            description = "Old-fashioneds done right."
        ),
        Recommendation(
            id = 508,
            categoryId = 5,
            title = "Chinatown Taproom",
            shortDescription = "Local craft on tap.",
            thumbnailUrl = thumb(508),
            rating = r(4.0),
            ratingCount = 220,
            description = "Rotating taps; sampler paddles available."
        ),

        // Markets (id=6) — 7 items (601–607)
        Recommendation(
            id = 601,
            categoryId = 6,
            title = "Bogyoke Aung San Market",
            shortDescription = "Jewelry, textiles, souvenirs.",
            thumbnailUrl = thumb(601),
            rating = r(4.5),
            ratingCount = 2101,
            description = "Historic arcade with endless stalls."
        ),
        Recommendation(
            id = 602,
            categoryId = 6,
            title = "Theingyi Zay",
            shortDescription = "Everyday goods and spices.",
            thumbnailUrl = thumb(602),
            rating = r(4.1),
            ratingCount = 560,
            description = "Bustling, best in the morning."
        ),
        Recommendation(
            id = 603,
            categoryId = 6,
            title = "Anawrahta Street Stalls",
            shortDescription = "Snacks and quick bites.",
            thumbnailUrl = thumb(603),
            rating = r(4.0),
            ratingCount = 402,
            description = "Try the fritters and tea."
        ),
        Recommendation(
            id = 604,
            categoryId = 6,
            title = "Yuzana Plaza",
            shortDescription = "Mix of shops and food court.",
            thumbnailUrl = thumb(604),
            rating = r(3.8),
            ratingCount = 310,
            description = "Budget-friendly shopping."
        ),
        Recommendation(
            id = 605,
            categoryId = 6,
            title = "Pansodan Book Market",
            shortDescription = "Secondhand books galore.",
            thumbnailUrl = thumb(605),
            rating = r(4.3),
            ratingCount = 215,
            description = "Great finds for book lovers."
        ),
        Recommendation(
            id = 606,
            categoryId = 6,
            title = "Wet Market By The Jetty",
            shortDescription = "Seafood mornings.",
            thumbnailUrl = thumb(606),
            rating = r(3.9),
            ratingCount = 180,
            description = "Best before 9AM."
        ),
        Recommendation(
            id = 607,
            categoryId = 6,
            title = "Weekend Handicraft Fair",
            shortDescription = "Local artisans and crafts.",
            thumbnailUrl = thumb(607),
            rating = r(4.2),
            ratingCount = 142,
            description = "Rotating vendors, seasonal."
        )
    )
}