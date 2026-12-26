package com.example.data

data class ArabicWordCard(
    val id: String,
    val arabic: String,
    val transliteration: String,
    val letterHighlight: String,
    val meaning: LocalizedText,
    val emoji: String,
    val clue: LocalizedText,
    val spotName: LocalizedText
)

data class SouqItem(
    val id: String,
    val emoji: String,
    val name: LocalizedText,
    val unitPrice: Int
)

data class OfflineFamilyIdea(
    val id: String,
    val emoji: String,
    val title: LocalizedText,
    val description: LocalizedText
)

object GameCatalog {

    val regionNames: Map<WorldRegion, LocalizedText> = mapOf(
        WorldRegion.MY_VILLAGE to LocalizedText("My KHALIFA Village", "Kampung KHALIFA Saya", "قرية خليفة الخاصة بي"),
        WorldRegion.GARDEN_OF_AMANAH to LocalizedText("Garden of Amanah", "Taman Amanah", "حديقة الأمانة"),
        WorldRegion.SOUQ_OF_HONESTY to LocalizedText("Souq of Honesty", "Pasar Kejujuran", "سوق الصدق"),
        WorldRegion.CITY_OF_KNOWLEDGE to LocalizedText("City of Knowledge", "Kota Ilmu", "مدينة العلم"),
        WorldRegion.JOURNEY_OF_FAITH to LocalizedText("Journey of Faith", "Kembara Nilai & Adab", "رحلة القيم والآداب"),
        WorldRegion.WORLD_OF_CULTURES to LocalizedText("World of Cultures", "Dunia Budaya", "عالم الثقافات"),
        WorldRegion.RAMADAN_VILLAGE to LocalizedText("Ramadan Village", "Kampung Ramadan", "قرية رمضان")
    )

    val regionDescriptions: Map<WorldRegion, LocalizedText> = mapOf(
        WorldRegion.MY_VILLAGE to LocalizedText(
            "Build houses, plant gardens, care for animals, and help neighbours.",
            "Bina rumah, tanam kebun, jaga haiwan dan bantu jiran.",
            "ابنِ المنازل وازرع الحدائق واعتنِ بالحيوانات وساعد الجيران."
        ),
        WorldRegion.GARDEN_OF_AMANAH to LocalizedText(
            "Grow crops, clean rivers, recycle materials, and care for nature.",
            "Tanam sayur, bersihkan sungai, kitar semula dan jaga alam.",
            "ازرع المحاصيل ونظّف الأنهار وأعد التدوير واحفظ الطبيعة."
        ),
        WorldRegion.SOUQ_OF_HONESTY to LocalizedText(
            "Run a friendly stall, calculate fair change, and practice honesty.",
            "Urus gerai mesra, kira baki tepat dan amalkan kejujuran.",
            "أدر متجرك اللطيف واحسب الباقي بدقة وتدرّب على الصدق."
        ),
        WorldRegion.CITY_OF_KNOWLEDGE to LocalizedText(
            "Explore science, math, inventions, astronomy, and Arabic treasures.",
            "Terokai sains, matematik, reka cipta, astronomi dan khazanah Arab.",
            "استكشف العلوم والرياضيات والاختراعات والفلك وكنوز العربية."
        ),
        WorldRegion.JOURNEY_OF_FAITH to LocalizedText(
            "Gentle lessons in good manners, gratitude, and daily kindness.",
            "Latihan lembut tentang adab mulia, rasa syukur dan kebaikan harian.",
            "دروس لطيفة في الآداب الحسنة والشكر واللطف اليومي."
        ),
        WorldRegion.WORLD_OF_CULTURES to LocalizedText(
            "Coming in P2: Explore diverse communities, crafts, and heritage.",
            "Akan datang (P2): Terokai komuniti, kraf dan warisan dunia.",
            "قريبًا (P2): استكشف المجتمعات المتنوعة والحرف والتراث."
        ),
        WorldRegion.RAMADAN_VILLAGE to LocalizedText(
            "Coming in P1: Seasonal decorations, sharing food, and gratitude.",
            "Akan datang (P1): Hiasan bermusim, kongsi makanan dan rasa syukur.",
            "قريبًا (P1): زينة موسمية ومشاركة الطعام والامتنان."
        )
    )

    val buildingNames: Map<BuildingType, LocalizedText> = mapOf(
        BuildingType.HOME to LocalizedText("Cozy Home", "Rumah Selesa", "بيت دافئ"),
        BuildingType.GARDEN_BED to LocalizedText("Garden Bed", "Batas Kebun", "حوض زراعة"),
        BuildingType.FLOWER_PATCH to LocalizedText("Flower Patch", "Taman Bunga", "حديقة زهور"),
        BuildingType.FRUIT_TREE to LocalizedText("Olive Tree", "Pokok Zaitun", "شجرة زيتون"),
        BuildingType.LIBRARY_NOOK to LocalizedText("Library Nook", "Sudut Pustaka", "ركن المكتبة"),
        BuildingType.BAKERY_STALL to LocalizedText("Bakery Stall", "Gerai Roti", "مخبز القرية"),
        BuildingType.FOUNTAIN to LocalizedText("Courtyard Fountain", "Air Pancut", "نافورة الفناء"),
        BuildingType.LANTERN_ARCH to LocalizedText("Lantern Arch", "Gerbang Lampu", "قوس الفوانيس"),
        BuildingType.WORKSHOP to LocalizedText("Inventor Workshop", "Bengkel Pencipta", "ورشة المخترع"),
        BuildingType.ANIMAL_SHELTER to LocalizedText("Animal Shelter", "Pondok Haiwan", "مأوى الحيوانات"),
        BuildingType.WATER_WELL to LocalizedText("Clean Water Well", "Perigi Bersih", "بئر الماء النقي"),
        BuildingType.PAVILION to LocalizedText("Shade Pavilion", "Pondok Rehat", "مظلة الاستراحة")
    )

    val cropNames: Map<CropType, LocalizedText> = mapOf(
        CropType.TOMATO to LocalizedText("Tomatoes", "Tomato", "طماطم"),
        CropType.MINT to LocalizedText("Mint Leaves", "Daun Pudina", "نعناع"),
        CropType.SUNFLOWER to LocalizedText("Sunflowers", "Bunga Matahari", "دوار الشمس"),
        CropType.DATE_SPROUT to LocalizedText("Date Sprouts", "Tunas Kurma", "فسيلة تمر")
    )

    val villageAnimals: List<VillageAnimal> = listOf(
        VillageAnimal("cat", "🐈", LocalizedText("Miso the Kitten", "Miso si Anak Kucing", "ميسو القطة")),
        VillageAnimal("bird", "🐦", LocalizedText("Safi the Sparrow", "Safi si Burung", "صافي العصفور")),
        VillageAnimal("goat", "🐐", LocalizedText("Noor the Kid Goat", "Noor si Anak Kambing", "نور الجدي الصغير"))
    )

