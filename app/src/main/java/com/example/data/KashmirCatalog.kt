package com.example.data

import com.example.R

object KashmirCatalog {

    private val coreSites: List<KashmirSite> = listOf(
        KashmirSite(
            id = "dal_lake",
            name = "Dal Lake & Floating Gardens",
            kashmiriSubtitle = "Jewel in the Crown of Srinagar",
            region = "Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.LIVING_CULTURE),
            era = "Living Waterways • Centuries Old",
            elevation = "1,583 m",
            bestSeason = "Apr – Nov",
            visitingHours = "Dawn – Dusk (Floating Market 5:30 AM)",
            tagline = "Ornate shikaras, carved cedar houseboats, and dawn vegetable markets framed by Zabarwan peaks.",
            story = "Stretching across mirror-still basins beneath the Zabarwan Range, Dal Lake is far more than a scenic waterbody—it is a complete amphibious neighborhood. Generations of Hanjis (lake dwellers) cultivate lotus stems, tomatoes, and melons on buoyant islands of matted reeds known as Rad, navigating narrow willow-lined canals by slender wooden shikara.",
            culturalSignificance = "Dal Lake preserves Kashmir's maritime woodcraft, from Victorian-influenced deodar cedar houseboats lined with Khatamband ceilings to the pre-dawn Floating Vegetable Market where farmers trade harvests from bow to bow in quiet morning mist.",
            highlights = listOf(
                "Glide through the 5:30 AM Floating Vegetable Market near Karpora before sunlight crests the mountains",
                "Visit Char Chinar (Rupa Lank), a small island crowned with four majestic Chinar trees",
                "Admire hand-carved walnut wood interiors and stained glass aboard heritage Nigeen & Dal houseboats",
                "Spot kingfishers and blooming pink lotus gardens along the quieter Rainawari backwaters"
            ),
            visitorTips = listOf(
                "Hire shikaras from official J&K Tourism ghats with posted hourly rate cards along Boulevard Road",
                "Bring a warm shawl for sunrise rides—even summer mornings on open water are crisp",
                "Support local lake artisans gently and avoid leaving any single-use plastic in the waterways"
            ),
            latitude = 34.1106,
            longitude = 74.8683,
            imageRes = R.drawable.img_dal_lake_1796609660630,
            featured = true
        ),
        KashmirSite(
            id = "shalimar_bagh",
            name = "Shalimar Bagh",
            kashmiriSubtitle = "Farah Baksh & Faiz Baksh • Abode of Love",
            region = "Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.MUGHAL_GARDENS, LandmarkCategory.LANDMARKS),
            era = "1619 CE • Emperor Jahangir",
            elevation = "1,605 m",
            bestSeason = "Apr – May & Oct – Nov",
            visitingHours = "9:00 AM – 7:00 PM",
            tagline = "Imperial Persian-Mughal terraces, cascading stone fountains, and a black marble pavilion beneath ancient Chinars.",
            story = "Commissioned by Mughal Emperor Jahangir in 1619 for Empress Nur Jahan and later expanded by Shah Jahan, Shalimar Bagh is the pinnacle of Himalayan Charbagh garden design. Fed by snowmelt channeled from Harwan, water descends gently across four ascending terraces lined with fountains and centuries-old Chinar trees.",
            culturalSignificance = "Inscribed on UNESCO's Tentative World Heritage List, Shalimar embodies the Persian vision of paradise on earth—uniting mathematical water geometry, Kashmiri stone masonry, and seasonal mountain beauty. Its crowning Diwan-i-Khas pavilion of polished black marble once hosted royal evening assemblies lit by oil lamps set into niches behind waterfalls.",
            highlights = listOf(
                "Walk the central Shah Nahar axial water channel dotted with over 400 tiered fountains",
                "Pause inside the Black Pavilion (Baradari) framed by carved Kashmiri arches and Chinar shade",
                "Inspect the carved chini-khana waterfall niches originally built to hold glowing oil lamps and fresh flowers",
                "Visit in late October when towering Chinar canopies turn crimson, copper, and burnished gold"
            ),
            visitorTips = listOf(
                "Arrive right at 9:00 AM for peaceful reflections along the stone water channels before midday crowds",
                "Pair Shalimar Bagh with nearby Nishat Bagh and Chashme Shahi for a complete Mughal garden circuit",
                "Modest walking shoes are ideal for exploring the wide stone staircases between terraces"
            ),
            latitude = 34.1494,
            longitude = 74.8726,
            imageRes = R.drawable.img_mughal_gardens_1796609659733,
            featured = true
        ),
        KashmirSite(
            id = "jamia_masjid",
            name = "Jamia Masjid, Nowhatta",
            kashmiriSubtitle = "Grand Congregational Mosque of Old Srinagar",
            region = "Old City, Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "1394 – 1402 CE • Sultan Sikandar",
            elevation = "1,586 m",
            bestSeason = "Year-round",
            visitingHours = "Open daily (Respect prayer times)",
            tagline = "A serene timber sanctuary held aloft by 378 monumental single-trunk Himalayan deodar cedar pillars.",
            story = "Rising calmly amidst the bustling spice lanes and copper workshops of Old Srinagar (Shehr-e-Khas), Jamia Masjid is the architectural heart of the valley. Built originally in 1402 under Sultan Sikandar and thoughtfully enlarged by Sultan Zain-ul-Abidin, its vast square cloister surrounds a tranquil central courtyard shaded by Chinar trees and anchored by a stone ablution pool.",
            culturalSignificance = "Unlike domed mosques of Delhi or Agra, Kashmir's Jamia Masjid translates Islamic sacred geometry into native Himalayan timber craftsmanship—featuring sweeping pyramidal tiered roofs, lattice-screened corridors, and 378 towering unjointed deodar trunks standing over 15 meters tall.",
            highlights = listOf(
                "Stand inside the vast colonnaded prayer hall where forest-like rows of deodar pillars create hushed acoustics",
                "Observe traditional Kashmiri wooden pagoda-style tiered spires rising above each cardinal entrance",
                "Relax beside the central fountain courtyard watching doves circle above the brick-and-timber cloisters",
                "Wander the surrounding Nowhatta bazaars for traditional Kashmiri bakeries (Kandur) and antique brassware"
            ),
            visitorTips = listOf(
                "Dress modestly with shoulders and knees covered; women should bring a light headscarf",
                "Remove footwear at the entrance attendants' stand and avoid photography during congregational prayers",
                "Early morning or mid-afternoon outside Friday noon prayer offers the calmest experience"
            ),
            latitude = 34.1014,
            longitude = 74.8101,
            imageRes = R.drawable.img_cultural_heritage_1796609659213,
            featured = true
        ),
        KashmirSite(
            id = "shankaracharya_temple",
            name = "Shankaracharya Temple",
            kashmiriSubtitle = "Jyestheswara • Crown of Takht-e-Sulaiman",
            region = "Zabarwan Hill, Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LANDMARKS),
            era = "c. 9th Century CE (Ancient Origins)",
            elevation = "1,852 m",
            bestSeason = "Mar – Nov",
            visitingHours = "7:00 AM – 8:00 PM",
            tagline = "An ancient grey-stone hilltop sanctuary commanding panoramic 360-degree views of Dal Lake and Srinagar.",
            story = "Perched dramatically atop Gopadri Hill (Takht-e-Sulaiman) nearly 300 meters above Srinagar, the Shankaracharya Temple is among Kashmir's oldest surviving stone shrines. Built from massive interlocking blocks of local limestone atop a high octagonal plinth, its austere shikhara sanctuary is reached by a steep stone flight of over 240 steps.",
            culturalSignificance = "Associated with the philosopher-saint Adi Shankaracharya's visit to Kashmir—a historic seat of Shaivism and Sanskrit scholarship—the shrine stands as a timeless emblem of the valley's spiritual pluralism and classical stone masonry.",
            highlights = listOf(
                "Take in sweeping aerial views of Dal Lake's floating gardens, the winding Jhelum River, and snow-rimmed mountains",
                "Examine the monumental dry-masonry limestone blocks and ancient octagonal circumambulatory platform",
                "Experience the quiet devotional atmosphere inside the circular stone sanctum"
            ),
            visitorTips = listOf(
                "Mobile phones, cameras, and leather items are not permitted inside the security perimeter—lockers are available at the base",
                "Climb the 240+ stone steps slowly to adjust to the elevation and enjoy scenic viewing terraces along the way",
                "Clear morning skies provide the sharpest Himalayan ridge vistas"
            ),
            latitude = 34.0790,
            longitude = 74.8434,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "nishat_bagh",
            name = "Nishat Bagh",
            kashmiriSubtitle = "The Garden of Joy",
            region = "Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.MUGHAL_GARDENS, LandmarkCategory.LANDMARKS),
            era = "1633 CE • Asaf Khan",
            elevation = "1,610 m",
            bestSeason = "Apr – Oct",
            visitingHours = "9:00 AM – 7:00 PM",
            tagline = "Twelve grand ascending terraces linking the shores of Dal Lake to the rugged crags of the Zabarwan mountains.",
            story = "Designed in 1633 by Asaf Khan, elder brother of Empress Nur Jahan, Nishat Bagh is the largest and most theatrical Mughal garden on Dal Lake. Rather than the classic four-part terrace, its twelve rising levels symbolize the twelve signs of the zodiac, each framing an ever-wider vista over the shimmering lake below.",
            culturalSignificance = "Nishat Bagh exemplifies how Mughal landscape architects embraced Kashmir's dramatic topography—turning the steep mountain backdrop into a living stage wall while aligning the central cascade directly toward the setting sun across Dal Lake.",
            highlights = listOf(
                "Climb to the upper Zenana terrace for postcard panoramas across Dal Lake and distant Pir Panjal peaks",
                "Rest beneath centuries-old Chinar trees beside the broad stone water chutes (chadars)",
                "Admire seasonal beds of Persian roses, irises, marigolds, and dahlias from spring through autumn"
            ),
            visitorTips = listOf(
                "Late afternoon (4:30 PM – 6:30 PM) bathes the terraces and Zabarwan slopes in warm golden light",
                "Grab a cup of freshly brewed saffron Kahwa from licensed tea vendors just outside the lakeside gate"
            ),
            latitude = 34.1246,
            longitude = 74.8812,
            imageRes = R.drawable.img_mughal_gardens_1796609659733
        ),
        KashmirSite(
            id = "khanqah_e_moula",
            name = "Khanqah-e-Moula",
            kashmiriSubtitle = "Shrine of Shah-e-Hamdan on the Jhelum",
            region = "Zaina Kadal, Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "1395 CE • Built in Honor of Mir Sayyid Ali Hamdani",
            elevation = "1,585 m",
            bestSeason = "Year-round",
            visitingHours = "6:00 AM – 8:00 PM (Courtyard)",
            tagline = "A jewel-box riverside wooden shrine adorned with hand-painted papier-mâché panels and Pinjrakari latticework.",
            story = "Standing gracefully beside the slow-moving Jhelum River between Fateh Kadal and Zaina Kadal bridges, Khanqah-e-Moula honors the 14th-century Persian scholar and Sufi saint Mir Sayyid Ali Hamdani (Shah-e-Hamdan). Constructed almost entirely of interlocking deodar cedar logs without iron nails, its gleaming silver-and-gold pyramidal spire dominates Old Srinagar's historic skyline.",
            culturalSignificance = "Shah-e-Hamdan arrived in Kashmir accompanied by hundreds of master artisans from Central Asia and Persia—introducing the valley to Pashmina shawl weaving, Papier-Mâché, Khatamband woodwork, and carpet knotting. The shrine's interior walls showcase the finest surviving heritage papier-mâché floral art in the world.",
            highlights = listOf(
                "Marvel at the intricate Pinjrakari geometric wooden window lattices along the riverside facade",
                "Explore the historic wooden bridge and heritage bazaar lanes around Zaina Kadal immediately nearby",
                "Observe Kashmiri calligraphy and traditional floral motifs framing the arched wooden verandas"
            ),
            visitorTips = listOf(
                "Non-Muslim visitors are warmly welcome in the serene outer courtyard and riverside terrace; respect inner sanctum signage",
                "Combine this visit with a walking loop to Zain-ul-Abidin's Tomb (Budshah's Tomb) and Maharaj Gunj craft market"
            ),
            latitude = 34.0924,
            longitude = 74.8058,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "pari_mahal",
            name = "Pari Mahal",
            kashmiriSubtitle = "Abode of Fairies • Terrace of Astronomy",
            region = "Zabarwan Spur, Srinagar",
            district = KashmirDistrict.SRINAGAR,
            categories = listOf(LandmarkCategory.MUGHAL_GARDENS, LandmarkCategory.LANDMARKS),
            era = "c. 1650 CE • Prince Dara Shikoh",
            elevation = "1,740 m",
            bestSeason = "Mar – Nov",
            visitingHours = "9:30 AM – 7:30 PM",
            tagline = "Seven dramatic vaulted stone terraces built as a royal library and Sufi observatory overlooking Dal Lake.",
            story = "Perched on a wooded spur above Chashme Shahi, Pari Mahal is a hauntingly romantic seven-terraced Mughal garden monument built around 1650 by Emperor Shah Jahan's eldest son, the scholar-prince Dara Shikoh. Unlike fountain-filled valley gardens, Pari Mahal relies on underground spring channels, sweeping arched stone arcades, and dramatic cliffside framing.",
            culturalSignificance = "Dedicated to Dara Shikoh's Sufi mentor Mulla Shah Badakhshi, Pari Mahal functioned as a center for astronomy, astrology, and philosophical translation—symbolizing Kashmir's historic legacy as a crossroads of Persian literature and contemplative scholarship.",
            highlights = listOf(
                "Watch sunset illuminate Dal Lake, Hazratbal's white dome, and the Srinagar skyline from the topmost vaulted terrace",
                "Explore the arched Mughal brickwork chambers and cool domed baradari pavilions",
                "Pair with Chashme Shahi ('Royal Spring') just five minutes down the hill to taste crisp natural mountain spring water"
            ),
            visitorTips = listOf(
                "Plan to arrive 45 minutes before sunset—the silhouette of the stone arches against dusk skies is unforgettable",
                "Carry a light jacket even in summer, as breezes along the Zabarwan spur cool quickly after sundown"
            ),
            latitude = 34.0837,
            longitude = 74.8768,
            imageRes = R.drawable.img_mughal_gardens_1796609659733
        ),
        KashmirSite(
            id = "martand_sun_temple",
            name = "Martand Sun Temple",
            kashmiriSubtitle = "Karkota Dynasty Monument on the Karewa Plateau",
            region = "Mattan, Anantnag",
            district = KashmirDistrict.ANANTNAG,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.SACRED_HERITAGE),
            era = "8th Century CE • Emperor Lalitaditya Muktapida",
            elevation = "1,720 m",
            bestSeason = "Mar – Nov",
            visitingHours = "Sunrise – Sunset",
            tagline = "Monumental limestone colonnades and trefoil arches rising from a high plateau above the southern Kashmir valley.",
            story = "Commanding an unobstructed view of the entire Anantnag valley from a windswept Karewa tableland, the Martand Sun Temple was erected in the 8th century CE by Emperor Lalitaditya Muktapida of the Karkota dynasty. Dedicated to Surya (the Sun), its towering central shrine stands within a vast rectangular courtyard lined by 84 fluted stone columns and trefoil-arched niches.",
            culturalSignificance = "Protected by the Archaeological Survey of India, Martand represents the zenith of classical Kashmiri stone architecture—fusing Gandharan, Roman-Syrian fluted columns, Gupta sculpture, and distinctive native Kashmiri pyramidal pediments into a monument of extraordinary scale.",
            highlights = listOf(
                "Study the crisp carved stone reliefs of sun deities, river goddesses Ganga and Yamuna, and classical trefoil arches",
                "Walk the monumental 84-cell peristyle courtyard framing distant Himalayan ridges",
                "Visit the sacred spring fish-ponds of Mattan (Bawan) just 2 km downhill on the way toward Pahalgam"
            ),
            visitorTips = listOf(
                "Ideal cultural stopover on the scenic highway drive between Srinagar and Pahalgam (about 65 km from Srinagar)",
                "Visit in late afternoon when raking sunlight brings out the carved stone reliefs and fluted columns"
            ),
            latitude = 33.7458,
            longitude = 75.2202,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "pahalgam",
            name = "Pahalgam & Betaab Valley",
            kashmiriSubtitle = "Valley of the Shepherds • Lidder Basin",
            region = "Pahalgam, Anantnag",
            district = KashmirDistrict.ANANTNAG,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LIVING_CULTURE),
            era = "Ancient Shepherd Settlement",
            elevation = "2,130 m",
            bestSeason = "Apr – Nov",
            visitingHours = "Open daily (Valley shuttles 8:00 AM – 5:30 PM)",
            tagline = "Glacial turquoise Lidder waters, cedar-scented meadows, and timeless Gujjar & Bakarwal pastoral trails.",
            story = "Set at the confluence of the East and West Lidder rivers, Pahalgam ('Village of Shepherds') unfolds into some of the most serene high valleys in the Himalayas. From the emerald amphitheater of Betaab Valley to the quiet pine pastures of Aru and the highland ridge of Baisaran, snowmelt streams and towering deodars surround every path.",
            culturalSignificance = "Pahalgam is a living window into Kashmir's nomadic pastoral traditions. Each summer, Gujjar and Bakarwal shepherd families migrate up through the Lidder pastures with their flocks, preserving woven wool crafts, alpine dairy customs, and centuries-old mountain hospitality.",
            highlights = listOf(
                "Wander beside the crystalline glacial stream and birch groves of Betaab Valley",
                "Spend a quiet morning in Aru Valley—gateway to the Kolahoi Glacier and Tarsar-Marsar lakes",
                "Stop at Mamleshwar Temple, a small 12th-century carved stone shrine nestled near the Lidder banks",
                "Drive past Pampore's violet saffron fields (Oct–Nov) and Avantipur's 9th-century ruins en route from Srinagar"
            ),
            visitorTips = listOf(
                "Local union taxis are required for Aru, Betaab, and Chandanwari valleys—rates are fixed at the Pahalgam stand",
                "Stay overnight in Aru or beside the Lidder River to experience Pahalgam after day-trippers depart"
            ),
            latitude = 34.0161,
            longitude = 75.3150,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),
        KashmirSite(
            id = "gulmarg",
            name = "Gulmarg & Apharwat Meadow",
            kashmiriSubtitle = "Meadow of Flowers • Pir Panjal Highlands",
            region = "Gulmarg, Baramulla",
            district = KashmirDistrict.BARAMULLA,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Historic Royal Retreat • 16th Century Onward",
            elevation = "2,650 m – 3,980 m",
            bestSeason = "Dec – Mar (Snow) & May – Sep (Meadows)",
            visitingHours = "Gondola 10:00 AM – 4:30 PM",
            tagline = "Sweeping Himalayan bowls of summer wildflowers, winter powder slopes, and one of the world's highest gondolas.",
            story = "Originally named Gaurimarg and renamed Gulmarg ('Meadow of Flowers') by Sultan Yusuf Shah Chak in the 16th century, this cup-shaped alpine plateau sits high in the Pir Panjal range surrounded by dense blue pine and silver fir forests. In summer it carpets with buttercups, daisies, and bluebells; in winter it transforms into Asia's premier powder-snow amphitheater.",
            culturalSignificance = "Beyond alpine adventure, Gulmarg holds layers of hill-station heritage—including the 1902 Victorian stone St. Mary's Church, the historic Maharani Temple (Mohineshwar Shivalaya), and one of the highest green golf courses on earth.",
            highlights = listOf(
                "Ascend the two-stage Gulmarg Gondola to Kongdoori (3,080 m) and Apharwat Peak (3,980 m)",
                "Stroll the circular Outer Ring Walk past historic wooden huts, St. Mary's Church, and Maharani Temple",
                "Hike gently in summer to the alpine tarn of Alpathar Lake nestled beneath twin peaks"
            ),
            visitorTips = listOf(
                "Book Gulmarg Gondola Phase 1 & Phase 2 tickets online in advance—same-day slots frequently sell out",
                "Even in July, carry a windproof layer and sunglasses for Apharwat's crisp 3,980 m altitude",
                "Take time to hydrate and ascend calmly if you are not accustomed to high mountain air"
            ),
            latitude = 34.0484,
            longitude = 74.3805,
            imageRes = R.drawable.img_alpine_valley_1796609661856,
            featured = true
        )
    )

    val sites: List<KashmirSite> = coreSites + KashmirDistrictSites.districtSites

    fun countByDistrict(district: KashmirDistrict): Int = sites.count { it.district == district }

    val crafts: List<CraftTradition> = listOf(
        CraftTradition(
            id = "pashmina",
            name = "Pashmina & Kani Shawls",
            localName = "Pashm • Hand-Spun Cashmere",
            originQuarter = "Old Srinagar & Zadibal",
            description = "Combed from the winter undercoat of high-altitude Changthangi goats, authentic Kashmiri Pashmina is hand-spun on a wooden charkha and woven on handlooms. Masterpiece Kani shawls are woven with tiny wooden bobbins (tujis) following coded patterns called Talim.",
            artisanTip = "Look for the official GI (Geographical Indication) Pashmina certification tag and subtle handloom irregularities along the weave."
        ),
        CraftTradition(
            id = "papier_mache",
            name = "Papier-Mâché (Naqashi)",
            localName = "Sakhta & Naqashi",
            originQuarter = "Hassanabad & Rainawari",
            description = "Pulp made from soaked paper and rice glue is molded into boxes, vases, and ornaments (Sakhta), then hand-painted with delicate brushes using gold leaf and mineral pigments depicting Chinar leaves, kingfishers, and floral Badam motifs (Naqashi).",
            artisanTip = "Visit an Old City workshop to watch artisans paint hairline strokes using traditional squirrel-hair brushes."
        ),
        CraftTradition(
            id = "walnut_wood",
            name = "Walnut Wood Carving",
            localName = "Doon Kul Craft",
            originQuarter = "Downtown Srinagar & Kupwara",
            description = "Kashmir is the only region in India where seasoned native walnut wood (Juglans regia) grows in abundance. Carvers sculpt lattice screens, heirloom chests, and dining tables in deep undercut (Khokerdar), raised (Jalidar), and floral styles.",
            artisanTip = "True mature walnut wood reveals warm honey-to-chocolate natural grain without heavy dark varnish."
        ),
        CraftTradition(
            id = "khatamband",
            name = "Khatamband Ceilings",
            localName = "Geometric Cedar Mosaic",
            originQuarter = "Safakadal & Zaina Kadal",
            description = "Hundreds of hand-planed pieces of walnut and deodar pine are interlocked without a single nail into hypnotic star-and-polygon geometric ceilings that naturally insulate historic Kashmiri homes and houseboats.",
            artisanTip = "Look upward inside Dal Lake houseboats, Jamia Masjid, and Charar-e-Sharief to spot classic Chaharkhana and Mouj patterns."
        ),
        CraftTradition(
            id = "kangri_willow",
            name = "Willow Wicker & Kangri Weaving",
            localName = "Kaani & Kangri Craft",
            originQuarter = "Charar-e-Sharief (Budgam) & Ganderbal",
            description = "Flexible Kashmiri willow twigs (Veer) are boiled, peeled, and hand-woven into decorative baskets, chairs, and the iconic Kashmiri Kangri—an earthen firepot cradled inside woven wicker to keep warm beneath a wool Pheran in winter.",
            artisanTip = "Charar-e-Sharief and Hazratbal markets showcase the most intricately braided heritage Kangris."
        ),
        CraftTradition(
            id = "copperware",
            name = "Hand-Beaten Copperware",
            localName = "Kandkari & Samovar",
            originQuarter = "Zaina Kadal & Ali Kadal",
            description = "Walk down Old Srinagar's rhythmic copper lane where smiths hammer and engrave traditional Samovars (coal-heated tea urns), Trami feast platters, and Tesh-Naer ewers with swirling Chinar and calligraphic motifs.",
            artisanTip = "Tinned interiors (Qalai) make Kashmiri copperware food-safe for serving hot Kahwa and traditional feasts."
        )
    )

    val culinaryTraditions: List<CulinaryTradition> = listOf(
        CulinaryTradition(
            id = "kahwa",
            name = "Kashmiri Kahwa",
            localName = "Saffron Green Tea",
            keyIngredients = "Pampore saffron, green cardamom, cinnamon bark, crushed almonds, rose petals",
            description = "Traditionally brewed in a charcoal-warmed copper Samovar, golden Kahwa is Kashmir's signature gesture of warmth—delicately spiced, fragrant with real Pampore saffron strands, and topped with slivered Kashmiri almonds."
        ),
        CulinaryTradition(
            id = "noon_chai",
            name = "Noon Chai (Sheer Chai)",
            localName = "Pink Salted Tea",
            keyIngredients = "Special green tea leaves, baking soda, milk, sea salt, crushed pistachios",
            description = "A beloved morning and afternoon ritual in every Kashmiri household. Slow-aerated tea leaves react with a pinch of soda and milk to turn a velvety blush pink, served piping hot with fresh Kandur bakery bread."
        ),
        CulinaryTradition(
            id = "wazwan",
            name = "Royal Wazwan Feast",
            localName = "Multi-Course Heritage Banquet",
            keyIngredients = "Rogan Josh, Yakhni, Rista, Gushtaba, Tabak Maaz, saffron rice",
            description = "Prepared by hereditary master chefs (Wazas) over wood-fired copper cauldrons, Wazwan is served communally on a large engraved copper platter called a Trami shared by four guests—celebrating hospitality and community."
        ),
        CulinaryTradition(
            id = "kandur",
            name = "Kandur Bakery Breads",
            localName = "Girda, Lavasa, Tsot & Sheermal",
            keyIngredients = "Clay tandoor, poppy seeds, sesame, saffron milk, flaky pastry",
            description = "Every neighborhood in Kashmir wakes to the woodsmoke aroma of the local Kandur (baker) pulling golden Girda flatbreads, crisp sesame Kulchas, and buttery saffron Sheermal straight from glowing clay ovens."
        ),
        CulinaryTradition(
            id = "vegetarian_specialties",
            name = "Kashmiri Pandit Classics",
            localName = "Dum Aloo, Nadru Yakhni & Haak",
            keyIngredients = "Dal Lake lotus stem (Nadru), fennel, dry ginger, yogurt, collard greens",
            description = "Fragrant vegetarian heritage dishes rely on fennel powder (Saunf), dry ginger (Shonth), Kashmiri red chilies, and curd rather than onion or garlic—highlighting tender lotus stems harvested directly from Dal and Wular lakes."
        )
    )

    val phrases: List<KashmiriPhrase> = listOf(
        KashmiriPhrase(
            phrase = "Assalamu Alaikum / Namaskar",
            pronunciation = "Ah-sah-lah-moo Ah-lay-koom",
            meaning = "Peace be upon you / Warm respectful greeting",
            usageNote = "Universal courteous greeting across shops, shikaras, and homes."
        ),
        KashmiriPhrase(
            phrase = "Tohi chhiva warai?",
            pronunciation = "Toh-hee chee-vah wah-rye",
            meaning = "Are you doing well? (Polite)",
            usageNote = "Instantly brings a warm smile from local hosts and artisans."
        ),
        KashmiriPhrase(
            phrase = "Mea chhus theek, shukriya",
            pronunciation = "Meh choos theek, shoo-kree-yah",
            meaning = "I am well, thank you",
            usageNote = "Graceful response when greeted by shopkeepers or guides."
        ),
        KashmiriPhrase(
            phrase = "Yih chhu bohot khoobsurat",
            pronunciation = "Yee choo boh-hot khoob-soo-rat",
            meaning = "This is very beautiful",
            usageNote = "Appreciated when admiring handloom weaving, gardens, or wood carving."
        ),
        KashmiriPhrase(
            phrase = "Kashir",
            pronunciation = "Kah-sheer",
            meaning = "Kashmir (in the native Kashmiri language)",
            usageNote = "The poetic indigenous name for the valley and its people (Koshur)."
        ),
        KashmiriPhrase(
            phrase = "Khuda Hafiz",
            pronunciation = "Khoo-dah Hah-feez",
            meaning = "May God protect you (Farewell)",
            usageNote = "Warm parting blessing when leaving a houseboat, café, or workshop."
        )
    )

    val etiquetteRules: List<EtiquetteRule> = listOf(
        EtiquetteRule(
            title = "Sacred Spaces & Dress",
            guidance = "At mosques, Sufi shrines, and temples, wear modest clothing covering shoulders and knees, remove footwear neatly at designated counters, and keep voices hushed."
        ),
        EtiquetteRule(
            title = "Mindful Photography",
            guidance = "Always ask gently before photographing local artisans, elders, or worshippers—and respect no-camera zones inside sanctums and security perimeters such as Shankaracharya Temple."
        ),
        EtiquetteRule(
            title = "Honor Artisan Craft",
            guidance = "Authentic hand-spun Pashmina, Kani shawls, and walnut carvings take weeks or months of skilled labor. Bargain politely and prioritize government emporiums or verified artisan workshops."
        ),
        EtiquetteRule(
            title = "Leave Zero Trace in Lakes & Meadows",
            guidance = "Kashmir's fragile glacial rivers, Dal & Wular lakes, and offbeat meadows like Bangus and Doodhpathri depend on conscious travelers. Carry reusable bottles and pack out all wrappers."
        )
    )

    val seasons: List<KashmirSeason> = listOf(
        KashmirSeason(
            id = "spring",
            name = "Spring",
            kashmiriName = "Sonth",
            months = "March – May",
            temperatureRange = "10°C – 22°C",
            moodSummary = "Almond blossoms in Badamwari, blooming tulips in Srinagar, swollen glacial falls at Aharbal, and emerald Verinag springs.",
            highlights = listOf(
                "Indira Gandhi Memorial Tulip Garden blooms (late March – mid April)",
                "Thundering snowmelt cascades at Aharbal Waterfall (Kulgam) and Verinag (Anantnag)",
                "Fresh spring blossoms across Shalimar Bagh, Nishat Bagh, and Lolab orchards"
            ),
            packingNote = "Light woolens, breathable layers, and a compact rain jacket for refreshing spring showers.",
            recommendedSiteIds = listOf("shalimar_bagh", "aharbal_waterfall", "verinag_spring", "doodhpathri")
        ),
        KashmirSeason(
            id = "summer",
            name = "Summer",
            kashmiriName = "Grishm",
            months = "June – August",
            temperatureRange = "16°C – 30°C",
            moodSummary = "High mountain passes open to Gurez, Bangus, and Peer Ki Gali while pink lotuses bloom across Dal and Manasbal lakes.",
            highlights = listOf(
                "Razdan Pass & Mughal Road open—ideal for Gurez Valley (Bandipora), Bangus (Kupwara), and Peer Ki Gali (Shopian)",
                "Pink lotus blossoms across Dal Lake and Manasbal Lake (July – August)",
                "Cool alpine trekking in Sonamarg, Pahalgam, Yusmarg, and Doodhpathri"
            ),
            packingNote = "Cotton daytime wear, sun hat, sunscreen, plus a fleece jacket for evening breezes and high passes.",
            recommendedSiteIds = listOf("gurez_valley", "bangus_valley", "sonamarg", "peer_ki_gali", "manasbal_lake")
        ),
        KashmirSeason(
            id = "autumn",
            name = "Autumn",
            kashmiriName = "Harud",
            months = "September – November",
            temperatureRange = "6°C – 20°C",
            moodSummary = "Chinar avenues blaze crimson, Shopian apple orchards glow red, and Pampore's plateaus bloom violet with saffron.",
            highlights = listOf(
                "Pampore saffron crocus harvest in Pulwama (late October – early November)",
                "Golden-crimson Chinar foliage at Shalimar Bagh and Kheer Bhawani (Ganderbal)",
                "Crisp apple-harvest drives through Shopian and ancient temple visits at Martand & Avantipur"
            ),
            packingNote = "Warm sweaters, scarf, and medium jacket as crisp nights drop quickly after sunset.",
            recommendedSiteIds = listOf("pampore_saffron_fields", "shalimar_bagh", "avantipur_temples", "wular_lake_watlab")
        ),
        KashmirSeason(
            id = "winter",
            name = "Winter",
            kashmiriName = "Wandah",
            months = "December – February",
            temperatureRange = "-4°C – 9°C",
            moodSummary = "Snow-draped cedar shrines, misty frozen lake edges, steaming Kangris from Budgam, and world-class powder skiing in Gulmarg.",
            highlights = listOf(
                "Chillai Kalan snowfall magic across Srinagar shrines, Baba Reshi, and Charar-e-Sharief",
                "Powder skiing and panoramic snow rides on the Gulmarg Gondola (Baramulla)",
                "Cozy winter traditions: Harissa breakfasts, wool Pherans, and saffron Kahwa"
            ),
            packingNote = "Thermal base layers, insulated down coat, waterproof snow boots, wool cap, and warm gloves.",
            recommendedSiteIds = listOf("gulmarg", "baba_reshi_shrine", "charar_e_sharief", "jamia_masjid")
        )
    )

    val trails: List<HeritageTrail> = listOf(
        HeritageTrail(
            id = "old_srinagar_walk",
            title = "Old Srinagar Heritage Walk",
            subtitle = "Shehr-e-Khas Timber & Craft Lanes",
            duration = "Half Day (4 hrs)",
            area = "Srinagar District",
            summary = "Trace six centuries of Kashmiri wooden architecture, Sufi heritage, copper-smith lanes, and neighborhood Kandur bakeries along the historic Jhelum riverfront.",
            stopIds = listOf("khanqah_e_moula", "jamia_masjid", "dal_lake")
        ),
        HeritageTrail(
            id = "mughal_gardens_circuit",
            title = "Royal Mughal Gardens Circuit",
            subtitle = "Boulevard & Zabarwan Terraces",
            duration = "Full Day (6 hrs)",
            area = "Srinagar District",
            summary = "Follow the imperial water channels from morning shikara ripples through Nishat and Shalimar Bagh, culminating in golden sunset from Pari Mahal's cliffside arches.",
            stopIds = listOf("dal_lake", "nishat_bagh", "shalimar_bagh", "pari_mahal")
        ),
        HeritageTrail(
            id = "budgam_shopian_kulgam_trail",
            title = "Sufi Shrines, Meadows & Mughal Road",
            subtitle = "Central & Pir Panjal Heartland",
            duration = "2 Days",
            area = "Budgam → Shopian → Kulgam",
            summary = "Journey from Nund Rishi's hilltop sanctuary at Charar-e-Sharief and Doodhpathri's milky streams across Shopian's apple country and Peer Ki Gali to Kulgam's thundering Aharbal Falls.",
            stopIds = listOf("charar_e_sharief", "doodhpathri", "peer_ki_gali", "aharbal_waterfall")
        ),
        HeritageTrail(
            id = "north_kashmir_grand_loop",
            title = "North Kashmir Lakes & Frontier Valleys",
            subtitle = "Ancient Capitals, Wular & Untouched Meadows",
            duration = "3 Days",
            area = "Baramulla → Bandipora → Kupwara",
            summary = "Experience Kashmir's northern majesty—from Parihaspora's 8th-century ruins and Baba Reshi to Wular Lake's vast horizon, Gurez's Dard-Shin canyon, and Kupwara's emerald Bangus and Lolab valleys.",
            stopIds = listOf("parihaspora_ruins", "baba_reshi_shrine", "wular_lake_watlab", "bangus_valley", "lolab_valley")
        ),
        HeritageTrail(
            id = "saffron_stone_temples_trail",
            title = "Saffron Fields, Springs & Stone Temples",
            subtitle = "Classical Dynasties of South Kashmir",
            duration = "Full Day (8 hrs)",
            area = "Pulwama → Anantnag",
            summary = "Follow the Jhelum upstream past Pampore's fragrant saffron plateaus and Avantipur's sculpted 9th-century ruins to Martand Sun Temple and Jahangir's turquoise spring at Verinag.",
            stopIds = listOf("pampore_saffron_fields", "avantipur_temples", "martand_sun_temple", "verinag_spring")
        ),
        HeritageTrail(
            id = "ganderbal_sindh_circuit",
            title = "Sindh Valley Springs & Glaciers",
            subtitle = "Sacred Waters to Thajiwas Snowfields",
            duration = "Full Day (7 hrs)",
            area = "Ganderbal District",
            summary = "Explore Ganderbal's rich tapestry—from Manasbal's lotus waters and Kheer Bhawani's Chinar-shaded spring to Naranag's granite Karkota temples and Sonamarg's gleaming glacier.",
            stopIds = listOf("manasbal_lake", "kheer_bhawani", "naranag_temples", "sonamarg")
        )
    )

    fun siteById(id: String): KashmirSite? = sites.firstOrNull { it.id == id }
}
