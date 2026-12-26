package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.animation.core.animateFloat
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppLanguage
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.MissionDef
import com.example.data.MissionRecord
import com.example.data.isMissionPlayable
import com.example.data.UiStrings
import com.example.data.WorldRegion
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
import com.example.ui.theme.LavenderPastel
import com.example.ui.theme.SkyDeep
import com.example.ui.theme.SkyPastel

@Composable
fun WorldMapScreen(
    language: AppLanguage,
    selectedRegion: WorldRegion,
    missionRecords: Map<String, MissionRecord>,
    activeMission: MissionDef?,
    reducedMotion: Boolean = false,
    onSelectRegion: (WorldRegion) -> Unit,
    onOpenMission: (MissionDef) -> Unit,
    onCloseMission: () -> Unit,
    onCompleteMission: (mission: MissionDef, reflection: String, stage: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val regionMissions = remember(selectedRegion) {
        GameCatalog.missions.filter { it.region == selectedRegion }
    }
    val playableMissions = GameCatalog.missions.filter(::isMissionPlayable)
    val completedTotal = playableMissions.count { missionRecords.containsKey(it.id) }
    val totalMissions = playableMissions.size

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
                        text = LocalizedText("Khalifa World Atlas", "Atlas Dunia Khalifa", "أطلس عالم خليفة").get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = EmeraldDeep
                    )
                    Text(
                        text = LocalizedText(
                            "$completedTotal / $totalMissions missions explored across 4 playable regions",
                            "$completedTotal / $totalMissions misi diterokai di 4 zon aktif",
                            "$completedTotal / $totalMissions مهمة عبر 4 مناطق قابلة للّعب"
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(EmeraldSoft)
                        .border(1.dp, EmeraldPrimary.copy(alpha = 0.35f), RoundedCornerShape(999.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "$completedTotal/$totalMissions",
                        style = MaterialTheme.typography.labelLarge,
                        color = EmeraldDeep
                    )
                }
            }

            // Interactive Illustrated Oasis Archipelago Map Canvas
            InteractiveArchipelagoMap(
                selectedRegion = selectedRegion,
                missionRecords = missionRecords,
                reducedMotion = reducedMotion,
                language = language,
                onSelectRegion = onSelectRegion
            )

            // Horizontal region selector chips (accessible quick jump)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                WorldRegion.entries.forEach { region ->
                    val selected = region == selectedRegion
                    val regAccent = Color(region.accentHex)
                    val regName = GameCatalog.regionNames[region]?.get(language) ?: region.id
                    Surface(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clickable { onSelectRegion(region) }
                            .testTag("region_chip_${region.id}"),
                        shape = RoundedCornerShape(999.dp),
                        color = if (selected) regAccent else CreamSurface,
                        border = BorderStroke(1.5.dp, if (selected) regAccent else CreamBorder),
                        shadowElevation = if (selected) 3.dp else 0.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = regName,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) Color.White else InkDark,
                                fontWeight = FontWeight.Bold
                            )
                            if (!region.isPlayableInP0 || region == WorldRegion.JOURNEY_OF_FAITH) {
                                Icon(
                                    Icons.Rounded.Lock,
                                    contentDescription = LocalizedText("Coming soon", "Akan datang", "قريبًا").get(language),
                                    tint = if (selected) Color.White else InkMuted,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Selected Region Hero Card
            val accent = Color(selectedRegion.accentHex)
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = accent.copy(alpha = 0.12f),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(CreamSurface)
                            .border(1.5.dp, accent.copy(alpha = 0.4f), RoundedCornerShape(18.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        com.example.ui.components.ExplorerStarIcon(size = 30.dp, tint = accent)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = GameCatalog.regionNames[selectedRegion]?.get(language) ?: "",
                            style = MaterialTheme.typography.titleLarge,
                            color = InkDark
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = GameCatalog.regionDescriptions[selectedRegion]?.get(language) ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    }
                }
            }

            if (!selectedRegion.isPlayableInP0) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = LavenderPastel,
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = LocalizedText(
                                "Planned Roadmap Region — Preview Only",
                                "Zon Pelan Hala Tuju — Pratonton Sahaja",
                                "منطقة مخطط لها ضمن خارطة الطريق — معاينة فقط"
                            ).get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark
                        )
                        Text(
                            text = if (selectedRegion == WorldRegion.RAMADAN_VILLAGE) {
                                LocalizedText(
                                    "Scheduled for P1: Seasonal lanterns, kindness sharing calendar, and gentle gratitude stories (pending formal scholar review).",
                                    "Dijadualkan untuk P1: Lampu bermusim, kalendar berkongsi kebaikan dan kisah syukur (menunggu semakan ulama).",
                                    "مجدولة للمرحلة P1: فوانيس موسمية وتقويم مشاركة الخير وقصص امتنان (بانتظار مراجعة المختصين)."
                                ).get(language)
                            } else {
                                LocalizedText(
                                    "Scheduled for P2: Explore diverse communities, architecture, crafts, and welcoming heritage.",
                                    "Dijadualkan untuk P2: Terokai komuniti pelbagai budaya, seni bina, kraf dan warisan.",
                                    "مجدولة للمرحلة P2: استكشاف المجتمعات المتنوعة والعمارة والحرف والتراث."
                                ).get(language)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMuted
                        )
                    }
                }
            } else {
                if (selectedRegion == WorldRegion.JOURNEY_OF_FAITH) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = GoldSoft,
                        border = BorderStroke(1.dp, GoldWarm),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Shield, contentDescription = null, tint = GoldWarm)
                            Text(
                                text = LocalizedText(
                                    "Locked — pending formal scholar review. Zero religious scoring or rankings.",
                                    "Dikunci — menunggu semakan ulama rasmi. Tiada pemarkahan ibadah.",
                                    "مغلقة — بانتظار مراجعة المختصين الشرعيين. بدون أي تقييم ديني."
                                ).get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = InkDark
                            )
                        }
                    }
                }

                regionMissions.forEach { mission ->
                    val record = if (isMissionPlayable(mission)) missionRecords[mission.id] else null
                    MissionCard(
                        mission = mission,
                        record = record,
                        language = language,
                        onClick = { onOpenMission(mission) }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (activeMission != null && isMissionPlayable(activeMission)) {
        MissionDetailDialog(
            mission = activeMission,
            existingRecord = missionRecords[activeMission.id],
            language = language,
            onDismiss = onCloseMission,
            onSave = { reflection, stage -> onCompleteMission(activeMission, reflection, stage) }
        )
    }
}

@Composable
private fun MissionCard(
    mission: MissionDef,
    record: MissionRecord?,
    language: AppLanguage,
    onClick: () -> Unit
) {
    val isDone = record != null
    val needsScholar = !isMissionPlayable(mission)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !needsScholar, onClick = onClick)
            .testTag("mission_card_${mission.id}"),
        shape = RoundedCornerShape(22.dp),
        color = if (isDone) EmeraldSoft.copy(alpha = 0.65f) else CreamSurface,
        border = BorderStroke(if (isDone) 1.5.dp else 1.dp, if (isDone) EmeraldPrimary else CreamBorder),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isDone) CreamSurface else CreamCardAlt),
                    contentAlignment = Alignment.Center
                ) {
                    Text(mission.emoji, fontSize = 24.sp)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = mission.title.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                    Text(
                        text = if (needsScholar) LocalizedText("Locked for scholar review", "Dikunci untuk semakan ulama", "مغلقة بانتظار المراجعة الشرعية").get(language)
                            else "${mission.valueKey} · ${mission.durationMin} min · +${mission.rewardCoins} 🪙",
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMuted
                    )
                }
                if (isDone) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = UiStrings.doneLabel(language),
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Text(
                text = if (needsScholar) LocalizedText("Preview unavailable until formal review.", "Pratonton tidak tersedia sehingga semakan rasmi.", "المعاينة غير متاحة حتى إتمام المراجعة الرسمية.").get(language)
                    else mission.prompt.get(language),
                style = MaterialTheme.typography.bodySmall,
                color = InkMuted,
                maxLines = 2
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(if (needsScholar) GoldSoft else SkyPastel)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(
                            if (needsScholar) Icons.Rounded.Shield else Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = if (needsScholar) GoldWarm else SkyDeep,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = if (needsScholar) UiStrings.reviewPendingLabel(language) else UiStrings.reviewedLabel(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkDark
                        )
                    }
                }
                if (!needsScholar && record?.adultObserved == true) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(EmeraldSoft)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = LocalizedText("Adult observed", "Disahkan dewasa", "بملاحظة الأهل").get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldDeep
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MissionDetailDialog(
    mission: MissionDef,
    existingRecord: MissionRecord?,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSave: (reflection: String, stage: String) -> Unit
) {
    var reflection by remember { mutableStateOf(existingRecord?.reflection?.takeUnless { it == "-" } ?: "") }
    var stage by remember { mutableStateOf(existingRecord?.stage ?: "practised_with_help") }

    val stages = listOf(
        "introduced" to LocalizedText("Introduced", "Baru kenal", "تعرّف أولي"),
        "practised_with_help" to LocalizedText("With help", "Dengan bantuan", "بمساعدة"),
        "demonstrated_independently" to LocalizedText("By myself", "Sendiri", "بنفسي")
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 24.dp)
                .widthIn(max = 560.dp),
            shape = RoundedCornerShape(28.dp),
            color = CreamSurface,
            border = BorderStroke(1.5.dp, CreamBorder),
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(EmeraldSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(mission.emoji, fontSize = 24.sp)
                        }
                        Column {
                            Text(mission.title.get(language), style = MaterialTheme.typography.titleLarge, color = EmeraldDeep)
                            Text("${mission.valueKey} · ${mission.sourceRef}", style = MaterialTheme.typography.labelSmall, color = InkMuted)
                        }
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("mission_dialog_close")) {
                        Icon(Icons.Rounded.Close, contentDescription = UiStrings.back(language))
                    }
                }

                Text(mission.prompt.get(language), style = MaterialTheme.typography.bodyLarge, color = InkDark)

                Surface(shape = RoundedCornerShape(16.dp), color = EmeraldSoft, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = LocalizedText("Real-World Action", "Aktiviti Dunia Sebenar", "نشاط في العالم الحقيقي").get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = EmeraldDeep
                        )
                        Text(mission.offlineAction.get(language), style = MaterialTheme.typography.bodyMedium, color = InkDark)
                    }
                }

                Surface(shape = RoundedCornerShape(16.dp), color = CoralSoft, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = LocalizedText("Safety Note", "Nota Keselamatan", "ملاحظة السلامة").get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkDark
                        )
                        Text(mission.safetyNote.get(language), style = MaterialTheme.typography.bodySmall, color = InkDark)
                    }
                }

                Text(
                    text = LocalizedText("How did it go?", "Bagaimana percubaan kamu?", "كيف كانت التجربة؟").get(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = InkDark
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    stages.forEach { (id, label) ->
                        val selected = stage == id
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (selected) EmeraldPrimary else CreamCardAlt)
                                .border(1.dp, if (selected) EmeraldDeep else CreamBorder, RoundedCornerShape(14.dp))
                                .clickable { stage = id }
                                .padding(horizontal = 6.dp, vertical = 8.dp)
                                .testTag("mission_stage_$id"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) Color.White else InkDark,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = reflection,
                    onValueChange = { if (it.length <= 280) reflection = it },
                    label = { Text(UiStrings.reflectionHint(language)) },
                    minLines = 2,
                    maxLines = 4,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = EmeraldPrimary,
                        unfocusedBorderColor = CreamBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mission_reflection_input")
                )

                Button(
                    onClick = { onSave(reflection, stage) },
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("mission_save_button")
                ) {
                    Text(UiStrings.saveMission(language), style = MaterialTheme.typography.titleSmall, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun InteractiveArchipelagoMap(
    selectedRegion: WorldRegion,
    missionRecords: Map<String, MissionRecord>,
    reducedMotion: Boolean,
    language: AppLanguage,
    onSelectRegion: (WorldRegion) -> Unit
) {
    val wavePhase = if (!reducedMotion) {
        val inf = androidx.compose.animation.core.rememberInfiniteTransition(label = "atlas_wave")
        val v by inf.animateFloat(
            initialValue = 0f,
            targetValue = 6.283185f,
            animationSpec = androidx.compose.animation.core.infiniteRepeatable(
                animation = androidx.compose.animation.core.tween(6000, easing = androidx.compose.animation.core.LinearEasing),
                repeatMode = androidx.compose.animation.core.RepeatMode.Restart
            ),
            label = "wave"
        )
        v
    } else 0f

    // Normalized island coordinates (x, y) across the illustrated oasis archipelago
    val nodes = remember {
        listOf(
            Triple(WorldRegion.MY_VILLAGE, 0.22f, 0.62f),
            Triple(WorldRegion.GARDEN_OF_AMANAH, 0.42f, 0.34f),
            Triple(WorldRegion.SOUQ_OF_HONESTY, 0.56f, 0.68f),
            Triple(WorldRegion.CITY_OF_KNOWLEDGE, 0.78f, 0.36f),
            Triple(WorldRegion.JOURNEY_OF_FAITH, 0.80f, 0.72f),
            Triple(WorldRegion.RAMADAN_VILLAGE, 0.16f, 0.24f),
            Triple(WorldRegion.WORLD_OF_CULTURES, 0.50f, 0.16f)
        )
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = Color(0xFFD2ECEA),
        border = BorderStroke(1.8.dp, GoldWarm.copy(alpha = 0.55f)),
        shadowElevation = 5.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(236.dp)
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        listOf(Color(0xFFC2E7EC), Color(0xFF9AD3DC), Color(0xFF81C2CE))
                    )
                )
                .pointerInput(nodes) {
                    detectTapGestures { offset ->
                        val w = size.width.toFloat()
                        val h = size.height.toFloat()
                        val hit = nodes.minByOrNull { (_, nx, ny) ->
                            kotlin.math.hypot(offset.x - w * nx, offset.y - h * ny)
                        }
                        if (hit != null) {
                            val d = kotlin.math.hypot(offset.x - w * hit.second, offset.y - h * hit.third)
                            if (d < 78f) onSelectRegion(hit.first)
                        }
                    }
                }
                .testTag("interactive_world_map_canvas")
        ) {
            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Animated turquoise ocean wave lines
                for (row in 0..4) {
                    val wy = h * (0.14f + row * 0.19f)
                    val shift = kotlin.math.sin(wavePhase + row * 1.1f) * 14f
                    drawLine(
                        color = Color.White.copy(alpha = 0.24f),
                        start = androidx.compose.ui.geometry.Offset(w * 0.06f + shift, wy),
                        end = androidx.compose.ui.geometry.Offset(w * 0.26f + shift, wy),
                        strokeWidth = 3f,
                        cap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    drawLine(
                        color = Color.White.copy(alpha = 0.20f),
                        start = androidx.compose.ui.geometry.Offset(w * 0.64f - shift, wy + 12f),
                        end = androidx.compose.ui.geometry.Offset(w * 0.88f - shift, wy + 12f),
                        strokeWidth = 3f,
                        cap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                }

                // Ornate Brass Compass Rose in bottom-left corner
                val compC = androidx.compose.ui.geometry.Offset(w * 0.09f, h * 0.84f)
                drawCircle(Color(0x30FBF7EE), 22f, compC)
                drawCircle(GoldWarm.copy(alpha = 0.7f), 22f, compC, style = androidx.compose.ui.graphics.drawscope.Stroke(2f))
                drawLine(GoldWarm, androidx.compose.ui.geometry.Offset(compC.x, compC.y - 17f), androidx.compose.ui.geometry.Offset(compC.x, compC.y + 17f), strokeWidth = 2.4f)
                drawLine(GoldWarm, androidx.compose.ui.geometry.Offset(compC.x - 17f, compC.y), androidx.compose.ui.geometry.Offset(compC.x + 17f, compC.y), strokeWidth = 2.4f)
                drawCircle(EmeraldDeep, 4f, compC)

                // Golden Dotted Caravan Trails connecting playable regions
                val pathPairs = listOf(0 to 1, 0 to 2, 1 to 2, 1 to 3, 2 to 4, 3 to 4)
                pathPairs.forEach { (a, b) ->
                    val p1 = androidx.compose.ui.geometry.Offset(w * nodes[a].second, h * nodes[a].third)
                    val p2 = androidx.compose.ui.geometry.Offset(w * nodes[b].second, h * nodes[b].third)
                    drawLine(
                        color = Color(0xFFFBF3DC).copy(alpha = 0.72f),
                        start = p1,
                        end = p2,
                        strokeWidth = 3.5f,
                        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 8f), wavePhase * 6f)
                    )
                }

                // Illustrated Oasis Islands + Architectural Landmarks
                nodes.forEach { (region, nx, ny) ->
                    val cx = w * nx
                    val cy = h * ny
                    val isSelected = region == selectedRegion
                    val regColor = Color(region.accentHex)
                    val regionMissions = GameCatalog.missions.filter { it.region == region && isMissionPlayable(it) }
                    val doneCount = regionMissions.count { missionRecords.containsKey(it.id) }

                    // Sandy shore halo & emerald island base
                    drawOval(
                        color = Color(0xFFF3E2BC),
                        topLeft = androidx.compose.ui.geometry.Offset(cx - 38f, cy - 12f),
                        size = androidx.compose.ui.geometry.Size(76f, 34f)
                    )
                    drawOval(
                        color = if (region.isPlayableInP0 && region != WorldRegion.JOURNEY_OF_FAITH) Color(0xFF8CC46E) else Color(0xFF9DB8B5),
                        topLeft = androidx.compose.ui.geometry.Offset(cx - 32f, cy - 10f),
                        size = androidx.compose.ui.geometry.Size(64f, 26f)
                    )

                    // Pulsing golden selection ring
                    if (isSelected) {
                        val pulse = 42f + kotlin.math.sin(wavePhase * 2f) * 3.5f
                        drawOval(
                            color = Color(0xFFF3C65F),
                            topLeft = androidx.compose.ui.geometry.Offset(cx - pulse, cy - pulse * 0.45f),
                            size = androidx.compose.ui.geometry.Size(pulse * 2f, pulse * 0.9f),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.2f)
                        )
                    }

                    // Miniature architectural landmark dome/pavilion on each island
                    drawRoundRect(
                        color = Color(0xFFFBF2DC),
                        topLeft = androidx.compose.ui.geometry.Offset(cx - 12f, cy - 16f),
                        size = androidx.compose.ui.geometry.Size(24f, 16f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f)
                    )
                    drawCircle(regColor, 12f, androidx.compose.ui.geometry.Offset(cx, cy - 18f))
                    drawCircle(Color(0xFFF3C65F), 3.2f, androidx.compose.ui.geometry.Offset(cx, cy - 31f))

                    // Mastery stars under each playable island
                    if (region.isPlayableInP0 && region != WorldRegion.JOURNEY_OF_FAITH) {
                        for (s in 0 until 4) {
                            val sx = cx - 12f + s * 8f
                            drawCircle(
                                color = if (s < doneCount) Color(0xFFF3C65F) else Color(0x66182420),
                                radius = 2.6f,
                                center = androidx.compose.ui.geometry.Offset(sx, cy + 16f)
                            )
                        }
                    }
                }
            }

            // Floating Map Legend Badge
            Surface(
                modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
                shape = RoundedCornerShape(999.dp),
                color = EmeraldDeep.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, GoldWarm.copy(alpha = 0.6f))
            ) {
                Text(
                    text = LocalizedText("Tap any island to travel", "Ketuk pulau untuk teroka", "انقر على أي جزيرة للاستكشاف").get(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = GoldSoft,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
        }
    }
}
