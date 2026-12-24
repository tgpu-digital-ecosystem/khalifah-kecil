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
    val (bg, border, emoji, label) = when (cell.kind) {
        GardenTileKind.SOIL -> when (cell.stage) {
            0 -> Quad(Color(0xFFEBDCCB), Color(0xFFCBB193), "🟫", LocalizedText("Tap: Plant", "Tanam", "ازرع").get(language))
            1 -> Quad(Color(0xFFE2E8D0), SageLeaf, "🌱", LocalizedText("Tap: Water", "Siram", "اسقِ").get(language))
            2 -> Quad(Color(0xFFD9EFCF), SageLeaf, "🌿", LocalizedText("Water again", "Siram lagi", "اسقِ مجددًا").get(language))
            else -> Quad(SageSoft, EmeraldPrimary, "🌻", LocalizedText("Bloomed!", "Mekar!", "تفتّحت!").get(language))
        }
        GardenTileKind.RIVER_LITTER -> Quad(Color(0xFFD6E5EA), Color(0xFF9E8A6E), cell.litterEmoji, LocalizedText("Recycle", "Kitar semula", "أعد التدوير").get(language))
        GardenTileKind.RIVER_CLEAN -> Quad(SkyPastel, SkyDeep, "💧", LocalizedText("Clean river", "Bersih", "نهر نقي").get(language))
        GardenTileKind.CAT_THIRSTY -> Quad(GoldSoft, Color(0xFFD79B2A), "🐈", LocalizedText("Give water", "Beri air", "اسقها").get(language))
        GardenTileKind.CAT_HAPPY -> Quad(EmeraldSoft, EmeraldPrimary, "😻", LocalizedText("Happy!", "Gembira!", "سعيدة!").get(language))
    }

    Surface(
        modifier = modifier.clickable(onClick = onTap),
        shape = RoundedCornerShape(18.dp),
        color = bg,
        border = BorderStroke(1.5.dp, border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 30.sp)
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

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
