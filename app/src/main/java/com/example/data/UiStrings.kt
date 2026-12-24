package com.example.data

object UiStrings {
    fun appTitle(l: AppLanguage) = LocalizedText("Khalifa World", "Khalifa World", "عالم خليفة").get(l)
    fun tagline(l: AppLanguage) = LocalizedText("Build a Better World.", "Bina Dunia Yang Lebih Baik.", "ابنِ عالمًا أفضل.").get(l)
    fun subTagline(l: AppLanguage) = LocalizedText(
        "Play. Create. Explore. Grow with Faith.",
        "Main. Cipta. Teroka. Berkembang Dengan Nilai.",
        "العب. أبدع. استكشف. انمُ بالقيم."
    ).get(l)

    fun enterWorld(l: AppLanguage) = LocalizedText("Enter My Village", "Masuk ke Kampung Saya", "ادخل قريتي").get(l)
    fun navVillage(l: AppLanguage) = LocalizedText("Village", "Kampung", "القرية").get(l)
    fun navMap(l: AppLanguage) = LocalizedText("Worlds", "Dunia", "العوالم").get(l)
    fun navGames(l: AppLanguage) = LocalizedText("Games", "Main", "الألعاب").get(l)
    fun navPassport(l: AppLanguage) = LocalizedText("Passport", "Pasport", "الجواز").get(l)
    fun navParent(l: AppLanguage) = LocalizedText("Parents", "Penjaga", "الأهل").get(l)

    fun customizeHero(l: AppLanguage) = LocalizedText("Character", "Watak", "الشخصية").get(l)
    fun inventorLab(l: AppLanguage) = LocalizedText("Inventor Lab", "Makmal Pencipta", "مختبر المخترع").get(l)
    fun buildPaletteTitle(l: AppLanguage) = LocalizedText("Build & Decorate", "Bina & Hias", "البناء والزينة").get(l)
    fun tapPlotHint(l: AppLanguage) = LocalizedText(
        "Tap any green tile to place a building or plant!",
        "Ketuk mana-mana petak hijau untuk membina atau menghias!",
        "انقر على أي مربع أخضر للبناء أو الزراعة!"
    ).get(l)
    fun selectedTile(l: AppLanguage) = LocalizedText("Selected", "Dipilih", "المحدد").get(l)
    fun placeHere(l: AppLanguage) = LocalizedText("Place Here", "Letak Sini", "ضع هنا").get(l)
    fun changeTint(l: AppLanguage) = LocalizedText("Recolor", "Tukar Warna", "غيّر اللون").get(l)
    fun removeTile(l: AppLanguage) = LocalizedText("Clear", "Kosongkan", "إزالة").get(l)
    fun notEnoughResources(l: AppLanguage) = LocalizedText(
        "Try a mission or mini-game to collect more coins & wood!",
        "Cuba misi atau permainan mini untuk kumpul lebih banyak syiling & kayu!",
        "جرّب مهمة أو لعبة مصغّرة لجمع مزيد من العملات والخشب!"
    ).get(l)

    fun farmTitle(l: AppLanguage) = LocalizedText("Garden Plots", "Batas Kebun", "أحواض الحديقة").get(l)
    fun plantSeed(l: AppLanguage) = LocalizedText("Plant", "Tanam", "ازرع").get(l)
    fun waterCrop(l: AppLanguage) = LocalizedText("Water", "Siram", "اسقِ").get(l)
    fun harvestCrop(l: AppLanguage) = LocalizedText("Harvest!", "Tuai!", "احصد!").get(l)
    fun animalsTitle(l: AppLanguage) = LocalizedText("Village Friends", "Rakan Haiwan", "أصدقاء القرية").get(l)
    fun giveWater(l: AppLanguage) = LocalizedText("Give Water", "Beri Air", "اسقِ بالماء").get(l)
    fun caredFor(l: AppLanguage) = LocalizedText("Happy & cared for!", "Gembira & dijaga!", "سعيد ومُعتنى به!").get(l)

