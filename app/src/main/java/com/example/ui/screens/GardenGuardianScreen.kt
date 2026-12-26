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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SageLeaf
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SkyDeep
import com.example.ui.theme.SkyPastel
import com.example.ui.theme.TurquoiseSoft

private enum class GardenTileKind {
    SOIL,       // tap to plant -> water -> bloom
    RIVER_LITTER, // tap to recycle
    RIVER_CLEAN,
    CAT_THIRSTY,
    CAT_HAPPY
}

private data class GardenCell(
    val id: Int,
    val kind: GardenTileKind,
    val stage: Int = 0, // for soil: 0 empty, 1 seed, 2 thirsty sprout, 3 bloomed
    val litterEmoji: String = "🧴"
)

private fun initialGardenBoard(roundSeed: Int): List<GardenCell> {
    val litterIcons = listOf("🧴", "🥫", "🛍️", "🧃")
    return listOf(
        GardenCell(0, GardenTileKind.SOIL, stage = 0),
        GardenCell(1, GardenTileKind.SOIL, stage = 1),
        GardenCell(2, GardenTileKind.SOIL, stage = 0),
        GardenCell(3, GardenTileKind.RIVER_LITTER, litterEmoji = litterIcons[(roundSeed) % litterIcons.size]),
        GardenCell(4, GardenTileKind.RIVER_CLEAN),
        GardenCell(5, GardenTileKind.RIVER_LITTER, litterEmoji = litterIcons[(roundSeed + 1) % litterIcons.size]),
        GardenCell(6, GardenTileKind.RIVER_LITTER, litterEmoji = litterIcons[(roundSeed + 2) % litterIcons.size]),
        GardenCell(7, GardenTileKind.SOIL, stage = 2),
        GardenCell(8, GardenTileKind.CAT_THIRSTY)
    )
}

