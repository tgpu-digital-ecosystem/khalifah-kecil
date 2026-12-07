(() => {
  'use strict';

  const PATHWAYS = [
    { id: 'science_nature', icon: '🌿', ms: 'Sains & Alam', en: 'Science & Nature', ar: 'العلوم والطبيعة' },
    { id: 'invention_engineering', icon: '⚙️', ms: 'Rekacipta & Kejuruteraan', en: 'Invention & Engineering', ar: 'الابتكار والهندسة' },
    { id: 'creativity_storytelling', icon: '🎨', ms: 'Kreativiti & Bercerita', en: 'Creativity & Storytelling', ar: 'الإبداع والسرد' },
    { id: 'everyday_independence', icon: '🎒', ms: 'Berdikari Harian', en: 'Everyday Independence', ar: 'الاعتماد على النفس' },
    { id: 'financial_literacy', icon: '🪙', ms: 'Celik Kewangan', en: 'Financial Literacy', ar: 'الوعي المالي' },
    { id: 'communication_cooperation', icon: '🤝', ms: 'Komunikasi & Kerjasama', en: 'Communication & Cooperation', ar: 'التواصل والتعاون' },
    { id: 'environmental_responsibility', icon: '♻️', ms: 'Tanggungjawab Alam Sekitar', en: 'Environmental Responsibility', ar: 'المسؤولية البيئية' },
    { id: 'digital_citizenship', icon: '🛡️', ms: 'Kewarganegaraan Digital', en: 'Digital Citizenship', ar: 'المواطنة الرقمية' },
    { id: 'community_participation', icon: '🏘️', ms: 'Penyertaan Komuniti', en: 'Community Participation', ar: 'المشاركة المجتمعية' },
    { id: 'akhlaq_action', icon: '💚', ms: 'Akhlak dalam Tindakan', en: 'Akhlaq in Action', ar: 'الأخلاق في التطبيق' }
  ];

  const MATERIAL_TAGS = [
    { id: 'paper_cardboard', ms: 'Kertas / Kadbod', en: 'Paper / Cardboard', ar: 'ورق / كرتون' },
    { id: 'water_cups', ms: 'Air & Cawan', en: 'Water & Cups', ar: 'ماء وأكواب' },
    { id: 'stationery', ms: 'Pensel / Pembaris / Pita', en: 'Pencil / Ruler / Tape', ar: 'قلم / مسطرة / شريط لاصق' },
    { id: 'recyclables', ms: 'Bahan Kitar Semula', en: 'Clean Recyclables', ar: 'مواد معاد تدويرها' },
    { id: 'household_clothes', ms: 'Pakaian / Kain', en: 'Clothes / Cloth', ar: 'ملابس / قماش' },
    { id: 'kitchen_safe', ms: 'Bahan Dapur Selamat', en: 'Safe Kitchen Items', ar: 'أدوات مطبخ آمنة' },
    { id: 'none', ms: 'Tiada Bahan Diperlukan', en: 'No Materials Needed', ar: 'لا حاجة لأدوات' }
  ];

  // 30 curated, original mission templates (3 per pathway)
  const MISSIONS = [
    // 1. Science & Nature (3)
    {
      id: 'sci-01',
      pathway: 'science_nature',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'outdoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: No poisonous plants; collect fallen leaves only.', values: 'Reviewed: Gratitude for creation.' },
      title: { ms: 'Detektif Urat Daun', en: 'Leaf Vein Detective', ar: 'محقق عروق الأوراق' },
      objective: { ms: 'Membandingkan corak urat dan tekstur daun yang berbeza.', en: 'Compare vein patterns and textures of different fallen leaves.', ar: 'مقارنة أنماط عروق الأوراق المتساقطة وملمسها.' },
      safety: { ms: 'Kutip daun yang telah gugur sahaja. Basuh tangan selepas aktiviti.', en: 'Pick only fallen leaves. Wash hands after the activity.', ar: 'اجمع الأوراق المتساقطة فقط واغسل يديك بعد الانتهاء.' },
      accessibilityNote: { ms: 'Boleh dibuat di meja menggunakan daun yang dibawa oleh penjaga.', en: 'Can be completed seated at a table using leaves brought inside.', ar: 'يمكن تنفيذه جالسًا على طاولة باستخدام أوراق تُحضر للداخل.' },
      instructions: {
        ms: ['Kutip 3 helai daun gugur yang berlainan bentuk.', 'Letakkan sekeping kertas di atas daun dan gosok perlahan dengan pensel warna.', 'Bandingkan garisan urat utama dan cabang setiap daun.'],
        en: ['Collect 3 fallen leaves of different shapes.', 'Place paper over each leaf and rub gently with a crayon or pencil.', 'Compare the main vein and branching lines on each rubbing.'],
        ar: ['اجمع 3 أوراق شجر متساقطة بأشكال مختلفة.', 'ضع ورقة فوق كل ورقة شجر وامسح بلطف بقلم التلوين.', 'قارن بين العرق الرئيسي والتفرعات في كل رسم.']
      },
      reflectionPrompt: { ms: 'Bagaimanakah urat daun membantu daun membawa air dan makanan?', en: 'How do you think those leaf veins help carry water across the leaf?', ar: 'كيف تساعد هذه العروق في نقل الماء داخل الورقة برأيك؟' },
      criteria: { ms: 'Dapat membandingkan sekurang-kurangnya dua ciri fizikal daun.', en: 'Compares at least two physical features across leaves.', ar: 'يقارن بين صفتين طبيعيتين على الأقل بين الأوراق.' }
    },
    {
      id: 'sci-02',
      pathway: 'science_nature',
      ageBands: ['7-9', '10-12'],
      materials: ['stationery', 'none'],
      duration: 25,
      environment: 'outdoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'visual_high_contrast'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Never look directly at the sun.', values: 'Reviewed: Observing natural order.' },
      title: { ms: 'Penjejak Bayang-Bayang', en: 'Shadow Clock Tracker', ar: 'متتبع ساعة الظل' },
      objective: { ms: 'Memerhati perubahan panjang dan arah bayang mengikut kedudukan matahari.', en: 'Observe how shadow length and direction change with the sun.', ar: 'ملاحظة تغيّر طول الظل واتجاهه مع حركة الشمس.' },
      safety: { ms: 'Jangan sesekali memandang terus ke arah matahari.', en: 'Never look directly at the sun.', ar: 'لا تنظر مباشرة إلى الشمس أبدًا.' },
      accessibilityNote: { ms: 'Gunakan objek tinggi di tepi tingkap cerah jika sukar keluar rumah.', en: 'Use a tall cup on a sunny windowsill if staying indoors.', ar: 'يمكن استخدام كوب عند نافذة مشمسة إذا تعذر الخروج.' },
      instructions: {
        ms: ['Letakkan botol atau cawan di tempat terang pada waktu pagi.', 'Tandakan hujung bayangnya dengan kapur atau batu kecil.', 'Periksa semula selepas 2 jam dan ukur perubahannya.'],
        en: ['Place a bottle or cup in a sunny spot in the morning.', 'Mark the tip of its shadow with a small pebble or chalk.', 'Check again 2 hours later and measure how it moved.'],
        ar: ['ضع زجاجة أو كوبًا في مكان مشمس صباحًا.', 'حدّد طرف ظلها بحجر صغير أو طباشير.', 'تفقّدها بعد ساعتين وقِس كيف تغيّر مكان الظل.']
      },
      reflectionPrompt: { ms: 'Ke arah manakah bayang bergerak dan mengapa panjangnya berubah?', en: 'Which direction did the shadow move, and why did its length change?', ar: 'في أي اتجاه تحرك الظل، ولماذا تغيّر طوله؟' },
      criteria: { ms: 'Merekod dua pemerhatian masa berbeza dan menyatakan arah perubahan.', en: 'Records two timed observations and describes direction of change.', ar: 'يسجل ملاحظتين في وقتين مختلفين ويصف اتجاه التغير.' }
    },
    {
      id: 'sci-03',
      pathway: 'science_nature',
      ageBands: ['4-6', '7-9'],
      materials: ['water_cups', 'kitchen_safe'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Use small bowl of room-temperature water.', values: 'Reviewed: Testing predictions honestly.' },
      title: { ms: 'Makmal Timbang & Tenggelam', en: 'Sink or Float Prediction Lab', ar: 'مختبر الطفو والغوص' },
      objective: { ms: 'Membuat ramalan dan menguji keapungan bahan dapur selamat.', en: 'Predict and test whether safe kitchen items sink or float.', ar: 'التوقع واختبار ما إذا كانت أدوات المطبخ الآمنة تطفو أم تغوص.' },
      safety: { ms: 'Gunakan mangkuk air suam/sejuk di atas meja dan lap tumpahan segera.', en: 'Use a tabletop bowl of cool water and wipe spills immediately.', ar: 'استخدم وعاء ماء على الطاولة وامسح أي انسكاب فورًا.' },
      accessibilityNote: { ms: 'Semua objek bersaiz besar supaya mudah digenggam.', en: 'Choose large easy-grip items like spoons, corks, or whole fruit.', ar: 'اختر أغراضًا كبيرة يسهل الإمساك بها.' },
      instructions: {
        ms: ['Pilih 4 objek selamat (contoh: sudu plastik, buah limau, penutup botol, kunci).', 'Ramal dahulu sama ada setiap objek akan timbul atau tenggelam.', 'Uji satu demi satu dan catat hasil sebenar.'],
        en: ['Pick 4 safe items (e.g. plastic spoon, whole orange, bottle cap, metal spoon).', 'Predict whether each item will sink or float before testing.', 'Test one by one and record the real result.'],
        ar: ['اختر 4 أغراض آمنة (مثل ملعقة بلاستيك، برتقالة، غطاء، ملعقة معدنية).', 'توقع قبل التجربة إن كان كل غرض سيطفو أم يغوص.', 'اختبرها واحدًا تلو الآخر وسجل النتيجة.']
      },
      reflectionPrompt: { ms: 'Adakah objek yang mengejutkan kamu? Apa bezanya bahan yang timbul?', en: 'Which item surprised you? What did the floating items have in common?', ar: 'أي غرض فاجأتك نتيجته؟ وما القاسم المشترك بين الأشياء الطافية؟' },
      criteria: { ms: 'Membuat ramalan sebelum ujian dan menerangkan satu kejutan.', en: 'Makes predictions prior to testing and explains one observation.', ar: 'يضع توقعًا قبل الاختبار ويشرح ملاحظة واحدة.' }
    },

    // 2. Invention & Engineering (3)
    {
      id: 'inv-01',
      pathway: 'invention_engineering',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 25,
      environment: 'indoor',
      supervision: 'independent',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Uses paper and light coins/erasers only.', values: 'Reviewed: Iterative improvement.' },
      title: { ms: 'Jambatan Kertas Tahan Beban', en: 'Paper Bridge Load Challenge', ar: 'تحدي جسر الورق' },
      objective: { ms: 'Menguji bagaimana lipatan mengubah kekuatan struktur kertas.', en: 'Discover how folding changes the load strength of a sheet of paper.', ar: 'اكتشاف كيف يغيّر الطي من قدرة الورق على حمل الأوزان.' },
      safety: { ms: 'Gunakan objek ringan seperti pemadam atau syiling sahaja.', en: 'Use only light weights such as erasers or coins.', ar: 'استخدم أوزانًا خفيفة فقط مثل الممحاة أو العملات.' },
      accessibilityNote: { ms: 'Boleh menggunakan kadbod nipis jika lipatan halus sukar.', en: 'Cardstock may be substituted if fine folding is difficult.', ar: 'يمكن استخدام ورق مقوى إذا كان الطي الدقيق صعبًا.' },
      instructions: {
        ms: ['Letakkan dua buku berjarak 15 cm sebagai tiang jambatan.', 'Bentangkan sekeping kertas rata dan letakkan pemadam di tengahnya.', 'Sekarang lipat kertas menjadi bentuk kipas/akordion dan uji semula.'],
        en: ['Place two books 15 cm apart as bridge pillars.', 'Lay a flat sheet of paper across and test how many erasers it holds.', 'Fold the same paper into an accordion pleat and test again.'],
        ar: ['ضع كتابين بمسافة 15 سم كركائز للجسر.', 'ضع ورقة مسطحة فوقهما واختبر عدد المماحي التي تحملها.', 'اطوِ الورقة نفسها بشكل متعرج وأعد الاختبار.']
      },
      reflectionPrompt: { ms: 'Mengapakah kertas yang dilipat mampu menampung beban lebih berat?', en: 'Why did folding the same paper make it hold more weight?', ar: 'لماذا استطاعت الورقة المطوية حمل وزن أكبر؟' },
      criteria: { ms: 'Membina versi rata dan berlipat serta membandingkan bilangan beban.', en: 'Tests flat vs folded bridge and compares load capacity.', ar: 'يختبر الجسر المسطح والمطوي ويقارن القدرة على التحمل.' }
    },
    {
      id: 'inv-02',
      pathway: 'invention_engineering',
      ageBands: ['4-6', '7-9'],
      materials: ['paper_cardboard', 'recyclables', 'stationery'],
      duration: 30,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'visual_high_contrast'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Tape cardboard edges; supervise scissors for under-7.', values: 'Reviewed: Patience in debugging.' },
      title: { ms: 'Laluan Bola Kadbod', en: 'Cardboard Ball Run Maze', ar: 'متاهة الكرتون للكرة' },
      objective: { ms: 'Merancang laluan condong untuk mengawal kelajuan bola kecil.', en: 'Design sloped ramps to guide and slow down a small ball.', ar: 'تصميم منحدرات مائلة لتوجيه كرة صغيرة وتنظيم سرعتها.' },
      safety: { ms: 'Gunakan bola pingpong atau bebola kertas besar untuk kanak-kanak kecil (elak bahaya tercekik).', en: 'Use a large paper ball or ping-pong ball for young children to avoid choking hazards.', ar: 'استخدم كرة ورقية كبيرة أو كرة تنس طاولة لتجنب خطر البلع للصغار.' },
      accessibilityNote: { ms: 'Gunakan pita pelekat berwarna terang untuk menandakan laluan.', en: 'Use high-contrast tape to mark the ramp walls.', ar: 'استخدم شريطًا ملونًا واضحًا لتحديد الحواف.' },
      instructions: {
        ms: ['Gunakan penutup kotak kadbod terpakai sebagai tapak.', 'Lekatkan jalur kadbod sebagai dinding laluan menurun.', 'Uji laluan bebola kertas dan ubah sudut jika bola tersangkut.'],
        en: ['Use a recycled box lid as the base.', 'Tape cardboard strips as sloped walls.', 'Roll a paper ball down and adjust angles wherever it gets stuck.'],
        ar: ['استخدم غطاء صندوق كرتون كقاعدة.', 'ألصق شرائط كرتون كجدران مائلة.', 'دحرج كرة ورقية وعدّل الزوايا عند أي نقطة توقف.']
      },
      reflectionPrompt: { ms: 'Apakah satu perubahan sudut yang membuat laluan menjadi paling lancar?', en: 'Which single angle adjustment made the ball roll smoothly?', ar: 'ما التعديل الوحيد في الزاوية الذي جعل حركة الكرة أكثر سلاسة؟' },
      criteria: { ms: 'Menguji prototaip dan membaiki sekurang-kurangnya satu titik sangkut.', en: 'Tests prototype and fixes at least one blockage point.', ar: 'يختبر النموذج ويصلح نقطة توقف واحدة على الأقل.' }
    },
    {
      id: 'inv-03',
      pathway: 'invention_engineering',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'recyclables', 'stationery'],
      duration: 25,
      environment: 'either',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Adult helps poke centre hole with pushpin/pencil.', values: 'Reviewed: Clean energy curiosity.' },
      title: { ms: 'Kincir Angin Kertas Terpakai', en: 'Recycled Pinwheel Wind Tester', ar: 'طاحونة هواء من الورق المعاد تدويره' },
      objective: { ms: 'Meneroka bagaimana sudut bilah menangkap tenaga angin.', en: 'Explore how blade angle captures wind energy to create spin.', ar: 'استكشاف كيف تلتقط زاوية الشفرات طاقة الرياح لتوليد الدوران.' },
      safety: { ms: 'Minta orang dewasa membuat lubang tengah dengan berhati-hati.', en: 'Ask an adult to carefully pierce the centre hole.', ar: 'اطلب من شخص بالغ ثقب المركز بحذر.' },
      accessibilityNote: { ms: 'Boleh diuji dengan meniup lembut atau kipas meja jarak selamat.', en: 'Test by blowing gently or standing safely near a desk fan.', ar: 'يمكن اختبارها بالنفخ اللطيف أو أمام مروحة على مسافة آمنة.' },
      instructions: {
        ms: ['Potong kertas segi empat terpakai dan lipat empat penjuru ke tengah.', 'Minta orang dewasa menyematkan pada hujung pensel berpemadam dengan longgar.', 'Tiup dari sisi dan hadapan untuk melihat sudut paling laju berpusing.'],
        en: ['Cut a used paper square and fold four corners toward the centre.', 'Ask an adult to pin it loosely onto a pencil eraser.', 'Blow from the front vs the side to test which angle spins best.'],
        ar: ['اقطع مربع ورق مستعمل واطوِ الزوايا الأربع نحو المركز.', 'اطلب من شخص بالغ تثبيتها بخفة على ممحاة قلم رصاص.', 'انفخ من الأمام ومن الجانب لتعرف أي زاوية تدور أفضل.']
      },
      reflectionPrompt: { ms: 'Dari arah manakah angin membuat kincir berpusing paling stabil?', en: 'Which wind direction made your pinwheel spin most steadily?', ar: 'من أي اتجاه جعلت الرياح الطاحونة تدور بثبات أكبر؟' },
      criteria: { ms: 'Menguji dua arah angin dan menerangkan perbezaan putaran.', en: 'Compares two wind angles and describes spin difference.', ar: 'يقارن بين اتجاهين للرياح ويصف فرق الدوران.' }
    },

    // 3. Creativity & Storytelling (3)
    {
      id: 'cre-01',
      pathway: 'creativity_storytelling',
      ageBands: ['4-6', '7-9'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 25,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['sensory_calm', 'low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Use flashlight/torch safely; no hot bulbs.', values: 'Reviewed: Wholesome imagination.' },
      title: { ms: 'Wayang Bayang Nilai Murni', en: 'Shadow Puppet Moral Theatre', ar: 'مسرح ظل القيم' },
      objective: { ms: 'Mencipta watak kertas dan menyampaikan cerita bertema tolong-menolong.', en: 'Create paper puppets and perform a short story about helping others.', ar: 'صنع دمى ورقية وتقديم قصة قصيرة عن مساعدة الآخرين.' },
      safety: { ms: 'Gunakan lampu suluh telefon atau lampu LED sejuk sahaja.', en: 'Use a cool LED flashlight or phone torch only—never hot lamps.', ar: 'استخدم مصباح LED باردًا فقط ولا تقترب من المصابيح الساخنة.' },
      accessibilityNote: { ms: 'Gunakan pelekat besar pada pemegang kayu supaya mudah dipegang.', en: 'Tape puppets to thick rulers or wooden spoons for easy grip.', ar: 'ثبّت الدمى على مساطر عريضة ليسهل حملها.' },
      instructions: {
        ms: ['Lukis dan gunting dua watak ringkas daripada kadbod terpakai.', 'Lekatkan pada pensel atau sudu kayu.', 'Suluh ke dinding dalam bilik redup dan lakonkan cerita 1 minit untuk keluarga.'],
        en: ['Draw and cut two simple shapes from scrap cardboard.', 'Tape them onto pencils or wooden spoons.', 'Shine an LED torch toward a wall and perform a 1-minute story for family.'],
        ar: ['ارسم وقص شكلين بسيطين من الكرتون المستعمل.', 'ألصقهما على أقلام أو ملاعق خشبية.', 'سلّط مصباحًا نحو الجدار وقدّم قصة لمدة دقيقة للأسرة.']
      },
      reflectionPrompt: { ms: 'Apakah mesej kebaikan utama dalam cerita kamu tadi?', en: 'What was the main kindness lesson inside your story?', ar: 'ما الرسالة الأساسية للطف والخير في قصتك؟' },
      criteria: { ms: 'Menyampaikan cerita dengan permulaan, masalah dan penyelesaian baik.', en: 'Tells a story with beginning, challenge, and helpful resolution.', ar: 'يروي قصة ذات بداية ومشكلة وحل مفيد.' }
    },
    {
      id: 'cre-02',
      pathway: 'creativity_storytelling',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'either',
      supervision: 'independent',
      accessibility: ['visual_high_contrast', 'low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Rub only safe household surfaces.', values: 'Reviewed: Noticing beauty in everyday craft.' },
      title: { ms: 'Buku Tekstur Sekeliling', en: 'Texture Hunt Sketchbook', ar: 'دفتر صيد الملمس' },
      objective: { ms: 'Mengenal pasti perbezaan permukaan melalui sentuhan dan lakaran.', en: 'Notice and catalog surface textures through touch and crayon rubbings.', ar: 'التعرف على اختلاف الأسطح عبر اللمس والطباعة بالرسم.' },
      safety: { ms: 'Elakkan permukaan tajam, kotor atau peralatan elektrik.', en: 'Avoid sharp, hot, dirty, or electrical surfaces.', ar: 'تجنب الأسطح الحادة أو الساخنة أو الكهربائية.' },
      accessibilityNote: { ms: 'Aktiviti sentuhan mesra kanak-kanak berkeperluan penglihatan.', en: 'Tactile exploration works wonderfully for learners with low vision.', ar: 'الاستكشاف اللمسي مناسب جدًا لضعاف البصر.' },
      instructions: {
        ms: ['Lipat 2 helai kertas menjadi buku kecil 4 muka surat.', 'Cari 4 tekstur berbeza (contoh: kulit pokok, jubin, kain tenunan, duit syiling).', 'Gosok pensel warna dan beri satu perkataan sifat bagi setiap tekstur.'],
        en: ['Fold 2 sheets of paper into a 4-page mini booklet.', 'Find 4 safe textures (e.g. tree bark, woven mat, coin, basket).', 'Make rubbings and label each with one describing word.'],
        ar: ['اطوِ ورقتين لصنع كتيب من 4 صفحات.', 'ابحث عن 4 أسطح آمنة مختلفة (مثل لحاء شجرة، حصير، عملة، سلة).', 'اطبع ملمسها بالتلوين واكتب كلمة تصف كل ملمس.']
      },
      reflectionPrompt: { ms: 'Tekstur manakah yang paling sesuai dibuat alas kasut atau pemegang cawan? Mengapa?', en: 'Which texture would work best for a shoe grip or cup coaster? Why?', ar: 'أي ملمس يناسب نعل الحذاء أو قاعدة الكوب أكثر؟ ولماذا؟' },
      criteria: { ms: 'Menghasilkan 4 sampel tekstur dengan kata sifat deskriptif.', en: 'Creates 4 texture rubbings with descriptive vocabulary.', ar: 'ينتج 4 عينات ملمس مع وصف مناسب لكل منها.' }
    },
    {
      id: 'cre-03',
      pathway: 'creativity_storytelling',
      ageBands: ['7-9', '10-12'],
      materials: ['none'],
      duration: 15,
      environment: 'indoor',
      supervision: 'independent',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Screen-free verbal/drawing exercise.', values: 'Reviewed: Creative problem framing.' },
      title: { ms: 'Pengkisah Tiga Objek', en: 'Three-Object Storyteller', ar: 'راوي الأغراض الثلاثة' },
      objective: { ms: 'Menghubungkan tiga objek harian menjadi cerita penyelesaian masalah.', en: 'Connect three everyday household objects into a problem-solving story.', ar: 'ربط ثلاثة أغراض منزلية في قصة لحل مشكلة.' },
      safety: { ms: 'Pilih objek selamat sahaja untuk diletakkan di atas meja.', en: 'Pick only safe household items to place on the table.', ar: 'اختر أغراضًا منزلية آمنة فقط لوضعها على الطاولة.' },
      accessibilityNote: { ms: 'Boleh diceritakan secara lisan, dilukis atau ditulis ringkas.', en: 'Can be spoken aloud, drawn, or written as short notes.', ar: 'يمكن سردها شفهيًا أو رسمها أو كتابتها باختصار.' },
      instructions: {
        ms: ['Pilih 3 barang di bilik (contoh: sudu, stokin, jam loceng).', 'Bayangkan satu masalah kecil yang perlu diselesaikan watak cerita.', 'Ceritakan kepada ahli keluarga bagaimana ketiga-tiga barang itu membantu.'],
        en: ['Choose 3 safe objects (e.g. wooden spoon, sock, alarm clock).', 'Imagine a tiny problem a character needs to solve.', 'Tell a family member how all three objects help solve it.'],
        ar: ['اختر 3 أغراض آمنة (مثل ملعقة خشبية، جورب، منبه).', 'تخيّل مشكلة بسيطة يواجهها بطل القصة.', 'احكِ لأحد أفراد أسرتك كيف ساعدت الأغراض الثلاثة في حلها.']
      },
      reflectionPrompt: { ms: 'Objek manakah yang digunakan dengan cara paling luar biasa dalam ceritamu?', en: 'Which object was used in the most surprising way in your story?', ar: 'أي غرض استُخدم بأكثر طريقة مبتكرة في قصتك؟' },
      criteria: { ms: 'Menggabungkan ketiga-tiga objek dalam alur cerita yang koheren.', en: 'Integrates all three items into a coherent narrative.', ar: 'يدمج الأغراض الثلاثة في قصة مترابطة.' }
    },

    // 4. Everyday Independence (3)
    {
      id: 'ind-01',
      pathway: 'everyday_independence',
      ageBands: ['4-6', '7-9'],
      materials: ['household_clothes', 'none'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Age-appropriate tidying task.', values: 'Reviewed: Responsibility & amanah.' },
      title: { ms: 'Lipat & Padan Stokin Keluarga', en: 'Fold & Match Laundry Helper', ar: 'مساعد طي ومطابقة الملابس' },
      objective: { ms: 'Melatih kemahiran menyusun, memadankan pasangan dan melipat pakaian.', en: 'Practise sorting, matching pairs, and neatly folding clean laundry.', ar: 'التدرّب على الفرز والمطابقة والطي المنظم للملابس النظيفة.' },
      safety: { ms: 'Pastikan lantai kering dan bakul pakaian tidak terlalu berat.', en: 'Keep floor dry and do not lift heavy laundry baskets alone.', ar: 'تأكد من جفاف الأرضية ولا تحمل سلالًا ثقيلة وحدك.' },
      accessibilityNote: { ms: 'Boleh dilakukan sambil duduk di atas sofa atau tikar.', en: 'Can be done seated on a mat or sofa.', ar: 'يمكن تنفيذه جالسًا على السجادة أو الأريكة.' },
      instructions: {
        ms: ['Asingkan stokin dan tuala kecil bersih daripada bakul.', 'Padankan warna serta saiz setiap pasangan stokin.', 'Susun ikut pemilik atau letak di laci yang betul.'],
        en: ['Take clean socks and small towels from the basket.', 'Match each sock pair by size and pattern.', 'Stack neatly and place them in the right drawer or shelf.'],
        ar: ['اجمع الجوارب والمناشف الصغيرة النظيفة من السلة.', 'طابق كل زوج جوارب حسب الحجم واللون.', 'رتبها وضعها في الدرج أو الرف المناسب.']
      },
      reflectionPrompt: { ms: 'Cara susunan manakah yang memudahkan keluarga mencari stokin pagi esok?', en: 'What sorting method helps your family find socks fastest tomorrow?', ar: 'ما طريقة الترتيب التي تجعل إيجاد الجوارب أسرع غدًا؟' },
      criteria: { ms: 'Memadankan dan melipat sekurang-kurangnya 5 item dengan kemas.', en: 'Matches and folds at least 5 items neatly.', ar: 'يطابق ويطوي 5 قطع على الأقل بشكل مرتب.' }
    },
    {
      id: 'ind-02',
      pathway: 'everyday_independence',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 15,
      environment: 'indoor',
      supervision: 'independent',
      accessibility: ['visual_high_contrast', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Checklist planning task.', values: 'Reviewed: Preparedness & self-reliance.' },
      title: { ms: 'Pengurus Beg Sekolah Esok', en: 'Night-Before School Kit Organizer', ar: 'منظّم حقيبة الغد' },
      objective: { ms: 'Merancang senarai semak bergambar untuk persediaan malam sebelum sekolah.', en: 'Create a visual checklist and pack tomorrow’s bag independently.', ar: 'إنشاء قائمة مصورة وتجهيز حقيبة الغد باعتماد على النفس.' },
      safety: { ms: 'Pastikan berat beg tidak membebankan bahu.', en: 'Check that the packed bag is light enough to carry safely.', ar: 'تأكد أن الحقيبة ليست ثقيلة على الكتفين.' },
      accessibilityNote: { ms: 'Lukis ikon besar (buku, botol air, alat tulis) untuk rujukan visual pantas.', en: 'Draw bold icons (book, bottle, pencil) for clear visual cues.', ar: 'ارسم رموزًا كبيرة وواضحة لسهولة المتابعة.' },
      instructions: {
        ms: ['Semak jadual kelas atau aktiviti esok.', 'Lukis kad senarai semak kecil di atas kadbod terpakai.', 'Susun barang ke dalam beg dan semak satu demi satu.'],
        en: ['Check tomorrow’s schedule or activities.', 'Draw a small reusable checklist card on scrap cardboard.', 'Pack each item and check it off one by one.'],
        ar: ['تحقق من جدول الغد أو أنشطته.', 'ارسم بطاقة قائمة تحقق على كرتون مستعمل.', 'رتب الأغراض في الحقيبة وتأكد من كل بند.']
      },
      reflectionPrompt: { ms: 'Bagaimanakah persediaan awal malam ini membantu pagi esok lebih tenang?', en: 'How does preparing the night before make your morning calmer?', ar: 'كيف يجعل التجهيز المسائي صباحك أكثر هدوءًا؟' },
      criteria: { ms: 'Menyiapkan kad senarai semak dan mengemas beg mengikut senarai.', en: 'Completes checklist card and packs bag matching the list.', ar: 'يعد بطاقة القائمة ويجهز الحقيبة وفقها.' }
    },
    {
      id: 'ind-03',
      pathway: 'everyday_independence',
      ageBands: ['7-9', '10-12'],
      materials: ['kitchen_safe'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: No stoves, boiling water, or sharp knives.', values: 'Reviewed: Hospitality & gratitude for food.' },
      title: { ms: 'Hidangan Roti Sihat Bersama Penjaga', en: 'Safe Sandwich Prep Helper', ar: 'إعداد شطيرة صحية بأمان' },
      objective: { ms: 'Menyediakan snek ringkas yang bersih dan seimbang di bawah pengawasan.', en: 'Prepare a clean, balanced no-cook snack with adult supervision.', ar: 'تحضير وجبة خفيفة نظيفة ومتوازنة بدون نار وبإشراف بالغ.' },
      safety: { ms: 'Tiada api, air panas atau pisau tajam. Gunakan sudu atau pisau mentega tumpul dengan pengawasan.', en: 'No stove, hot water, or sharp knives. Use a blunt butter spreader with an adult.', ar: 'بدون نار أو ماء ساخن أو سكاكين حادة. استخدم أداة دهن غير حادة بإشراف بالغ.' },
      accessibilityNote: { ms: 'Penjaga boleh memotong sayur lebih awal supaya kanak-kanak menyusun.', en: 'Adult can pre-slice toppings so the child focuses on assembly.', ar: 'يمكن للبالغ تقطيع المكونات مسبقًا ليركز الطفل على الترتيب.' },
      instructions: {
        ms: ['Basuh tangan dengan sabun selama 20 saat.', 'Susun roti, timun atau telur rebus yang telah disediakan penjaga.', 'Hidangkan kepada ahli keluarga dan kemaskan meja semula.'],
        en: ['Wash hands with soap for 20 seconds.', 'Assemble bread with pre-sliced toppings prepared with your adult.', 'Serve politely to family and wipe the prep area clean.'],
        ar: ['اغسل يديك بالصابون لمدة 20 ثانية.', 'رتب الخبز مع المكونات المجهزة مسبقًا مع البالغ.', 'قدّمها بلطف لأسرتك ونظف مكان التحضير.']
      },
      reflectionPrompt: { ms: 'Apakah langkah kebersihan paling penting sebelum menyentuh makanan?', en: 'What was the most important hygiene step before handling food?', ar: 'ما أهم خطوة للنظافة قبل لمس الطعام؟' },
      criteria: { ms: 'Mengamalkan basuh tangan, penyediaan selamat dan mengemas meja.', en: 'Demonstrates handwashing, safe assembly, and cleanup.', ar: 'يُظهر غسل اليدين والتحضير الآمن والتنظيف بعدها.' }
    },

    // 5. Financial Literacy (3)
    {
      id: 'fin-01',
      pathway: 'financial_literacy',
      ageBands: ['7-9', '10-12'],
      materials: ['recyclables', 'stationery'],
      duration: 25,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['visual_high_contrast', 'low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Uses clean recycled jars/containers.', values: 'Reviewed: Moderation, saving & generosity.' },
      title: { ms: 'Tiga Balang Bijak: Simpan, Belanja, Kongsi', en: 'Three-Jar Smart Planner', ar: 'المرطبانات الثلاثة: ادخار وإنفاق ومشاركة' },
      objective: { ms: 'Membina sistem membahagi wang saku kepada simpanan, kegunaan dan sedekah.', en: 'Build a simple system to divide pocket money into Save, Spend, and Share.', ar: 'إنشاء نظام بسيط لتقسيم المصروف إلى ادخار وإنفاق ومشاركة.' },
      safety: { ms: 'Gunakan bekas plastik atau tin bebas bucu tajam.', en: 'Use clean plastic containers or safe jars without sharp edges.', ar: 'استخدم عبوات بلاستيكية نظيفة بدون حواف حادة.' },
      accessibilityNote: { ms: 'Labelkan setiap bekas dengan warna dan simbol besar.', en: 'Label each jar with distinct colors and bold symbols.', ar: 'ضع ملصقًا ملونًا وواضحًا على كل علبة.' },
      instructions: {
        ms: ['Sediakan 3 bekas terpakai bersih.', 'Labelkan: Simpan (Impian), Guna (Keperluan), dan Kongsi (Kebaikan).', 'Berbincang dengan ibu bapa cara membahagi syiling atau token latihan.'],
        en: ['Prepare 3 clean recycled containers.', 'Label them: Save (Goals), Spend (Needs), and Share (Kindness).', 'Discuss with a parent how to divide practice tokens or coins.'],
        ar: ['جهز 3 علب نظيفة معاد استخدامها.', 'اكتب عليها: ادخار، إنفاق، مشاركة.', 'ناقش مع والديك كيفية تقسيم قطع النقود أو الرموز التدريبية.']
      },
      reflectionPrompt: { ms: 'Apakah satu perkara baik yang ingin kamu capai daripada balang Simpan dan Kongsi?', en: 'What is one goal you have for your Save jar and your Share jar?', ar: 'ما الهدف الذي تضعه لعلبة الادخار وعلبة المشاركة؟' },
      criteria: { ms: 'Menerangkan perbezaan fungsi ketiga-tiga balang dengan perkataan sendiri.', en: 'Explains the purpose of all three jars in own words.', ar: 'يشرح وظيفة العلب الثلاث بكلماته الخاصة.' }
    },
    {
      id: 'fin-02',
      pathway: 'financial_literacy',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery', 'kitchen_safe'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Uses unopened pantry items only.', values: 'Reviewed: Appreciating household resources.' },
      title: { ms: 'Detektif Keperluan vs Kehendak', en: 'Needs vs Wants Sorting Game', ar: 'لعبة فرز الحاجات والرغبات' },
      objective: { ms: 'Membezakan antara keperluan asas keluarga dengan keinginan tambahan.', en: 'Distinguish essential family needs from nice-to-have wants.', ar: 'التمييز بين الحاجات الأساسية للأسرة والرغبات الإضافية.' },
      safety: { ms: 'Gunakan kad lukisan atau barang bertutup rapat di dapur.', en: 'Use drawn cards or sealed pantry items only.', ar: 'استخدم بطاقات مرسومة أو عبوات مغلقة بأمان.' },
      accessibilityNote: { ms: 'Susun dalam dua bulatan kertas besar di atas meja.', en: 'Sort onto two large labelled sheets on a tabletop.', ar: 'افرزها فوق ورقتين كبيرتين على الطاولة.' },
      instructions: {
        ms: ['Lukis 6 kad barang (contoh: beras, air bersih, mainan baharu, kasut sekolah, ais krim, ubat).', 'Asingkan kepada dua kumpulan: Keperluan dan Kehendak.', 'Bandingkan pilihan kamu bersama ibu bapa dan bincang sebabnya.'],
        en: ['Draw 6 item cards (e.g. rice, clean water, new toy, school shoes, ice cream, medicine).', 'Sort them into two piles: Needs vs Wants.', 'Compare choices with a parent and discuss why some sit in the middle.'],
        ar: ['ارسم 6 بطاقات (مثل أرز، ماء نظيف، لعبة جديدة، حذاء مدرسة، مثلجات، دواء).', 'افرزها إلى مجموعتين: حاجات ورغبات.', 'ناقش اختياراتك مع أحد الوالدين ولماذا قد تتداخل بعضها.']
      },
      reflectionPrompt: { ms: 'Adakah sesuatu barang boleh menjadi keperluan bagi seorang tetapi kehendak bagi orang lain?', en: 'Can an item be a need for one person and a want for another?', ar: 'هل يمكن أن يكون شيء ما حاجةً لشخص ورغبةً لشخص آخر؟' },
      criteria: { ms: 'Mengelas 6 item dan memberi sebab yang logik.', en: 'Categorises 6 items and gives clear reasoning.', ar: 'يصنف 6 عناصر ويقدم سببًا واضحًا.' }
    },
    {
      id: 'fin-03',
      pathway: 'financial_literacy',
      ageBands: ['10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 25,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Uses household grocery receipts or flyer numbers.', values: 'Reviewed: Thoughtful stewardship.' },
      title: { ms: 'Perancang Bajet Sarapan Keluarga', en: 'Family Breakfast Budget Planner', ar: 'مخطط ميزانية فطور الأسرة' },
      objective: { ms: 'Mengira kos ringkas hidangan sihat menggunakan bajet terhad.', en: 'Plan a simple healthy family breakfast within a pretend RM15 budget.', ar: 'تخطيط فطور عائلي صحي بميزانية افتراضية محدودة.' },
      safety: { ms: 'Gunakan senarai harga contoh bersama ibu bapa; tiada pembelian dalam talian.', en: 'Use parent-provided sample prices; no online shopping or real payments.', ar: 'استخدم أسعارًا تقريبية مع الوالدين بدون أي شراء إلكتروني.' },
      accessibilityNote: { ms: 'Gunakan pengiraan berbundar ke ringgit terdekat.', en: 'Round item prices to whole numbers for easier mental math.', ar: 'قرّب الأسعار إلى أعداد صحيحة لتسهيل الحساب.' },
      instructions: {
        ms: ['Minta ibu bapa senaraikan 5 bahan sarapan dan anggaran harga ringgit bulat.', 'Pilih gabungan makanan berkhasiat yang jumlahnya tidak melebihi bajet.', 'Kira baki yang tinggal untuk disimpan.'],
        en: ['Ask a parent to list 5 breakfast items with rounded sample prices.', 'Choose a nutritious combo that stays under the RM15 target.', 'Calculate the remaining balance saved.'],
        ar: ['اطلب من والديك كتابة 5 أصناف فطور بأسعار تقريبية.', 'اختر وجبة متوازنة لا تتجاوز الميزانية المحددة.', 'احسب المبلغ المتبقي للادخار.']
      },
      reflectionPrompt: { ms: 'Apakah pertukaran yang perlu dibuat supaya makanan kekal sihat dan jimat?', en: 'What trade-offs helped keep the meal both healthy and affordable?', ar: 'ما الخيارات التي ساعدت في بقاء الوجبة صحية واقتصادية؟' },
      criteria: { ms: 'Menjumlahkan kos dengan tepat dan mengenal pasti baki.', en: 'Totals item prices accurately and identifies savings.', ar: 'يجمع التكاليف بدقة ويحدد المبلغ المتبقي.' }
    },

    // 6. Communication & Cooperation (3)
    {
      id: 'com-01',
      pathway: 'communication_cooperation',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Family conversation only.', values: 'Reviewed: Respecting elders & listening.' },
      title: { ms: 'Wartawan Kisah Datuk & Ibu Bapa', en: 'Family History Journalist', ar: 'صحفي حكايات الأسرة' },
      objective: { ms: 'Menyoal dengan sopan, mendengar aktif dan mencatat kisah zaman kanak-kanak ahli keluarga.', en: 'Ask respectful questions and listen closely to an elder’s childhood memory.', ar: 'طرح أسئلة مهذبة والاستماع باهتمام لذكريات الطفولة لدى الكبار.' },
      safety: { ms: 'Lakukan bersama ibu bapa, datuk, nenek atau penjaga di rumah.', en: 'Conduct only with parents, grandparents, or trusted household elders.', ar: 'يُجرى فقط مع الوالدين أو الأجداد أو أفراد الأسرة الموثوقين.' },
      accessibilityNote: { ms: 'Boleh dilaksanakan melalui panggilan suara keluarga bersama penjaga.', en: 'Can be done over a supervised family phone call with grandparents.', ar: 'يمكن إجراؤه عبر مكالمة عائلية بإشراف الوالدين.' },
      instructions: {
        ms: ['Tulis atau hafal 3 soalan (contoh: permainan kegemaran, makanan dahulu, nasihat berguna).', 'Dengar jawapan tanpa mencelah.', 'Lukis satu babak daripada kisah mereka sebagai hadiah terima kasih.'],
        en: ['Prepare 3 questions (favourite childhood game, favourite food, best advice).', 'Listen attentively without interrupting.', 'Draw one scene from their story as a thank-you keepsake.'],
        ar: ['جهز 3 أسئلة (اللعبة المفضلة، الطعام المفضل، نصيحة جميلة).', 'استمع باهتمام دون مقاطعة.', 'ارسم مشهدًا من قصتهم كهدية شكر.']
      },
      reflectionPrompt: { ms: 'Apakah satu persamaan antara zaman kanak-kanak mereka dengan kamu hari ini?', en: 'What is one thing you have in common with their childhood?', ar: 'ما الشيء المشترك بين طفولتهم وطفولتك اليوم؟' },
      criteria: { ms: 'Menanyakan 3 soalan dan menceritakan semula satu fakta yang didengar.', en: 'Asks 3 questions and retells one detail accurately.', ar: 'يطرح 3 أسئلة ويعيد سرد تفصيل واحد بدقة.' }
    },
    {
      id: 'com-02',
      pathway: 'communication_cooperation',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'visual_high_contrast'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Tabletop drawing game.', values: 'Reviewed: Clear, patient communication.' },
      title: { ms: 'Cabaran Arahan Lukisan Jelas', en: 'Clear Instruction Drawing Pair', ar: 'تحدي رسم التعليمات الواضحة' },
      objective: { ms: 'Berlatih memberi arahan lisan yang jelas tanpa menunjuk dengan jari.', en: 'Practise giving clear verbal instructions while a partner draws.', ar: 'التدرّب على إعطاء تعليمات شفهية واضحة أثناء رسم الشريك.' },
      safety: { ms: 'Aktiviti berdua yang tenang di meja.', en: 'Calm seated partner activity.', ar: 'نشاط هادئ بين شخصين على الطاولة.' },
      accessibilityNote: { ms: 'Boleh diganti dengan menyusun blok jika melukis sukar.', en: 'Can substitute stacking blocks if drawing is difficult.', ar: 'يمكن استبدال الرسم بترتيب مكعبات.' },
      instructions: {
        ms: ['Lukis bentuk ringkas (contoh: rumah dengan 3 tingkap) secara rahsia.', 'Duduk membelakangi pasangan dan beri arahan langkah demi langkah.', 'Bandingkan lukisan hasil dan bertukar peranan.'],
        en: ['Secretly draw a simple shape (e.g. a house with a round window and tree).', 'Sit back-to-back with a family partner and describe how to draw it.', 'Compare both drawings and switch roles.'],
        ar: ['ارسم شكلًا بسيطًا سرًا (مثل بيت بنافذة دائرية وشجرة).', 'اجلس ظهرًا لظهر مع شريك من أسرتك واشرح له خطوات الرسم.', 'قارن الرسمين ثم تبادلا الأدوار.']
      },
      reflectionPrompt: { ms: 'Perkataan manakah (kiri, atas, besar) yang paling membantu pasanganmu?', en: 'Which direction words (top, left, size) helped your partner most?', ar: 'ما كلمات الاتجاه التي ساعدت شريكك أكثر؟' },
      criteria: { ms: 'Memberi arahan dengan tenang tanpa marah apabila lukisan berbeza.', en: 'Gives calm, clear instructions and adapts phrasing.', ar: 'يعطي تعليمات هادئة وواضحة ويعدل أسلوبه عند الحاجة.' }
    },
    {
      id: 'com-03',
      pathway: 'communication_cooperation',
      ageBands: ['4-6', '7-9'],
      materials: ['household_clothes', 'none'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Slow movement indoors away from furniture corners.', values: 'Reviewed: Teamwork.' },
      title: { ms: 'Misi Kerjasama Angkut Kain', en: 'Team Cloth Balance Carry', ar: 'مهمة التعاون بحمل القماش' },
      objective: { ms: 'Bekerjasama mengimbang objek ringan di atas tuala berdua.', en: 'Coordinate movement and communication to carry a soft toy on a towel.', ar: 'التنسيق والتواصل لحمل دمية خفيفة فوق منشفة بشكل ثنائي.' },
      safety: { ms: 'Laluan lapang tanpa halangan lantai; guna objek lembut sahaja.', en: 'Clear floor path of toys; carry only a soft item.', ar: 'أخلِ الأرضية من العوائق واحمل غرضًا ناعمًا فقط.' },
      accessibilityNote: { ms: 'Boleh dilaksanakan secara perlahan dengan jarak 2 meter.', en: 'Walk slowly over a short 2-metre path.', ar: 'امشِ ببطء لمسافة قصيرة (متران).' },
      instructions: {
        ms: ['Pegang hujung tuala kecil bersama seorang ahli keluarga.', 'Letakkan bantal kecil atau mainan lembut di tengah tuala.', 'Berjalan perlahan merentasi ruang tamu sambil berbincang arah tanpa menjatuhkannya.'],
        en: ['Hold opposite ends of a small towel with a family partner.', 'Place a soft toy or small cushion in the middle.', 'Walk slowly across the room communicating turns so it stays balanced.'],
        ar: ['أمسك طرفي منشفة صغيرة مع فرد من أسرتك.', 'ضع لعبة طرية أو وسادة صغيرة في المنتصف.', 'امشيا ببطء مع التواصل للالتفاف دون إسقاطها.']
      },
      reflectionPrompt: { ms: 'Mengapakah kita perlu bergerak mengikut rentak rakan sepasukan?', en: 'Why did matching each other’s pace help keep the item balanced?', ar: 'لماذا ساعد توافق سرعتكما على حفظ توازن الغرض؟' },
      criteria: { ms: 'Menyelesaikan laluan bersama dengan komunikasi yang baik.', en: 'Completes cooperative carry using verbal coordination.', ar: 'يكمل المسار بالتعاون والتواصل اللفظي.' }
    },

    // 7. Environmental Responsibility (3)
    {
      id: 'env-01',
      pathway: 'environmental_responsibility',
      ageBands: ['7-9', '10-12'],
      materials: ['water_cups', 'stationery'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Visual check of taps; adults fix plumbing.', values: 'Reviewed: Avoiding waste (Israf).' },
      title: { ms: 'Audit Penjimatan Air Rumah', en: 'Home Water Drip Audit', ar: 'فحص ترشيد المياه المنزلي' },
      objective: { ms: 'Memeriksa paip menitis dan mengukur jumlah air yang boleh dibazirkan.', en: 'Check taps for drips and measure how much water a slow drip wastes.', ar: 'تفقد الصنابير وقياس كمية الماء التي قد تُهدر من التقطير.' },
      safety: { ms: 'Jangan baiki paip sendiri; laporkan kebocoran kepada orang dewasa.', en: 'Do not use tools on plumbing; report any leaks to an adult.', ar: 'لا تحاول إصلاح الأنابيب بنفسك؛ أبلغ البالغين عن أي تسريب.' },
      accessibilityNote: { ms: 'Simulasi titisan boleh dibuat menggunakan paip sinki dapur yang dibuka perlahan.', en: 'Simulate a slow drip at one accessible sink for 2 minutes.', ar: 'يمكن محاكاة التقطير البطيء في مغسلة واحدة لمدة دقيقتين.' },
      instructions: {
        ms: ['Periksa semua paip di rumah bersama penjaga sama ada tertutup rapat.', 'Letakkan cawan di bawah paip yang menitis perlahan selama 2 minit.', 'Bayangkan jumlah air yang terbazir jika dibiarkan sepanjang malam.'],
        en: ['Check household taps with an adult to ensure all close tightly.', 'Place a cup under a slow-dripping tap (or simulate 1 drop/sec) for 2 minutes.', 'Estimate how many cups would waste overnight.'],
        ar: ['تفقد الصنابير مع بالغ للتأكد من إغلاقها جيدًا.', 'ضع كوبًا تحت تقطير بطيء لمدة دقيقتين.', 'قدّر عدد الأكواب التي قد تُهدر خلال ليلة كاملة.']
      },
      reflectionPrompt: { ms: 'Apakah satu tabiat mudah keluarga untuk menjimatkan air setiap hari?', en: 'What is one simple daily habit your family can use to save water?', ar: 'ما العادة اليومية البسيطة التي تساعد أسرتك على توفير الماء؟' },
      criteria: { ms: 'Merekod pemerhatian 2 minit dan mencadangkan tindakan penjimatan.', en: 'Records 2-minute measurement and proposes a saving habit.', ar: 'يسجل قياس الدقيقتين ويقترح عادة لتوفير الماء.' }
    },
    {
      id: 'env-02',
      pathway: 'environmental_responsibility',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['recyclables'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Clean dry recyclables only.', values: 'Reviewed: Caretaker of Earth (Khalifah).' },
      title: { ms: 'Tukarkan Plastik Sekali Guna', en: 'Single-Use Plastic Swap', ar: 'بديل البلاستيك أحادي الاستخدام' },
      objective: { ms: 'Mengenal pasti barang pakai buang di rumah dan mencari ganti guna semula.', en: 'Spot single-use plastics at home and pair them with reusable swaps.', ar: 'اكتشاف البلاستيك أحادي الاستخدام في المنزل واقتراح بدائل متكررة.' },
      safety: { ms: 'Kendalikan pembungkus atau botol bersih dan kering sahaja.', en: 'Handle clean, dry containers only.', ar: 'تعامل مع العبوات النظيفة والجافة فقط.' },
      accessibilityNote: { ms: 'Boleh dilakukan dengan menyemak 3 item di atas meja makan.', en: 'Can be done by reviewing 3 tabletop items.', ar: 'يمكن تنفيذه بفحص 3 أغراض على الطاولة.' },
      instructions: {
        ms: ['Cari 3 barang plastik sekali guna (contoh: beg plastik, botol air, penyedut minuman).', 'Cari pengganti yang boleh diguna berulang kali (beg kain, botol keluli, cawan).', 'Sediakan satu beg kain di pintu supaya keluarga ingat membawanya.'],
        en: ['Find 3 single-use items (e.g. plastic bag, disposable bottle, straw).', 'Match each with a reusable alternative already at home.', 'Place a reusable bag near the door so the family remembers it.'],
        ar: ['ابحث عن 3 أغراض بلاستيكية تستعمل مرة واحدة.', 'طابق كل غرض مع بديل قابل لإعادة الاستخدام في المنزل.', 'ضع حقيبة قماشية قرب الباب لتذكير الأسرة بحملها.']
      },
      reflectionPrompt: { ms: 'Mengapakah mengurangkan penggunaan lebih baik daripada sekadar membuang ke tong?', en: 'Why is reducing waste before buying even better than recycling later?', ar: 'لماذا يُعد تقليل الاستهلاك أفضل من إعادة التدوير لاحقًا؟' },
      criteria: { ms: 'Menyediakan sekurang-kurangnya 2 pengganti guna semula yang praktikal.', en: 'Identifies and stages at least 2 practical reusable swaps.', ar: 'يحدد ويجهز بديلين عمليين على الأقل.' }
    },
    {
      id: 'env-03',
      pathway: 'environmental_responsibility',
      ageBands: ['7-9', '10-12'],
      materials: ['kitchen_safe', 'recyclables'],
      duration: 20,
      environment: 'outdoor',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Adult handles fruit peels; wash hands.', values: 'Reviewed: Zero-waste cycle.' },
      title: { ms: 'Pemerhati Sisa Daun & Kulit Buah', en: 'Natural Decomposition Watcher', ar: 'مراقب تحلل بقايا النباتات' },
      objective: { ms: 'Membezakan sisa organik yang boleh terurai dengan plastik.', en: 'Compare how fruit scraps break down naturally in soil versus paper/plastic.', ar: 'مقارنة تحلل بقايا الفواكه في التربة مع الورق أو البلاستيك.' },
      safety: { ms: 'Gunakan bekas bertutup berlubang di luar rumah dengan penjaga dan basuh tangan.', en: 'Keep observation jar outdoors with an adult and wash hands thoroughly.', ar: 'ضع وعاء الملاحظة خارج المنزل بإشراف بالغ واغسل يديك جيدًا.' },
      accessibilityNote: { ms: 'Boleh diletakkan dalam pasu kecil di balkoni.', en: 'Can use a small flowerpot on a balcony or porch.', ar: 'يمكن استخدام أصيص صغير في الشرفة.' },
      instructions: {
        ms: ['Isi separuh bekas telus atau pasu kecil dengan tanah lembap.', 'Tanam sedikit kulit pisang dan secebis kertas tisu di sisi berbeza.', 'Perhatikan perubahan selepas 5 hari bersama ibu bapa.'],
        en: ['Half-fill a clear cup or small pot with damp garden soil.', 'Tuck in a tiny piece of fruit peel on one side and a scrap of plain paper on the other.', 'Check back after 5 days with a parent to observe changes.'],
        ar: ['املأ نصف كوب شفاف أو أصيص بتربة رطبة.', 'ادفن قطعة صغيرة من قشر الفاكهة في جهة وقصاصة ورق في جهة أخرى.', 'تفقدها بعد 5 أيام مع والديك لملاحظة التغير.']
      },
      reflectionPrompt: { ms: 'Mengapakah sisa kulit buah cepat berubah berbanding plastik?', en: 'Why do plant scraps return to soil while plastic stays for years?', ar: 'لماذا تعود بقايا النباتات للتربة بسرعة بينما يبقى البلاستيك سنوات؟' },
      criteria: { ms: 'Membandingkan kadar pereputan bahan organik dan menerangkan kesannya.', en: 'Compares breakdown of organic matter and explains impact.', ar: 'يقارن تحلل المواد العضوية ويشرح أثره البيئي.' }
    },

    // 8. Digital Citizenship (3)
    {
      id: 'dig-01',
      pathway: 'digital_citizenship',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_assisted',
      accessibility: ['visual_high_contrast', 'low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Promotes healthy device boundaries.', values: 'Reviewed: Balance & family connection.' },
      title: { ms: 'Piagam Meja Makan Bebas Skrin', en: 'Screen-Free Family Corner Charter', ar: 'ميثاق الجلسة العائلية بلا شاشات' },
      objective: { ms: 'Membantu keluarga menetapkan zon dan masa bebas skrin bersama-sama.', en: 'Co-design a friendly screen-free zone rule with parents and siblings.', ar: 'تصميم قاعدة ودية لمنطقة خالية من الشاشات بالتعاون مع الأسرة.' },
      safety: { ms: 'Semua peraturan dipersetujui bersama secara positif tanpa hukuman kasar.', en: 'Keep agreements positive and collaborative for the whole family.', ar: 'اجعل الاتفاق إيجابيًا وتعاونيًا للجميع.' },
      accessibilityNote: { ms: 'Gunakan lukisan simbol telefon berpalang dan meja makan.', en: 'Use clear drawn symbols so pre-readers understand too.', ar: 'استخدم رموزًا مرسومة واضحة للجميع.' },
      instructions: {
        ms: ['Berbincang dengan keluarga: waktu manakah paling seronok tanpa skrin?', 'Lukis poster kecil "Zon Semula Jadi & Bual Mesra" pada kadbod.', 'Semua ahli keluarga menurunkan tanda tangan atau cap jari setuju.'],
        en: ['Discuss as a family: which daily moment is best kept screen-free?', 'Draw a small "Talk & Play Zone" sign on scrap paper.', 'Have every family member sign or add a thumbprint to agree.'],
        ar: ['ناقش مع الأسرة: ما أفضل وقت يومي ليكون بلا شاشات؟', 'ارسم لافتة صغيرة لـ "منطقة الحديث واللعب".', 'يوقّع جميع أفراد الأسرة تعبيرًا عن الاتفاق.']
      },
      reflectionPrompt: { ms: 'Apakah aktiviti paling seronok dibuat bersama apabila telefon diletakkan ke tepi?', en: 'What fun thing happened when everyone put devices away?', ar: 'ما النشاط الممتع الذي قمتم به عند وضع الأجهزة جانبًا؟' },
      criteria: { ms: 'Menghasilkan piagam bersama dan mencuba sekurang-kurangnya satu sesi bebas skrin.', en: 'Creates shared charter and completes one screen-free session.', ar: 'ينشئ الميثاق ويطبق جلسة واحدة بلا شاشات.' }
    },
    {
      id: 'dig-02',
      pathway: 'digital_citizenship',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Offline paper scenarios; no real messaging.', values: 'Reviewed: Kind speech & verifying before sharing.' },
      title: { ms: 'Penapis Kata Baik Sebelum Kongsi', en: 'Think Before You Share Card Test', ar: 'اختبار الكلمة الطيبة قبل المشاركة' },
      objective: { ms: 'Belajar menapis mesej menggunakan 3 soalan: Benar? Baik? Perlu?', en: 'Practise filtering messages offline using 3 checks: True? Kind? Helpful?', ar: 'التدرّب ورقيًا على فحص الرسائل: هل هي صادقة؟ لطيفة؟ مفيدة؟' },
      safety: { ms: 'Gunakan contoh bertulis di atas kertas sahaja; tiada sembang dalam talian.', en: 'Practise with parent-written paper examples only—no live messaging.', ar: 'تدرّب على أمثلة ورقية فقط بدون محادثات عبر الإنترنت.' },
      accessibilityNote: { ms: 'Gunakan 3 kad lampu isyarat (Hijau/Kuning/Merah).', en: 'Use green and yellow paper cards to vote on each example.', ar: 'استخدم بطاقات ملونة للتصويت على كل مثال.' },
      instructions: {
        ms: ['Tulis 3 kad peraturan: 1. Adakah ia benar? 2. Adakah ia sopan? 3. Adakah ia menjaga privasi?', 'Minta ibu bapa baca 3 contoh ayat rekaan.', 'Angkat kad dan jelaskan sama ada ayat itu patut dikongsi atau tidak.'],
        en: ['Make 3 check cards: Is it true? Is it kind? Is it private/safe?', 'Ask a parent to read 3 pretend message examples.', 'Decide together whether to share, rewrite kindly, or keep private.'],
        ar: ['اصنع 3 بطاقات فحص: هل هي صادقة؟ لطيفة؟ تحفظ الخصوصية؟', 'اطلب من أحد الوالدين قراءة 3 أمثلة رسائل تخيلية.', 'قررا معًا هل تُنشر أم تُعدّل بلطف أم تُحفظ خاصة.']
      },
      reflectionPrompt: { ms: 'Mengapakah gambar atau alamat rumah tidak patut dikongsi kepada orang tidak dikenali?', en: 'Why should home addresses and personal photos never be shared publicly?', ar: 'لماذا لا ينبغي مشاركة عنوان المنزل أو الصور الخاصة علنًا؟' },
      criteria: { ms: 'Mengenal pasti contoh mesej selamat vs tidak sopan atau berisiko.', en: 'Distinguishes safe, respectful messages from risky ones.', ar: 'يميز الرسائل الآمنة والمحترمة عن غير الآمنة.' }
    },
    {
      id: 'dig-03',
      pathway: 'digital_citizenship',
      ageBands: ['10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Offline media literacy with parent.', values: 'Reviewed: Truthfulness (Tabayyun / Verify).' },
      title: { ms: 'Detektif Fakta vs Tekaan', en: 'Fact vs Guess Poster Check', ar: 'فحص الحقيقة مقابل التخمين' },
      objective: { ms: 'Membezakan fakta yang boleh disahkan dengan dakwaan melampau atau tekaan.', en: 'Tell the difference between verifiable facts and exaggerated guesses.', ar: 'التمييز بين الحقائق القابلة للتحقق والادعاءات المبالغ فيها.' },
      safety: { ms: 'Gunakan keratan majalah atau contoh bercetak yang dipilih ibu bapa.', en: 'Use parent-selected printed flyers or magazine pages.', ar: 'استخدم مطبوعات أو مجلات يختارها الوالدان.' },
      accessibilityNote: { ms: 'Fokus pada 2 tajuk ringkas bercetak besar.', en: 'Focus on 2 large-print sample headlines.', ar: 'ركّز على عنوانين كبيرين واضحين.' },
      instructions: {
        ms: ['Lihat 2 poster iklan atau keratan berita kanak-kanak bersama ibu bapa.', 'Tandakan bahagian mana yang merupakan fakta (contoh: saiz, tarikh) dan mana yang hanya pujukan.', 'Tanya: Bagaimana kita boleh menyemak kebenarannya?'],
        en: ['Read 2 printed flyers or kid-magazine claims with an adult.', 'Underline verifiable facts (dates, measurements) vs persuasive slogans.', 'Discuss how to check trusted sources before believing a claim.'],
        ar: ['اقرأ إعلانين أو خبرين مطبوعين مع شخص بالغ.', 'ضع خطًا تحت الحقائق القابلة للتحقق مقابل عبارات الجذب.', 'ناقشا كيفية التحقق من المصادر الموثوقة قبل التصديق.']
      },
      reflectionPrompt: { ms: 'Apakah tanda bahawa sesuatu berita perlu disemak dahulu sebelum dipercayai?', en: 'What clues tell you a claim should be checked before believing it?', ar: 'ما العلامات التي تدل على ضرورة التحقق من الخبر قبل تصديقه؟' },
      criteria: { ms: 'Membezakan sekurang-kurangnya 2 fakta daripada slogan iklan.', en: 'Separates at least 2 facts from persuasive slogans.', ar: 'يفصل حقيقتين على الأقل عن العبارات الدعائية.' }
    },

    // 9. Community Participation (3)
    {
      id: 'cmm-01',
      pathway: 'community_participation',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'stationery'],
      duration: 20,
      environment: 'either',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Adult delivers or supervises greeting.', values: 'Reviewed: Gratitude to community workers.' },
      title: { ms: 'Kad Terima Kasih Pekerja Komuniti', en: 'Community Helper Thank-You Card', ar: 'بطاقة شكر لعامل في المجتمع' },
      objective: { ms: 'Menghargai jasa pengawal keselamatan, pembersih atau jiran melalui kad buatan tangan.', en: 'Show gratitude to a guard, cleaner, librarian, or neighbour with a handmade card.', ar: 'تقدير جهود الحارس أو عامل النظافة أو الجار ببطاقة يدوية.' },
      safety: { ms: 'Sentiasa ditemani orang dewasa ketika menyerahkan kad; jangan kongsi nombor telefon peribadi.', en: 'Deliver only while accompanied by an adult; never include personal contact details.', ar: 'سلّم البطاقة برفقة شخص بالغ فقط، ولا تكتب أي بيانات تواصل شخصية.' },
      accessibilityNote: { ms: 'Boleh melukis atau mengecop bentuk daun pada kad.', en: 'Children can draw, stamp shapes, or dictate a message to an adult.', ar: 'يمكن الرسم أو إملاء رسالة يكتبها البالغ.' },
      instructions: {
        ms: ['Lipat sekeping kertas keras menjadi kad ucapan.', 'Lukis dan tulis ucapan terima kasih yang ikhlas (nama depan sahaja atau "Jiran").', 'Serahkan bersama ibu bapa sambil senyum dan memberi salam.'],
        en: ['Fold scrap cardstock into a greeting card.', 'Draw and write a warm thank-you message (first name or "Your Neighbour" only).', 'Hand it over together with a parent and a friendly greeting.'],
        ar: ['اطوِ ورقة مقواة لصنع بطاقة شكر.', 'ارسم واكتب رسالة امتنان لطيفة دون تفاصيل شخصية.', 'قدّمها برفقة والديك مع تحية وابتسامة.']
      },
      reflectionPrompt: { ms: 'Bagaimana reaksi orang itu dan bagaimana perasaanmu selepas menghargai jasanya?', en: 'How did they react, and how did showing gratitude make you feel?', ar: 'كيف كانت ردة فعله، وبماذا شعرت بعد تقديم الشكر؟' },
      criteria: { ms: 'Menyiapkan kad dan menyerahkannya dengan bimbingan orang dewasa.', en: 'Completes card and delivers with adult supervision.', ar: 'ينجز البطاقة ويسلمها بإشراف شخص بالغ.' }
    },
    {
      id: 'cmm-02',
      pathway: 'community_participation',
      ageBands: ['7-9', '10-12'],
      materials: ['recyclables'],
      duration: 25,
      environment: 'outdoor',
      supervision: 'adult_assisted',
      accessibility: ['sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Adult handles tongs/gloves; avoid sharp/medical litter.', values: 'Reviewed: Shared public care.' },
      title: { ms: 'Jalan Kaki Prihatin Taman', en: 'Supervised Neighbourhood Clean Walk', ar: 'جولة عناية بالحي بإشراف الأهل' },
      objective: { ms: 'Menjaga kebersihan kawasan taman atau halaman bersama ibu bapa dengan selamat.', en: 'Care for a shared yard or park corner safely alongside an adult.', ar: 'العناية بنظافة الفناء أو زاوية الحديقة بأمان برفقة الأسرة.' },
      safety: { ms: 'Wajib bersama orang dewasa. Guna penyepit atau sarung tangan; JANGAN sentuh kaca, jarum atau sisa berbahaya.', en: 'Adult must accompany and inspect items first. Wear gloves/tongs; NEVER touch glass, sharp metal, or medical waste.', ar: 'بإشراف بالغ دائمًا. استخدم قفازات أو ملقطًا ولا تلمس الزجاج أو المعادن الحادة أبدًا.' },
      accessibilityNote: { ms: 'Boleh memilih tugas pemerhati/mengira sampah plastik dari laluan berkerusi roda.', en: 'Can act as spotter while an adult collects safe dry litter.', ar: 'يمكن المشاركة بتحديد أماكن النفايات الآمنة ليجمعها البالغ.' },
      instructions: {
        ms: ['Pakai sarung tangan atau bawa penyepit serta beg plastik guna semula.', 'Berjalan 10 minit di halaman atau taman dengan pengawasan ketat penjaga.', 'Kutip kertas/botol plastik kering sahaja, kemudian basuh tangan bersih.'],
        en: ['Bring gloves or tongs and a reusable bag with your parent.', 'Walk a safe path for 10 minutes under close adult supervision.', 'Collect only safe dry paper/plastic wrappers, dispose properly, and wash hands.'],
        ar: ['احمل قفازات أو ملقطًا وكيسًا برفقة والديك.', 'امشِ في مسار آمن لمدة 10 دقائق بإشراف مباشر.', 'اجمع الأوراق والأغلفة البلاستيكية الجافة فقط ثم اغسل يديك جيدًا.']
      },
      reflectionPrompt: { ms: 'Apakah barang paling banyak ditemui dan bagaimana kita boleh mengelakkannya?', en: 'What litter appeared most often, and how could people prevent it?', ar: 'ما أكثر المخلفات التي رأيتها، وكيف يمكن تجنب رميها؟' },
      criteria: { ms: 'Mengamalkan peraturan keselamatan dan menjaga kebersihan ruang bersama.', en: 'Follows safety rules while improving a shared space.', ar: 'يلتزم بقواعد السلامة أثناء تنظيف المكان العام.' }
    },
    {
      id: 'cmm-03',
      pathway: 'community_participation',
      ageBands: ['7-9', '10-12'],
      materials: ['paper_cardboard', 'recyclables', 'stationery'],
      duration: 30,
      environment: 'indoor',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Parent approves items before sharing.', values: 'Reviewed: Generosity & literacy.' },
      title: { ms: 'Sudut Kongsi Buku Keluarga', en: 'Shared Mini Book Exchange Box', ar: 'صندوق تبادل الكتب الصغير' },
      objective: { ms: 'Mengumpul dan menyusun buku cerita bersih untuk dipinjam sepupu atau jiran.', en: 'Curate clean storybooks to lend to cousins, friends, or neighbours.', ar: 'اختيار وترتيب قصص نظيفة لإعارتها للأقارب أو الجيران.' },
      safety: { ms: 'Ibu bapa menyemak buku dan mengurus penyerahan kepada keluarga kenalan.', en: 'Parents approve books and arrange lending with known families.', ar: 'يراجع الوالدان الكتب وينظمان الإعارة مع العائلات المعروفة.' },
      accessibilityNote: { ms: 'Gunakan kotak rendah yang mudah dicapai.', en: 'Use a low sturdy box for easy access.', ar: 'استخدم صندوقًا منخفضًا يسهل الوصول إليه.' },
      instructions: {
        ms: ['Pilih 3 hingga 5 buku yang sudah habis dibaca dalam keadaan baik.', 'Hias kotak kadbod sebagai "Kotak Pinjam Buku".', 'Jemput sepupu atau rakan keluarga meminjam satu buku dengan izin penjaga.'],
        en: ['Choose 3–5 clean books you have finished reading (with parent permission).', 'Decorate a recycled box as a "Mini Lending Library".', 'Invite a cousin or family friend to borrow a book through your parent.'],
        ar: ['اختر 3–5 كتب نظيفة أنهيت قراءتها بموافقة والديك.', 'زيّن صندوقًا كرتونيًا ليكون "مكتبة إعارة صغيرة".', 'ادعُ أحد الأقارب لاستعارة كتاب بالتنسيق مع والديك.']
      },
      reflectionPrompt: { ms: 'Mengapakah berkongsi buku lebih baik daripada membiarkannya berhabuk di rak?', en: 'Why is sharing a finished book better than leaving it unused on a shelf?', ar: 'لماذا يُعد تبادل الكتب أفضل من تركها دون قراءة؟' },
      criteria: { ms: 'Menyusun buku kemas dengan rekod peminjam ringkas.', en: 'Curates clean books with a simple lending note.', ar: 'يرتب الكتب مع سجل إعارة بسيط.' }
    },

    // 10. Akhlaq in Action (3)
    {
      id: 'akh-01',
      pathway: 'akhlaq_action',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['water_cups', 'none'],
      duration: 15,
      environment: 'either',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Uses small watering cup.', values: 'Reviewed (Akhlaq): Rahmah & stewardship of living things; no guilt scoring.' },
      title: { ms: 'Penjaga Amanah Pokok Rumah', en: 'Amanah Plant Caretaker', ar: 'أمانة العناية بالنبات' },
      objective: { ms: 'Menyemai rasa ihsan dan tanggungjawab terhadap tumbuhan hidup tanpa paksaan.', en: 'Practise gentle care and consistency with a living household plant.', ar: 'ممارسة الرفق والمسؤولية في رعاية نبات منزلي.' },
      safety: { ms: 'Gunakan cawan kecil air dan elak menyiram berhampiran soket elektrik.', en: 'Use a small cup of water and keep away from power outlets.', ar: 'استخدم كوب ماء صغيرًا وابتعد عن مقابس الكهرباء.' },
      accessibilityNote: { ms: 'Pilih pokok pasu kecil di atas meja yang mudah disentuh.', en: 'Choose a small tabletop pot within comfortable reach.', ar: 'اختر أصيصًا صغيرًا على الطاولة يسهل الوصول إليه.' },
      instructions: {
        ms: ['Pilih satu pokok di rumah sebagai tanggungjawab kasih sayang kamu minggu ini.', 'Sentuh tanah dahulu: jika kering, siram sedikit air; jika masih lembap, tunggu.', 'Perhatikan daun baharu dan bersyukur atas nikmat alam.'],
        en: ['Choose one home plant to care for gently this week.', 'Check the soil with a finger first: water lightly only if dry.', 'Notice new leaves and reflect on caring for living things.'],
        ar: ['اختر نباتًا منزليًا للعناية به بلطف هذا الأسبوع.', 'افحص رطوبة التربة بأصبعك أولًا: اسقِ قليلًا فقط إذا كانت جافة.', 'لاحظ الأوراق الجديدة وتأمل في رعاية الكائنات الحية.']
      },
      reflectionPrompt: { ms: 'Mengapakah pokok memerlukan kadar air yang tepat—bukan terlalu sedikit dan bukan berlebihan?', en: 'Why does caring well mean checking what the plant truly needs rather than guessing?', ar: 'لماذا تعني الرعاية الصادقة تفقد حاجة النبات الفعلية دون إفراط أو تفريط؟' },
      criteria: { ms: 'Memeriksa keadaan tanah sebelum menyiram secara bertanggungjawab.', en: 'Checks soil moisture before watering thoughtfully.', ar: 'يفحص التربة قبل السقي بوعي ومسؤولية.' }
    },
    {
      id: 'akh-02',
      pathway: 'akhlaq_action',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['paper_cardboard', 'household_clothes'],
      duration: 20,
      environment: 'indoor',
      supervision: 'adult_assisted',
      accessibility: ['low_mobility'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Parent approves donated items.', values: 'Reviewed (Akhlaq): Generosity (Infaq/Sadaqah) with quality items.' },
      title: { ms: 'Kotak Hadiah Berkualiti (Sadaqah)', en: 'Quality Sharing Box (Sadaqah)', ar: 'صندوق المشاركة بالجميل' },
      objective: { ms: 'Memilih barang atau mainan yang masih elok untuk dikongsi dengan gembira.', en: 'Select clean, good-condition toys or clothes to share with others.', ar: 'اختيار ألعاب أو ملابس نظيفة وجيدة لمشاركتها بسرور.' },
      safety: { ms: 'Sentiasa periksa dan bersetuju bersama ibu bapa sebelum mengasingkan barang.', en: 'Always review and agree with parents before giving items away.', ar: 'راجع دائمًا مع والديك واتفق معهما قبل فرز أي غرض.' },
      accessibilityNote: { ms: 'Pilih 2 barang sahaja supaya tidak terasa membebankan.', en: 'Start with just 1 or 2 meaningful items.', ar: 'ابدأ بغرض أو غرضين فقط.' },
      instructions: {
        ms: ['Pilih 2 mainan atau pakaian bersih yang sudah tidak muat tetapi masih cantik.', 'Pastikan tiada bahagian rosak kerana kita ingin memberi yang terbaik.', 'Serahkan kepada ibu bapa untuk disampaikan kepada pusat komuniti atau saudara.'],
        en: ['Choose 1–2 clean toys or clothes you outgrew that are still in great condition.', 'Check they are clean and intact—giving our best brings joy to others.', 'Pass the box to parents to deliver to relatives or a community centre.'],
        ar: ['اختر غرضًا أو غرضين نظيفين بحالة ممتازة لم تعد تستخدمهما.', 'تأكد من نظافتهما وسلامتهما لنقدم للآخرين ما نحب.', 'سلّم الصندوق لوالديك لإيصاله للأقارب أو لجهة خيرية.']
      },
      reflectionPrompt: { ms: 'Mengapakah kita memilih barang yang masih elok apabila mahu berkongsi?', en: 'Why is sharing things that are still nice and clean more thoughtful than giving broken ones?', ar: 'لماذا يُعد إهداء الأشياء الجيدة والنظيفة أجمل من إهداء التالف؟' },
      criteria: { ms: 'Memilih barang bersih berkualiti tanpa rasa terpaksa.', en: 'Selects clean quality items willingly.', ar: 'يختار أغراضًا نظيفة وجيدة بطيب خاطر.' }
    },
    {
      id: 'akh-03',
      pathway: 'akhlaq_action',
      ageBands: ['4-6', '7-9', '10-12'],
      materials: ['none'],
      duration: 15,
      environment: 'indoor',
      supervision: 'adult_nearby',
      accessibility: ['low_mobility', 'sensory_calm', 'visual_high_contrast'],
      familyFriendly: true,
      reviewStatus: { safety: 'Reviewed: Gentle interpersonal habit.', values: 'Reviewed (Akhlaq): Adab, greetings & gratitude without shame scoring.' },
      title: { ms: 'Salam, Senyum & Doa Kebaikan', en: 'Warm Greeting & Thankfulness Practice', ar: 'ممارسة السلام والامتنان' },
      objective: { ms: 'Menghidupkan adab menyapa dengan lembut dan mendoakan kebaikan ahli keluarga.', en: 'Practise warm greetings, respectful listening, and expressing thankfulness at home.', ar: 'التدرّب على التحية الطيبة والإنصات باحترام والتعبير عن الشكر في المنزل.' },
      safety: { ms: 'Tiada tekanan atau markah; dilakukan dengan suasana kasih sayang.', en: 'Zero pressure or scoring—practised gently in a warm family atmosphere.', ar: 'دون أي ضغط أو درجات، بل في جو أسري دافئ.' },
      accessibilityNote: { ms: 'Boleh disampaikan melalui kata-kata, isyarat tangan lembut atau kad lukisan.', en: 'Greetings can be spoken, signed, or shared with a warm smile and card.', ar: 'يمكن تقديم التحية بالكلام أو بالإشارة أو ببطاقة مبتسمة.' },
      instructions: {
        ms: ['Mulakan hari atau waktu makan dengan memberi salam dan senyuman kepada keluarga.', 'Ucapkan "Terima kasih" apabila seseorang menyediakan sesuatu untukmu.', 'Sebutkan satu perkara baik yang kamu syukuri hari ini sebelum tidur.'],
        en: ['Greet family members warmly with a smile at breakfast or dinner.', 'Say thank you specifically for one helpful thing someone did today.', 'Share one thing you feel thankful for before bedtime.'],
        ar: ['حيِّ أفراد أسرتك بابتسامة دافئة عند الاجتماع.', 'اشكر شخصًا على عمل محدد ساعدك فيه اليوم.', 'اذكر نعمة واحدة تشعر بالامتنان لها قبل النوم.']
      },
      reflectionPrompt: { ms: 'Bagaimana suasana di rumah apabila kita mendahului dengan kata-kata lembut?', en: 'How did the mood at home feel when you started with gentle, thankful words?', ar: 'كيف شعر الجميع في البيت عندما بدأت بكلمات لطيفة وشاكرة؟' },
      criteria: { ms: 'Menerangkan perasaan sendiri dan orang lain selepas beradab mulia.', en: 'Reflects on own and others’ feelings after practising kindness.', ar: 'يتأمل في مشاعره ومشاعر الآخرين بعد ممارسة اللطف.' }
    }
  ];

  // Verified institutional / venue sample mission packs (static, zero tracking, zero unapproved partner logos)
  const PARTNER_PACKS = [
    {
      code: 'PACK-SCHOOL-STEM',
      orgType: { ms: 'Sekolah & Kelab Sains', en: 'Schools & Science Clubs', ar: 'المدارس ونوادي العلوم' },
      title: { ms: 'Pek Makmal Mini Kelas', en: 'Classroom Mini-Maker Pack', ar: 'حقيبة المختبر الصفي الصغير' },
      description: { ms: 'Misi penyiasatan bahan ringan yang sesuai untuk aktiviti berkumpulan murid.', en: 'Safe tabletop investigation missions suitable for supervised student groups.', ar: 'مهام استكشافية آمنة تناسب مجموعات الطلاب بإشراف المعلم.' },
      missionIds: ['sci-01', 'inv-01', 'inv-03', 'com-02'],
      verifiedLabel: { ms: 'Templat Semakan Kurikulum TGPU', en: 'TGPU Curriculum-Reviewed Template', ar: 'قالب مراجع تربويًا من TGPU' }
    },
    {
      code: 'PACK-MOSQUE-AKHLAQ',
      orgType: { ms: 'Masjid & Komuniti Keluarga', en: 'Mosques & Family Centres', ar: 'المساجد ومراكز الأسرة' },
      title: { ms: 'Pek Keluarga & Akhlak Hujung Minggu', en: 'Weekend Family & Akhlaq Pack', ar: 'حقيبة الأسرة والأخلاق الأسبوعية' },
      description: { ms: 'Aktiviti merentas generasi bersama ibu bapa, anak dan datuk nenek.', en: 'Intergenerational missions connecting children, parents, and grandparents.', ar: 'أنشطة عائلية تجمع الأبناء والآباء والأجداد.' },
      missionIds: ['akh-01', 'akh-02', 'akh-03', 'com-01', 'cmm-01'],
      verifiedLabel: { ms: 'Disemak untuk Nilai & Keselamatan Keluarga', en: 'Reviewed for Family Values & Safety', ar: 'مراجع للقيم والسلامة الأسرية' }
    },
    {
      code: 'PACK-LIBRARY-STORY',
      orgType: { ms: 'Perpustakaan & Pusat Komuniti', en: 'Libraries & Community Hubs', ar: 'المكتبات والمراكز المجتمعية' },
      title: { ms: 'Pek Cerita, Alam & Kewangan Bijak', en: 'Stories, Nature & Smart Habits Pack', ar: 'حقيبة القصة والطبيعة والوعي' },
      description: { ms: 'Gabungan aktiviti membaca, bercerita, penjagaan alam dan perkongsian buku.', en: 'Blends storytelling, nature observation, and community book sharing.', ar: 'يجمع بين السرد وملاحظة الطبيعة ومشاركة الكتب.' },
      missionIds: ['cre-01', 'cre-03', 'cmm-03', 'fin-02', 'dig-02'],
      verifiedLabel: { ms: 'Mod QR Tanpa Penjejakan Lokasi', en: 'Zero-Tracking QR Mission Pack', ar: 'حقيبة رموز سريعة دون تتبع للموقع' }
    }
  ];

  // Deterministic context-aware recommendation engine
  function recommendMissions(ctx) {
    const ageBand = ctx.ageBand || '7-9';
    const pathway = ctx.pathway || 'all';
    const maxTime = Number(ctx.maxTime) || 30;
    const environment = ctx.environment || 'any';
    const supervision = ctx.supervision || 'adult_nearby';
    const accessibility = ctx.accessibility || 'none';
    const ownedMaterials = Array.isArray(ctx.materials) ? ctx.materials : [];
    const completedIds = new Set(Array.isArray(ctx.completedIds) ? ctx.completedIds : []);

    const supOrder = { independent: 1, adult_nearby: 2, adult_assisted: 3 };
    const maxSup = supOrder[supervision] || 3;

    const scored = MISSIONS.map((m) => {
      let score = 0;
      // Age match
      if (m.ageBands.includes(ageBand)) score += 35;
      else return { mission: m, score: -1 }; // hard age suitability filter

      // Supervision ceiling
      const mSup = supOrder[m.supervision] || 2;
      if (mSup > maxSup) return { mission: m, score: -1 };

      // Duration match
      if (m.duration <= maxTime) score += 20;
      else if (m.duration <= maxTime + 10) score += 5;
      else return { mission: m, score: -1 };

      // Environment match
      if (environment !== 'any') {
        if (m.environment === environment || m.environment === 'either') score += 18;
        else return { mission: m, score: -1 };
      }

      // Pathway preference
      if (pathway === 'all' || m.pathway === pathway) score += 25;

      // Accessibility boost
      if (accessibility !== 'none' && m.accessibility.includes(accessibility)) score += 18;

      // Materials availability check
      if (ownedMaterials.length > 0) {
        const hasAll = m.materials.every((mat) => mat === 'none' || ownedMaterials.includes(mat));
        if (hasAll) score += 20;
        else if (m.materials.some((mat) => ownedMaterials.includes(mat))) score += 5;
        else score -= 12;
      }

      // Encourage fresh uncompleted missions first
      if (!completedIds.has(m.id)) score += 15;
      else score -= 5;

      return { mission: m, score };
    })
      .filter((entry) => entry.score >= 0)
      .sort((a, b) => b.score - a.score);

    return scored.map((entry) => entry.mission);
  }

  window.KK_REALWORLD_DATA = {
    PATHWAYS,
    MATERIAL_TAGS,
    MISSIONS,
    PARTNER_PACKS,
    recommendMissions
  };
})();