    fun back(l: AppLanguage) = LocalizedText("Back", "Kembali", "رجوع").get(l)
    fun playNow(l: AppLanguage) = LocalizedText("Play", "Main", "العب").get(l)
    fun coinsLabel(l: AppLanguage) = LocalizedText("Coins", "Syiling", "عملات").get(l)
    fun woodLabel(l: AppLanguage) = LocalizedText("Wood", "Kayu", "خشب").get(l)
    fun seedsLabel(l: AppLanguage) = LocalizedText("Seeds", "Benih", "بذور").get(l)
    fun badgesLabel(l: AppLanguage) = LocalizedText("Badges", "Lencana", "شارات").get(l)

    fun fictionalNotice(l: AppLanguage) = LocalizedText(
        "All coins & items are playful game tokens with no real-world money value.",
        "Semua syiling & barang hanyalah token permainan tanpa nilai wang sebenar.",
        "جميع العملات والأغراض رموز لعب خيالية دون قيمة مالية حقيقية."
    ).get(l)

    fun offlineReady(l: AppLanguage) = LocalizedText(
        "100% Offline-Ready · Saved on this device only",
        "100% Sedia Luar Talian · Disimpan pada peranti ini sahaja",
        "يعمل دون إنترنت · محفوظ على هذا الجهاز فقط"
    ).get(l)

    fun gardenGameTitle(l: AppLanguage) = LocalizedText("Garden Guardian", "Penjaga Taman", "حارس الحديقة").get(l)
    fun gardenGameDesc(l: AppLanguage) = LocalizedText(
        "Plant seeds, water thirsty sprouts, clean the river, and care for our village cat!",
        "Tanam benih, siram tunas, bersihkan sungai dan jaga kucing kampung!",
        "ازرع البذور واسقِ النبتات ونظّف النهر واعتنِ بقطة القرية!"
    ).get(l)

    fun souqGameTitle(l: AppLanguage) = LocalizedText("Honest Shopkeeper", "Peniaga Jujur", "التاجر الصادق").get(l)
    fun souqGameDesc(l: AppLanguage) = LocalizedText(
        "Calculate fair totals, give exact change, and return extra coins honestly.",
        "Kira jumlah adil, beri baki tepat dan pulangkan syiling terlebih dengan jujur.",
        "احسب المجموع الصحيح وأعطِ الباقي الدقيق وأعِد العملات الزائدة بصدق."
    ).get(l)

    fun arabicGameTitle(l: AppLanguage) = LocalizedText("Arabic Treasure Hunt", "Khazanah Arab", "كنز اللغة العربية").get(l)
    fun arabicGameDesc(l: AppLanguage) = LocalizedText(
        "Explore village spots, unlock treasure chests, and match Arabic letters & words.",
        "Terokai lokasi kampung, buka peti khazanah dan padankan perkataan Arab.",
        "استكشف أركان القرية وافتح الصناديق وطابق الحروف والكلمات العربية."
    ).get(l)

    fun parentGateTitle(l: AppLanguage) = LocalizedText("Parent & Guardian Check", "Pengesahan Ibu Bapa / Penjaga", "التحقق من ولي الأمر").get(l)
    fun parentGatePrompt(l: AppLanguage) = LocalizedText(
        "To manage child profiles, playtime limits, data export, or deletion, please answer:",
        "Untuk mengurus profil anak, had masa bermain, eksport atau padam data, sila jawab:",
        "لإدارة ملفات الأطفال ووقت اللعب وتصدير البيانات أو حذفها، أجب من فضلك:"
    ).get(l)
    fun unlock(l: AppLanguage) = LocalizedText("Unlock Parent Space", "Buka Ruang Penjaga", "فتح مساحة ولي الأمر").get(l)
    fun wrongAnswer(l: AppLanguage) = LocalizedText("Not quite right — try again gently.", "Belum tepat — cuba lagi.", "الإجابة غير صحيحة — حاول مجددًا.").get(l)

