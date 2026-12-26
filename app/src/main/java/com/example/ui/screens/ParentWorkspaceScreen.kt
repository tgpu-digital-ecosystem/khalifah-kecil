package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.AudioSettings
import com.example.data.GameCatalog
import com.example.data.KhalifaAppState
import com.example.data.LocalizedText
import com.example.data.ReviewStatus
import com.example.data.isMissionPlayable
import com.example.data.UiStrings
import com.example.ui.components.LanguageSwitcherRow
import com.example.ui.theme.CoralJoy
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import kotlin.math.roundToInt

@Composable
fun ParentWorkspaceScreen(
    appState: KhalifaAppState,
    onLanguageChange: (AppLanguage) -> Unit,
    onAddProfile: (name: String, age: Int) -> Unit,
    onSwitchProfile: (profileId: String) -> Unit,
    onUpdateAudio: ((AudioSettings) -> AudioSettings) -> Unit,
    onAddObservation: (missionId: String, stage: String, note: String) -> Unit,
    onTestChime: () -> Unit,
    onDeleteAllData: () -> Unit,
    modifier: Modifier = Modifier
) {
    val language = appState.language
    var unlocked by remember { mutableStateOf(false) }

    val owner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    androidx.compose.runtime.DisposableEffect(owner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_STOP) unlocked = false
        }
        owner.lifecycle.addObserver(observer)
        onDispose { owner.lifecycle.removeObserver(observer) }
    }
    if (!unlocked) {
        GuardianCredentialGate(
            language = language,
            onUnlocked = { unlocked = true },
            modifier = modifier
        )
        return
    }

    val activeProfile = appState.activeProfile
    val playableMissionRecords = activeProfile.missionRecords.filterKeys { id -> GameCatalog.missions.any { it.id == id && isMissionPlayable(it) } }
    var newChildName by remember { mutableStateOf("") }
    var newChildAge by remember { mutableIntStateOf(7) }
    var obsNote by remember { mutableStateOf("") }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    val pendingScholarCount = remember {
        GameCatalog.missions.count { it.reviewStatus == ReviewStatus.SCHOLAR_REVIEW_REQUIRED }
    }
    val reviewedCount = remember {
        GameCatalog.missions.count { it.reviewStatus == ReviewStatus.REVIEWED_EDUCATIONAL }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 720.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = LocalizedText("Parent & Guardian Space", "Ruang Ibu Bapa & Penjaga", "مساحة ولي الأمر").get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = EmeraldDeep
                    )
                    Text(
                        text = LocalizedText(
                            "Zero ads · Zero tracking · Local-only family controls",
                            "Tiada iklan · Tiada penjejakan · Kawalan keluarga setempat",
                            "بدون إعلانات · بدون تتبع · تحكم عائلي محلي فقط"
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )
                }
                OutlinedButton(
                    onClick = { unlocked = false },
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("parent_lock_btn")
                ) {
                    Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(LocalizedText("Lock", "Kunci", "قفل").get(language))
                }
            }

            // Language & Future Locales Card
            ParentCard(title = LocalizedText("Language & Localization", "Bahasa & Penyetempatan", "اللغة والترجمة").get(language)) {
                LanguageSwitcherRow(current = language, onSelect = onLanguageChange)
                Text(
                    text = UiStrings.futureLocalesNote(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted
                )
            }

            // Multi-child Profiles
            ParentCard(title = LocalizedText("Child Profiles (${appState.profiles.size})", "Profil Anak (${appState.profiles.size})", "ملفات الأطفال (${appState.profiles.size})").get(language)) {
                appState.profiles.forEach { prof ->
                    val isActive = prof.id == appState.activeProfileId
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSwitchProfile(prof.id) }
                            .testTag("parent_profile_${prof.id}"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isActive) EmeraldSoft else CreamCardAlt,
                        border = BorderStroke(1.dp, if (isActive) EmeraldPrimary else CreamBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${prof.name} (${prof.age}) · ${prof.missionRecords.size} ${LocalizedText("missions", "misi", "مهام").get(language)}",
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            if (isActive) {
                                Text(
                                    text = LocalizedText("Active", "Aktif", "نشط").get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldDeep,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = newChildName,
                        onValueChange = { if (it.length <= 24) newChildName = it },
                        placeholder = { Text(LocalizedText("Add sibling nickname", "Tambah nama panggilan", "أضف اسم طفل آخر").get(language)) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("parent_new_child_input")
                    )
                    Button(
                        onClick = {
                            if (newChildName.isNotBlank()) {
                                onAddProfile(newChildName, newChildAge)
                                newChildName = ""
                            }
                        },
                        enabled = newChildName.isNotBlank(),
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("parent_add_child_btn")
                    ) {
                        Text(LocalizedText("Add", "Tambah", "إضافة").get(language))
                    }
                }
            }

            // Screen-Time & Audio Preferences
            ParentCard(title = LocalizedText("Playtime, Audio & Comfort", "Masa Bermain, Audio & Keselesaan", "وقت اللعب والصوت والراحة").get(language)) {
                Text(
                    text = LocalizedText(
                        "Daily break reminder: ${appState.audioSettings.dailyLimitMinutes} minutes (Played this session: ${appState.sessionMinutesPlayed} min)",
                        "Peringatan rehat harian: ${appState.audioSettings.dailyLimitMinutes} minit (Sesi ini: ${appState.sessionMinutesPlayed} min)",
                        "تنبيه الاستراحة اليومي: ${appState.audioSettings.dailyLimitMinutes} دقيقة (الجلسة الحالية: ${appState.sessionMinutesPlayed} د)"
                    ).get(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = InkDark
                )
                Slider(
                    value = appState.audioSettings.dailyLimitMinutes.toFloat(),
                    onValueChange = { v -> onUpdateAudio { it.copy(dailyLimitMinutes = v.roundToInt()) } },
                    valueRange = 10f..90f,
                    steps = 7,
                    colors = SliderDefaults.colors(thumbColor = EmeraldPrimary, activeTrackColor = EmeraldPrimary),
                    modifier = Modifier.testTag("parent_playtime_slider")
                )

                ToggleRow(
                    label = LocalizedText("Gentle break reminders", "Peringatan rehat lembut", "تنبيهات استراحة لطيفة").get(language),
                    checked = appState.audioSettings.breakRemindersEnabled,
                    tag = "parent_toggle_breaks",
                    onChange = { v -> onUpdateAudio { it.copy(breakRemindersEnabled = v) } }
                )
                ToggleRow(
                    label = LocalizedText("Sound effects (SFX)", "Kesan bunyi (SFX)", "المؤثرات الصوتية").get(language),
                    checked = appState.audioSettings.sfxEnabled,
                    tag = "parent_toggle_sfx",
                    onChange = { v -> onUpdateAudio { it.copy(sfxEnabled = v) } }
                )
                ToggleRow(
                    label = LocalizedText("Nature ambient breeze (off by default)", "Bunyi alam lembut (mati lalai)", "أصوات الطبيعة الهادئة (مغلق افتراضيًا)").get(language),
                    checked = appState.audioSettings.ambientEnabled,
                    tag = "parent_toggle_ambient",
                    onChange = { v -> onUpdateAudio { it.copy(ambientEnabled = v) } }
                )
                ToggleRow(
                    label = LocalizedText("Voice narration cues (reserved)", "Panduan suara (disediakan)", "إرشادات السرد الصوتي").get(language),
                    checked = appState.audioSettings.narrationEnabled,
                    tag = "parent_toggle_narration",
                    onChange = { v -> onUpdateAudio { it.copy(narrationEnabled = v) } }
                )
                ToggleRow(
                    label = LocalizedText("Reduced motion", "Kurangkan animasi", "تقليل الحركة").get(language),
                    checked = appState.audioSettings.reducedMotion,
                    tag = "parent_toggle_motion",
                    onChange = { v -> onUpdateAudio { it.copy(reducedMotion = v) } }
                )
                ToggleRow(
                    label = LocalizedText("High graphics (60 FPS particles & glow)", "Grafik tinggi (60 FPS & partikel)", "رسومات عالية (60 إطارًا ومؤثرات)").get(language),
                    checked = appState.audioSettings.qualityMode != "smooth",
                    tag = "parent_toggle_quality",
                    onChange = { v -> onUpdateAudio { it.copy(qualityMode = if (v) "high" else "smooth") } }
                )

                OutlinedButton(
                    onClick = onTestChime,
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("parent_test_chime_btn")
                ) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(LocalizedText("Test Gentle Chime", "Uji Bunyi Lembut", "اختبار النغمة الهادئة").get(language))
                }
            }

            // Adult Observation Notes
            ParentCard(title = LocalizedText("Adult Observation Notes", "Nota Pemerhatian Dewasa", "ملاحظات ولي الأمر").get(language)) {
                if (playableMissionRecords.isEmpty()) {
                    Text(
                        text = LocalizedText(
                            "Once your child completes a mission, you can record a gentle real-world observation here.",
                            "Apabila anak selesai misi, anda boleh catat pemerhatian dunia sebenar di sini.",
                            "بعد إتمام الطفل لأي مهمة، يمكنك تسجيل ملاحظة تربوية هنا."
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )
                } else {
                    val firstPending = playableMissionRecords.values.firstOrNull { !it.adultObserved }
                        ?: playableMissionRecords.values.first()
                    val missionTitle = GameCatalog.missions.firstOrNull { it.id == firstPending.missionId }?.title?.get(language)
                        ?: firstPending.missionId
                    Text(
                        text = "${LocalizedText("Selected mission", "Misi dipilih", "المهمة المحددة").get(language)}: $missionTitle",
                        style = MaterialTheme.typography.titleSmall,
                        color = EmeraldDeep
                    )
                    OutlinedTextField(
                        value = obsNote,
                        onValueChange = { if (it.length <= 240) obsNote = it },
                        placeholder = { Text(LocalizedText("e.g. Practised patiently at home today", "cth: Berlatih dengan sabar di rumah", "مثال: تدرّب بصبر في المنزل اليوم").get(language)) },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("parent_obs_input")
                    )
                    Button(
                        onClick = {
                            onAddObservation(firstPending.missionId, "demonstrated_independently", obsNote)
                            obsNote = ""
                        },
                        enabled = obsNote.isNotBlank(),
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("parent_save_obs_btn")
                    ) {
                        Text(LocalizedText("Mark Observed", "Tandakan Diperhati", "تأكيد الملاحظة").get(language))
                    }
                }
            }

            // Offline Family Ideas
            ParentCard(title = LocalizedText("Offline Family Activity Ideas", "Idea Aktiviti Keluarga Luar Talian", "أفكار أنشطة عائلية بعيدًا عن الشاشة").get(language)) {
                GameCatalog.offlineFamilyIdeas.forEach { idea ->
                    Surface(shape = RoundedCornerShape(14.dp), color = CreamCardAlt, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(idea.emoji, fontSize = 22.sp)
                            Column {
                                Text(idea.title.get(language), style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text(idea.description.get(language), style = MaterialTheme.typography.bodySmall, color = InkMuted)
                            }
                        }
                    }
                }
            }

            // Content Review Register Summary
            ParentCard(title = LocalizedText("Content Review Register", "Daftar Semakan Kandungan", "سجل مراجعة المحتوى").get(language)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = GoldWarm)
                    Text(
                        text = LocalizedText(
                            "$reviewedCount education-reviewed missions · $pendingScholarCount religious/values drafts awaiting formal scholar sign-off.",
                            "$reviewedCount misi disemak pendidikan · $pendingScholarCount draf nilai menunggu semakan ulama rasmi.",
                            "$reviewedCount مهمة مراجعة تربويًا · $pendingScholarCount مسودات قيم بانتظار اعتماد المختصين."
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = InkDark
                    )
                }
                Text(
                    text = LocalizedText(
                        "Governance: Zero fabricated endorsements, zero ads, zero chat, zero public child profiles.",
                        "Tadbir urus: Tiada pengesahan palsu, tiada iklan, tiada sembang, tiada profil awam.",
                        "الحوكمة: بدون تأييدات مختلقة، بدون إعلانات، بدون محادثات عامة، بدون ملفات عامة."
                    ).get(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = InkMuted
                )
            }

            // Privacy Consent, Export & Delete Data
            ParentCard(title = LocalizedText("Privacy & Local Data Controls", "Privasi & Kawalan Data", "الخصوصية والتحكم بالبيانات").get(language)) {
                Text(LocalizedText(
                    "Progress is stored only on this device. Export and external sharing are disabled. Withdraw consent by deleting all local data.",
                    "Kemajuan tersimpan hanya pada peranti ini. Perkongsian luar dinyahdayakan. Tarik persetujuan dengan memadam semua data.",
                    "يُحفظ التقدم على هذا الجهاز فقط. المشاركة الخارجية معطلة. اسحب الموافقة بحذف جميع البيانات المحلية."
                ).get(language), style = MaterialTheme.typography.bodyMedium, color = InkDark)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { showDeleteConfirm = true },
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, CoralJoy),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("parent_delete_btn")
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, tint = CoralJoy, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(LocalizedText("Delete All", "Padam Semua", "حذف الكل").get(language), color = CoralJoy)
                    }
                }
            }

            ParentCard(
                title = LocalizedText("About Khalifa World", "Tentang Khalifa World", "حول عالم خليفة").get(language)
            ) {
                com.example.ui.components.KhalifaBrandBadge(
                    language = language,
                    compact = false,
                    showSubtitle = true
                )
                Text(
                    text = LocalizedText(
                        "KHALIFA WORLD 4.0 (4.0.0-alpha) — An educational initiative inside TGPU Digital Ecosystem. Offline-first, zero ads, zero tracking.",
                        "KHALIFA WORLD 4.0 (4.0.0-alpha) — Inisiatif pendidikan dalam Ekosistem Digital TGPU. Luar talian sepenuhnya, tiada iklan, tiada penjejakan.",
                        "عالم خليفة 4.0 (4.0.0-alpha) — مبادرة تعليمية ضمن منظومة TGPU الرقمية. يعمل دون إنترنت، بدون إعلانات، بدون تتبّع."
                    ).get(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted
                )
                Text(
                    text = LocalizedText(
                        "Arabic typography: Noto Kufi Arabic (SIL Open Font License 1.1, bundled offline in assets/fonts/OFL.txt).",
                        "Tipografi Arab: Noto Kufi Arabic (Lesen Fon Terbuka SIL 1.1, disertakan luar talian di assets/fonts/OFL.txt).",
                        "الخط العربي: Noto Kufi Arabic (رخصة الخط المفتوح SIL 1.1، مضمّن دون إنترنت في assets/fonts/OFL.txt)."
                    ).get(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = InkMuted
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            containerColor = CreamSurface,
            title = { Text(LocalizedText("Delete All Local Data?", "Padam Semua Data Setempat?", "حذف جميع البيانات المحلية؟").get(language)) },
            text = {
                Text(
                    LocalizedText(
                        "This permanently erases all child profiles, villages, missions, and inventions stored on this device.",
                        "Ini akan memadam semua profil anak, kampung, misi dan ciptaan pada peranti ini.",
                        "سيؤدي هذا إلى حذف جميع ملفات الأطفال والقرى والمهام والاختراعات نهائيًا من هذا الجهاز."
                    ).get(language)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteConfirm = false
                        onDeleteAllData()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralJoy),
                    modifier = Modifier.testTag("parent_confirm_delete_btn")
                ) {
                    Text(LocalizedText("Delete Permanently", "Padam Kekal", "حذف نهائي").get(language), color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(LocalizedText("Cancel", "Batal", "إلغاء").get(language))
                }
            }
        )
    }
}

@Composable
private fun ParentCard(title: String, content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = EmeraldDeep)
            content()
        }
    }
}

@Composable
private fun ToggleRow(
    label: String,
    checked: Boolean,
    tag: String,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable { onChange(!checked) }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = InkDark, modifier = Modifier.weight(1f).padding(end = 8.dp))
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(checkedThumbColor = CreamSurface, checkedTrackColor = EmeraldPrimary),
            modifier = Modifier.testTag(tag)
        )
    }
}