    val souqItems: List<SouqItem> = listOf(
        SouqItem("dates", "🌴", LocalizedText("Sweet Dates", "Kurma Manis", "تمر حلو"), 4),
        SouqItem("bread", "🥖", LocalizedText("Warm Bread", "Roti Hangat", "خبز دافئ"), 3),
        SouqItem("apple", "🍎", LocalizedText("Crisp Apple", "Epal Segar", "تفاحة طازجة"), 2),
        SouqItem("honey", "🍯", LocalizedText("Pure Honey", "Madu Asli", "عسل نقي"), 6),
        SouqItem("milk", "🥛", LocalizedText("Fresh Milk", "Susu Segar", "حليب طازج"), 5),
        SouqItem("mint", "🌿", LocalizedText("Garden Mint", "Pudina Segar", "نعناع الحديقة"), 2)
    )

    val arabicWords: List<ArabicWordCard> = listOf(
        ArabicWordCard(
            "w1", "بَيْتٌ", "Bayt", "ب",
            LocalizedText("House", "Rumah", "بيت"),
            "🏠",
            LocalizedText("Found near your welcoming front doorway.", "Ditemui berhampiran pintu masuk rumah.", "يوجد بالقرب من باب البيت الترحيبي."),
            LocalizedText("Village Home", "Rumah Kampung", "منزل القرية")
        ),
        ArabicWordCard(
            "w2", "مَاءٌ", "Maa'", "م",
            LocalizedText("Water", "Air", "ماء"),
            "💧",
            LocalizedText("Look beside the sparkling clean well.", "Lihat di tepi perigi air yang jernih.", "ابحث بجانب البئر النقي المتلألئ."),
            LocalizedText("Clean Well", "Perigi Bersih", "البئر النقي")
        ),
        ArabicWordCard(
            "w3", "شَجَرَةٌ", "Shajarah", "ش",
            LocalizedText("Tree", "Pokok", "شجرة"),
            "🌳",
            LocalizedText("Gives cool shade inside the garden.", "Memberi teduhan sejuk di taman.", "تمنح ظلًا باردًا داخل الحديقة."),
            LocalizedText("Olive Grove", "Kebun Zaitun", "بستان الزيتون")
        ),
        ArabicWordCard(
            "w4", "كِتَابٌ", "Kitaab", "ك",
            LocalizedText("Book", "Buku", "كتاب"),
            "📚",
            LocalizedText("Hidden on a quiet shelf in the Library.", "Tersorok di rak tenang perpustakaan.", "مخبأ على رف هادئ في المكتبة."),
            LocalizedText("Library Nook", "Sudut Pustaka", "ركن المكتبة")
        ),
        ArabicWordCard(
            "w5", "قَمَرٌ", "Qamar", "ق",
            LocalizedText("Moon", "Bulan", "قمر"),
            "🌙",
            LocalizedText("Shines gently above the lantern arch.", "Bercahaya lembut di atas gerbang lampu.", "يضيء بلطف فوق قوس الفوانيس."),
            LocalizedText("Lantern Arch", "Gerbang Lampu", "قوس الفوانيس")
        ),
        ArabicWordCard(
            "w6", "نُورٌ", "Noor", "ن",
            LocalizedText("Light", "Cahaya", "نور"),
            "✨",
            LocalizedText("Glows softly inside the village lantern.", "Bersinar lembut di dalam lampu kampung.", "يتألق بلطف داخل فانوس القرية."),
            LocalizedText("Market Lantern", "Lampu Pasar", "فانوس السوق")
        ),
        ArabicWordCard(
            "w7", "خُبْزٌ", "Khubz", "خ",
            LocalizedText("Bread", "Roti", "خبز"),
            "🥖",
            LocalizedText("Freshly baked at the friendly Souq stall.", "Baru dibakar di gerai Pasar Kejujuran.", "مخبوز طازج في متجر السوق اللطيف."),
            LocalizedText("Village Bakery", "Kedai Roti", "مخبز القرية")
        ),
        ArabicWordCard(
            "w8", "قَلْبٌ", "Qalb", "ق",
            LocalizedText("Heart", "Hati", "قلب"),
            "💚",
            LocalizedText("Remembers kindness, honesty, and care.", "Mengingati kebaikan, kejujuran dan kasih sayang.", "يتذكر اللطف والصدق والرعاية."),
            LocalizedText("Courtyard Garden", "Taman Halaman", "حديقة الفناء")
        ),
        ArabicWordCard(
            "w9", "سَلَامٌ", "Salaam", "س",
            LocalizedText("Peace", "Salam / Keamanan", "سلام"),
            "🕊️",
            LocalizedText("Shared gently when greeting neighbours.", "Diucap lembut ketika menyapa jiran.", "نقولها بلطف عند تحية الجيران."),
            LocalizedText("Village Gate", "Pintu Kampung", "بوابة القرية")
        ),
        ArabicWordCard(
            "w10", "نَبَاتٌ", "Nabaat", "ن",
            LocalizedText("Plant", "Tumbuhan", "نبات"),
            "🌱",
            LocalizedText("Grows tall when watered with Amanah.", "Tumbuh subur apabila disiram dengan amanah.", "ينمو جيدًا عندما يُسقى بأمانة."),
            LocalizedText("Garden Bed", "Batas Kebun", "حوض الزراعة")
        )
    )

    val offlineFamilyIdeas: List<OfflineFamilyIdea> = listOf(
        OfflineFamilyIdea(
            "fam-1", "🪴",
            LocalizedText("Tend a Real Plant Together", "Jaga Pokok Sebenar Bersama", "الاعتناء بنبتة حقيقية معًا"),
            LocalizedText(
                "Check soil moisture with your finger before watering together, just like Garden Guardian.",
                "Periksa kelembapan tanah dengan jari sebelum menyiram bersama.",
                "افحص رطوبة التربة معًا قبل السقي كما في لعبة حارس الحديقة."
            )
        ),
        OfflineFamilyIdea(
            "fam-2", "🪙",
            LocalizedText("Kitchen Coin Change Game", "Permainan Kira Baki Dapur", "لعبة حساب الباقي في المنزل"),
            LocalizedText(
                "Practice giving exact change using safe real coins or paper tokens while playing shopkeeper.",
                "Berlatih mengira baki tepat menggunakan syiling selamat atau token kertas.",
                "تدرّبوا على حساب الباقي الصحيح بعملات بسيطة أو بطاقات ورقية."
            )
        ),
        OfflineFamilyIdea(
            "fam-3", "✈️",
            LocalizedText("Paper Plane Science Trial", "Uji Sains Kapal Terbang Kertas", "تجربة طائرة الورق العلمية"),
            LocalizedText(
                "Fold a flat sheet, a crumpled ball, and a paper plane from scrap paper. Observe what changes!",
                "Buat kertas rata, gumpalan kertas dan kapal terbang kertas. Perhatikan perbezaannya!",
                "اصنع ورقة مسطحة وكرة ورقية وطائرة ورقية من ورق مستعمل ولاحظ الفرق!"
            )
        ),
        OfflineFamilyIdea(
            "fam-4", "💌",
            LocalizedText("Thank-You Note for a Neighbour", "Nota Terima Kasih Untuk Jiran", "بطاقة شكر لجارنا"),
            LocalizedText(
                "Draw a warm thank-you card together for a helpful family member, teacher, or community helper.",
                "Lukis kad terima kasih bersama untuk ahli keluarga, guru atau pekerja komuniti.",
                "ارسموا معًا بطاقة شكر دافئة لأحد أفراد الأسرة أو المعلم أو عامل الحي."
            )
        )
    )

