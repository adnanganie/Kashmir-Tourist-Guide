package com.example.data

import com.example.R

internal object KashmirDistrictSites {

    val districtSites: List<KashmirSite> = listOf(
        // ==================== SHOPIAN ====================
        KashmirSite(
            id = "peer_ki_gali",
            name = "Peer Ki Gali & Mughal Road",
            kashmiriSubtitle = "Historic High Pass of the Imperial Caravans",
            region = "Mughal Road, Shopian",
            district = KashmirDistrict.SHOPIAN,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.SACRED_HERITAGE),
            era = "16th Century CE • Mughal Imperial Route",
            elevation = "3,490 m",
            bestSeason = "May – Oct",
            visitingHours = "Daylight hours (Open May – Nov, snowbound in winter)",
            tagline = "A dramatic high Pir Panjal mountain pass along Emperor Akbar's historic caravan route with a revered hilltop Sufi shrine.",
            story = "Crown jewel of the historic Mughal Road linking Shopian to Rajouri and Poonch, Peer Ki Gali rises above alpine meadows and misty ridges to 3,490 meters. Emperors Akbar, Jahangir, and Shah Jahan traveled this dramatic corridor into the valley, while the revered Sufi mystic Sheikh Ahmad Karim (Alamaar Peer) meditated here centuries ago.",
            culturalSignificance = "Peer Ki Gali unites imperial history and deep regional devotion. Along the Shopian ascent stand centuries-old Mughal stone caravanserais such as Aliabad Sarai, built to shelter royal convoys and merchants crossing the Pir Panjal.",
            highlights = listOf(
                "Pause at the hilltop shrine of Peer Baba overlooking sweeping glacial ridges and cloud-filled valleys",
                "Stop at Aliabad Sarai and Dubjan meadow along the scenic Shopian ascent",
                "Drive past Shopian's famed terraced apple orchards—earning the district its title 'Apple Bowl of Kashmir'"
            ),
            visitorTips = listOf(
                "The Mughal Road closes during heavy winter snow (typically December through April); check highway status before traveling",
                "Carry warm windproof layers even in July, as winds at 3,490 m are brisk and sudden mist is common"
            ),
            latitude = 33.6317,
            longitude = 74.5256,
            imageRes = R.drawable.img_alpine_valley_1796609661856,
            featured = true
        ),
        KashmirSite(
            id = "hirpora_dubjan",
            name = "Dubjan & Hirpora Sanctuary",
            kashmiriSubtitle = "Mughal Warm Spring & Pir Panjal Cedar Reserve",
            region = "Hirpora, Shopian",
            district = KashmirDistrict.SHOPIAN,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "16th Century Mughal Halt • Protected Reserve",
            elevation = "2,550 m",
            bestSeason = "May – Oct",
            visitingHours = "8:00 AM – 5:30 PM",
            tagline = "Fragrant sub-alpine fir forests, historic Mughal-era sulphur spring meadows, and habitat of the rare Pir Panjal Markhor.",
            story = "Tucked along the Rambiara River valley on the way toward Peer Ki Gali, Dubjan was once a favored Mughal resting ground celebrated for its natural warm mineral spring and broad flower-strewn glades. Surrounding it lies Hirpora Wildlife Sanctuary—a pristine expanse of Western Himalayan conifers, alpine pastures, and rocky crags.",
            culturalSignificance = "Hirpora protects one of Kashmir's most important wildlife corridors—including the endangered Pir Panjal Markhor (wild mountain goat)—while preserving pastoral Bakerwal seasonal trails and the quiet stone ruins of Mughal watchposts.",
            highlights = listOf(
                "Stroll the emerald riverbank meadows of Dubjan beside the rushing Rambiara stream",
                "Explore dense spruce and blue-pine trails along the edge of Hirpora Sanctuary",
                "Visit nearby Shopian orchards in September–October during the crisp red-apple harvest"
            ),
            visitorTips = listOf(
                "Keep voices gentle and avoid littering inside the protected wildlife zone",
                "Pair Dubjan with Peer Ki Gali and Jamia Masjid Shopian for a full Shopian heritage day trip"
            ),
            latitude = 33.6815,
            longitude = 74.7155,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),
        KashmirSite(
            id = "jamia_masjid_shopian",
            name = "Jamia Masjid, Shopian",
            kashmiriSubtitle = "Historic Deodar Timber Mosque of South Kashmir",
            region = "Shopian Town",
            district = KashmirDistrict.SHOPIAN,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "Mughal Heritage • Rebuilt 1940s in Traditional Style",
            elevation = "2,057 m",
            bestSeason = "Year-round",
            visitingHours = "Open daily (Respect prayer hours)",
            tagline = "An elegant stone-and-deodar architectural landmark modeled after Srinagar's grand Jamia Masjid.",
            story = "Anchoring the historic market square of Shopian—an ancient caravan town along the Mughal Road—Jamia Masjid Shopian reflects the enduring vitality of Kashmiri timber-and-masonry craftsmanship. Constructed with local river stone, intricately carved deodar cedar columns, and a pyramidal wooden roof topped by a graceful spire, it remains South Kashmir's proudest civic monument.",
            culturalSignificance = "Shopian served for centuries as the first major valley town welcoming caravans descending from the Pir Panjal pass. Its historic mosque preserves classic Kashmiri wood joinery and serves as a living gathering place for the surrounding orchard communities.",
            highlights = listOf(
                "Admire the carved wooden lattice windows and tiered Kashmiri pyramidal roof spire",
                "Walk the surrounding old Shopian bazaar renowned for dried fruits, walnuts, and autumn apples"
            ),
            visitorTips = listOf(
                "Dress modestly and remove footwear before entering the courtyard",
                "Visit outside Friday midday prayers for a peaceful architectural look"
            ),
            latitude = 33.7176,
            longitude = 74.8342,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),

