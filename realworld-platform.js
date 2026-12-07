(() => {
  'use strict';

  const DATA = window.KK_REALWORLD_DATA;
  if (!DATA) return;

  const STORAGE_KEY = 'kk_realworld_v1';
  const SOUND_KEY = 'kkSoundMuted';

  const UI = {
    ms: {
      kicker: 'KHALIFAH KECIL — REALWORLD',
      headline: 'Belajar. Buat. Refleksi. Berkembang.',
      sub: 'Kitaran pembelajaran dunia sebenar: teroka misi selamat, cuba jauh dari skrin, renung penemuan dan rekod kemahiran dalam Pasport.',
      soundOn: '🔊 Bunyi: Hidup',
      soundOff: '🔇 Bunyi: Senyap',
      testChime: '♪ Uji Bunyi',
      childMode: '🧒 Mod Anak',
      adultMode: '👨‍👩‍👧 Mod Ibu Bapa / Penjaga',
      tabMissions: '🧭 Misi RealWorld (30)',
      tabInventor: '🛠️ Makmal Pencipta Kecil',
      tabPassport: '📘 Pasport Kemahiran Hidup',
      tabFamily: '🏡 Keluarga, Rakan & Privasi',
      cycle: [
        ['1. Teroka (Discover)', 'Pilih misi sesuai umur, bahan rumah dan masa.'],
        ['2. Buat (Do)', 'Letakkan skrin ke tepi dan cuba di dunia sebenar.'],
        ['3. Refleksi (Reflect)', 'Ceritakan pemerhatian, kejutan dan pembelajaran.'],
        ['4. Berkembang (Grow)', 'Rekod tahap kemahiran & terima maklum balas penjaga.']
      ],
      ageLabel: 'Julat Umur',
      pathwayLabel: 'Laluan Pembelajaran',
      allPathways: 'Semua 10 Laluan',
      timeLabel: 'Masa Tersedia',
      envLabel: 'Persekitaran',
      envAny: 'Mana-mana',
      envIndoor: 'Dalam Rumah',
      envOutdoor: 'Luar Rumah',
      supLabel: 'Pengawasan Dewasa',
      supInd: 'Boleh sendiri',
      supNear: 'Dewasa berdekatan',
      supAssist: 'Dibantu dewasa',
      accLabel: 'Keperluan Aksesibiliti',
      accNone: 'Tiada keperluan khusus',
      accMob: 'Mesra duduk / pergerakan terhad',
      accVis: 'Kontras visual jelas',
      accSens: 'Suasana tenang / sensori ringan',
      matLabel: 'Bahan Rumah Yang Ada (pilihan):',
      matchedCount: 'misi sepadan ditemui',
      startMission: 'Mulakan Misi →',
      completedBadge: 'Direkod dalam Pasport',
      printCard: '🖨️ Cetak Kad Aktiviti',
      backList: '← Kembali ke Senarai Misi',
      safetyHead: 'Semakan Keselamatan & Semakan Kandungan:',
      accHead: 'Alternatif Inklusif:',
      materialsHead: 'Bahan Diperlukan:',
      doHead: 'Masa Untuk Dunia Sebenar (Jauh Dari Skrin)',
      doNote: 'Letakkan peranti di meja. Ikut langkah di bawah dengan selamat.',
      doneOffline: 'Saya Sudah Selesai Mencuba →',
      reflectHead: 'Refleksi Penemuan Kamu',
      outcomeLabel: 'Bagaimana percubaan kamu tadi?',
      outcomes: ['Berjaya dengan baik', 'Berjaya sebahagian', 'Masih mencuba & belajar'],
      reflectPh: 'Apa yang kamu perhatikan atau pelajari?',
      toGrow: 'Teruskan ke Rekod Pasport →',
      growHead: 'Rekod Pasport & Maklum Balas',
      stageLabel: 'Tahap Kemahiran (Penilaian Kendiri Anak):',
      stages: [
        ['introduced', 'Diperkenalkan (Baru mencuba)'],
        ['practised_with_help', 'Dilatih dengan bimbingan'],
        ['demonstrated_independently', 'Ditunjukkan secara berdikari']
      ],
      adultObsHint: 'Orang dewasa boleh mengesahkan pemerhatian sebenar dan menulis ulasan membina di tab Keluarga/Penjaga.',
      savePassport: 'Simpan dalam Pasport 🌟',
      needReflect: 'Sila tulis sedikit pemerhatian atau refleksi kamu dahulu.',
      shareBtn: 'Kongsi Ringkasan Pasport',
      shareCopied: 'Ringkasan kemajuan telah disalin untuk dikongsi bersama keluarga.',
      shareDone: 'Ringkasan kemajuan berjaya dikongsi.',
      shareFail: 'Tidak dapat menyalin secara automatik. Cuba lagi.',
      inventorTitle: 'Makmal Pencipta Kecil (Portfolio Peribadi)',
      inventorDesc: 'Kenal pasti masalah harian, fikir 3 idea, lakar rekaan di bawah dan rekod ujian tanpa dakwaan paten atau pengiktirafan profesional.',
      probLabel: 'Masalah harian yang ditemui:',
      ideasLabel: '3 Idea penyelesaian:',
      sketchLabel: 'Pad Lakaran Idea (Lukis dengan jari atau tetikus):',
      clearSketch: 'Padam Lakaran',
      photoLabel: 'Foto prototaip objek sahaja (pilihan, diluluskan ibu bapa — elak gambar wajah kanak-kanak):',
      improveLabel: 'Apa yang dibaiki selepas ujian:',
      saveInvention: 'Simpan Ciptaan Peribadi',
      savedInventions: 'Portfolio Rekaan Tersimpan',
      noInventions: 'Belum ada ciptaan disimpan untuk profil ini.',
      passportTitle: 'Pasport Kemahiran Hidup',
      passportDesc: 'Rekod peribadi perkembangan kemahiran — tiada pemarkahan ibadah atau kedudukan awam antara kanak-kanak.',
      selfReported: 'Laporan Kendiri Anak',
      adultObserved: 'Pemerhatian Dewasa',
      weeklySummary: 'Ringkasan Mingguan Keluarga',
      noRecords: 'Belum ada misi RealWorld selesai. Pilih satu misi untuk bermula!',
      adultGateTitle: 'Pengesahan Penjaga Diperlukan',
      adultGatePrompt: 'Untuk mengurus profil berbilang anak, pemerhatian dewasa atau pemadaman data, jawab soalan ringkas: Berapakah 7 × 4?',
      unlockAdult: 'Buka Mod Penjaga',
      wrongGate: 'Jawapan belum tepat. Cuba lagi (7 × 4).',
      profilesTitle: 'Profil Anak Pada Peranti Dikongsi',
      addProfile: 'Tambah Profil Anak',
      namePh: 'Nama panggilan anak',
      switchBtn: 'Aktifkan',
      activeLabel: 'Sedang Aktif',
      obsFormTitle: 'Tambah Pemerhatian & Maklum Balas Dewasa',
      obsMission: 'Pilih misi yang selesai:',
      obsStage: 'Tahap diperhatikan:',
      obsNote: 'Maklum balas membina penjaga:',
      saveObs: 'Simpan Pemerhatian Dewasa',
      partnerTitle: 'Rangkaian Rakan Penemuan (Pek Misi Institusi)',
      partnerDesc: 'Gunakan kod pek QR daripada sekolah, masjid, perpustakaan atau pusat sains tanpa penjejakan lokasi atau sembang orang asing.',
      packCodePh: 'Masukkan kod pek (cth: PACK-SCHOOL-STEM)',
      loadPack: 'Buka Pek Misi',
      packMissing: 'Kod pek tidak ditemui. Cuba PACK-SCHOOL-STEM, PACK-MOSQUE-AKHLAQ atau PACK-LIBRARY-STORY.',
      tgpuTitle: 'Pautan Ekosistem TGPU (Pilihan, Tiada Perkongsian Data Automatik)',
      tgpuNote: 'Pautan di bawah membuka laman TGPU lain secara berasingan. Data anak dalam aplikasi ini kekal peribadi pada peranti ini sahaja.',
      privacyTitle: 'Privasi, Keizinan Penjaga & Pemadaman Data',
      consentLabel: 'Saya ibu bapa/penjaga memahami rekod ini disimpan secara tempatan pada peranti ini dan aktiviti fizikal memerlukan pengawasan sewajarnya.',
      exportJson: 'Muat Turun Sandaran JSON',
      deleteAll: 'Padam Semua Data Tempatan',
      confirmDelete: 'Sahkan Padam Semua Data',
      cancel: 'Batal',
      deletedMsg: 'Semua data tempatan RealWorld telah dipadamkan.'
    },
    en: {
      kicker: 'KHALIFAH KECIL — REALWORLD',
      headline: 'Learn. Do. Reflect. Grow.',
      sub: 'A real-world childhood learning cycle: pick a safe mission, step away from the screen, reflect on observations, and record skills in your Passport.',
      soundOn: '🔊 Sound: On',
      soundOff: '🔇 Sound: Muted',
      testChime: '♪ Test Chime',
      childMode: '🧒 Child View',
      adultMode: '👨‍👩‍👧 Parent / Guardian View',
      tabMissions: '🧭 RealWorld Missions (30)',
      tabInventor: '🛠️ Little Inventor Lab',
      tabPassport: '📘 Life Skills Passport',
      tabFamily: '🏡 Family, Partners & Privacy',
      cycle: [
        ['1. Discover', 'Choose a mission matched to age, home materials, and time.'],
        ['2. Do', 'Put the screen down and complete the activity in real life.'],
        ['3. Reflect', 'Explain what you noticed, built, or discovered.'],
        ['4. Grow', 'Log demonstrated skills and receive constructive adult feedback.']
      ],
      ageLabel: 'Age Band',
      pathwayLabel: 'Learning Pathway',
      allPathways: 'All 10 Pathways',
      timeLabel: 'Available Time',
      envLabel: 'Environment',
      envAny: 'Any',
      envIndoor: 'Indoor',
      envOutdoor: 'Outdoor',
      supLabel: 'Adult Supervision',
      supInd: 'Independent',
      supNear: 'Adult nearby',
      supAssist: 'Adult-assisted',
      accLabel: 'Accessibility Needs',
      accNone: 'Standard',
      accMob: 'Seated / low-mobility friendly',
      accVis: 'High-contrast visual cues',
      accSens: 'Sensory-calm activity',
      matLabel: 'Household Materials Available (optional):',
      matchedCount: 'matching missions',
      startMission: 'Start Mission →',
      completedBadge: 'Recorded in Passport',
      printCard: '🖨️ Print Activity Card',
      backList: '← Back to Mission Explorer',
      safetyHead: 'Safety & Content Review:',
      accHead: 'Inclusive Alternative:',
      materialsHead: 'Materials Needed:',
      doHead: 'Step Away From the Screen (Do)',
      doNote: 'Set your device aside and carry out the steps safely in real life.',
      doneOffline: 'I Finished Trying It →',
      reflectHead: 'Reflect on Your Discovery',
      outcomeLabel: 'How did your real-world attempt go?',
      outcomes: ['Worked well', 'Partially worked', 'Still experimenting & learning'],
      reflectPh: 'Write what you noticed, built, or learned...',
      toGrow: 'Continue to Passport Record →',
      growHead: 'Record in Life Skills Passport',
      stageLabel: 'Skill Stage (Child Self-Report):',
      stages: [
        ['introduced', 'Introduced (First try)'],
        ['practised_with_help', 'Practised with help'],
        ['demonstrated_independently', 'Demonstrated independently']
      ],
      adultObsHint: 'An adult can confirm observed demonstrations and add encouraging notes in the Family/Guardian tab.',
      savePassport: 'Save to Passport 🌟',
      needReflect: 'Please write a short reflection or observation first.',
      shareBtn: 'Share Progress Summary',
      shareCopied: 'Mission progress summary copied to clipboard for sharing.',
      shareDone: 'Mission progress summary shared.',
      shareFail: 'Could not copy automatically. Please try again.',
      inventorTitle: 'Little Inventor Laboratory (Private Portfolio)',
      inventorDesc: 'Spot everyday problems, brainstorm 3 ideas, sketch prototypes below, and log tests—purely for learning without implying patents or accreditation.',
      probLabel: 'Everyday problem noticed:',
      ideasLabel: '3 Idea possibilities:',
      sketchLabel: 'Prototype Sketch Pad (Draw with finger or mouse):',
      clearSketch: 'Clear Sketch',
      photoLabel: 'Optional parent-approved prototype photo (object only—no child faces):',
      improveLabel: 'What I improved after testing:',
      saveInvention: 'Save to Private Portfolio',
      savedInventions: 'Saved Prototype Portfolio',
      noInventions: 'No saved inventions for this profile yet.',
      passportTitle: 'Life Skills Passport',
      passportDesc: 'Private developmental portfolio—never ranks children publicly or scores religious devotion.',
      selfReported: 'Child Self-Reported',
      adultObserved: 'Adult-Observed',
      weeklySummary: 'Family Weekly Reflection Summary',
      noRecords: 'No RealWorld missions recorded yet. Pick a mission to begin!',
      adultGateTitle: 'Guardian Check Required',
      adultGatePrompt: 'To manage multiple child profiles, adult observations, or data deletion, please answer: What is 7 × 4?',
      unlockAdult: 'Open Guardian View',
      wrongGate: 'Not quite. Please check 7 × 4 and try again.',
      profilesTitle: 'Shared-Device Child Profiles',
      addProfile: 'Add Child Profile',
      namePh: 'Child nickname',
      switchBtn: 'Switch Active',
      activeLabel: 'Currently Active',
      obsFormTitle: 'Add Adult Observation & Constructive Feedback',
      obsMission: 'Select completed mission:',
      obsStage: 'Observed competency stage:',
      obsNote: 'Constructive guardian feedback:',
      saveObs: 'Save Adult Observation',
      partnerTitle: 'Discovery Partner Network (Institutional Packs)',
      partnerDesc: 'Load verified venue/school mission packs via pack code or QR without GPS tracking or stranger messaging.',
      packCodePh: 'Enter pack code (e.g. PACK-SCHOOL-STEM)',
      loadPack: 'Load Mission Pack',
      packMissing: 'Pack code not found. Try PACK-SCHOOL-STEM, PACK-MOSQUE-AKHLAQ, or PACK-LIBRARY-STORY.',
      tgpuTitle: 'Complementary TGPU Ecosystem Links (No Automatic Data Sharing)',
      tgpuNote: 'Links below open separate TGPU platforms. No child records from this device are shared automatically.',
      privacyTitle: 'Child Privacy, Consent & Data Deletion',
      consentLabel: 'As a parent/guardian, I understand progress stays local on this device and hands-on activities require appropriate adult supervision.',
      exportJson: 'Download Local JSON Backup',
      deleteAll: 'Delete All Local Data',
      confirmDelete: 'Confirm Delete All Data',
      cancel: 'Cancel',
      deletedMsg: 'All local RealWorld records have been deleted.'
    },
    ar: {
      kicker: 'خليفة الصغير — العالم الحقيقي',
      headline: 'تعلّم. طبّق. تأمّل. انمُ.',
      sub: 'دورة تعلّم واقعية للأطفال: اختر مهمة آمنة، ابتعد عن الشاشة للتنفيذ، تأمّل ما لاحظته، وسجّل مهاراتك في جواز الإنجاز.',
      soundOn: '🔊 الصوت: مفعل',
      soundOff: '🔇 الصوت: صامت',
      testChime: '♪ تجربة النغمة',
      childMode: '🧒 واجهة الطفل',
      adultMode: '👨‍👩‍👧 واجهة ولي الأمر',
      tabMissions: '🧭 مهمات العالم الحقيقي (30)',
      tabInventor: '🛠️ مختبر المخترع الصغير',
      tabPassport: '📘 جواز مهارات الحياة',
      tabFamily: '🏡 الأسرة والشركاء والخصوصية',
      cycle: [
        ['١. استكشف (Discover)', 'اختر مهمة تناسب العمر والأدوات المتاحة والوقت.'],
        ['٢. طبّق (Do)', 'اترك الشاشة جانبًا ونفّذ النشاط في الواقع.'],
        ['٣. تأمّل (Reflect)', 'اشرح ما لاحظته أو صنعته أو تعلّمته.'],
        ['٤. انمُ (Grow)', 'سجّل المهارة وتلقَّ ملاحظات مشجعة من الكبار.']
      ],
      ageLabel: 'الفئة العمرية',
      pathwayLabel: 'مسار التعلّم',
      allPathways: 'جميع المسارات العشرة',
      timeLabel: 'الوقت المتاح',
      envLabel: 'المكان',
      envAny: 'أي مكان',
      envIndoor: 'داخل المنزل',
      envOutdoor: 'خارج المنزل',
      supLabel: 'إشراف البالغين',
      supInd: 'بشكل مستقل',
      supNear: 'بالغ قريب',
      supAssist: 'بمساعدة بالغ',
      accLabel: 'احتياجات التيسير',
      accNone: 'قياسي',
      accMob: 'مناسب للجلوس وقلة الحركة',
      accVis: 'تباين بصري واضح',
      accSens: 'نشاط هادئ حسيًا',
      matLabel: 'المواد المنزلية المتوفرة (اختياري):',
      matchedCount: 'مهمة مطابقة',
      startMission: 'ابدأ المهمة ←',
      completedBadge: 'محفوظة في الجواز',
      printCard: '🖨️ طباعة بطاقة النشاط',
      backList: '→ العودة لقائمة المهمات',
      safetyHead: 'مراجعة السلامة والمحتوى:',
      accHead: 'البديل الميسّر:',
      materialsHead: 'الأدوات المطلوبة:',
      doHead: 'حان وقت العالم الحقيقي (بعيدًا عن الشاشة)',
      doNote: 'ضع الجهاز جانبًا ونفّذ الخطوات التالية بأمان.',
      doneOffline: 'أنهيت التجربة ←',
      reflectHead: 'تأمّل في اكتشافك',
      outcomeLabel: 'كيف سارت تجربتك؟',
      outcomes: ['نجحت بشكل جيد', 'نجحت جزئيًا', 'ما زلت أجرّب وأتعلّم'],
      reflectPh: 'اكتب ما لاحظته أو صنعته أو تعلّمته...',
      toGrow: 'المتابعة لحفظ الجواز ←',
      growHead: 'الحفظ في جواز مهارات الحياة',
      stageLabel: 'مرحلة المهارة (تقييم الطفل الذاتي):',
      stages: [
        ['introduced', 'تعرّف عليها (تجربة أولى)'],
        ['practised_with_help', 'تدرّب عليها بمساعدة'],
        ['demonstrated_independently', 'أظهرها باستقلالية']
      ],
      adultObsHint: 'يمكن لولي الأمر توثيق الملاحظة الفعلية وإضافة تعليق بنّاء في تبويب الأسرة.',
      savePassport: 'احفظ في الجواز 🌟',
      needReflect: 'يرجى كتابة ملاحظة أو تأمّل قصير أولًا.',
      shareBtn: 'مشاركة ملخص التقدم',
      shareCopied: 'تم نسخ ملخص التقدم لمشاركته مع الأسرة.',
      shareDone: 'تمت مشاركة ملخص التقدم بنجاح.',
      shareFail: 'تعذر النسخ تلقائيًا. يرجى المحاولة مجددًا.',
      inventorTitle: 'مختبر المخترع الصغير (ملف خاص)',
      inventorDesc: 'لاحظ مشكلات يومية، اقترح 3 أفكار، ارسم نموذجًا هنا وسجّل الاختبار للتعلّم فقط دون ادعاء براءة اختراع.',
      probLabel: 'مشكلة يومية لاحظتها:',
      ideasLabel: '3 أفكار ممكنة:',
      sketchLabel: 'لوحة رسم النموذج (ارسم بالإصبع أو الفأرة):',
      clearSketch: 'مسح الرسم',
      photoLabel: 'صورة اختيارية للنموذج بموافقة الأهل (للأغراض فقط دون صور الأطفال):',
      improveLabel: 'ما الذي حسّنته بعد الاختبار:',
      saveInvention: 'حفظ في ملفي الخاص',
      savedInventions: 'سجل الاختراعات المحفوظة',
      noInventions: 'لا توجد نماذج محفوظة لهذا الملف بعد.',
      passportTitle: 'جواز مهارات الحياة',
      passportDesc: 'سجل تطوري خاص — بدون ترتيب تنافسي أو تقييم للعبادات.',
      selfReported: 'بلاغ ذاتي للطفل',
      adultObserved: 'ملاحظة ولي الأمر',
      weeklySummary: 'الملخص الأسبوعي للأسرة',
      noRecords: 'لم تُسجّل مهمات بعد. اختر مهمة لتبدأ!',
      adultGateTitle: 'التحقق من ولي الأمر',
      adultGatePrompt: 'لإدارة ملفات الأطفال المتعددة أو ملاحظات الكبار أو حذف البيانات، أجب: ما ناتج 7 × 4؟',
      unlockAdult: 'فتح واجهة ولي الأمر',
      wrongGate: 'الإجابة غير صحيحة. حاول مجددًا (7 × 4).',
      profilesTitle: 'ملفات الأطفال على الجهاز المشترك',
      addProfile: 'إضافة ملف طفل',
      namePh: 'الاسم المستعار للطفل',
      switchBtn: 'تفعيل',
      activeLabel: 'نشط حاليًا',
      obsFormTitle: 'إضافة ملاحظة وتوجيه من ولي الأمر',
      obsMission: 'اختر المهمة المكتملة:',
      obsStage: 'المرحلة المُلاحظة:',
      obsNote: 'ملاحظة مشجعة من ولي الأمر:',
      saveObs: 'حفظ ملاحظة ولي الأمر',
      partnerTitle: 'شبكة شركاء الاستكشاف (حقائب المؤسسات)',
      partnerDesc: 'حمّل حقائب المدارس والمساجد والمكتبات عبر الرمز دون تتبع موقع أو مراسلة غرباء.',
      packCodePh: 'أدخل رمز الحقيبة (مثل PACK-SCHOOL-STEM)',
      loadPack: 'تحميل الحقيبة',
      packMissing: 'لم يُعثر على الرمز. جرّب PACK-SCHOOL-STEM أو PACK-MOSQUE-AKHLAQ أو PACK-LIBRARY-STORY.',
      tgpuTitle: 'روابط منظومة TGPU (اختيارية دون مشاركة تلقائية للبيانات)',
      tgpuNote: 'تفتح الروابط التالية منصات TGPU أخرى بشكل مستقل دون نقل بيانات الطفل تلقائيًا.',
      privacyTitle: 'خصوصية الطفل والموافقة وحذف البيانات',
      consentLabel: 'بصفتي ولي أمر، أدرك أن التقدم يُحفظ محليًا على هذا الجهاز وأن الأنشطة العملية تتطلب إشرافًا مناسبًا.',
      exportJson: 'تنزيل نسخة احتياطية JSON',
      deleteAll: 'حذف جميع البيانات المحلية',
      confirmDelete: 'تأكيد الحذف النهائي',
      cancel: 'إلغاء',
      deletedMsg: 'تم حذف جميع البيانات المحلية بنجاح.'
    }
  };

  function getLang() {
    const l = (document.documentElement.lang || localStorage.getItem('kkLanguage') || 'ms').toLowerCase();
    if (l.startsWith('ar')) return 'ar';
    if (l.startsWith('en')) return 'en';
    return 'ms';
  }

  function escapeHTML(val) {
    return String(val == null ? '' : val).replace(/[&<>"']/g, (c) => ({
      '&': '&amp;',
      '<': '&lt;',
      '>': '&gt;',
      '"': '&quot;',
      "'": '&#39;'
    }[c]));
  }

  // --- Web Audio API Soft Chime on Mission Completion ---
  let audioCtx = null;
  function isMuted() {
    return localStorage.getItem(SOUND_KEY) === '1';
  }

  function playMissionChime() {
    if (isMuted()) return false;
    try {
      const Ctx = window.AudioContext || window.webkitAudioContext;
      if (!Ctx) return false;
      if (!audioCtx) audioCtx = new Ctx();
      if (audioCtx.state === 'suspended') {
        audioCtx.resume().catch(() => {});
      }
      const now = audioCtx.currentTime;
      // Warm pentatonic ascending chime: C5, E5, G5, C6
      const notes = [523.25, 659.25, 783.99, 1046.5];
      notes.forEach((freq, idx) => {
        const osc = audioCtx.createOscillator();
        const gain = audioCtx.createGain();
        osc.type = 'sine';
        osc.frequency.setValueAtTime(freq, now + idx * 0.11);
        const start = now + idx * 0.11;
        gain.gain.setValueAtTime(0.0001, start);
        gain.gain.linearRampToValueAtTime(0.09, start + 0.025);
        gain.gain.exponentialRampToValueAtTime(0.0001, start + 0.55);
        osc.connect(gain);
        gain.connect(audioCtx.destination);
        osc.start(start);
        osc.stop(start + 0.6);
      });
      return true;
    } catch {
      return false;
    }
  }
  window.kkPlayMissionChime = playMissionChime;

  // --- Local-First Store ---
  function loadStore() {
    const fallbackName = localStorage.getItem('kkName') || 'Pencipta';
    const rawAge = Number(localStorage.getItem('kkAge')) || 8;
    const defaultAgeBand = rawAge <= 6 ? '4-6' : rawAge <= 9 ? '7-9' : '10-12';
    try {
      const parsed = JSON.parse(localStorage.getItem(STORAGE_KEY) || 'null');
      if (parsed && Array.isArray(parsed.profiles) && parsed.profiles.length > 0) {
        return parsed;
      }
    } catch {}
    return {
      activeProfileId: 'p-default',
      adultConsent: false,
      activePackCode: '',
      profiles: [
        {
          id: 'p-default',
          name: fallbackName,
          ageBand: defaultAgeBand,
          completedMissions: {},
          inventions: []
        }
      ]
    };
  }

  let store = loadStore();
  function saveStore() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(store));
    } catch {}
  }

  function getActiveProfile() {
    return store.profiles.find((p) => p.id === store.activeProfileId) || store.profiles[0];
  }

  // --- Passport Summary & Web Share API ---
  function buildShareSummary() {
    const l = getLang();
    const profile = getActiveProfile();
    const worldEntries = [
      ['kkCompleted', { ms: 'Langit', en: 'Sky', ar: 'السماء' }],
      ['kkOceanCompleted', { ms: 'Lautan', en: 'Ocean', ar: 'المحيط' }],
      ['kkPowerCompleted', { ms: 'Kuasa', en: 'Power', ar: 'القوة' }],
      ['kkPlantCompleted', { ms: 'Alam', en: 'Nature', ar: 'الطبيعة' }],
      ['kkHomeCompleted', { ms: 'Rumah', en: 'Home', ar: 'المنزل' }]
    ];
    const doneWorlds = worldEntries
      .filter(([key]) => localStorage.getItem(key) === '1')
      .map(([, labels]) => labels[l]);
    const completedRecords = Object.values(profile.completedMissions || {});
    const rwDone = completedRecords.length;
    const adultVerified = completedRecords.filter((r) => r.adultObserved).length;
    const inventionsCount = (profile.inventions || []).length;
    const rwTitles = completedRecords
      .slice(-3)
      .map((r) => {
        const m = DATA.MISSIONS.find((x) => x.id === r.missionId);
        return m ? m.title[l] : r.missionId;
      });

    if (l === 'en') {
      const worldStatus = doneWorlds.length ? `Completed Worlds (${doneWorlds.length}/5): ${doneWorlds.join(', ')}.` : 'Explorer Worlds: 0/5 completed yet.';
      const rwStatus = rwTitles.length ? ` Recent RealWorld Missions: ${rwTitles.join(', ')}.` : '';
      return {
        title: 'Khalifah Kecil — RealWorld Passport',
        text: `${profile.name}'s RealWorld Progress — ${worldStatus} RealWorld Missions: ${rwDone}/30 (${adultVerified} adult-observed), Little Inventor projects: ${inventionsCount}.${rwStatus}`,
        url: 'https://khalifah.tgpu.my/'
      };
    }
    if (l === 'ar') {
      const worldStatus = doneWorlds.length ? `العوالم المكتملة (${doneWorlds.length}/5): ${doneWorlds.join('، ')}.` : 'العوالم: 0/5 مكتملة.';
      const rwStatus = rwTitles.length ? ` أحدث المهمات: ${rwTitles.join('، ')}.` : '';
      return {
        title: 'خليفة الصغير — جواز مهارات العالم الحقيقي',
        text: `تقدّم ${profile.name} — ${worldStatus} مهمات العالم الحقيقي: ${rwDone}/30 (${adultVerified} بملاحظة ولي الأمر)، مشاريع المخترع الصغير: ${inventionsCount}.${rwStatus}`,
        url: 'https://khalifah.tgpu.my/'
      };
    }
    const worldStatus = doneWorlds.length ? `Dunia Selesai (${doneWorlds.length}/5): ${doneWorlds.join(', ')}.` : 'Dunia Pengembaraan: 0/5 selesai.';
    const rwStatus = rwTitles.length ? ` Misi RealWorld terkini: ${rwTitles.join(', ')}.` : '';
    return {
      title: 'Khalifah Kecil — Pasport RealWorld',
      text: `Kemajuan ${profile.name} — ${worldStatus} Misi RealWorld: ${rwDone}/30 (${adultVerified} disahkan dewasa), projek Makmal Pencipta Kecil: ${inventionsCount}.${rwStatus}`,
      url: 'https://khalifah.tgpu.my/'
    };
  }

  async function sharePassportProgress(statusEl) {
    const t = UI[getLang()];
    const payload = buildShareSummary();
    if (navigator.share) {
      try {
        await navigator.share(payload);
        if (statusEl) statusEl.textContent = t.shareDone;
        return;
      } catch (err) {
        if (err && err.name === 'AbortError') return;
      }
    }
    const fullText = `${payload.title}\n${payload.text}\n${payload.url}`;
    try {
      if (navigator.clipboard && navigator.clipboard.writeText) {
        await navigator.clipboard.writeText(fullText);
      } else {
        const ta = document.createElement('textarea');
        ta.value = fullText;
        ta.style.position = 'fixed';
        ta.style.opacity = '0';
        document.body.appendChild(ta);
        ta.select();
        document.execCommand('copy');
        ta.remove();
      }
      if (statusEl) statusEl.textContent = t.shareCopied;
    } catch {
      if (statusEl) statusEl.textContent = t.shareFail;
    }
  }
  window.kkSharePassport = sharePassportProgress;

  // --- Sync Share Button in Landing Passport Section ---
  function mountLandingShareButton() {
    const shareBtn = document.getElementById('kk-landing-share-btn');
    if (shareBtn) {
      shareBtn.textContent = '📤 ' + UI[getLang()].shareBtn;
    }
  }

  // --- RealWorld Hub State ---
  const state = {
    tab: 'missions',
    adultUnlocked: false,
    confirmingDelete: false,
    activeMissionId: null,
    missionStage: 'discover', // discover | do | reflect | grow
    draftOutcome: 0,
    draftReflection: '',
    draftStage: 'introduced',
    filter: {
      ageBand: getActiveProfile().ageBand || '7-9',
      pathway: 'all',
      maxTime: 30,
      environment: 'any',
      supervision: 'adult_assisted',
      accessibility: 'none',
      materials: []
    },
    packInput: store.activePackCode || '',
    packMessage: ''
  };

  function getHubContainer() {
    let hub = document.getElementById('kk-realworld-hub');
    if (!hub) {
      hub = document.createElement('section');
      hub.id = 'kk-realworld-hub';
      hub.className = 'kk-rw-shell';
      const landingPassport = document.getElementById('kk-passport');
      if (landingPassport && landingPassport.parentNode) {
        landingPassport.parentNode.insertBefore(hub, landingPassport);
      } else {
        document.body.appendChild(hub);
      }
    }
    return hub;
  }

  function renderHub() {
    const hub = getHubContainer();
    const l = getLang();
    const t = UI[l];
    const profile = getActiveProfile();
    hub.dir = l === 'ar' ? 'rtl' : 'ltr';
    hub.lang = l;

    const soundLabel = isMuted() ? t.soundOff : t.soundOn;

    hub.innerHTML = `
      <div class="kk-rw-section">
        <div class="kk-rw-header">
          <div>
            <p class="kk-rw-kicker">${t.kicker} · ${escapeHTML(profile.name)} (${escapeHTML(profile.ageBand)})</p>
            <h2 class="kk-rw-title">${t.headline}</h2>
            <p class="kk-rw-subtitle">${t.sub}</p>
          </div>
          <div class="kk-rw-toolbar no-print">
            <button type="button" class="kk-rw-btn secondary" id="kk-rw-sound-btn">${soundLabel}</button>
            <button type="button" class="kk-rw-btn gold" id="kk-rw-chime-test">${t.testChime}</button>
            <button type="button" class="kk-rw-btn secondary" id="kk-rw-lang-cycle">🌐 ${l.toUpperCase()}</button>
          </div>
        </div>

        <div class="kk-rw-cycle">
          ${t.cycle.map(([h, d]) => `<div class="kk-rw-cycle-step"><strong>${h}</strong><span>${d}</span></div>`).join('')}
        </div>

        <nav class="kk-rw-tabs no-print" aria-label="RealWorld Sections">
          <button type="button" class="kk-rw-tab ${state.tab === 'missions' ? 'active' : ''}" data-rw-tab="missions">${t.tabMissions}</button>
          <button type="button" class="kk-rw-tab ${state.tab === 'inventor' ? 'active' : ''}" data-rw-tab="inventor">${t.tabInventor}</button>
          <button type="button" class="kk-rw-tab ${state.tab === 'passport' ? 'active' : ''}" data-rw-tab="passport">${t.tabPassport}</button>
          <button type="button" class="kk-rw-tab ${state.tab === 'family' ? 'active' : ''}" data-rw-tab="family">${t.tabFamily}</button>
        </nav>

        <div id="kk-rw-panel"></div>
      </div>
    `;

    hub.querySelectorAll('[data-rw-tab]').forEach((btn) => {
      btn.addEventListener('click', () => {
        state.tab = btn.dataset.rwTab;
        state.activeMissionId = null;
        renderHub();
      });
    });

    document.getElementById('kk-rw-sound-btn').addEventListener('click', () => {
      localStorage.setItem(SOUND_KEY, isMuted() ? '0' : '1');
      if (!isMuted()) playMissionChime();
      renderHub();
    });

    document.getElementById('kk-rw-chime-test').addEventListener('click', () => {
      localStorage.setItem(SOUND_KEY, '0');
      playMissionChime();
      renderHub();
    });

    document.getElementById('kk-rw-lang-cycle').addEventListener('click', () => {
      const order = ['ms', 'en', 'ar'];
      const next = order[(order.indexOf(l) + 1) % order.length];
      localStorage.setItem('kkLanguage', next);
      document.documentElement.lang = next;
      document.documentElement.dir = next === 'ar' ? 'rtl' : 'ltr';
      const landingShareBtn = document.getElementById('kk-landing-share-btn');
      if (landingShareBtn) landingShareBtn.textContent = '📤 ' + UI[next].shareBtn;
      renderHub();
    });

    const panel = document.getElementById('kk-rw-panel');
    if (state.tab === 'missions') renderMissionsTab(panel, l, t, profile);
    if (state.tab === 'inventor') renderInventorTab(panel, l, t, profile);
    if (state.tab === 'passport') renderPassportTab(panel, l, t, profile);
    if (state.tab === 'family') renderFamilyTab(panel, l, t, profile);
  }

  function renderMissionsTab(panel, l, t, profile) {
    if (state.activeMissionId) {
      const mission = DATA.MISSIONS.find((m) => m.id === state.activeMissionId);
      if (mission) {
        renderMissionRunner(panel, mission, l, t, profile);
        return;
      }
    }

    const completedIds = Object.keys(profile.completedMissions || {});
    const recommendations = DATA.recommendMissions({
      ...state.filter,
      completedIds
    });

    const activePack = DATA.PARTNER_PACKS.find((p) => p.code === store.activePackCode);

    panel.innerHTML = `
      ${activePack ? `
        <div class="kk-rw-notice" style="margin-bottom:14px">
          <strong>${escapeHTML(activePack.title[l])}</strong> · ${escapeHTML(activePack.verifiedLabel[l])}
          <button type="button" class="kk-rw-btn secondary" id="kk-clear-pack" style="margin-inline-start:8px;min-height:36px!important;padding:6px 12px!important">${t.cancel}</button>
        </div>
      ` : ''}
      <div class="kk-rw-filters no-print">
        <div class="kk-rw-field">
          <label for="rw-age">${t.ageLabel}</label>
          <select id="rw-age">
            <option value="4-6" ${state.filter.ageBand === '4-6' ? 'selected' : ''}>4–6</option>
            <option value="7-9" ${state.filter.ageBand === '7-9' ? 'selected' : ''}>7–9</option>
            <option value="10-12" ${state.filter.ageBand === '10-12' ? 'selected' : ''}>10–12</option>
          </select>
        </div>
        <div class="kk-rw-field">
          <label for="rw-pathway">${t.pathwayLabel}</label>
          <select id="rw-pathway">
            <option value="all">${t.allPathways}</option>
            ${DATA.PATHWAYS.map((p) => `<option value="${p.id}" ${state.filter.pathway === p.id ? 'selected' : ''}>${p.icon} ${escapeHTML(p[l])}</option>`).join('')}
          </select>
        </div>
        <div class="kk-rw-field">
          <label for="rw-time">${t.timeLabel}</label>
          <select id="rw-time">
            <option value="15" ${state.filter.maxTime === 15 ? 'selected' : ''}>≤ 15 min</option>
            <option value="20" ${state.filter.maxTime === 20 ? 'selected' : ''}>≤ 20 min</option>
            <option value="30" ${state.filter.maxTime === 30 ? 'selected' : ''}>≤ 30 min</option>
          </select>
        </div>
        <div class="kk-rw-field">
          <label for="rw-env">${t.envLabel}</label>
          <select id="rw-env">
            <option value="any" ${state.filter.environment === 'any' ? 'selected' : ''}>${t.envAny}</option>
            <option value="indoor" ${state.filter.environment === 'indoor' ? 'selected' : ''}>${t.envIndoor}</option>
            <option value="outdoor" ${state.filter.environment === 'outdoor' ? 'selected' : ''}>${t.envOutdoor}</option>
          </select>
        </div>
        <div class="kk-rw-field">
          <label for="rw-sup">${t.supLabel}</label>
          <select id="rw-sup">
            <option value="independent" ${state.filter.supervision === 'independent' ? 'selected' : ''}>${t.supInd}</option>
            <option value="adult_nearby" ${state.filter.supervision === 'adult_nearby' ? 'selected' : ''}>${t.supNear}</option>
            <option value="adult_assisted" ${state.filter.supervision === 'adult_assisted' ? 'selected' : ''}>${t.supAssist}</option>
          </select>
        </div>
        <div class="kk-rw-field">
          <label for="rw-acc">${t.accLabel}</label>
          <select id="rw-acc">
            <option value="none" ${state.filter.accessibility === 'none' ? 'selected' : ''}>${t.accNone}</option>
            <option value="low_mobility" ${state.filter.accessibility === 'low_mobility' ? 'selected' : ''}>${t.accMob}</option>
            <option value="visual_high_contrast" ${state.filter.accessibility === 'visual_high_contrast' ? 'selected' : ''}>${t.accVis}</option>
            <option value="sensory_calm" ${state.filter.accessibility === 'sensory_calm' ? 'selected' : ''}>${t.accSens}</option>
          </select>
        </div>
        <div class="kk-rw-materials">
          <label>${t.matLabel}</label>
          <div class="kk-rw-check-grid">
            ${DATA.MATERIAL_TAGS.map((mat) => `
              <label class="kk-rw-check">
                <input type="checkbox" data-rw-mat="${mat.id}" ${state.filter.materials.includes(mat.id) ? 'checked' : ''}>
                <span>${escapeHTML(mat[l])}</span>
              </label>
            `).join('')}
          </div>
        </div>
      </div>

      <p class="kk-rw-meta" style="margin-bottom:12px">${recommendations.length} ${t.matchedCount}</p>

      <div class="kk-rw-grid">
        ${recommendations.map((m) => {
          const pw = DATA.PATHWAYS.find((p) => p.id === m.pathway) || DATA.PATHWAYS[0];
          const isDone = Boolean(profile.completedMissions && profile.completedMissions[m.id]);
          const inPack = activePack && activePack.missionIds.includes(m.id);
          return `
            <article class="kk-rw-card">
              <div class="kk-rw-meta">
                ${pw.icon} ${escapeHTML(pw[l])} · ${m.duration} min · ${m.ageBands.join(', ')}${inPack ? ' · ★ Pack' : ''}${isDone ? ' · ✓ ' + t.completedBadge : ''}
              </div>
              <h3>${escapeHTML(m.title[l])}</h3>
              <p>${escapeHTML(m.objective[l])}</p>
              <div class="kk-rw-safety">${escapeHTML(m.safety[l])}</div>
              <button type="button" class="kk-rw-btn primary" data-start-mission="${m.id}">${t.startMission}</button>
            </article>
          `;
        }).join('')}
      </div>
    `;

    const bind = (id, key, isNum) => {
      const el = document.getElementById(id);
      if (el) {
        el.addEventListener('change', () => {
          state.filter[key] = isNum ? Number(el.value) : el.value;
          renderHub();
        });
      }
    };
    bind('rw-age', 'ageBand');
    bind('rw-pathway', 'pathway');
    bind('rw-time', 'maxTime', true);
    bind('rw-env', 'environment');
    bind('rw-sup', 'supervision');
    bind('rw-acc', 'accessibility');

    panel.querySelectorAll('[data-rw-mat]').forEach((cb) => {
      cb.addEventListener('change', () => {
        const val = cb.dataset.rwMat;
        if (cb.checked) {
          if (!state.filter.materials.includes(val)) state.filter.materials.push(val);
        } else {
          state.filter.materials = state.filter.materials.filter((x) => x !== val);
        }
        renderHub();
      });
    });

    panel.querySelectorAll('[data-start-mission]').forEach((btn) => {
      btn.addEventListener('click', () => {
        state.activeMissionId = btn.dataset.startMission;
        state.missionStage = 'discover';
        state.draftReflection = '';
        state.draftOutcome = 0;
        state.draftStage = 'introduced';
        renderHub();
      });
    });

    const clearPack = document.getElementById('kk-clear-pack');
    if (clearPack) {
      clearPack.addEventListener('click', () => {
        store.activePackCode = '';
        saveStore();
        renderHub();
      });
    }
  }

  function renderMissionRunner(panel, mission, l, t, profile) {
    const pw = DATA.PATHWAYS.find((p) => p.id === mission.pathway) || DATA.PATHWAYS[0];
    const matNames = mission.materials
      .map((id) => {
        const found = DATA.MATERIAL_TAGS.find((m) => m.id === id);
        return found ? found[l] : id;
      })
      .join(' · ');

    if (state.missionStage === 'discover') {
      panel.innerHTML = `
        <div class="kk-rw-toolbar no-print" style="margin-bottom:14px">
          <button type="button" class="kk-rw-btn secondary" id="rw-back">${t.backList}</button>
          <button type="button" class="kk-rw-btn gold" id="rw-print">${t.printCard}</button>
        </div>
        <article class="kk-rw-card">
          <div class="kk-rw-meta">${pw.icon} ${escapeHTML(pw[l])} · ${mission.duration} min · ${mission.ageBands.join(', ')}</div>
          <h3>${escapeHTML(mission.title[l])}</h3>
          <p>${escapeHTML(mission.objective[l])}</p>
          <p><strong>${t.materialsHead}</strong> ${escapeHTML(matNames)}</p>
          <div class="kk-rw-safety"><strong>${t.safetyHead}</strong> ${escapeHTML(mission.safety[l])}<br><small>${escapeHTML(mission.reviewStatus.safety)} · ${escapeHTML(mission.reviewStatus.values)}</small></div>
          <div class="kk-rw-notice"><strong>${t.accHead}</strong> ${escapeHTML(mission.accessibilityNote[l])}</div>
          <ol class="kk-rw-steps-list">
            ${mission.instructions[l].map((step) => `<li>${escapeHTML(step)}</li>`).join('')}
          </ol>
          <button type="button" class="kk-rw-btn primary no-print" id="rw-to-do">${t.startMission}</button>
        </article>
      `;
      document.getElementById('rw-back').addEventListener('click', () => { state.activeMissionId = null; renderHub(); });
      document.getElementById('rw-print').addEventListener('click', () => window.print());
      document.getElementById('rw-to-do').addEventListener('click', () => { state.missionStage = 'do'; renderHub(); });
      return;
    }

    if (state.missionStage === 'do') {
      panel.innerHTML = `
        <div class="kk-rw-toolbar no-print" style="margin-bottom:14px">
          <button type="button" class="kk-rw-btn secondary" id="rw-back">${t.backList}</button>
          <button type="button" class="kk-rw-btn gold" id="rw-print">${t.printCard}</button>
        </div>
        <div class="kk-rw-offline-box">
          <h3>📵 ${t.doHead}</h3>
          <p>${t.doNote}</p>
          <ol class="kk-rw-steps-list">
            ${mission.instructions[l].map((step) => `<li>${escapeHTML(step)}</li>`).join('')}
          </ol>
          <div class="kk-rw-safety" style="text-align:start;margin:14px 0">${escapeHTML(mission.safety[l])}</div>
          <button type="button" class="kk-rw-btn gold no-print" id="rw-to-reflect">${t.doneOffline}</button>
        </div>
      `;
      document.getElementById('rw-back').addEventListener('click', () => { state.activeMissionId = null; renderHub(); });
      document.getElementById('rw-print').addEventListener('click', () => window.print());
      document.getElementById('rw-to-reflect').addEventListener('click', () => { state.missionStage = 'reflect'; renderHub(); });
      return;
    }

    if (state.missionStage === 'reflect') {
      panel.innerHTML = `
        <article class="kk-rw-card">
          <h3>${t.reflectHead}</h3>
          <p>${escapeHTML(mission.reflectionPrompt[l])}</p>
          <div class="kk-rw-field">
            <label for="rw-outcome">${t.outcomeLabel}</label>
            <select id="rw-outcome">
              ${t.outcomes.map((o, i) => `<option value="${i}" ${state.draftOutcome === i ? 'selected' : ''}>${escapeHTML(o)}</option>`).join('')}
            </select>
          </div>
          <div class="kk-rw-field">
            <label for="rw-refl-text">${escapeHTML(mission.reflectionPrompt[l])}</label>
            <textarea id="rw-refl-text" rows="3" placeholder="${t.reflectPh}">${escapeHTML(state.draftReflection)}</textarea>
          </div>
          <div id="rw-refl-err" class="kk-rw-error" hidden></div>
          <div class="kk-rw-toolbar">
            <button type="button" class="kk-rw-btn secondary" id="rw-back-do">← ${t.cycle[1][0]}</button>
            <button type="button" class="kk-rw-btn primary" id="rw-to-grow">${t.toGrow}</button>
          </div>
        </article>
      `;
      document.getElementById('rw-back-do').addEventListener('click', () => { state.missionStage = 'do'; renderHub(); });
      document.getElementById('rw-to-grow').addEventListener('click', () => {
        const val = document.getElementById('rw-refl-text').value.trim();
        const out = Number(document.getElementById('rw-outcome').value);
        if (!val) {
          const err = document.getElementById('rw-refl-err');
          err.textContent = t.needReflect;
          err.hidden = false;
          return;
        }
        state.draftReflection = val;
        state.draftOutcome = out;
        state.missionStage = 'grow';
        renderHub();
      });
      return;
    }

    // Grow stage
    panel.innerHTML = `
      <article class="kk-rw-card">
        <h3>${t.growHead}</h3>
        <p><strong>${escapeHTML(mission.title[l])}</strong> · ${escapeHTML(mission.criteria[l])}</p>
        <div class="kk-rw-field">
          <label for="rw-stage-sel">${t.stageLabel}</label>
          <select id="rw-stage-sel">
            ${t.stages.map(([code, label]) => `<option value="${code}" ${state.draftStage === code ? 'selected' : ''}>${escapeHTML(label)}</option>`).join('')}
          </select>
        </div>
        <div class="kk-rw-notice">${t.adultObsHint}</div>
        <div class="kk-rw-toolbar">
          <button type="button" class="kk-rw-btn secondary" id="rw-back-refl">← ${t.cycle[2][0]}</button>
          <button type="button" class="kk-rw-btn primary" id="rw-save-mission">${t.savePassport}</button>
        </div>
      </article>
    `;
    document.getElementById('rw-back-refl').addEventListener('click', () => { state.missionStage = 'reflect'; renderHub(); });
    document.getElementById('rw-save-mission').addEventListener('click', () => {
      const stageVal = document.getElementById('rw-stage-sel').value;
      if (!profile.completedMissions) profile.completedMissions = {};
      profile.completedMissions[mission.id] = {
        missionId: mission.id,
        pathway: mission.pathway,
        outcome: t.outcomes[state.draftOutcome] || t.outcomes[0],
        reflection: state.draftReflection,
        stage: stageVal,
        selfReported: true,
        adultObserved: false,
        adultNote: '',
        completedAt: new Date().toISOString()
      };
      saveStore();
      playMissionChime();
      const outcomeLabel = t.outcomes[state.draftOutcome] || t.outcomes[0];
      const stageLabel = (t.stages.find(([code]) => code === stageVal) || ['', stageVal])[1];
      state.activeMissionId = null;
      state.tab = 'passport';
      renderHub();
      if (typeof window.kkShowMissionCompleteModal === 'function') {
        const mascotMap = { science: 'nature', env: 'nature', engineering: 'power', digital: 'power', financial: 'home', everyday: 'home', community: 'home', storytelling: 'sky', communication: 'sky', values: 'ocean' };
        window.kkShowMissionCompleteModal({
          missionId: mascotMap[mission.pathway] || 'sky',
          badge: `${pw.icon} ${pw[l]}`,
          title: l === 'en' ? `Mission Accomplished, ${profile.name}!` : l === 'ar' ? `تم إنجاز المهمة بنجاح يا ${profile.name}!` : `Misi Berjaya Diselesaikan, ${profile.name}!`,
          subtitle: mission.title[l],
          stages: [
            { label: l === 'en' ? '1. Discover' : l === 'ar' ? '١. اكتشف' : '1. Temui (Discover)', value: mission.objective[l] },
            { label: l === 'en' ? '2. Do' : l === 'ar' ? '٢. جرّب' : '2. Cuba (Do)', value: `${outcomeLabel} · ${mission.duration} min` },
            { label: l === 'en' ? '3. Reflect' : l === 'ar' ? '٣. تأمّل' : '3. Perhati (Reflect)', value: state.draftReflection },
            { label: l === 'en' ? '4. Grow' : l === 'ar' ? '٤. انمُ' : '4. Berkembang (Grow)', value: `${stageLabel} · ${mission.criteria[l]}` }
          ],
          passportLabel: l === 'en' ? 'View Life Skills Passport →' : l === 'ar' ? 'عرض جواز المهارات ←' : 'Lihat Pasport Kemahiran →',
          shareLabel: '📤 ' + t.shareBtn,
          dismissLabel: l === 'en' ? 'Close' : l === 'ar' ? 'إغلاق' : 'Tutup',
          onPassport: () => {
            const hubEl = document.getElementById('kk-realworld-hub');
            if (hubEl) hubEl.scrollIntoView({ behavior: 'smooth', block: 'start' });
          }
        });
      }
    });
  }

  function renderInventorTab(panel, l, t, profile) {
    const inventions = profile.inventions || [];
    panel.innerHTML = `
      <div class="kk-rw-card">
        <h3>${t.inventorTitle}</h3>
        <p>${t.inventorDesc}</p>
        <div class="kk-rw-field">
          <label for="inv-problem">${t.probLabel}</label>
          <input id="inv-problem" type="text" maxlength="200">
        </div>
        <div class="kk-rw-field">
          <label for="inv-ideas">${t.ideasLabel}</label>
          <textarea id="inv-ideas" rows="3"></textarea>
        </div>
        <div class="kk-rw-field">
          <label>${t.sketchLabel}</label>
          <div class="kk-rw-canvas-wrap">
            <canvas id="inv-canvas" class="kk-rw-canvas" width="600" height="210"></canvas>
            <div class="kk-rw-toolbar" style="margin-top:8px">
              <button type="button" class="kk-rw-btn secondary" id="inv-clear-canvas">${t.clearSketch}</button>
            </div>
          </div>
        </div>
        <div class="kk-rw-field">
          <label for="inv-photo">${t.photoLabel}</label>
          <input id="inv-photo" type="file" accept="image/*">
        </div>
        <div class="kk-rw-field">
          <label for="inv-improve">${t.improveLabel}</label>
          <input id="inv-improve" type="text" maxlength="240">
        </div>
        <div id="inv-err" class="kk-rw-error" hidden></div>
        <button type="button" class="kk-rw-btn primary" id="inv-save">${t.saveInvention}</button>
      </div>

      <h3 style="margin:20px 0 10px;color:#075b43">${t.savedInventions} (${inventions.length})</h3>
      ${inventions.length === 0 ? `<p class="kk-rw-meta">${t.noInventions}</p>` : `
        <div class="kk-rw-grid">
          ${inventions.slice().reverse().map((item) => `
            <article class="kk-rw-card">
              <div class="kk-rw-meta">${escapeHTML(new Date(item.createdAt).toLocaleDateString())}</div>
              <h3>${escapeHTML(item.problem)}</h3>
              <p>${escapeHTML(item.ideas)}</p>
              ${item.sketch ? `<img src="${item.sketch}" alt="Prototype sketch" style="width:100%;max-height:150px;object-fit:contain;border:1px solid #dce8e0;border-radius:10px;background:#fff">` : ''}
              ${item.photo ? `<img src="${item.photo}" alt="Parent-approved prototype object" style="width:100%;max-height:150px;object-fit:cover;border-radius:10px">` : ''}
              <p><strong>→</strong> ${escapeHTML(item.improvement)}</p>
            </article>
          `).join('')}
        </div>
      `}
    `;

    // Setup canvas drawing
    const canvas = document.getElementById('inv-canvas');
    const ctx = canvas.getContext('2d');
    ctx.strokeStyle = '#075b43';
    ctx.lineWidth = 3;
    ctx.lineCap = 'round';
    let drawing = false;
    let hasDrawn = false;

    const getPos = (e) => {
      const rect = canvas.getBoundingClientRect();
      const clientX = e.touches ? e.touches[0].clientX : e.clientX;
      const clientY = e.touches ? e.touches[0].clientY : e.clientY;
      return {
        x: ((clientX - rect.left) / rect.width) * canvas.width,
        y: ((clientY - rect.top) / rect.height) * canvas.height
      };
    };

    const startDraw = (e) => {
      drawing = true;
      hasDrawn = true;
      const p = getPos(e);
      ctx.beginPath();
      ctx.moveTo(p.x, p.y);
    };
    const moveDraw = (e) => {
      if (!drawing) return;
      if (e.cancelable) e.preventDefault();
      const p = getPos(e);
      ctx.lineTo(p.x, p.y);
      ctx.stroke();
    };
    const endDraw = () => { drawing = false; };

    canvas.addEventListener('mousedown', startDraw);
    canvas.addEventListener('mousemove', moveDraw);
    window.addEventListener('mouseup', endDraw);
    canvas.addEventListener('touchstart', startDraw, { passive: true });
    canvas.addEventListener('touchmove', moveDraw, { passive: false });
    canvas.addEventListener('touchend', endDraw);

    document.getElementById('inv-clear-canvas').addEventListener('click', () => {
      ctx.clearRect(0, 0, canvas.width, canvas.height);
      hasDrawn = false;
    });

    let uploadedPhotoData = '';
    document.getElementById('inv-photo').addEventListener('change', (e) => {
      const file = e.target.files && e.target.files[0];
      if (!file) return;
      const reader = new FileReader();
      reader.onload = () => {
        const img = new Image();
        img.onload = () => {
          const maxW = 380;
          const scale = Math.min(1, maxW / img.width);
          const off = document.createElement('canvas');
          off.width = Math.round(img.width * scale);
          off.height = Math.round(img.height * scale);
          off.getContext('2d').drawImage(img, 0, 0, off.width, off.height);
          uploadedPhotoData = off.toDataURL('image/jpeg', 0.72);
        };
        img.src = reader.result;
      };
      reader.readAsDataURL(file);
    });

    document.getElementById('inv-save').addEventListener('click', () => {
      const problem = document.getElementById('inv-problem').value.trim();
      const ideas = document.getElementById('inv-ideas').value.trim();
      const improvement = document.getElementById('inv-improve').value.trim();
      if (!problem) {
        const err = document.getElementById('inv-err');
        err.textContent = t.needReflect;
        err.hidden = false;
        return;
      }
      if (!profile.inventions) profile.inventions = [];
      profile.inventions.push({
        id: 'inv-' + Date.now(),
        problem,
        ideas: ideas || '—',
        improvement: improvement || '—',
        sketch: hasDrawn ? canvas.toDataURL('image/png') : '',
        photo: uploadedPhotoData,
        createdAt: new Date().toISOString()
      });
      saveStore();
      renderHub();
    });
  }

  function renderPassportTab(panel, l, t, profile) {
    const records = Object.values(profile.completedMissions || {});
    const stageLabels = Object.fromEntries(t.stages);
    const weekAgo = Date.now() - 7 * 24 * 60 * 60 * 1000;
    const weeklyCount = records.filter((r) => new Date(r.completedAt).getTime() >= weekAgo).length;

    panel.innerHTML = `
      <div class="kk-rw-card">
        <div class="kk-rw-header" style="border-bottom:0;margin-bottom:6px;padding-bottom:0">
          <div>
            <h3>${t.passportTitle} · ${escapeHTML(profile.name)}</h3>
            <p>${t.passportDesc}</p>
          </div>
          <div class="kk-rw-toolbar no-print">
            <button type="button" class="kk-rw-btn primary" id="rw-passport-share">📤 ${t.shareBtn}</button>
            <button type="button" class="kk-rw-btn secondary" id="rw-passport-print">${t.printCard}</button>
          </div>
        </div>
        <p id="rw-passport-share-status" class="kk-rw-status" role="status" aria-live="polite"></p>
        <div class="kk-rw-notice">
          <strong>${t.weeklySummary}:</strong> ${weeklyCount} · ${records.length}/30 RealWorld
        </div>
      </div>

      ${records.length === 0 ? `<p class="kk-rw-meta" style="margin-top:16px">${t.noRecords}</p>` : `
        <div class="kk-rw-grid" style="margin-top:14px">
          ${records.slice().reverse().map((rec) => {
            const m = DATA.MISSIONS.find((x) => x.id === rec.missionId);
            const title = m ? m.title[l] : rec.missionId;
            return `
              <article class="kk-rw-card">
                <div class="kk-rw-meta">
                  ${rec.adultObserved ? '✅ ' + t.adultObserved : '📝 ' + t.selfReported} · ${escapeHTML(new Date(rec.completedAt).toLocaleDateString())}
                </div>
                <h3>${escapeHTML(title)}</h3>
                <p><strong>${escapeHTML(stageLabels[rec.stage] || rec.stage)}</strong></p>
                <p>${escapeHTML(rec.reflection)}</p>
                ${rec.adultNote ? `<div class="kk-rw-notice"><strong>${t.adultObserved}:</strong> ${escapeHTML(rec.adultNote)}</div>` : ''}
              </article>
            `;
          }).join('')}
        </div>
      `}
    `;

    document.getElementById('rw-passport-share').addEventListener('click', () => {
      sharePassportProgress(document.getElementById('rw-passport-share-status'));
    });
    document.getElementById('rw-passport-print').addEventListener('click', () => window.print());
  }

  function renderFamilyTab(panel, l, t, profile) {
    if (!state.adultUnlocked) {
      panel.innerHTML = `
        <div class="kk-rw-card">
          <h3>🔒 ${t.adultGateTitle}</h3>
          <p>${t.adultGatePrompt}</p>
          <div class="kk-rw-field" style="max-width:220px">
            <input id="rw-gate-ans" type="number" inputmode="numeric" placeholder="28">
          </div>
          <div id="rw-gate-err" class="kk-rw-error" hidden></div>
          <button type="button" class="kk-rw-btn primary" id="rw-gate-btn">${t.unlockAdult}</button>
        </div>
      `;
      document.getElementById('rw-gate-btn').addEventListener('click', () => {
        const val = Number(document.getElementById('rw-gate-ans').value);
        if (val === 28) {
          state.adultUnlocked = true;
          renderHub();
        } else {
          const err = document.getElementById('rw-gate-err');
          err.textContent = t.wrongGate;
          err.hidden = false;
        }
      });
      return;
    }

    const records = Object.values(profile.completedMissions || {});

    panel.innerHTML = `
      <div class="kk-rw-grid">
        <div class="kk-rw-card">
          <h3>${t.profilesTitle}</h3>
          ${store.profiles.map((p) => `
            <div class="kk-rw-toolbar" style="justify-content:space-between;padding:8px 0;border-bottom:1px solid #edf2ef">
              <span><strong>${escapeHTML(p.name)}</strong> (${escapeHTML(p.ageBand)})</span>
              ${p.id === profile.id
                ? `<span class="kk-rw-stage-badge">✓ ${t.activeLabel}</span>`
                : `<button type="button" class="kk-rw-btn secondary" data-switch-prof="${p.id}">${t.switchBtn}</button>`}
            </div>
          `).join('')}
          <div class="kk-rw-field" style="margin-top:10px">
            <input id="rw-new-name" type="text" placeholder="${t.namePh}" maxlength="40">
          </div>
          <div class="kk-rw-field">
            <select id="rw-new-age">
              <option value="4-6">4–6</option>
              <option value="7-9" selected>7–9</option>
              <option value="10-12">10–12</option>
            </select>
          </div>
          <button type="button" class="kk-rw-btn primary" id="rw-add-prof">${t.addProfile}</button>
        </div>

        <div class="kk-rw-card">
          <h3>${t.obsFormTitle}</h3>
          ${records.length === 0 ? `<p>${t.noRecords}</p>` : `
            <div class="kk-rw-field">
              <label for="rw-obs-m">${t.obsMission}</label>
              <select id="rw-obs-m">
                ${records.map((r) => {
                  const m = DATA.MISSIONS.find((x) => x.id === r.missionId);
                  return `<option value="${r.missionId}">${escapeHTML(m ? m.title[l] : r.missionId)}</option>`;
                }).join('')}
              </select>
            </div>
            <div class="kk-rw-field">
              <label for="rw-obs-s">${t.obsStage}</label>
              <select id="rw-obs-s">
                ${t.stages.map(([code, label]) => `<option value="${code}">${escapeHTML(label)}</option>`).join('')}
              </select>
            </div>
            <div class="kk-rw-field">
              <label for="rw-obs-n">${t.obsNote}</label>
              <textarea id="rw-obs-n" rows="2"></textarea>
            </div>
            <button type="button" class="kk-rw-btn primary" id="rw-save-obs">${t.saveObs}</button>
          `}
        </div>

        <div class="kk-rw-card">
          <h3>${t.partnerTitle}</h3>
          <p>${t.partnerDesc}</p>
          <div class="kk-rw-field">
            <input id="rw-pack-code" type="text" value="${escapeHTML(state.packInput)}" placeholder="${t.packCodePh}">
          </div>
          <button type="button" class="kk-rw-btn secondary" id="rw-load-pack">${t.loadPack}</button>
          <div class="kk-rw-toolbar" style="margin-top:8px">
            ${DATA.PARTNER_PACKS.map((pk) => `<button type="button" class="kk-rw-btn gold" data-quick-pack="${pk.code}" style="font-size:0.82rem!important">${escapeHTML(pk.code)}</button>`).join('')}
          </div>
          ${state.packMessage ? `<p class="kk-rw-status">${escapeHTML(state.packMessage)}</p>` : ''}
        </div>

        <div class="kk-rw-card">
          <h3>${t.tgpuTitle}</h3>
          <p>${t.tgpuNote}</p>
          <div class="kk-rw-toolbar">
            <a class="kk-rw-btn secondary" href="https://iqra.tgpu.my/" target="_blank" rel="noopener noreferrer">IQRA</a>
            <a class="kk-rw-btn secondary" href="https://academy.tgpu.my/" target="_blank" rel="noopener noreferrer">TGPU Academy / Learning Hub</a>
            <a class="kk-rw-btn secondary" href="https://tgpu.my/" target="_blank" rel="noopener noreferrer">TGPU Digital (AMAL &amp; Muthabbit)</a>
          </div>
        </div>
      </div>

      <div class="kk-rw-card" style="margin-top:16px">
        <h3>${t.privacyTitle}</h3>
        <label class="kk-rw-check">
          <input type="checkbox" id="rw-consent-chk" ${store.adultConsent ? 'checked' : ''}>
          <span>${t.consentLabel}</span>
        </label>
        <div class="kk-rw-toolbar" style="margin-top:12px">
          <button type="button" class="kk-rw-btn secondary" id="rw-export-btn">${t.exportJson}</button>
          ${state.confirmingDelete ? `
            <button type="button" class="kk-rw-btn danger" id="rw-confirm-del">${t.confirmDelete}</button>
            <button type="button" class="kk-rw-btn secondary" id="rw-cancel-del">${t.cancel}</button>
          ` : `
            <button type="button" class="kk-rw-btn danger" id="rw-del-btn">${t.deleteAll}</button>
          `}
        </div>
        <p id="rw-priv-status" class="kk-rw-status" role="status" aria-live="polite"></p>
      </div>
    `;

    panel.querySelectorAll('[data-switch-prof]').forEach((b) => {
      b.addEventListener('click', () => {
        store.activeProfileId = b.dataset.switchProf;
        saveStore();
        const p = getActiveProfile();
        state.filter.ageBand = p.ageBand;
        renderHub();
      });
    });

    document.getElementById('rw-add-prof').addEventListener('click', () => {
      const name = document.getElementById('rw-new-name').value.trim();
      const ageBand = document.getElementById('rw-new-age').value;
      if (!name) return;
      const id = 'p-' + Date.now();
      store.profiles.push({ id, name, ageBand, completedMissions: {}, inventions: [] });
      store.activeProfileId = id;
      saveStore();
      state.filter.ageBand = ageBand;
      renderHub();
    });

    const saveObsBtn = document.getElementById('rw-save-obs');
    if (saveObsBtn) {
      saveObsBtn.addEventListener('click', () => {
        const mId = document.getElementById('rw-obs-m').value;
        const stage = document.getElementById('rw-obs-s').value;
        const note = document.getElementById('rw-obs-n').value.trim();
        if (profile.completedMissions[mId]) {
          profile.completedMissions[mId].adultObserved = true;
          profile.completedMissions[mId].stage = stage;
          profile.completedMissions[mId].adultNote = note;
          saveStore();
          state.tab = 'passport';
          renderHub();
        }
      });
    }

    const applyPack = (code) => {
      const clean = String(code || '').trim().toUpperCase();
      const found = DATA.PARTNER_PACKS.find((pk) => pk.code === clean);
      if (!found) {
        state.packMessage = t.packMissing;
        renderHub();
        return;
      }
      store.activePackCode = found.code;
      saveStore();
      state.packMessage = '';
      state.tab = 'missions';
      renderHub();
    };

    document.getElementById('rw-load-pack').addEventListener('click', () => {
      state.packInput = document.getElementById('rw-pack-code').value;
      applyPack(state.packInput);
    });
    panel.querySelectorAll('[data-quick-pack]').forEach((b) => {
      b.addEventListener('click', () => applyPack(b.dataset.quickPack));
    });

    document.getElementById('rw-consent-chk').addEventListener('change', (e) => {
      store.adultConsent = e.target.checked;
      saveStore();
    });

    document.getElementById('rw-export-btn').addEventListener('click', () => {
      const blob = new Blob([JSON.stringify(store, null, 2)], { type: 'application/json' });
      const url = URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = 'khalifah-kecil-passport-backup.json';
      a.click();
      URL.revokeObjectURL(url);
    });

    const delBtn = document.getElementById('rw-del-btn');
    if (delBtn) {
      delBtn.addEventListener('click', () => {
        state.confirmingDelete = true;
        renderHub();
      });
    }
    const cancelDel = document.getElementById('rw-cancel-del');
    if (cancelDel) {
      cancelDel.addEventListener('click', () => {
        state.confirmingDelete = false;
        renderHub();
      });
    }
    const confirmDel = document.getElementById('rw-confirm-del');
    if (confirmDel) {
      confirmDel.addEventListener('click', () => {
        localStorage.removeItem(STORAGE_KEY);
        store = loadStore();
        state.confirmingDelete = false;
        renderHub();
        const st = document.getElementById('rw-priv-status');
        if (st) st.textContent = t.deletedMsg;
      });
    }
  }

  // Sync with language switcher changes inside main and landing page
  window.addEventListener('kk-lang-change', () => {
    mountLandingShareButton();
    renderHub();
  });
  new MutationObserver(() => {
    const landingShareBtn = document.getElementById('kk-landing-share-btn');
    if (landingShareBtn) landingShareBtn.textContent = '📤 ' + UI[getLang()].shareBtn;
  }).observe(document.documentElement, { attributes: true, attributeFilter: ['lang'] });

  mountLandingShareButton();
  renderHub();
})();