    /**
     * 20 curated educational missions spanning all 5 playable P0 regions,
     * preserving Khalifah Kecil's original 5 RealWorld missions (Sky, Ocean, Power, Nature, Home)
     * plus 15 new Khalifa World 3.0 missions.
     *
     * Religious / values entries carry ReviewStatus.SCHOLAR_REVIEW_REQUIRED until formally signed off.
     */
    val missions: List<MissionDef> = listOf(
        // --- MY KHALIFA VILLAGE (4) ---
        MissionDef(
            id = "m-vil-01",
            region = WorldRegion.MY_VILLAGE,
            emoji = "🏡",
            valueKey = "Responsibility",
            title = LocalizedText("Welcome to My Village", "Selamat Datang ke Kampung Saya", "مرحبًا بك في قريتي"),
            prompt = LocalizedText(
                "Customize your character and place one new decoration in your sunlit village.",
                "Sesuaikan watak kamu dan letakkan satu hiasan baharu di kampung kamu.",
                "خصّص شخصيتك وضع زينة جديدة في قريتك المشمسة."
            ),
            offlineAction = LocalizedText(
                "Tidy one small corner of your real desk or room and put things back neatly.",
                "Kemas satu sudut kecil meja atau bilik sebenar kamu.",
                "رتّب زاوية صغيرة في مكتبك أو غرفتك الحقيقية."
            ),
            safetyNote = LocalizedText(
                "Keep floors dry and avoid lifting heavy boxes alone.",
                "Pastikan lantai kering dan jangan angkat kotak berat seorang diri.",
                "حافظ على الأرضية جافة ولا تحمل الصناديق الثقيلة وحدك."
            ),
            rewardCoins = 15, rewardWood = 6, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Internal Curriculum — Everyday Responsibility", durationMin = 10, badgeId = "village_builder"
        ),
        MissionDef(
            id = "m-vil-02",
            region = WorldRegion.MY_VILLAGE,
            emoji = "🧹",
            valueKey = "Cleanliness",
            title = LocalizedText("A Real Problem at Home", "Masalah Sebenar di Rumah", "مشكلة حقيقية في المنزل"),
            prompt = LocalizedText(
                "Spot one everyday thing at home that gets messy or hard to organize. Think of 3 safe ideas!",
                "Cari satu perkara harian di rumah yang selalu bersepah. Fikir 3 idea selamat!",
                "لاحظ شيئًا واحدًا في المنزل يسبب فوضى. فكّر في 3 أفكار آمنة لحلّه!"
            ),
            offlineAction = LocalizedText(
                "Build a tiny organizer prototype from recycled paper or an empty box.",
                "Bina prototaip pengatur kecil menggunakan kertas atau kotak terpakai.",
                "اصنع نموذجًا بسيطًا للمنظّم من الورق أو علبة فارغة."
            ),
            safetyNote = LocalizedText(
                "Avoid sharp scissors, electricity, medicine, or chemicals. Ask an adult.",
                "Elakkan alat tajam, elektrik, ubat atau bahan kimia. Minta bantuan dewasa.",
                "تجنّب الأدوات الحادة والكهرباء والمواد الكيميائية واطلب مساعدة بالغ."
            ),
            rewardCoins = 20, rewardWood = 8, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved Khalifah Kecil Mission 05 (Home)", durationMin = 20, badgeId = "home_solver"
        ),
        MissionDef(
            id = "m-vil-03",
            region = WorldRegion.MY_VILLAGE,
            emoji = "🤝",
            valueKey = "Cooperation",
            title = LocalizedText("Help a Neighbour", "Bantu Jiran Kita", "مساعدة الجار"),
            prompt = LocalizedText(
                "How does cooperating make small jobs faster and happier for everyone?",
                "Bagaimanakah kerjasama membuat kerja kecil jadi lebih cepat dan menggembirakan?",
                "كيف يجعل التعاون الأعمال الصغيرة أسرع وأسعد للجميع؟"
            ),
            offlineAction = LocalizedText(
                "Offer one safe helping task at home today, like matching clean socks or setting cups.",
                "Tawarkan satu bantuan selamat di rumah hari ini seperti memadankan stokin bersih.",
                "قدّم مساعدة آمنة واحدة اليوم في المنزل مثل مطابقة الجوارب النظيفة."
            ),
            safetyNote = LocalizedText(
                "Always check with a parent or caregiver first.",
                "Sentiasa bertanya kepada ibu bapa atau penjaga dahulu.",
                "استشر أحد الوالدين أو ولي الأمر دائمًا أولًا."
            ),
            rewardCoins = 16, rewardWood = 6, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Internal Curriculum — Cooperation", durationMin = 15, badgeId = "kind_helper"
        ),
        MissionDef(
            id = "m-vil-04",
            region = WorldRegion.MY_VILLAGE,
            emoji = "💌",
            valueKey = "Gratitude",
            title = LocalizedText("Community Thank-You Card", "Kad Terima Kasih Komuniti", "بطاقة شكر للمجتمع"),
            prompt = LocalizedText(
                "Who quietly keeps your neighbourhood safe, clean, or welcoming?",
                "Siapakah yang diam-diam menjaga kawasan kita supaya selamat dan bersih?",
                "من الذي يحافظ بهدوء على نظافة وأمان حيّنا؟"
            ),
            offlineAction = LocalizedText(
                "Draw a cheerful thank-you card (first name only) and share it with an adult's help.",
                "Lukis kad terima kasih ceria dan serahkan bersama orang dewasa.",
                "ارسم بطاقة شكر لطيفة وقدّمها برفقة شخص بالغ."
            ),
            safetyNote = LocalizedText(
                "Never write personal addresses or phone numbers on cards.",
                "Jangan tulis alamat rumah atau nombor telefon pada kad.",
                "لا تكتب العنوان الشخصي أو رقم الهاتف على البطاقة."
            ),
            rewardCoins = 18, rewardWood = 5, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved RealWorld Mission cmm-01", durationMin = 20, badgeId = "gratitude_star"
        ),

        // --- GARDEN OF AMANAH (4) ---
        MissionDef(
            id = "m-gar-01",
            region = WorldRegion.GARDEN_OF_AMANAH,
            emoji = "🌱",
            valueKey = "Amanah",
            title = LocalizedText("Plant & Water With Care", "Tanam & Siram Dengan Amanah", "ازرع واسقِ بأمانة"),
            prompt = LocalizedText(
                "Play Garden Guardian to plant a seed, water dry soil, and harvest gently.",
                "Main Taman Amanah: tanam benih, siram tanah kering dan tuai dengan cermat.",
                "العب حارس الحديقة: ازرع بذرة واسقِ التربة الجافة واحصد بلطف."
            ),
            offlineAction = LocalizedText(
                "Touch the soil of one home plant first. Water lightly only if it feels dry.",
                "Sentuh tanah satu pokok di rumah dahulu. Siram sedikit jika kering sahaja.",
                "افحص تربة نبتة منزلية أولًا، واسقِ قليلًا فقط إذا كانت جافة."
            ),
            safetyNote = LocalizedText(
                "Use a small cup of water away from electrical sockets.",
                "Guna cawan kecil air jauh daripada soket elektrik.",
                "استخدم كوب ماء صغيرًا بعيدًا عن مقابس الكهرباء."
            ),
            rewardCoins = 18, rewardWood = 4, rewardSeeds = 4, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved RealWorld Mission akh-01", durationMin = 15, badgeId = "amanah_gardener"
        ),
        MissionDef(
            id = "m-gar-02",
            region = WorldRegion.GARDEN_OF_AMANAH,
            emoji = "🐈",
            valueKey = "Rahmah",
            title = LocalizedText("Water for Village Animals", "Air Untuk Haiwan Kampung", "ماء لحيوانات القرية"),
            prompt = LocalizedText(
                "Animals feel thirsty on warm days. Give Miso or Noor fresh water in your village!",
                "Haiwan juga dahaga pada hari panas. Beri Miso atau Noor air bersih di kampung!",
                "تشعر الحيوانات بالعطش في الأيام الدافئة. قدّم الماء النظيف لميسو أو نور!"
            ),
            offlineAction = LocalizedText(
                "With a parent, place a small clean dish of water in a safe shaded spot outdoors.",
                "Bersama ibu bapa, letak bekas air bersih kecil di tempat teduh selamat.",
                "مع أحد الوالدين، ضع وعاء ماء نظيف صغير في مكان مظلل وآمن."
            ),
            safetyNote = LocalizedText(
                "Never approach unfamiliar stray animals closely without an adult.",
                "Jangan dekati haiwan liar tanpa orang dewasa.",
                "لا تقترب من الحيوانات غير المألوفة دون شخص بالغ."
            ),
            rewardCoins = 16, rewardWood = 4, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Internal Curriculum — Compassion (Rahmah)", durationMin = 15, badgeId = "animal_friend"
        ),
        MissionDef(
            id = "m-gar-03",
            region = WorldRegion.GARDEN_OF_AMANAH,
            emoji = "💧",
            valueKey = "Stewardship",
            title = LocalizedText("Water Bridge Experiment", "Eksperimen Jambatan Air", "تجربة جسر الماء"),
            prompt = LocalizedText(
                "How can water travel slowly to a plant while your family is away?",
                "Bagaimana air boleh bergerak perlahan ke tumbuhan ketika keluarga tiada?",
                "كيف ينتقل الماء ببطء إلى النبات عند غياب الأسرة؟"
            ),
            offlineAction = LocalizedText(
                "Place a folded paper towel between a half-full cup and an empty cup. Observe capillary action!",
                "Letak tisu dapur berlipat antara cawan berair dan cawan kosong. Perhati tindakan kapilari!",
                "ضع منديلًا مطويًا بين كوب به ماء وكوب فارغ ولاحظ الخاصية الشعرية!"
            ),
            safetyNote = LocalizedText(
                "Use plain cool water and wipe spills immediately.",
                "Guna air biasa sahaja dan lap tumpahan segera.",
                "استخدم ماءً عاديًا وامسح أي انسكاب فورًا."
            ),
            rewardCoins = 22, rewardWood = 6, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved Khalifah Kecil Mission 04 (Nature)", durationMin = 20, badgeId = "water_steward"
        ),
        MissionDef(
            id = "m-gar-04",
            region = WorldRegion.GARDEN_OF_AMANAH,
            emoji = "♻️",
            valueKey = "Anti-Waste",
            title = LocalizedText("Clean the River & Reuse", "Bersihkan Sungai & Guna Semula", "نظّف النهر وأعد الاستخدام"),
            prompt = LocalizedText(
                "Clear floating litter in Garden Guardian so the river stays clean and bright.",
                "Bersihkan sampah di sungai Taman Amanah supaya air kekal jernih.",
                "أزل النفايات من النهر في حارس الحديقة ليبقى الماء نقيًا."
            ),
            offlineAction = LocalizedText(
                "Spot 2 single-use plastics at home and match them with reusable bottles or cloth bags.",
                "Cari 2 plastik sekali guna dan padankan dengan botol atau beg kain guna semula.",
                "ابحث عن غرضين بلاستيكيين وأوجد لهما بديلًا قابلًا لإعادة الاستخدام."
            ),
            safetyNote = LocalizedText(
                "Handle clean dry containers only. Wash hands after recycling.",
                "Sentuh bekas bersih dan kering sahaja. Basuh tangan selepas itu.",
                "تعامل مع العبوات النظيفة والجافة فقط واغسل يديك بعد ذلك."
            ),
            rewardCoins = 20, rewardWood = 8, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved RealWorld Mission env-02", durationMin = 15, badgeId = "eco_keeper"
        ),

        // --- SOUQ OF HONESTY (4) ---
        MissionDef(
            id = "m-sou-01",
            region = WorldRegion.SOUQ_OF_HONESTY,
            emoji = "⚖️",
            valueKey = "Sidq",
            title = LocalizedText("Honest Shopkeeper Opening", "Pembukaan Kedai Jujur", "افتتاح المتجر الصادق"),
            prompt = LocalizedText(
                "Open your Souq stall and give exact, fair change for two friendly village customers.",
                "Buka gerai pasar kamu dan beri baki tepat kepada dua pelanggan mesra.",
                "افتح متجرك في السوق وأعطِ الباقي الصحيح لزبونين لطيفين."
            ),
            offlineAction = LocalizedText(
                "Play a quick pretend market at home and practice adding simple whole-number prices.",
                "Main pasar olok-olok di rumah dan berlatih menambah harga nombor bulat.",
                "العبوا متجرًا بسيطًا في المنزل وتدرّبوا على جمع الأسعار البسيطة."
            ),
            safetyNote = LocalizedText(
                "Use play coins or paper tokens — zero real money needed.",
                "Guna token kertas atau syiling mainan sahaja.",
                "استخدم عملات تدريبية أو بطاقات ورقية فقط."
            ),
            rewardCoins = 20, rewardWood = 5, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Internal Curriculum — Fair Trading", durationMin = 15, badgeId = "fair_trader"
        ),
        MissionDef(
            id = "m-sou-02",
            region = WorldRegion.SOUQ_OF_HONESTY,
            emoji = "🪙",
            valueKey = "Honesty",
            title = LocalizedText("Return the Extra Coins", "Pulangkan Baki Lebih", "إعادة العملات الزائدة"),
            prompt = LocalizedText(
                "A customer accidentally hands you too many coins! Returning extra coins builds trust.",
                "Pelanggan tersilap beri syiling terlebih! Memulangkannya membina kepercayaan.",
                "دفع زبون عملات زائدة بالخطأ! إعادتها تبني الثقة."
            ),
            offlineAction = LocalizedText(
                "Talk with a parent about a time telling the truth made everyone feel safer.",
                "Berbual dengan ibu bapa bagaimana berkata benar membuat semua lebih tenang.",
                "تحدّث مع والديك عن موقف جعل فيه الصدق الجميع يشعرون بالأمان."
            ),
            safetyNote = LocalizedText(
                "Zero shame for mistakes — honesty helps us learn and fix things gently.",
                "Tiada malu apabila tersilap — kejujuran membantu kita belajar.",
                "لا خجل من الخطأ — الصدق يساعدنا على التعلّم والإصلاح."
            ),
            rewardCoins = 22, rewardWood = 4, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Internal Curriculum — Sidq & Trust", durationMin = 10, badgeId = "trust_badge"
        ),
        MissionDef(
            id = "m-sou-03",
            region = WorldRegion.SOUQ_OF_HONESTY,
            emoji = "🏺",
            valueKey = "Financial Literacy",
            title = LocalizedText("Three-Jar Smart Planner", "Tiga Balang Bijak", "المرطبانات الثلاثة الذكية"),
            prompt = LocalizedText(
                "Divide resources wisely: Save for building, Spend for needs, and Share for kindness.",
                "Bahagi sumber dengan bijak: Simpan, Belanja keperluan dan Kongsi kebaikan.",
                "قسّم مواردك بحكمة: ادخار للبناء وإنفاق للحاجات ومشاركة للخير."
            ),
            offlineAction = LocalizedText(
                "Label three clean containers at home: Save, Needs, and Share.",
                "Label tiga bekas bersih di rumah: Simpan, Guna dan Kongsi.",
                "ضع ملصقات على ثلاث علب نظيفة: ادخار وحاجات ومشاركة."
            ),
            safetyNote = LocalizedText(
                "Use safe plastic jars or paper cups with no sharp edges.",
                "Guna bekas plastik selamat tanpa bucu tajam.",
                "استخدم علبًا بلاستيكية آمنة دون حواف حادة."
            ),
            rewardCoins = 18, rewardWood = 6, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved RealWorld Mission fin-01", durationMin = 20, badgeId = "smart_planner"
        ),
        MissionDef(
            id = "m-sou-04",
            region = WorldRegion.SOUQ_OF_HONESTY,
            emoji = "🍎",
            valueKey = "Generosity",
            title = LocalizedText("Needs vs Wants Sorting", "Keperluan vs Kehendak", "فرز الحاجات والرغبات"),
            prompt = LocalizedText(
                "Sort everyday items into essentials families need versus nice extras we enjoy.",
                "Asingkan barang harian kepada keperluan asas dan kehendak tambahan.",
                "افرز الأغراض اليومية إلى حاجات أساسية ورغبات إضافية."
            ),
            offlineAction = LocalizedText(
                "Draw 6 quick item cards (rice, clean water, toy, shoes, ice cream, soap) and sort them.",
                "Lukis 6 kad barang (beras, air, mainan, kasut, ais krim, sabun) dan asingkan.",
                "ارسم 6 بطاقات (أرز، ماء، لعبة، حذاء، مثلجات، صابون) وافرزها."
            ),
            safetyNote = LocalizedText(
                "No online shopping or real payments involved.",
                "Tiada pembelian dalam talian atau bayaran sebenar.",
                "لا توجد أي مشتريات أو مدفوعات حقيقية."
            ),
            rewardCoins = 16, rewardWood = 5, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved RealWorld Mission fin-02", durationMin = 15, badgeId = "wise_chooser"
        ),

        // --- CITY OF KNOWLEDGE (4) ---
        MissionDef(
            id = "m-kno-01",
            region = WorldRegion.CITY_OF_KNOWLEDGE,
            emoji = "✈️",
            valueKey = "Curiosity",
            title = LocalizedText("Can Humans Fly?", "Bolehkah Manusia Terbang?", "هل يستطيع الإنسان الطيران؟"),
            prompt = LocalizedText(
                "Test 3 shapes made from scrap paper: flat sheet, crumpled ball, and paper plane!",
                "Uji 3 bentuk kertas terpakai: rata, diramas dan kapal terbang kertas!",
                "اختبر 3 أشكال من ورق مستعمل: مسطح ومجعّد وطائرة ورقية!"
            ),
            offlineAction = LocalizedText(
                "Change one thing (wing fold or throw angle) and test which flies farther.",
                "Ubah satu perkara (lipatan sayap atau lontaran) dan uji semula.",
                "غيّر شيئًا واحدًا (طي الجناح أو زاوية الرمي) وأعد التجربة."
            ),
            safetyNote = LocalizedText(
                "Throw paper planes away from faces and breakable lamps.",
                "Lontar kapal terbang kertas jauh daripada muka dan barang kaca.",
                "ارمِ الطائرة الورقية بعيدًا عن الوجوه والأشياء القابلة للكسر."
            ),
            rewardCoins = 22, rewardWood = 8, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved Khalifah Kecil Mission 01 (Sky)", durationMin = 15, badgeId = "sky_explorer"
        ),
        MissionDef(
            id = "m-kno-02",
            region = WorldRegion.CITY_OF_KNOWLEDGE,
            emoji = "🌊",
            valueKey = "Observation",
            title = LocalizedText("Hidden Air Underwater", "Udara Yang Tersembunyi", "الهواء المختبئ تحت الماء"),
            prompt = LocalizedText(
                "Can air stay trapped inside a cup pushed straight down into water?",
                "Bolehkah udara terperangkap dalam cawan yang ditekan lurus ke air?",
                "هل يمكن حبس الهواء داخل كوب يُدفع عموديًا في الماء؟"
            ),
            offlineAction = LocalizedText(
                "Tuck dry tissue in a clear cup, press straight into a bowl of water, check if it stays dry!",
                "Letak tisu kering dalam cawan lutsinar, tekan lurus ke mangkuk air dan periksa!",
                "ثبّت منديلًا جافًا داخل كوب شفاف وادفعه عموديًا في وعاء ماء ثم افحصه!"
            ),
            safetyNote = LocalizedText(
                "Use a small tabletop bowl only. Never put your face in water.",
                "Guna mangkuk kecil di atas meja. Jangan letak muka dalam air.",
                "استخدم وعاءً صغيرًا على الطاولة ولا تضع وجهك في الماء."
            ),
            rewardCoins = 22, rewardWood = 6, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved Khalifah Kecil Mission 02 (Ocean)", durationMin = 15, badgeId = "ocean_thinker"
        ),
        MissionDef(
            id = "m-kno-03",
            region = WorldRegion.CITY_OF_KNOWLEDGE,
            emoji = "⚙️",
            valueKey = "Engineering",
            title = LocalizedText("Ruler Lever Lab", "Makmal Tuas Pembaris", "مختبر رافعة المسطرة"),
            prompt = LocalizedText(
                "Discover how moving the pencil fulcrum closer to an eraser makes lifting feel easier!",
                "Ketahui bagaimana mengalih pensel lebih dekat kepada pemadam memudahkan angkatan!",
                "اكتشف كيف يجعل تقريب القلم من الممحاة رفعها أسهل!"
            ),
            offlineAction = LocalizedText(
                "Balance a sturdy ruler on a round pencil to lift a small light eraser.",
                "Imbang pembaris kukuh di atas pensel bulat untuk mengangkat pemadam ringan.",
                "وازن مسطرة متينة على قلم رصاص دائري لرفع ممحاة خفيفة."
            ),
            safetyNote = LocalizedText(
                "Small light items only — never heavy objects or fingers under loads.",
                "Objek kecil ringan sahaja — jangan letak jari di bawah beban.",
                "أشياء صغيرة وخفيفة فقط — أبعد أصابعك عن تحت الحمل."
            ),
            rewardCoins = 24, rewardWood = 8, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Preserved Khalifah Kecil Mission 03 (Power)", durationMin = 15, badgeId = "power_engineer"
        ),
        MissionDef(
            id = "m-kno-04",
            region = WorldRegion.CITY_OF_KNOWLEDGE,
            emoji = "🔭",
            valueKey = "Innovation",
            title = LocalizedText("Great Thinkers & Light", "Pemikir Agung & Cahaya", "المفكرون العظام والضوء"),
            prompt = LocalizedText(
                "Historically, scholars like Ibn al-Haytham studied light & optics, Al-Khwarizmi developed algebra, and Al-Jazari built clever water clocks.",
                "Secara sejarah, Ibn al-Haytham mengkaji cahaya, Al-Khwarizmi memajukan algebra dan Al-Jazari mencipta jam air pintar.",
                "تاريخيًا، درس ابن الهيثم الضوء، وطوّر الخوارزمي علم الجبر، وابتكر الجزري ساعات مائية ذكية."
            ),
            offlineAction = LocalizedText(
                "Find 3 Arabic words inside Arabic Treasure Hunt to unlock your Knowledge Lantern!",
                "Cari 3 perkataan Arab dalam Pemburuan Khazanah Arab untuk membuka lampu ilmu!",
                "اعثر على 3 كلمات عربية في رحلة كنز العربية لفتح فانوس المعرفة!"
            ),
            safetyNote = LocalizedText(
                "Never shine bright flashlights directly into anyone's eyes.",
                "Jangan suluh lampu suluh terus ke mata sesiapa.",
                "لا توجّه المصباح مباشرة نحو عيني أحد."
            ),
            rewardCoins = 25, rewardWood = 10, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL,
            sourceRef = "Verified historical overview — no invented quotations", durationMin = 15, badgeId = "scholar_spark"
        ),

        // --- JOURNEY OF FAITH (4 — All clearly tagged SCHOLAR_REVIEW_REQUIRED) ---
        MissionDef(
            id = "m-fai-01",
            region = WorldRegion.JOURNEY_OF_FAITH,
            emoji = "🕊️",
            valueKey = "Adab",
            title = LocalizedText("Warm Greetings & Kind Speech", "Salam & Kata-Kata Baik", "التحية الطيبة والكلام اللطيف"),
            prompt = LocalizedText(
                "Starting conversations gently with a smile and greeting brings warmth to everyone.",
                "Memulakan perbualan dengan senyuman dan salam membawa ketenangan kepada semua.",
                "بدء الحديث بابتسامة وتحية طيبة ينشر الدفء بين الجميع."
            ),
            offlineAction = LocalizedText(
                "Greet a family member respectfully today and thank someone for one specific help.",
                "Sapa ahli keluarga dengan hormat dan ucap terima kasih atas satu bantuan mereka.",
                "حيِّ فردًا من أسرتك بأدب واشكره على مساعدة محددة."
            ),
            safetyNote = LocalizedText(
                "Practised gently with zero scoring or comparison between children.",
                "Diamalkan dengan lembut tanpa markah atau perbandingan.",
                "يُمارس بلطف دون درجات أو مقارنة بين الأطفال."
            ),
            rewardCoins = 15, rewardWood = 4, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.SCHOLAR_REVIEW_REQUIRED,
            sourceRef = "Pending formal scholar review — General Adab theme", durationMin = 10, badgeId = "adab_leaf"
        ),
        MissionDef(
            id = "m-fai-02",
            region = WorldRegion.JOURNEY_OF_FAITH,
            emoji = "🌟",
            valueKey = "Shukr",
            title = LocalizedText("Three Blessings Journal", "Jurnal Tiga Kesyukuran", "مفكرة النعم الثلاث"),
            prompt = LocalizedText(
                "Noticing small gifts like clean water, sunshine, and caring family grows a thankful heart.",
                "Menyedari nikmat kecil seperti air bersih, cahaya matahari dan keluarga memupuk rasa syukur.",
                "ملاحظة النعم الصغيرة كالماء النقي والشمس والأسرة تنمّي قلبًا شاكرًا."
            ),
            offlineAction = LocalizedText(
                "Before bedtime, share 3 things you feel thankful for with a parent.",
                "Sebelum tidur, kongsikan 3 perkara yang kamu syukuri bersama ibu bapa.",
                "قبل النوم، شارك والديك 3 أشياء تشعر بالامتنان لها."
            ),
            safetyNote = LocalizedText(
                "Personal family reflection only — never ranked or made public.",
                "Refleksi keluarga peribadi sahaja — tidak pernah dipaparkan umum.",
                "تأمل أسري خاص فقط — لا يُرتّب ولا يُنشر."
            ),
            rewardCoins = 15, rewardWood = 4, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.SCHOLAR_REVIEW_REQUIRED,
            sourceRef = "Pending formal scholar review — General Shukr theme", durationMin = 10, badgeId = "shukr_heart"
        ),
        MissionDef(
            id = "m-fai-03",
            region = WorldRegion.JOURNEY_OF_FAITH,
            emoji = "⏳",
            valueKey = "Sabr",
            title = LocalizedText("Patience When Things Take Time", "Sabar Apabila Perlu Masa", "الصبر حين تحتاج الأمور وقتًا"),
            prompt = LocalizedText(
                "Seeds do not sprout in one second — patience helps us try again calmly.",
                "Benih tidak tumbuh dalam sesaat — sabar membantu kita mencuba lagi dengan tenang.",
                "لا تنمو البذور في ثانية واحدة — الصبر يساعدنا على المحاولة بهدوء."
            ),
            offlineAction = LocalizedText(
                "Practice 3 slow deep breaths next time a puzzle or block tower falls down.",
                "Tarik 3 nafas perlahan apabila teka-teki atau menara blok jatuh.",
                "خذ 3 أنفاس هادئة في المرة القادمة التي تسقط فيها لعبة المكعبات."
            ),
            safetyNote = LocalizedText(
                "Encourages emotional calm with zero guilt or pressure.",
                "Menggalakkan ketenangan emosi tanpa rasa bersalah.",
                "يشجع الهدوء النفسي دون لوم أو ضغط."
            ),
            rewardCoins = 15, rewardWood = 5, rewardSeeds = 2, ageBand = "6-10",
            reviewStatus = ReviewStatus.SCHOLAR_REVIEW_REQUIRED,
            sourceRef = "Pending formal scholar review — General Sabr theme", durationMin = 10, badgeId = "sabr_sprout"
        ),
        MissionDef(
            id = "m-fai-04",
            region = WorldRegion.JOURNEY_OF_FAITH,
            emoji = "✨",
            valueKey = "Ihsan",
            title = LocalizedText("Do Your Best With Care", "Buat Terbaik Dengan Teliti", "إتقان العمل بلطف"),
            prompt = LocalizedText(
                "Careful effort — whether folding clothes or drawing — makes our work helpful and beautiful.",
                "Usaha teliti sama ada melipat pakaian atau melukis menjadikan hasil kita kemas dan bermanfaat.",
                "الجهد المتقن في الطي أو الرسم يجعل عملنا مفيدًا وجميلًا."
            ),
            offlineAction = LocalizedText(
                "Choose one small task today and complete it carefully from start to finish.",
                "Pilih satu tugasan kecil hari ini dan siapkan dengan kemas hingga akhir.",
                "اختر مهمة صغيرة اليوم وأنجزها بعناية من البداية للنهاية."
            ),
            safetyNote = LocalizedText(
                "Note: Pending educator/scholar review before public faith module release.",
                "Nota: Menunggu semakan pendidik/ulama sebelum pelancaran umum modul iman.",
                "ملاحظة: بانتظار مراجعة المختصين قبل الإطلاق العام لوحدة القيم الدينية."
            ),
            rewardCoins = 18, rewardWood = 6, rewardSeeds = 3, ageBand = "6-10",
            reviewStatus = ReviewStatus.SCHOLAR_REVIEW_REQUIRED,
            sourceRef = "Pending formal scholar review — General Ihsan theme", durationMin = 15, badgeId = "ihsan_gem"
        )
    )