@Composable
fun GardenGuardianScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    onRoundComplete: (litterCleared: Int, petHelped: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var roundNumber by remember { mutableIntStateOf(1) }
    val cells = remember(roundNumber) {
        mutableStateListOf<GardenCell>().apply { addAll(initialGardenBoard(roundNumber)) }
    }
    var rewardClaimed by remember(roundNumber) { mutableStateOf(false) }
    var tipText by remember(roundNumber) {
        mutableStateOf(
            LocalizedText(
                "Tap soil to plant & water, tap river litter to recycle, and give water to Miso!",
                "Ketuk tanah untuk tanam & siram, sampah sungai untuk kitar semula dan beri air kepada Miso!",
                "انقر على التربة للزراعة والسقي، وعلى نفايات النهر لإعادة التدوير، وقدّم الماء لميسو!"
            ).get(language)
        )
    }

    val litterRemaining = cells.count { it.kind == GardenTileKind.RIVER_LITTER }
    val soilReady = cells.count { it.kind == GardenTileKind.SOIL && it.stage >= 3 }
    val soilTotal = cells.count { it.kind == GardenTileKind.SOIL }
    val petHelped = cells.any { it.kind == GardenTileKind.CAT_HAPPY }
    val totalTasks = soilTotal + 3 + 1 // 4 soils, 3 litter, 1 cat
    val completedTasks = soilReady + (3 - litterRemaining) + if (petHelped) 1 else 0
    val progress = completedTasks.toFloat() / totalTasks.toFloat()
    val allDone = completedTasks == totalTasks

    LaunchedEffect(allDone, roundNumber) {
        if (allDone && !rewardClaimed) {
            rewardClaimed = true
            onRoundComplete(3, petHelped)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("garden_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = UiStrings.back(language), tint = EmeraldDeep)
                    }
                    Column {
                        Text(
                            text = UiStrings.gardenGameTitle(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldDeep
                        )
                        Text(
                            text = LocalizedText("Round $roundNumber · Amanah", "Pusingan $roundNumber · Amanah", "الجولة $roundNumber · الأمانة").get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMuted
                        )
                    }
                }
                IconButton(
                    onClick = { roundNumber++ },
                    modifier = Modifier.testTag("garden_reset_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = LocalizedText("New round", "Pusingan baru", "جولة جديدة").get(language), tint = EmeraldPrimary)
                }
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SageSoft,
                border = BorderStroke(1.dp, SageLeaf.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = LocalizedText("Garden Care Progress", "Kemajuan Taman", "تقدّم رعاية الحديقة").get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = EmeraldDeep
                        )
                        Text(
                            text = "$completedTasks / $totalTasks",
                            style = MaterialTheme.typography.labelLarge,
                            color = EmeraldPrimary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = SageLeaf,
                        trackColor = Color.White
                    )
                    Text(text = tipText, style = MaterialTheme.typography.bodySmall, color = InkDark)
                }
            }

            // 3x3 Interactive Garden Grid
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CreamSurface,
                border = BorderStroke(1.5.dp, CreamBorder),
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (row in 0..2) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            for (col in 0..2) {
                                val idx = row * 3 + col
                                val cell = cells[idx]
                                GardenCellCard(
                                    cell = cell,
                                    language = language,
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .testTag("garden_cell_$idx"),
                                    onTap = {
                                        when (cell.kind) {
                                            GardenTileKind.SOIL -> {
                                                if (cell.stage < 3) {
                                                    val next = cell.stage + 1
                                                    cells[idx] = cell.copy(stage = next)
                                                    tipText = when (next) {
                                                        1 -> LocalizedText("Seed planted! Tap again to water it.", "Benih ditanam! Ketuk lagi untuk siram.", "زُرعت البذرة! انقر مرة أخرى للسقي.").get(language)
                                                        2 -> LocalizedText("Watered! One more drop helps it bloom.", "Sudah disiram! Sekali lagi untuk mekar.", "تم السقي! نقرة أخرى لتتفتح.").get(language)
                                                        else -> LocalizedText("Lovely bloom! Caring gently works.", "Cantiknya mekar! Penjagaan lembut berhasil.", "تفتّحت النبتة! العناية اللطيفة تثمر.").get(language)
                                                    }
                                                }
                                            }
                                            GardenTileKind.RIVER_LITTER -> {
                                                cells[idx] = cell.copy(kind = GardenTileKind.RIVER_CLEAN)
                                                tipText = LocalizedText("Recycled! The river sparkles brighter now.", "Dikitar semula! Sungai makin jernih.", "تمت إعادة التدوير! أصبح النهر أنقى.").get(language)
                                            }
                                            GardenTileKind.CAT_THIRSTY -> {
                                                cells[idx] = cell.copy(kind = GardenTileKind.CAT_HAPPY)
                                                tipText = LocalizedText("Miso drank fresh water and purred happily!", "Miso minum air bersih dengan gembira!", "شربت ميسو الماء النقي بسعادة!").get(language)
                                            }
                                            else -> {}
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (allDone) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = GoldSoft,
                    border = BorderStroke(1.5.dp, Color(0xFFD79B2A)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("🌟🌿🐈", fontSize = 28.sp)
                        Text(
                            text = LocalizedText("Garden Restored With Amanah!", "Taman Pulih Dengan Amanah!", "عادت الحديقة مزدهرة بالأمانة!").get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldDeep,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = LocalizedText(
                                "Reward added to your village: +21 Coins, +4 Wood, +2 Seeds.",
                                "Ganjaran ditambah ke kampung: +21 Syiling, +4 Kayu, +2 Benih.",
                                "أُضيفت المكافأة لقريتك: +21 عملة، +4 خشب، +2 بذور."
                            ).get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkDark,
                            textAlign = TextAlign.Center
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { roundNumber++ },
                                shape = RoundedCornerShape(999.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("garden_play_again_btn")
                            ) {
                                Text(LocalizedText("Play Again", "Main Lagi", "العب مجددًا").get(language))
                            }
                            Button(
                                onClick = onBack,
                                shape = RoundedCornerShape(999.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CreamCardAlt, contentColor = InkDark),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Text(UiStrings.back(language))
                            }
                        }
                    }
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = TurquoiseSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = LocalizedText(
                            "Real-world tie-in: Check soil moisture with a parent before watering a home plant.",
                            "Aktiviti rumah: Periksa kelembapan tanah bersama ibu bapa sebelum menyiram.",
                            "نشاط منزلي: افحص رطوبة التربة مع والديك قبل سقي نباتات المنزل."
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = EmeraldDeep,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun GardenCellCard(
    cell: GardenCell,
    language: AppLanguage,
    onTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (bg, border, label) = when (cell.kind) {
        GardenTileKind.SOIL -> when (cell.stage) {
            0 -> Triple(Color(0xFFEBDCCB), Color(0xFFCBB193), LocalizedText("Plant", "Tanam", "ازرع").get(language))
            1 -> Triple(Color(0xFFE2E8D0), SageLeaf, LocalizedText("Water", "Siram", "اسقِ").get(language))
            2 -> Triple(Color(0xFFD9EFCF), SageLeaf, LocalizedText("Water +", "Siram +", "اسقِ +").get(language))
            else -> Triple(SageSoft, EmeraldPrimary, LocalizedText("Bloomed!", "Mekar!", "تفتّحت!").get(language))
        }
        GardenTileKind.RIVER_LITTER -> Triple(Color(0xFFCDE2EA), Color(0xFF9E8A6E), LocalizedText("Recycle", "Kitar", "تدوير").get(language))
        GardenTileKind.RIVER_CLEAN -> Triple(SkyPastel, SkyDeep, LocalizedText("Clean!", "Bersih!", "نقي!").get(language))
        GardenTileKind.CAT_THIRSTY -> Triple(GoldSoft, Color(0xFFD79B2A), LocalizedText("Water Miso", "Air Miso", "اسقِ ميسو").get(language))
        GardenTileKind.CAT_HAPPY -> Triple(EmeraldSoft, EmeraldPrimary, LocalizedText("Happy!", "Gembira!", "سعيدة!").get(language))
    }

    Surface(
        modifier = modifier.clickable(onClick = onTap),
        shape = RoundedCornerShape(18.dp),
        color = bg,
        border = BorderStroke(1.5.dp, border),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            androidx.compose.foundation.Canvas(modifier = Modifier.size(46.dp)) {
                val w = size.width
                val h = size.height
                when (cell.kind) {
                    GardenTileKind.SOIL -> {
                        drawRoundRect(Color(0xFF8C6239), androidx.compose.ui.geometry.Offset(w * 0.1f, h * 0.62f), androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.30f), androidx.compose.ui.geometry.CornerRadius(8f))
                        if (cell.stage >= 1) {
                            drawLine(Color(0xFF3E8E4C), androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.64f), androidx.compose.ui.geometry.Offset(w * 0.5f, h * (0.50f - cell.stage * 0.11f)), strokeWidth = 4f, cap = androidx.compose.ui.graphics.StrokeCap.Round)
                            drawCircle(Color(0xFF5FA84E), 5f + cell.stage * 2.5f, androidx.compose.ui.geometry.Offset(w * 0.38f, h * (0.50f - cell.stage * 0.06f)))
                            drawCircle(Color(0xFF72BC5C), 5f + cell.stage * 2.5f, androidx.compose.ui.geometry.Offset(w * 0.62f, h * (0.48f - cell.stage * 0.06f)))
                        }
                        if (cell.stage >= 3) {
                            for (a in 0 until 360 step 60) {
                                val r = a * Math.PI / 180.0
                                drawCircle(Color(0xFFF3C65F), 5.5f, androidx.compose.ui.geometry.Offset(w * 0.5f + (kotlin.math.cos(r) * 9f).toFloat(), h * 0.24f + (kotlin.math.sin(r) * 9f).toFloat()))
                            }
                            drawCircle(Color(0xFFB8673D), 5.5f, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.24f))
                        }
                    }
                    GardenTileKind.RIVER_LITTER -> {
                        drawRoundRect(Color(0xFF5DC4D4), androidx.compose.ui.geometry.Offset(w * 0.06f, h * 0.28f), androidx.compose.ui.geometry.Size(w * 0.88f, h * 0.52f), androidx.compose.ui.geometry.CornerRadius(12f))
                        // Floating plastic bottle silhouette to tap & recycle
                        drawRoundRect(Color(0xFFE6EEF2), androidx.compose.ui.geometry.Offset(w * 0.30f, h * 0.36f), androidx.compose.ui.geometry.Size(w * 0.40f, h * 0.28f), androidx.compose.ui.geometry.CornerRadius(6f))
                        drawRoundRect(Color(0xFFD85B45), androidx.compose.ui.geometry.Offset(w * 0.66f, h * 0.43f), androidx.compose.ui.geometry.Size(w * 0.10f, h * 0.14f), androidx.compose.ui.geometry.CornerRadius(3f))
                    }
                    GardenTileKind.RIVER_CLEAN -> {
                        drawRoundRect(Color(0xFF4FBDD0), androidx.compose.ui.geometry.Offset(w * 0.06f, h * 0.24f), androidx.compose.ui.geometry.Size(w * 0.88f, h * 0.56f), androidx.compose.ui.geometry.CornerRadius(12f))
                        drawLine(Color.White.copy(alpha = 0.75f), androidx.compose.ui.geometry.Offset(w * 0.20f, h * 0.44f), androidx.compose.ui.geometry.Offset(w * 0.55f, h * 0.44f), strokeWidth = 3f, cap = androidx.compose.ui.graphics.StrokeCap.Round)
                        drawCircle(Color(0xFFF39CB0), 5.5f, androidx.compose.ui.geometry.Offset(w * 0.70f, h * 0.54f))
                    }
                    GardenTileKind.CAT_THIRSTY, GardenTileKind.CAT_HAPPY -> {
                        val happy = cell.kind == GardenTileKind.CAT_HAPPY
                        drawOval(Color(0xFFD99A52), androidx.compose.ui.geometry.Offset(w * 0.18f, h * 0.46f), androidx.compose.ui.geometry.Size(w * 0.56f, h * 0.36f))
                        drawCircle(Color(0xFFD99A52), w * 0.22f, androidx.compose.ui.geometry.Offset(w * 0.58f, h * 0.36f))
                        drawCircle(Color(0xFF1F2421), 2.3f, androidx.compose.ui.geometry.Offset(w * 0.52f, h * 0.34f))
                        drawCircle(Color(0xFF1F2421), 2.3f, androidx.compose.ui.geometry.Offset(w * 0.65f, h * 0.34f))
                        if (happy) {
                            drawCircle(Color(0xFFD85B45), 5f, androidx.compose.ui.geometry.Offset(w * 0.28f, h * 0.22f))
                        } else {
                            drawOval(Color(0xFF5DC4D4), androidx.compose.ui.geometry.Offset(w * 0.16f, h * 0.74f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.14f))
                        }
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = InkDark,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