    fun breakReminderTitle(l: AppLanguage) = LocalizedText("Time for a Real-World Break!", "Masa Rehat Dunia Sebenar!", "وقت استراحة في العالم الحقيقي!").get(l)
    fun breakReminderBody(l: AppLanguage) = LocalizedText(
        "Great building today! Stretch, drink water, or try one offline family activity.",
        "Hebat membina hari ini! Regangkan badan, minum air atau cuba aktiviti keluarga.",
        "عمل رائع اليوم! تمدّد واشرب الماء أو جرّب نشاطًا عائليًا بعيدًا عن الشاشة."
    ).get(l)

    fun charTitle(l: AppLanguage) = LocalizedText("Create Your Explorer", "Cipta Watak Penjelajah", "صمّم شخصيتك").get(l)
    fun charSave(l: AppLanguage) = LocalizedText("Save Explorer", "Simpan Watak", "حفظ الشخصية").get(l)
    fun skinLabel(l: AppLanguage) = LocalizedText("Skin Tone", "Tona Kulit", "لون البشرة").get(l)
    fun expressionLabel(l: AppLanguage) = LocalizedText("Expression", "Ekspresi", "التعبير").get(l)
    fun outfitLabel(l: AppLanguage) = LocalizedText("Outfit Style", "Gaya Pakaian", "أسلوب الملابس").get(l)
    fun outfitColorLabel(l: AppLanguage) = LocalizedText("Outfit Color", "Warna Pakaian", "لون الملابس").get(l)
    fun headwearLabel(l: AppLanguage) = LocalizedText("Headwear", "Tutup Kepala", "غطاء الرأس").get(l)
    fun hairLabel(l: AppLanguage) = LocalizedText("Hairstyle", "Gaya Rambut", "تسريحة الشعر").get(l)
    fun backpackLabel(l: AppLanguage) = LocalizedText("Backpack", "Beg Galas", "حقيبة الظهر").get(l)
    fun accessoryLabel(l: AppLanguage) = LocalizedText("Accessory", "Aksesori", "إكسسوار").get(l)

    fun saveMission(l: AppLanguage) = LocalizedText("Complete & Save to Passport", "Selesai & Simpan ke Pasport", "أتمم واحفظ في الجواز").get(l)
    fun reflectionHint(l: AppLanguage) = LocalizedText("What did you try or notice?", "Apa yang kamu cuba atau perhatikan?", "ماذا جرّبت أو لاحظت؟").get(l)
    fun doneLabel(l: AppLanguage) = LocalizedText("Completed", "Selesai", "مكتملة").get(l)
    fun reviewPendingLabel(l: AppLanguage) = LocalizedText("Pending scholar review", "Menunggu semakan ulama", "بانتظار مراجعة المختصين").get(l)
    fun reviewedLabel(l: AppLanguage) = LocalizedText("Education reviewed", "Disemak pendidikan", "مراجع تربويًا").get(l)

    fun passportTitle(l: AppLanguage) = LocalizedText("Life Skills Passport", "Pasport Kemahiran Hidup", "جواز مهارات الحياة").get(l)
    fun passportSubtitle(l: AppLanguage) = LocalizedText(
        "Private personal growth record — never ranked publicly or measuring faith.",
        "Rekod perkembangan peribadi — tiada kedudukan awam atau pemarkahan ibadah.",
        "سجل تطور شخصي خاص — بدون ترتيب تنافسي أو تقييم ديني."
    ).get(l)

    fun futureLocalesNote(l: AppLanguage) = LocalizedText(
        "Architecture prepared for: Bahasa Indonesia, Türkçe, Urdu, Français, Deutsch, বাংলা.",
        "Seni bina sedia untuk: Bahasa Indonesia, Türkçe, Urdu, Français, Deutsch, বাংলা.",
        "البنية جاهزة لـ: الإندونيسية، التركية، الأردية، الفرنسية، الألمانية، البنغالية."
    ).get(l)
}