    /** Non-competitive explorer titles unlocked gently as XP grows (Levels 1..10). */
    val explorerTitles: List<LocalizedText> = listOf(
        LocalizedText("Young Seeker", "Pencari Muda", "المستكشف الصغير"),
        LocalizedText("Garden Apprentice", "Perantis Taman", "صديق الحديقة"),
        LocalizedText("Oasis Builder", "Pembina Oasis", "باني الواحة"),
        LocalizedText("Honest Merchant", "Peniaga Jujur", "التاجر الصادق"),
        LocalizedText("Courtyard Architect", "Arkitek Halaman", "معماري الفناء"),
        LocalizedText("Kindness Steward", "Penjaga Amanah", "حارس الأمانة"),
        LocalizedText("Star Navigator", "Pelayar Bintang", "مستكشف النجوم"),
        LocalizedText("Knowledge Keeper", "Penjaga Ilmu", "حافظ المعرفة"),
        LocalizedText("Grand Inventor", "Pencipta Agung", "المخترع المبدع"),
        LocalizedText("Khalifa Guardian", "Penjaga Khalifa", "حامي عالم خليفة")
    )

    fun titleForLevel(level: Int): LocalizedText =
        explorerTitles[(level - 1).coerceIn(0, explorerTitles.lastIndex)]