        // ==================== BUDGAM ====================
        KashmirSite(
            id = "doodhpathri",
            name = "Doodhpathri (Valley of Milk)",
            kashmiriSubtitle = "Shaliganga Pastures • Rolling Emerald Bowl",
            region = "Khansahib, Budgam",
            district = KashmirDistrict.BUDGAM,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Legend of Sheikh Noor-ud-Din Noorani",
            elevation = "2,730 m",
            bestSeason = "Apr – Nov",
            visitingHours = "7:30 AM – 6:30 PM",
            tagline = "Undulating carpets of velvet grass watered by the foaming, milky-white Shaliganga glacial stream.",
            story = "Only 42 kilometers southwest of Srinagar, Doodhpathri opens like a vast green amphitheater ringed by dark fir forests and snow-dusted Pir Panjal peaks. Its name—'Valley of Milk'—comes both from the frothy white waters of the Shaliganga River racing over pale boulders and from local folklore recounting Kashmir's patron saint Nund Rishi striking the earth here in prayer.",
            culturalSignificance = "Doodhpathri showcases Budgam's serene pastoral culture: every summer, local shepherds graze cattle across its open meadows while traditional mud-and-timber kothas dot the upper ridges of Tangnar and Mujpathri.",
            highlights = listOf(
                "Walk beside the crystal-clear, milky rapids of the Shaliganga stream at Palmaidan",
                "Take a scenic pony trail or foot walk up to Tangnar and the pine-framed meadow of Mujpathri",
                "Sip steaming Noon Chai and Makki Roti prepared at traditional meadow tea huts"
            ),
            visitorTips = listOf(
                "Arrive before 10:00 AM to enjoy crisp morning mist drifting through the fir trees",
                "Footwear with good grip helps when stepping over smooth stream boulders"
            ),
            latitude = 33.8548,
            longitude = 74.5681,
            imageRes = R.drawable.img_alpine_valley_1796609661856,
            featured = true
        ),
        KashmirSite(
            id = "charar_e_sharief",
            name = "Charar-e-Sharief Shrine",
            kashmiriSubtitle = "Sanctuary of Nund Rishi (Alamdar-e-Kashmir)",
            region = "Charar-e-Sharief, Budgam",
            district = KashmirDistrict.BUDGAM,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "1460 CE • Revered Rishi Order Center",
            elevation = "1,930 m",
            bestSeason = "Year-round",
            visitingHours = "6:00 AM – 8:00 PM",
            tagline = "One of Kashmir's most deeply revered hilltop Sufi shrines honoring Sheikh Noor-ud-Din Noorani, patron saint of the valley.",
            story = "Crowning a historic ridge in Budgam district, Charar-e-Sharief is the resting place of Sheikh Noor-ud-Din Wali (1377–1440 CE), affectionately called Nund Rishi and Alamdar-e-Kashmir (Flag-Bearer of Kashmir). Surrounded by terraced hillside lanes and traditional craft stalls, the sanctuary features intricately carved timber balconies, Khatamband ceilings, and sweeping views across Budgam's karewa highlands.",
            culturalSignificance = "Nund Rishi founded the indigenous Kashmiri Rishi Sufi order—a movement rooted in compassion, ecological harmony, and vernacular Kashmiri poetry (Shruks) revered across faiths. His famous maxim 'Ann Poshi Teli Yeli Wan Poshi' ('Food will last only as long as forests last') remains Kashmir's timeless environmental creed.",
            highlights = listOf(
                "Admire the ornate Khatamband geometric wooden ceilings and carved deodar facade of the shrine complex",
                "Browse nearby traditional Kashmiri Kangri (wicker firepot) makers—Charar-e-Sharief is famous across Kashmir for finely woven willow Kangris",
                "Combine seamlessly with a short 18 km scenic drive onward to Yusmarg"
            ),
            visitorTips = listOf(
                "Cover head and shoulders respectfully; remove shoes at the main courtyard entrance",
                "Stop at a local Charar bakery for warm Kulcha and saffron Kahwa"
            ),
            latitude = 33.8634,
            longitude = 74.7679,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "yusmarg",
            name = "Yusmarg & Nilnag Lake",
            kashmiriSubtitle = "Meadow of Jesus • Quiet Pine Sanctuary",
            region = "Chadoora, Budgam",
            district = KashmirDistrict.BUDGAM,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LIVING_CULTURE),
            era = "Ancient Alpine Meadow",
            elevation = "2,396 m",
            bestSeason = "Apr – Nov",
            visitingHours = "Open daily (Daylight ideal for Nilnag trail)",
            tagline = "A tranquil, uncrowded highland pasture framed by Sunset Peak, the rushing Doodhganga River, and emerald Nilnag Lake.",
            story = "Unlike busier hill resorts, Yusmarg preserves the hushed rhythm of old Kashmir. Framed by Tatakooti and Sunset Peak in the Pir Panjal range, its rolling meadows descend gently through tall deodar and fir woods to the foaming Doodhganga River and the jewel-blue forest tarn of Nilnag.",
            culturalSignificance = "Known locally as 'Meadow of Jesus,' Yusmarg carries centuries of oral folklore alongside living pastoral traditions—celebrated by Kashmiri poets and walkers who treasure its unspoiled conifer silence.",
            highlights = listOf(
                "Hike 4 km through pine woodland to the hidden sapphire waters of Nilnag Lake",
                "Descend to the boulder-strewn banks of the Doodhganga River for peaceful forest walks",
                "Gaze toward the dramatic snow silhouettes of Sunset Peak (4,745 m) and Romesh Thong"
            ),
            visitorTips = listOf(
                "Ideal half-day pairing with Charar-e-Sharief located just 18 km along the same scenic Budgam road",
                "Wear comfortable trekking shoes if planning the forest trail to Nilnag"
            ),
            latitude = 33.8318,
            longitude = 74.6642,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),

        // ==================== BARAMULLA (Additional Sites) ====================
        KashmirSite(
            id = "baba_reshi_shrine",
            name = "Ziarat Baba Reshi",
            kashmiriSubtitle = "Carved Timber Sufi Shrine of Tangmarg",
            region = "Tangmarg, Baramulla",
            district = KashmirDistrict.BARAMULLA,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "1480 CE • Baba Payam-ud-Din Reshi",
            elevation = "2,133 m",
            bestSeason = "Year-round",
            visitingHours = "6:00 AM – 8:00 PM",
            tagline = "A three-story Persian-and-Mughal influenced cedar wood shrine nestled amid forested hills just below Gulmarg.",
            story = "Set on a dramatic pine-clad slope overlooking the Tangmarg valley on the approach to Gulmarg, the shrine of Baba Payam-ud-Din Reshi dates to 1480 CE. Originally a courtier of Kashmir's celebrated King Zain-ul-Abidin (Budshah), Baba Reshi renounced royal life for spiritual devotion and service to the poor.",
            culturalSignificance = "Visited devoutly by people of all communities before ascending toward Gulmarg, Ziarat Baba Reshi is an exquisite jewel of Kashmiri vernacular timber architecture—featuring deeply carved wooden eaves, lattice balconies, and warm cedar interiors.",
            highlights = listOf(
                "Examine the finely chiseled deodar wood columns and traditional Kashmiri floral fretwork",
                "Take in sweeping views across Baramulla's pine slopes and terraced villages",
                "Experience the peaceful rhythm of pilgrims sharing warm Kahwa in the outer courtyard"
            ),
            visitorTips = listOf(
                "Located roughly 13 km below Gulmarg—makes a deeply rewarding cultural stop on the return descent",
                "Dress modestly and carry a headscarf when entering the shrine precinct"
            ),
            latitude = 34.0628,
            longitude = 74.4267,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "parihaspora_ruins",
            name = "Parihaspora Ancient Capital",
            kashmiriSubtitle = "8th-Century Karkota Imperial Ruins",
            region = "Pattan, Baramulla",
            district = KashmirDistrict.BARAMULLA,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.SACRED_HERITAGE),
            era = "c. 724 – 760 CE • Emperor Lalitaditya Muktapida",
            elevation = "1,615 m",
            bestSeason = "Mar – Nov",
            visitingHours = "Sunrise – Sunset",
            tagline = "Monumental stone foundations of a Buddhist stupa, monastery, and chaitya atop a windswept Baramulla karewa plateau.",
            story = "Twenty-two kilometers northwest of Srinagar along the historic Baramulla highway, the elevated plateau of Parihaspora ('City of Laughter') was built by the mighty Karkota Emperor Lalitaditya Muktapida as his imperial capital. Excavated ruins reveal colossal ashlar limestone blocks belonging to Chankuna's Stupa, the Rajavihara monastery, and grand Vaishnava sanctuaries.",
            culturalSignificance = "Parihaspora is vital proof of Kashmir's cosmopolitan golden age—when Buddhist scholars, Sanskrit philosophers, and master stone sculptors flourished side by side in Baramulla before the river Jhelum shifted its ancient course.",
            highlights = listOf(
                "Inspect the giant monolithic staircase stones and carved stupa terraces of Chankuna's Stupa",
                "Walk the peaceful hilltop grassy mounds with uninterrupted panoramas over northern valley paddy fields",
                "Combine with nearby Pattan's 9th-century Sugandhesa and Shankaragaurisvara temple ruins"
            ),
            visitorTips = listOf(
                "No entry fee; visit with a sunhat in summer as the plateau is wide open and breezy",
                "Easy 15-minute detour off the Srinagar–Gulmarg–Baramulla highway"
            ),
            latitude = 34.1518,
            longitude = 74.6145,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),

        // ==================== KUPWARA ====================
        KashmirSite(
            id = "bangus_valley",
            name = "Bangus Valley",
            kashmiriSubtitle = "Bod Bangus & Lakut Bangus • Untouched Highland Basin",
            region = "Handwara, Kupwara",
            district = KashmirDistrict.KUPWARA,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Pristine Eco-Heritage Basin",
            elevation = "3,050 m",
            bestSeason = "May – Oct",
            visitingHours = "Daylight hours (Eco-tourism zone)",
            tagline = "Vast, velvety twin alpine meadows threaded by crystal streams and surrounded by towering conifer ridges in North Kashmir.",
            story = "Hidden deep within Kupwara district at the northwestern edge of the valley, Bangus (meaning 'forest and meadow') is one of the grandest unspoiled alpine pastures in the Himalayas. Comprising the sweeping bowl of Bod Bangus (Big Bangus) and the intimate glade of Lakut Bangus (Small Bangus), its sunlit wetlands meander gently through wildflower-speckled grass ringed by Shamsbari mountain peaks.",
            culturalSignificance = "Bangus represents Kashmir's frontier eco-tourism renaissance—preserving fragile high-altitude marsh ecology and traditional Gujjar summer grazing customs free from concrete resorts.",
            highlights = listOf(
                "Explore the vast rolling horizons of Bod Bangus bordered by dense blue pine and silver fir forests",
                "Spot Himalayan pheasants, golden marmots, and grazing flocks across sparkling snowmelt streams",
                "Experience authentic northern Kashmiri hospitality in Handwara and Mawer gateway villages"
            ),
            visitorTips = listOf(
                "Carry valid government photo ID for routine North Kashmir visitor checkposts",
                "Pack food, water, and warm jackets—Bangus is an eco-preserved meadow with minimal permanent shops"
            ),
            latitude = 34.3647,
            longitude = 74.0518,
            imageRes = R.drawable.img_alpine_valley_1796609661856,
            featured = true
        ),
        KashmirSite(
            id = "lolab_valley",
            name = "Lolab Valley & Kalaroos Caves",
            kashmiriSubtitle = "Wadi-e-Lolab • Land of Love & Ancient Megaliths",
            region = "Sogam & Kalaroos, Kupwara",
            district = KashmirDistrict.KUPWARA,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LIVING_CULTURE),
            era = "Ancient Valley • Celebrated by Allama Iqbal",
            elevation = "1,740 m",
            bestSeason = "Apr – Nov",
            visitingHours = "Open daily (Daylight for Kalaroos caves)",
            tagline = "An oval emerald valley of walnut groves, terraced rice fields, Nagmarg meadows, and mysterious carved Satbaran stone doors.",
            story = "Celebrated in verse by poet-philosopher Allama Iqbal for its pure springs and deep serenity, the 24-kilometer oval valley of Lolab unfolds through picturesque hamlets—Sogam, Chandigam, Tekipora, and Kalaroos. Above Kalaroos village stands the mysterious Satbaran ('Seven Doors') carved megalithic rock face and hillside caves steeped in ancient Silk Road legend.",
            culturalSignificance = "Lolab is cherished as North Kashmir's pastoral heartland—renowned for organic Kashmiri walnuts, sweet orchard apples, wooden village mosques, and warm, unhurried hospitality.",
            highlights = listOf(
                "Inspect the enigmatic Satbaran ('Seven Doors') hand-carved stone slab on the forested ridge above Kalaroos",
                "Visit the tranquil forest rest-house meadow of Chandigam and hike toward scenic Nagmarg pass",
                "Walk past golden autumn paddy terraces and centuries-old walnut trees along the Lahwal River"
            ),
            visitorTips = listOf(
                "Hire a local guide in Kalaroos village for the scenic hillside climb up to Satbaran and the ancient caves",
                "Spring (May) and autumn harvest (October) showcase Lolab's richest colors"
            ),
            latitude = 34.5312,
            longitude = 74.3610,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),
        KashmirSite(
            id = "keran_valley",
            name = "Keran & Kishanganga Riverfront",
            kashmiriSubtitle = "Border Heritage Village on the Emerald River",
            region = "Keran Sector, Kupwara",
            district = KashmirDistrict.KUPWARA,
            categories = listOf(LandmarkCategory.LIVING_CULTURE, LandmarkCategory.ALPINE_VALLEYS),
            era = "Historic Himalayan River Settlement",
            elevation = "1,524 m",
            bestSeason = "May – Oct",
            visitingHours = "Daylight travel over Pharkiyan Top",
            tagline = "A serene timber-house village hugging the glacial blue-green Kishanganga River beneath dramatic forested cliffs.",
            story = "Reached via a thrilling mountain ascent over snow-dusted Pharkiyan Top (3,050 m) from Kupwara, Keran sits tucked along the roaring turquoise waters of the Kishanganga (Neelum) River. Traditional wooden homes with sloping tin roofs, terraced maize fields, and pine-clad mountains create one of the most memorable riverfront landscapes in the western Himalayas.",
            culturalSignificance = "Keran offers a deeply moving glimpse into Himalayan borderland life—where Pahari and Kashmiri traditions mingle across wooden footbridges, village tea shops, and community homestays.",
            highlights = listOf(
                "Cross scenic Pharkiyan Top pass with sweeping vistas across Kupwara's pine valleys",
                "Walk beside the shimmering Kishanganga River and stay in warm local Kashmiri timber homestays",
                "Listen to local stories of traditional river life and mountain crafts"
            ),
            visitorTips = listOf(
                "Carry original government photo identification for standard checkpost registration at Kralpora/Pharkiyan",
                "Check road conditions during winter months when Pharkiyan Top receives heavy snowfall"
            ),
            latitude = 34.6562,
            longitude = 73.9498,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),

        // ==================== BANDIPORA ====================
        KashmirSite(
            id = "wular_lake_watlab",
            name = "Wular Lake & Watlab Shrine",
            kashmiriSubtitle = "Asia's Largest Freshwater Lake & Zaina Lank",
            region = "Watlab, Bandipora",
            district = KashmirDistrict.BANDIPORA,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.SACRED_HERITAGE),
            era = "1444 CE • Sultan Zain-ul-Abidin's Zaina Lank",
            elevation = "1,580 m",
            bestSeason = "Mar – Nov",
            visitingHours = "Sunrise – Sunset",
            tagline = "An immense inland sea fed by the Jhelum, crowned by the hilltop Sufi shrine of Baba Shukur-ud-Din and an ancient royal island.",
            story = "Framed by snow-flecked peaks of Harmukh and Bandipora's rolling foothills, Wular Lake is one of the largest freshwater lakes in Asia and a Ramsar Wetland of International Importance. Rising from a scenic promontory at Watlab sits the revered wooden shrine of 15th-century Sufi saint Baba Shukur-ud-Din Wali, gazing out toward Zaina Lank—an artificial island constructed in 1444 by Sultan Zain-ul-Abidin.",
            culturalSignificance = "Wular sustains thousands of fishing and water-chestnut (Singhara) harvesting families whose hand-carved wooden boats glide through reed channels much as they have for centuries, while Bandipora itself is famed as the 'City of Knowledge, Literature, and Water' (Ilm, Adab, Aab).",
            highlights = listOf(
                "Take in breathtaking panoramic views of Wular's vast waters from the hilltop courtyard of Watlab Shrine",
                "Enjoy a tranquil shikara ride along Wular Vantage Park in Banyari or Zurimanz toward Zaina Lank island",
                "Spot migratory waterfowl—bar-headed geese, pochards, and eagles—during autumn and winter"
            ),
            visitorTips = listOf(
                "Sunset from Watlab hilltop paints the entire expanse of Wular Lake in molten gold and violet",
                "Pair with nearby Manasbal Lake (Ganderbal) on a scenic northern lakeside loop from Srinagar"
            ),
            latitude = 34.3652,
            longitude = 74.5625,
            imageRes = R.drawable.img_dal_lake_1796609660630,
            featured = true
        ),
        KashmirSite(
            id = "gurez_valley",
            name = "Gurez Valley & Habba Khatoon Peak",
            kashmiriSubtitle = "Ancient Dard-Shin Valley on the Silk Route",
            region = "Dawar, Bandipora",
            district = KashmirDistrict.BANDIPORA,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LIVING_CULTURE),
            era = "Ancient Silk Road • Dard-Shin Heritage",
            elevation = "2,400 m (Razdan Pass 3,556 m)",
            bestSeason = "Jun – Oct",
            visitingHours = "Accessible Jun – Oct via Razdan Pass",
            tagline = "A dramatic high Himalayan canyon of log-cabin villages, the turquoise Kishanganga River, and pyramid-shaped Habba Khatoon Peak.",
            story = "Cut off by heavy snow for nearly half the year beyond the soaring 3,556-meter Razdan Pass, Gurez is Kashmir's most cinematic high-altitude valley. Towering above Dawar town rises the striking triangular limestone spire of Habba Khatoon Peak, named in memory of Kashmir's beloved 16th-century peasant poetess-queen whose lyrical songs still echo across the valley.",
            culturalSignificance = "Gurez is home to the ancient Dard-Shin community, who speak Shina and preserve distinctive interlocking deodar log architecture, embroidered wool caps, and warm highland traditions rooted in centuries of Silk Road trade.",
            highlights = listOf(
                "Marvel at the dramatic pyramid silhouette of Habba Khatoon Peak and drink from the crystal Habba Khatoon Spring at its base",
                "Journey further east into the jaw-dropping emerald valley of Tulail with traditional log-and-turf cottages",
                "Pause atop Razdan Pass for dramatic views of Mount Harmukh (5,142 m)"
            ),
            visitorTips = listOf(
                "Razdan Pass is typically open from late May/June through October; check pass status before setting out",
                "Book cozy wooden homestays in Dawar or Tulail and carry cash as ATM connectivity can be intermittent"
            ),
            latitude = 34.6336,
            longitude = 74.8322,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),

        // ==================== GANDERBAL ====================
        KashmirSite(
            id = "sonamarg",
            name = "Sonamarg & Thajiwas Glacier",
            kashmiriSubtitle = "Meadow of Gold • Sindh River Gateway",
            region = "Gund, Ganderbal",
            district = KashmirDistrict.GANDERBAL,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Historic Silk Road Pass to Ladakh",
            elevation = "2,730 m",
            bestSeason = "May – Oct",
            visitingHours = "Open daily (Winter access to Gagangir)",
            tagline = "Gleaming glaciers, silver-birch slopes, and the rushing Sindh River flanked by towering Machoi and Kolahoi peaks.",
            story = "Set along the dramatic Sindh River gorge 80 kilometers northeast of Srinagar, Sonamarg ('Meadow of Gold') takes its name from the golden light that ignites its jagged Himalayan cliffs at dawn and the autumn blaze of its alpine meadows. Historically the last valley staging post before Zoji La pass on the ancient caravan trail to Ladakh and Central Asia, it remains Kashmir's premier gateway to high-altitude lakes and glaciers.",
            culturalSignificance = "Sonamarg is the trailhead for the legendary Kashmir Great Lakes trek (Vishansar, Krishansar, Gadsar, Satsar, and Gangabal) as well as the historic Baltal route, connecting Ganderbal's valleys with Ladakh's Trans-Himalayan culture.",
            highlights = listOf(
                "Hike or ride 3 km through pine and silver-birch trails to the gleaming snowfields and waterfalls of Thajiwas Glacier",
                "Walk beside the roaring turquoise Sindh River at Zero Point (Zoji La) or scenic Gagangir meadow",
                "Watch sunrise turn the snow ridges above the meadow to burnished gold"
            ),
            visitorTips = listOf(
                "Carry warm layers and waterproof shoes when walking near Thajiwas snow slopes",
                "Start early from Srinagar (by 7:30 AM) to enjoy calm mornings before afternoon valley breezes"
            ),
            latitude = 34.3030,
            longitude = 75.2932,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),
        KashmirSite(
            id = "kheer_bhawani",
            name = "Kheer Bhawani Temple (Tulmulla)",
            kashmiriSubtitle = "Sacred Spring Sanctuary of Mata Ragnya Devi",
            region = "Tulmulla, Ganderbal",
            district = KashmirDistrict.GANDERBAL,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "Ancient Sacred Spring • Marble Shrine 1912",
            elevation = "1,590 m",
            bestSeason = "Year-round (Zyeshta Ashtami in May/Jun)",
            visitingHours = "6:00 AM – 8:00 PM",
            tagline = "A serene marble shrine rising from a mystical natural spring shaded by colossal centuries-old Chinar trees.",
            story = "Nestled amidst quiet villages and streams in Tulmulla, Ganderbal, the Kheer Bhawani Temple is dedicated to Goddess Ragnya Devi, revered above all by Kashmiri Pandits. Set in the center of a crystalline hexagonal natural spring, the white marble pavilion sits beneath a vast cathedral-like canopy of ancient Chinar trees.",
            culturalSignificance = "Famous across Kashmir for the mystical phenomenon of its spring waters subtly shifting hue—from milky white and emerald green to rose pink—Kheer Bhawani is also a cherished symbol of Kashmiriyat: during the annual Zyeshta Ashtami festival, local Muslim neighbors and artisans warmly prepare floral garlands, incense, and ceremonial milk pudding (Kheer) offerings for returning pilgrims.",
            highlights = listOf(
                "Observe the serene reflections of the white marble shrine floating in the shaded sacred spring",
                "Sit peacefully beneath some of the oldest and broadest Chinar trees in Ganderbal",
                "Pair effortlessly with nearby Manasbal Lake and Naranag Temple Ruins"
            ),
            visitorTips = listOf(
                "Dress respectfully and remove leather footwear before entering the spring precinct",
                "Maintain quiet contemplation around the sacred water tank"
            ),
            latitude = 34.2194,
            longitude = 74.7327,
            imageRes = R.drawable.img_mughal_gardens_1796609659733
        ),
        KashmirSite(
            id = "naranag_temples",
            name = "Naranag Ancient Temples",
            kashmiriSubtitle = "8th-Century Granite Ruins beneath Mount Harmukh",
            region = "Kangan, Ganderbal",
            district = KashmirDistrict.GANDERBAL,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LANDMARKS),
            era = "8th Century CE • Karkota Dynasty",
            elevation = "2,128 m",
            bestSeason = "Apr – Nov",
            visitingHours = "Sunrise – Sunset",
            tagline = "Atmospheric grey-granite Shiva temples standing beside a thundering pine-valley river at the base of sacred Mount Harmukh.",
            story = "Tucked deep inside the lush Wangath gorge of Ganderbal, the archaeological complex of Naranag (ancient Sodaratirtha) comprises two majestic groups of 8th-century stone temples dedicated to Lord Shiva. Built from massive chiseled blocks of dark Himalayan granite by Karkota emperors including Lalitaditya Muktapida, the ruins blend seamlessly into pine slopes and tumbling glacial streams.",
            culturalSignificance = "Mentioned in Kalhana's 12th-century chronicle Rajatarangini as an illustrious royal pilgrimage center, Naranag still serves as the beloved alpine trailhead for trekkers climbing through cedar forests to high-altitude Gangabal Lake beneath Mount Harmukh.",
            highlights = listOf(
                "Explore the twin temple enclosures with classical Kashmiri trefoil arches, carved stone pillared halls, and sacred spring cisterns",
                "Picnic quietly beside the emerald-white Wangath stream directly opposite the ruins",
                "Enjoy dramatic mountain backdrops with a fraction of the crowds found at mainstream tourist hubs"
            ),
            visitorTips = listOf(
                "Easily visited on a scenic detour from Kangan along the Srinagar–Sonamarg highway",
                "Bring a light jacket—the Wangath valley stays refreshingly cool even in midsummer"
            ),
            latitude = 34.3547,
            longitude = 74.9762,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "manasbal_lake",
            name = "Manasbal Lake & Jarokha Bagh",
            kashmiriSubtitle = "Supreme Gem of All Kashmir Lakes",
            region = "Safapora, Ganderbal",
            district = KashmirDistrict.GANDERBAL,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.MUGHAL_GARDENS),
            era = "17th Century Mughal Terrace & Ancient Shrine",
            elevation = "1,583 m",
            bestSeason = "Apr – Oct (Lotus bloom Jul – Aug)",
            visitingHours = "Dawn – Dusk",
            tagline = "Kashmir's deepest, most tranquil lake—fringed with summer pink lotuses, a Mughal terrace garden, and a half-submerged stone shrine.",
            story = "At 13 meters deep, Manasbal is the deepest freshwater lake in the Kashmir Valley and a haven of calm just 30 kilometers north of Srinagar. Framed by Baladar Hill on its eastern flank, its mirror-clear surface reflects drifting clouds, blooming lotus gardens, and the terraced ruins of Jarokha Bagh—a royal pleasure garden built by Empress Nur Jahan.",
            culturalSignificance = "Along Manasbal's eastern shore stands a mysterious partially submerged 9th-century stone temple, testifying to the lake's antiquity, while birdwatchers treasure its reed beds as one of the finest avian sanctuaries in Kashmir.",
            highlights = listOf(
                "Take a peaceful dawn shikara ride across mirror-still waters bursting with pink lotus blooms in July–August",
                "Walk up to Empress Nur Jahan's terraced Jarokha Bagh overlooking the entire basin",
                "Spot kingfishers, herons, and Eurasian golden orioles along the willow-lined shore"
            ),
            visitorTips = listOf(
                "Pair Manasbal Lake with Kheer Bhawani (Tulmulla) and Wular Lake for an unforgettable North-Central lakeside circuit"
            ),
            latitude = 34.2481,
            longitude = 74.6716,
            imageRes = R.drawable.img_dal_lake_1796609660630
        ),

        // ==================== PULWAMA ====================
        KashmirSite(
            id = "pampore_saffron_fields",
            name = "Pampore Saffron Fields",
            kashmiriSubtitle = "Kong Posh Karewas • Saffron Town of Kashmir",
            region = "Pampore, Pulwama",
            district = KashmirDistrict.PULWAMA,
            categories = listOf(LandmarkCategory.LIVING_CULTURE, LandmarkCategory.LANDMARKS),
            era = "2,500+ Years of Living Agricultural Heritage",
            elevation = "1,610 m",
            bestSeason = "Late Oct – Mid Nov (Bloom) • Year-round Heritage",
            visitingHours = "Morning sunrise harvest ideal (6:30 AM – 10:00 AM)",
            tagline = "Ancient golden-clay Karewa plateaus that erupt each autumn into a fragrant violet sea of GI-tagged Kashmiri saffron crocuses.",
            story = "Stretching across the elevated alluvial plateaus (Karewas) of Pampore just 15 kilometers south of Srinagar along the Jhelum River, these storied fields produce the world's finest Mongra saffron (Crocus sativus). For over two millennia, Kashmiri farming families have hand-picked delicate purple blossoms at dawn before the sun wilts their crimson stigmas.",
            culturalSignificance = "Awarded India's Geographical Indication (GI) tag and recognized as a Globally Important Agricultural Heritage System, Pampore saffron is woven into every thread of Kashmiri culture—from aromatic Kahwa and royal Wazwan to poetry, bridal traditions, and natural dyes.",
            highlights = listOf(
                "Walk beside endless violet rows of blooming saffron crocuses at sunrise between late October and early November",
                "Visit the India International Kashmir Saffron Trading Centre (IIKSTC) at Dussu to see authentic grading and GI packaging",
                "Sip freshly brewed Pampore saffron Kahwa directly beside the historic Karewa fields"
            ),
            visitorTips = listOf(
                "Respect farmers' delicate soil beds—admire and photograph blooms from the field pathways rather than stepping onto planted rows",
                "Purchase genuine GI-sealed Mongra saffron (all-crimson strands) from certified cooperative outlets"
            ),
            latitude = 34.0067,
            longitude = 74.9261,
            imageRes = R.drawable.img_mughal_gardens_1796609659733
        ),
        KashmirSite(
            id = "avantipur_temples",
            name = "Avantipur Ancient Temples",
            kashmiriSubtitle = "Avantiswami & Avantisvara • Utpala Dynasty Jewels",
            region = "Awantipora, Pulwama",
            district = KashmirDistrict.PULWAMA,
            categories = listOf(LandmarkCategory.LANDMARKS, LandmarkCategory.SACRED_HERITAGE),
            era = "855 – 883 CE • King Avantivarman",
            elevation = "1,595 m",
            bestSeason = "Year-round",
            visitingHours = "Sunrise – Sunset",
            tagline = "Exquisitely sculpted 9th-century limestone temple courtyards celebrating the pinnacle of classical Kashmiri stone artistry.",
            story = "Founded along the right bank of the Jhelum River by King Avantivarman, founder of the Utpala dynasty, the twin temple complexes of Avantiswami (dedicated to Vishnu) and Avantisvara (dedicated to Shiva) once anchored a thriving medieval capital. Though weathered by centuries of earthquakes, the surviving gateways, fluted colonnades, and miniature sculptures remain extraordinarily crisp.",
            culturalSignificance = "Unlike the monumental austerity of Martand, Avantipur dazzles with intimate sculptural delicacy—depicting royal processions, musicians, floral medallions, and deities that reveal the fashion, jewelry, and courtly grace of 9th-century Kashmir.",
            highlights = listOf(
                "Examine the finely carved gateway reliefs showing King Avantivarman and his queen in royal procession",
                "Walk the sunken cellular courtyard surrounded by 69 sculpted peristyle niches at Avantiswami",
                "Stop conveniently right along the Srinagar–Anantnag heritage highway (28 km from Srinagar)"
            ),
            visitorTips = listOf(
                "Pair Avantipur with Pampore Saffron Fields and Martand Sun Temple for an unforgettable South Kashmir history day",
                "Morning light highlights the carved entrance reliefs most clearly"
            ),
            latitude = 33.9228,
            longitude = 75.0136,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),
        KashmirSite(
            id = "shikargah_tral",
            name = "Shikargah Wildlife Meadow",
            kashmiriSubtitle = "Royal Forest Retreat of Tral",
            region = "Tral, Pulwama",
            district = KashmirDistrict.PULWAMA,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Early 20th Century Royal Hunting Lodge",
            elevation = "2,130 m",
            bestSeason = "Apr – Nov",
            visitingHours = "8:00 AM – 6:00 PM",
            tagline = "A quiet, pine-scented forest clearing crowned by a heritage wooden royal lodge bordering the Overa-Aru biosphere.",
            story = "Tucked gently above Tral town amidst towering deodars and wildflower glades, Shikargah was once the secluded mountain retreat of Maharaja Hari Singh. Today its serene wooden pavilion overlooks crisp mountain streams and peaceful meadows frequented by songbirds and local picnic-goers.",
            culturalSignificance = "Adjacent to the Tral Wildlife Sanctuary—one of the last precious strongholds of the critically endangered Hangul (Kashmir Stag)—Shikargah highlights Pulwama's lesser-known alpine wilderness beyond its famous saffron plains.",
            highlights = listOf(
                "Relax beside the historic timber lodge surrounded by fragrant blue pines and mountain streams",
                "Enjoy uncrowded forest trails leading toward alpine pastures and Hangul conservation ridges"
            ),
            visitorTips = listOf(
                "Maintain quiet respectful behavior near the sanctuary forest edges to protect native wildlife"
            ),
            latitude = 33.9522,
            longitude = 75.1408,
            imageRes = R.drawable.img_alpine_valley_1796609661856
        ),

        // ==================== KULGAM ====================
        KashmirSite(
            id = "aharbal_waterfall",
            name = "Aharbal Waterfall",
            kashmiriSubtitle = "Niagara Falls of Kashmir • Veshaw Gorge",
            region = "Noorabad, Kulgam",
            district = KashmirDistrict.KULGAM,
            categories = listOf(LandmarkCategory.ALPINE_VALLEYS, LandmarkCategory.LANDMARKS),
            era = "Glacial Gorge & Kounsarnag Trailhead",
            elevation = "2,266 m",
            bestSeason = "Apr – Nov (Roaring peak in May – Jul)",
            visitingHours = "8:00 AM – 6:30 PM",
            tagline = "A thundering 25-meter cascade where the glacier-fed Veshaw River plunges through dark volcanic cliffs framed by fir forests.",
            story = "Deep inside Kulgam's lush Noorabad valley, the roaring emerald waters of the Veshaw River—born from the high-altitude glacial lake of Kounsarnag—tumble violently over a dramatic 25-meter horseshoe basalt drop. Mist rises continuously into the surrounding cedar canopy, creating rainbows on sunlit afternoons.",
            culturalSignificance = "Celebrated for generations as the 'Niagara Falls of Kashmir,' Aharbal is also the gateway to the alpine meadows of Kungwattan and the sacred high-altitude glacial lake of Kounsarnag (3,950 m) nestled in the Pir Panjal crest.",
            highlights = listOf(
                "Watch the turquoise Veshaw River crash into the mist-filled gorge from safe stone viewing decks",
                "Hike or ride 4 km upward through fir woodland to the sunlit pastoral meadow of Kungwattan",
                "Try fresh trout from nearby Noorabad alpine trout farms"
            ),
            visitorTips = listOf(
                "Stay firmly behind the safety railings—the polished boulders near the gorge rim are extremely slippery from waterfall mist",
                "Easily combined with Shopian's Mughal Road or Kulgam's Ziarat Simnani on a scenic South Kashmir circuit"
            ),
            latitude = 33.6458,
            longitude = 74.7834,
            imageRes = R.drawable.img_alpine_valley_1796609661856,
            featured = true
        ),
        KashmirSite(
            id = "ziarat_simnani_kulgam",
            name = "Ziarat Syed Hussain Simnani",
            kashmiriSubtitle = "14th-Century Sufi Sanctuary of Kulgam",
            region = "Kulgam Town",
            district = KashmirDistrict.KULGAM,
            categories = listOf(LandmarkCategory.SACRED_HERITAGE, LandmarkCategory.LIVING_CULTURE),
            era = "14th Century CE • Mir Sayyid Hussain Simnani",
            elevation = "1,739 m",
            bestSeason = "Year-round",
            visitingHours = "6:00 AM – 8:00 PM",
            tagline = "The spiritual and historic heart of Kulgam, honoring the Persian Sufi sage who mentored Kashmir's beloved patron saint Nund Rishi.",
            story = "Set beside the gentle streams of Kulgam town—historically called the 'Rice Bowl of Kashmir'—the shrine of Mir Sayyid Hussain Simnani commemorates the revered 14th-century scholar and cousin of Shah-e-Hamdan who settled in South Kashmir in 1371 CE. Its classical Kashmiri timber structure, shaded courtyard, and intricately worked wooden ceilings draw devotees from across the valley.",
            culturalSignificance = "Mir Sayyid Hussain Simnani played a formative spiritual role in the early life of Sheikh Noor-ud-Din Noorani (Nund Rishi) and inspired centuries of scholarly learning, poetry, and interfaith goodwill across Kulgam.",
            highlights = listOf(
                "Experience the peaceful timber courtyard and carved Kashmiri cedar architecture of the shrine",
                "Explore Kulgam's verdant orchard-lined lanes and historic riverside settlements along the Veshaw",
                "Combine with Aharbal Waterfall just 28 km upstream for a balanced cultural and nature journey"
            ),
            visitorTips = listOf(
                "Dress modestly and observe quiet courtyard etiquette",
                "Morning hours offer a serene glimpse into daily community devotion"
            ),
            latitude = 33.6454,
            longitude = 75.0185,
            imageRes = R.drawable.img_cultural_heritage_1796609659213
        ),

        // ==================== ANANTNAG (Additional Site) ====================
        KashmirSite(
            id = "verinag_spring",
            name = "Verinag Spring & Mughal Garden",
            kashmiriSubtitle = "Source of the Jhelum River • Jahangir's Octagonal Pool",
            region = "Verinag, Anantnag",
            district = KashmirDistrict.ANANTNAG,
            categories = listOf(LandmarkCategory.MUGHAL_GARDENS, LandmarkCategory.LANDMARKS),
            era = "1620 CE • Emperor Jahangir & Shah Jahan",
            elevation = "1,851 m",
            bestSeason = "Mar – Nov",
            visitingHours = "9:00 AM – 7:00 PM",
            tagline = "A deep sapphire octagonal stone basin framed by 24 Mughal brick arches where the sacred Jhelum River is born.",
            story = "Nestled at the foot of the Banihal mountain range in southern Anantnag, Verinag is the legendary principal source of the Jhelum (Vyeth) River. Enchanted by its crystalline deep-teal spring water, Emperor Jahangir enclosed the pool in 1620 within an octagonal stone arcade of 24 arched recesses; Emperor Shah Jahan later laid out terraced lawns, cascades, and bathhouses beside it.",
            culturalSignificance = "Jahangir loved Verinag so deeply that on his deathbed he reportedly wished to be laid to rest beside its tranquil waters. Engraved Persian stone tablets embedded in the arcade walls still record the imperial dates of its construction.",
            highlights = listOf(
                "Peer into the jewel-blue, crystal-clear octagonal spring teeming with sacred Himalayan trout",
                "Read the original 17th-century carved Persian inscriptions set into the brick-and-stone arcades",
                "Stroll the Chinar-shaded Mughal lawns flanking the narrow stone canal where the Jhelum begins its journey"
            ),
            visitorTips = listOf(
                "Visit en route through South Kashmir alongside Kokernag Botanical Garden and Achabal Mughal Garden",
                "Morning sunlight makes the deep turquoise water glow brilliantly"
            ),
            latitude = 33.5355,
            longitude = 75.2498,
            imageRes = R.drawable.img_mughal_gardens_1796609659733
        )
    )
}