    /** 5 guided narrative chapters weaving village building, farming, trading, learning, and evening celebration. */
    val storyQuests: List<StoryQuestDef> = listOf(
        StoryQuestDef(
            id = "q-chap-1",
            chapter = 1,
            title = LocalizedText("Welcome to the Sunlit Oasis", "Selamat Datang ke Oasis", "مرحبًا في الواحة المشمسة"),
            summary = LocalizedText(
                "Place or upgrade any building in your village courtyard.",
                "Bina atau naik taraf mana-mana bangunan di kampung kamu.",
                "ابنِ أو طوّر أي مبنى في ساحة قريتك."
            ),
            hint = LocalizedText("Switch to Build mode or tap your Cozy Home to upgrade.", "Tukar ke mod Bina atau ketuk Rumah Selesa untuk naik taraf.", "انتقل إلى وضع البناء أو انقر على البيت لتطويره."),
            rewardCoins = 20, rewardWood = 8, rewardClay = 6, rewardXp = 40
        ),
        StoryQuestDef(
            id = "q-chap-2",
            chapter = 2,
            title = LocalizedText("Keeper of Living Gardens", "Penjaga Taman Hidup", "راعي الحدائق الخضراء"),
            summary = LocalizedText(
                "Harvest a village crop or care for two village animals.",
                "Tuai satu hasil kebun atau jaga dua haiwan kampung.",
                "احصد محصولًا أو اعتنِ بحيوانين في القرية."
            ),
            hint = LocalizedText("Open the Garden & Animals drawer or tap Miso & Noor.", "Buka laci Kebun & Haiwan atau ketuk Miso & Noor.", "افتح درج الحديقة والحيوانات أو انقر على ميسو ونور."),
            rewardCoins = 22, rewardWood = 6, rewardClay = 6, rewardXp = 45
        ),
        StoryQuestDef(
            id = "q-chap-3",
            chapter = 3,
            title = LocalizedText("Scales of Honesty", "Neraca Kejujuran", "ميزان الصدق"),
            summary = LocalizedText(
                "Complete a fair trade in Honest Shopkeeper or speak with Baker Hakim.",
                "Lengkapkan jualan adil di Pasar Kejujuran atau berbual dengan Pak Hakim.",
                "أكمل صفقة عادلة في المتجر الصادق أو تحدّث مع الخباز حكيم."
            ),
            hint = LocalizedText("Tap Baker Hakim in the village or open Honest Shopkeeper.", "Ketuk Pak Hakim di kampung atau buka Pasar Kejujuran.", "انقر على الخباز حكيم أو افتح لعبة المتجر الصادق."),
            rewardCoins = 25, rewardWood = 6, rewardClay = 8, rewardXp = 50
        ),
        StoryQuestDef(
            id = "q-chap-4",
            chapter = 4,
            title = LocalizedText("Lanterns of Knowledge", "Lampu Kota Ilmu", "فوانيس مدينة العلم"),
            summary = LocalizedText(
                "Discover 2 Arabic treasure words or complete any City of Knowledge mission.",
                "Temui 2 perkataan Arab atau lengkapkan misi Kota Ilmu.",
                "اكتشف كلمتين عربيتين أو أكمل مهمة في مدينة العلم."
            ),
            hint = LocalizedText("Visit Arabic Treasure Hunt or explore the World Map.", "Kunjungi Khazanah Arab atau terokai Peta Dunia.", "زر كنز العربية أو استكشف خريطة العالم."),
            rewardCoins = 28, rewardWood = 8, rewardClay = 8, rewardXp = 55
        ),
        StoryQuestDef(
            id = "q-chap-5",
            chapter = 5,
            title = LocalizedText("Grand Oasis Festival", "Festival Oasis Gemilang", "احتفالية الواحة الكبرى"),
            summary = LocalizedText(
                "Grow your oasis to 7+ buildings or upgrade any landmark to Tier 2.",
                "Kembangkan kampung kepada 7+ binaan atau naik taraf mercu tanda ke Tahap 2.",
                "وسّع قريتك إلى 7 مبانٍ أو طوّر أي معلم إلى المستوى 2."
            ),
            hint = LocalizedText("Upgrade your Home or Courtyard Fountain using Clay & Wood!", "Naik taraf Rumah atau Air Pancut menggunakan Tanah Liat & Kayu!", "طوّر البيت أو النافورة باستخدام الطين والخشب!"),
            rewardCoins = 40, rewardWood = 12, rewardClay = 12, rewardXp = 80
        )
    )

    /** 8 non-competitive personal milestones with custom geometric vector medals. */
    val achievements: List<AchievementDef> = listOf(
        AchievementDef(
            id = "ach_first_build",
            title = LocalizedText("First Cornerstone", "Batu Asas Pertama", "حجر الأساس الأول"),
            description = LocalizedText("Place a new structure in your oasis.", "Bina struktur baharu di kampung.", "ابنِ مبنى جديدًا في واحتك."),
            rewardCoins = 15, rewardXp = 25, accentHex = 0xFF156E55
        ),
        AchievementDef(
            id = "ach_grand_architect",
            title = LocalizedText("Master Architect", "Arkitek Mahir", "المعماري الماهر"),
            description = LocalizedText("Upgrade any building to Tier 2 or higher.", "Naik taraf bangunan ke Tahap 2+.", "طوّر أي مبنى إلى المستوى 2 أو أعلى."),
            rewardCoins = 25, rewardXp = 40, accentHex = 0xFFD79B2A
        ),
        AchievementDef(
            id = "ach_gentle_heart",
            title = LocalizedText("Friend of Creation", "Sahabat Alam", "صديق الكائنات"),
            description = LocalizedText("Care for all 3 village animals.", "Jaga kesemua 3 haiwan kampung.", "اعتنِ بجميع حيوانات القرية الثلاثة."),
            rewardCoins = 20, rewardXp = 35, accentHex = 0xFF219690
        ),
        AchievementDef(
            id = "ach_honest_scales",
            title = LocalizedText("Keeper of Sidq", "Penjaga Sidq", "حافظ الصدق"),
            description = LocalizedText("Complete 2 fair trades in the Souq.", "Lengkapkan 2 jualan adil di Pasar.", "أكمل صفقتين عادلتين في السوق."),
            rewardCoins = 20, rewardXp = 35, accentHex = 0xFFD79B2A
        ),
        AchievementDef(
            id = "ach_word_seeker",
            title = LocalizedText("Arabic Lantern Seeker", "Pencari Cahaya Arab", "باحث نور العربية"),
            description = LocalizedText("Unlock 3 Arabic treasure chests.", "Buka 3 peti khazanah Arab.", "افتح 3 صناديق من كنز العربية."),
            rewardCoins = 22, rewardXp = 40, accentHex = 0xFF2E6B8A
        ),
        AchievementDef(
            id = "ach_good_neighbour",
            title = LocalizedText("Warm Neighbour", "Jiran Mesra", "الجار الودود"),
            description = LocalizedText("Share kind choices with 2 village elders or artisans.", "Kongsi pilihan baik dengan 2 penduduk kampung.", "شارك اختيارات طيبة مع اثنين من سكان القرية."),
            rewardCoins = 18, rewardXp = 30, accentHex = 0xFF6F539A
        ),
        AchievementDef(
            id = "ach_real_world",
            title = LocalizedText("Real-World Explorer", "Penjelajah Dunia Sebenar", "مستكشف العالم الحقيقي"),
            description = LocalizedText("Complete 3 real-world family missions.", "Lengkapkan 3 misi dunia sebenar.", "أكمل 3 مهام في العالم الحقيقي."),
            rewardCoins = 30, rewardXp = 50, accentHex = 0xFF5D9640
        ),
        AchievementDef(
            id = "ach_inventor",
            title = LocalizedText("Little Al-Jazari Spark", "Cetusan Al-Jazari Cilik", "شرارة المخترع الصغير"),
            description = LocalizedText("Log an invention in the Little Inventor Lab.", "Catat satu ciptaan di Makmal Pencipta.", "سجّل اختراعًا في مختبر المخترع الصغير."),
            rewardCoins = 20, rewardXp = 35, accentHex = 0xFFB8673D
        )
    )
}
